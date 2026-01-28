package com.splitwise.splitwise.expense.strategy;

import com.splitwise.splitwise.expense.models.Transaction;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

@Component
public class HeapSettleUpStrategy implements SettleUpStrategy{
    @Override
    public List<Transaction> settleUp(Map<Long, Integer> balanceMap) {
        // A: +2000, B: -500, C:-700 | turn neg values into positive and put them in max heap as well
        // Max Heap (Receivers) and Max heap (Givers)
        PriorityQueue<Pair> receivers = new PriorityQueue<>();
        PriorityQueue<Pair> givers = new PriorityQueue<>();

        for(Map.Entry<Long, Integer> entry : balanceMap.entrySet()){
            if(entry.getValue() > 0){
                receivers.add(new Pair(entry.getKey(), entry.getValue()));
            }else{
                givers.add(new Pair(entry.getKey(), -1* entry.getValue()));
            }
        }

        List<Transaction> transactions = new ArrayList<>();

        while(receivers.size() > 0 && givers.size() > 0){
            Pair maxGive = givers.poll();
            Pair maxReceive = receivers.poll();

            // Give > Get  -> Get=0 | Give will remaining
            // Get > Give -> give=0 | Get will remain
            // Get = give -> Both get and give becomes 0
            if(maxGive.amount > maxReceive.amount){
                transactions.add(new Transaction(maxGive.userId, maxReceive.userId, maxReceive.amount));
                givers.add(new Pair(maxGive.userId, maxGive.amount- maxReceive.amount));
            }else if(maxReceive.amount > maxGive.amount){
                transactions.add(new Transaction(maxGive.userId, maxReceive.userId, maxGive.amount));
                receivers.add(new Pair(maxReceive.userId, maxReceive.amount - maxGive.amount));
            }else{
                transactions.add(new Transaction(maxGive.userId, maxReceive.userId, maxGive.amount));
            }
        }

        return transactions;
    }

    private class Pair implements Comparable<Pair>{
        Long userId;
        Integer amount;

        public Pair(Long userId, Integer amount) {
            this.userId = userId;
            this.amount = amount;
        }

        @Override
        public int compareTo(Pair o) {
            return Integer.compare(o.amount, this.amount);
        }
    }
}