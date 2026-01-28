package com.splitwise.splitwise.expense.service;

import com.splitwise.splitwise.expense.dto.ExpenseDto;
import com.splitwise.splitwise.expense.dto.ExpenseUserDTO;
import com.splitwise.splitwise.expense.exception.ExpenseException;
import com.splitwise.splitwise.expense.models.*;
import com.splitwise.splitwise.expense.repository.ExpenseRepositories;
import com.splitwise.splitwise.expense.repository.ExpenseUserRepositories;
import com.splitwise.splitwise.group.models.Group;
import com.splitwise.splitwise.group.models.UserGroup;
import com.splitwise.splitwise.group.repository.GroupRepositories;
import com.splitwise.splitwise.group.repository.UserGroupRepository;
import com.splitwise.splitwise.main.dto.InputCommand;
import com.splitwise.splitwise.main.dto.OutputCommand;
import com.splitwise.splitwise.user.model.User;
import com.splitwise.splitwise.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepositories expenseRepositories;
    private final ExpenseUserRepositories expenseUserRepositories;
    private final UserRepository userRepository;
    private final GroupRepositories groupRepository;
    private final UserGroupRepository userGroupRepository;

    @Override
    @Transactional
    public OutputCommand createExpense(InputCommand request) {
        ExpenseDto expenseDTO = extractAndValidateExpenseDTO(request);

        User createdByUser = validateAndGetCreatedByUser(expenseDTO);
        validateExpenseType(expenseDTO);

        Group group = validateAndGetGroup(expenseDTO.getGroupId());
        Map<Long, User> groupUsers = getGroupUsers(expenseDTO.getGroupId());

        validateUserBelongsToGroup(createdByUser, groupUsers, expenseDTO.getGroupId());
        validateExpenseUsers(expenseDTO, groupUsers, expenseDTO.getGroupId());

        List<ExpenseUserDTO> paidUsers = getPaidUsers(expenseDTO);
        validatePaidUsers(paidUsers);

        double totalPaidAmount = paidUsers.get(0).getAmount();
        validateAmounts(expenseDTO, totalPaidAmount);

        Expense expense = buildExpense(expenseDTO, group, totalPaidAmount, groupUsers);
        Expense savedExpense = expenseRepositories.save(expense);

        return new OutputCommand(savedExpense);
    }

    @Override
    @Transactional
    public OutputCommand updateExpense(InputCommand request) {
        ExpenseDto expenseDTO = extractAndValidateExpenseDTO(request);

        if (expenseDTO.getId() == null) {
            throw new ExpenseException("Expense ID is required for update");
        }

        Expense existingExpense = expenseRepositories.findById(expenseDTO.getId())
                .orElseThrow(() -> new ExpenseException("Expense not found with ID: " + expenseDTO.getId()));

        User createdByUser = validateAndGetCreatedByUser(expenseDTO);
        validateExpenseType(expenseDTO);

        Group group = validateAndGetGroup(expenseDTO.getGroupId());
        Map<Long, User> groupUsers = getGroupUsers(expenseDTO.getGroupId());

        validateUserBelongsToGroup(createdByUser, groupUsers, expenseDTO.getGroupId());
        validateExpenseUsers(expenseDTO, groupUsers, expenseDTO.getGroupId());

        List<ExpenseUserDTO> paidUsers = getPaidUsers(expenseDTO);
        validatePaidUsers(paidUsers);

        double totalPaidAmount = paidUsers.get(0).getAmount();
        validateAmounts(expenseDTO, totalPaidAmount);

        // Delete existing expense users
        expenseUserRepositories.deleteAll(existingExpense.getExpenseUsers());

        // Update expense
        existingExpense.setExpenseType(expenseDTO.getExpenseType());
        existingExpense.setAmount(totalPaidAmount);
        existingExpense.setGroup(group);
        existingExpense.setDescription(expenseDTO.getDescription());

        List<ExpenseUser> updatedExpenseUsers = buildExpenseUsers(
                existingExpense, expenseDTO, totalPaidAmount, groupUsers
        );
        existingExpense.setExpenseUsers(updatedExpenseUsers);

        Expense savedExpense = expenseRepositories.save(existingExpense);

        return new OutputCommand(savedExpense);
    }

    @Override
    @Transactional
    public OutputCommand deleteExpense(InputCommand request) {

        ExpenseDto expenseDto = (ExpenseDto) request.getInputData();
        Long expenseId = expenseDto.getId();

        if (expenseId == null) {
            throw new ExpenseException("Expense ID is required");
        }

        Expense expense = expenseRepositories.findById(expenseId)
                .orElseThrow(() -> new ExpenseException("Expense not found with ID: " + expenseId));

        expenseRepositories.delete(expense);

        return new OutputCommand("Expense deleted successfully");
    }

    @Override
    public OutputCommand getExpense(InputCommand request) {
        ExpenseDto expenseDto = (ExpenseDto) request.getInputData();
        Long expenseId = expenseDto.getId();

        if (expenseId == null) {
            throw new ExpenseException("Expense ID is required");
        }

        Expense expense = expenseRepositories.findById(expenseId)
                .orElseThrow(() -> new ExpenseException("Expense not found with ID: " + expenseId));

        return new OutputCommand(expense);
    }

    @Override
    public OutputCommand listByGroup(InputCommand request) {
        ExpenseDto expenseDto = (ExpenseDto) request.getInputData();
        Long groupId = expenseDto.getGroupId();

        if (groupId == null) {
            throw new ExpenseException("Group ID is required");
        }

        if (!groupRepository.existsById(groupId)) {
            throw new ExpenseException("Group does not exist with ID: " + groupId);
        }

        List<Expense> expenses = expenseRepositories.findByGroupId(groupId);

        return new OutputCommand(expenses);
    }

    private ExpenseDto extractAndValidateExpenseDTO(InputCommand request) {
        ExpenseDto expenseDTO = (ExpenseDto) request.getInputData();

        if (expenseDTO == null) {
            throw new ExpenseException("Invalid input data");
        }

        return expenseDTO;
    }

    private User validateAndGetCreatedByUser(ExpenseDto expenseDTO) {
        if (expenseDTO.getCreatedBy() == null) {
            throw new ExpenseException("CreatedBy user ID is required");
        }

        return userRepository.findById(expenseDTO.getCreatedBy())
                .orElseThrow(() -> new ExpenseException(
                        "CreatedBy user does not exist with ID: " + expenseDTO.getCreatedBy()
                ));
    }

    private void validateExpenseType(ExpenseDto expenseDTO) {
        if (expenseDTO.getExpenseType() == null) {
            throw new ExpenseException("Expense type is required");
        }

        if (!expenseDTO.getExpenseType().equals(ExpenseType.EQUAL)
                && !expenseDTO.getExpenseType().equals(ExpenseType.UNEQUAL)) {
            throw new ExpenseException("Unsupported expense type");
        }
    }

    private Group validateAndGetGroup(Long groupId) {
        if (groupId == null) {
            throw new ExpenseException("Group ID cannot be null");
        }

        return groupRepository.findById(groupId)
                .orElseThrow(() -> new ExpenseException("Group does not exist with ID: " + groupId));
    }

    private Map<Long, User> getGroupUsers(Long groupId) {
        return userGroupRepository.findByGroupId(groupId)
                .stream()
                .map(UserGroup::getUser)
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(User::getId, user -> user));
    }

    private void validateUserBelongsToGroup(User user, Map<Long, User> groupUsers, Long groupId) {
        if (!groupUsers.containsKey(user.getId())) {
            throw new ExpenseException(
                    "User with ID: " + user.getId() + " is not part of the group with ID: " + groupId
            );
        }
    }

    private void validateExpenseUsers(ExpenseDto expenseDTO, Map<Long, User> groupUsers, Long groupId) {
        if (expenseDTO.getExpenseUsers() == null || expenseDTO.getExpenseUsers().isEmpty()) {
            throw new ExpenseException("Expense must have at least one user");
        }

        for (ExpenseUserDTO expenseUserDTO : expenseDTO.getExpenseUsers()) {
            Long userId = expenseUserDTO.getUserId();

            if (userId == null) {
                throw new ExpenseException("User ID cannot be null");
            }

            if (!userRepository.existsById(userId)) {
                throw new ExpenseException("User does not exist with ID: " + userId);
            }

            if (!groupUsers.containsKey(userId)) {
                throw new ExpenseException(
                        "User with ID: " + userId + " is not part of the group with ID: " + groupId
                );
            }

            if (expenseUserDTO.getAmount() <= 0) {
                throw new ExpenseException("Amount must be greater than zero for user ID: " + userId);
            }
        }
    }

    private List<ExpenseUserDTO> getPaidUsers(ExpenseDto expenseDTO) {
        return expenseDTO.getExpenseUsers().stream()
                .filter(e -> ExpenseUserType.PAID.equals(e.getType()))
                .toList();
    }

    private void validatePaidUsers(List<ExpenseUserDTO> paidUsers) {
        if (paidUsers.size() != 1) {
            throw new ExpenseException("There should be exactly one paid user");
        }

        ExpenseUserDTO paidUser = paidUsers.get(0);

        if (paidUser.getUserId() == null) {
            throw new ExpenseException("Paid user ID cannot be null");
        }

        if (paidUser.getAmount() <= 0) {
            throw new ExpenseException("Paid amount must be greater than zero");
        }
    }

    private void validateAmounts(ExpenseDto expenseDTO, double totalPaidAmount) {
        if (ExpenseType.UNEQUAL.equals(expenseDTO.getExpenseType())) {
            double totalHadToPayAmount = expenseDTO.getExpenseUsers().stream()
                    .filter(e -> ExpenseUserType.HAD_TO_PAY.equals(e.getType()))
                    .mapToDouble(ExpenseUserDTO::getAmount)
                    .sum();

            if (Double.compare(totalPaidAmount, totalHadToPayAmount) != 0) {
                throw new ExpenseException("Total paid amount does not match total amount to be paid");
            }
        }
    }

    private Expense buildExpense(ExpenseDto expenseDTO, Group group, double totalPaidAmount, Map<Long, User> groupUsers) {
        Expense expense = new Expense();
        expense.setExpenseType(expenseDTO.getExpenseType());
        expense.setAmount(totalPaidAmount);
        expense.setGroup(group);
        expense.setDescription(expenseDTO.getDescription());

        List<ExpenseUser> expenseUsers = buildExpenseUsers(expense, expenseDTO, totalPaidAmount, groupUsers);
        expense.setExpenseUsers(expenseUsers);

        return expense;
    }

    private List<ExpenseUser> buildExpenseUsers(Expense expense, ExpenseDto expenseDTO,
                                                double totalPaidAmount, Map<Long, User> groupUsers) {
        List<ExpenseUser> expenseUserList = new ArrayList<>();
        double equalShare = totalPaidAmount / expenseDTO.getExpenseUsers().size();

        for (ExpenseUserDTO expenseUserDTO : expenseDTO.getExpenseUsers()) {
            double amount = expenseUserDTO.getAmount();

            if (ExpenseUserType.HAD_TO_PAY.equals(expenseUserDTO.getType())
                    && ExpenseType.EQUAL.equals(expenseDTO.getExpenseType())) {
                amount = equalShare;
            }

            ExpenseUser expenseUser = new ExpenseUser();
            expenseUser.setExpense(expense);
            expenseUser.setUser(groupUsers.get(expenseUserDTO.getUserId()));
            expenseUser.setExpenseUserType(expenseUserDTO.getType());
            expenseUser.setAmount(amount);
            expenseUserList.add(expenseUser);
        }

        return expenseUserList;
    }
}