package DesignATM.ATMStates;

import DesignATM.ATM;
import DesignATM.Card;

public class CheckBalanceState extends ATMState {

    @Override
    public void displayBalance(ATM atm, Card card) {
        System.out.println("Amount Available : " + card.getBankBalance());
        exit(atm);
    }

    @Override
    public void exit(ATM atm) {
        returnCard();
        atm.setCurrentATMState(new IdleState());
        System.out.println("ATM Card exited");
    }

    @Override
    public void returnCard() {
        System.out.println("Please collect your credit card");
    }
}
