package com.splitwise.splitwise.expense.strategy;

import org.springframework.stereotype.Component;

@Component
public class SettleUpStrategyFactory {
    public static SettleUpStrategy getStrategy(SettleUpStrategyType type){
        if(type.equals(SettleUpStrategyType.HEAP)){
            return new HeapSettleUpStrategy();
        }
        else{
            throw new RuntimeException("Invalid settle up strategy");
        }
    }
}