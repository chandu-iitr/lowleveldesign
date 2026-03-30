package DesignATM.ATMStates;

import DesignATM.ATM;
import DesignATM.Card;
import DesignATM.TransactionType;

public abstract class ATMState {
    public void insertCard(ATM atm, Card card) {
        System.out.println("OOPS!! Something went wrong");
    }

    public void authenticatePin(ATM atm, Card card, int pin) {
        System.out.println("OOPS!! Something went wrong in authentication");
    }

    public void selectOperation(ATM atm, Card card, TransactionType txnType) {
        System.out.println("OOPS!! Something went wrong in Selecting Operation");
    }

    public void cashWithdrawal(ATM atm, Card card, int amt) {
        System.out.println("OOPS!! Something went wrong in cash withdrawal");
    }

    public void displayBalance(ATM atm, Card card) {
        System.out.println("OOPS!! Something went wrong in display balance");
    }

    public void returnCard() {
        System.out.println("OOPS!! Something went wrong in returning card");
    }

    public void exit(ATM atm) {
        System.out.println("OOPS!! Something went wrong in exit process");
    }
}