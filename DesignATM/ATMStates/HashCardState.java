package DesignATM.ATMStates;

import DesignATM.ATM;
import DesignATM.Card;

public class HashCardState extends ATMState {

    public HashCardState() {
        System.out.println("Enter your card pin number");
    }

    @Override
    public void authenticatePin(ATM atm, Card card, int pin) {
        boolean isCorrectPin = card.isCorrectPinEntered(pin);

        if(isCorrectPin) {
            atm.setCurrentATMState(new SelectOperationState());
        } else {
            System.out.println("Invalid Pin Number");
            exit(atm);
        }
    }

    @Override
    public void exit(ATM atm) {
        returnCard();
        atm.setCurrentATMState(new IdleState());
        System.out.println("ATM card exit happened");
    }

    @Override
    public void returnCard() {
        System.out.println("Please collect your card");
    }

}
