package DesignATM;

import DesignATM.ATMStates.ATMState;
import DesignATM.ATMStates.IdleState;

public class ATM {

    private static ATM atmObject = new ATM();

    private ATM() {
    }

    ATMState currentATMState;

    private int atmBalance;

    int noOfTwoThousandsNotes;
    int noOfFiveHundredNotes;
    int noOfOneHundredNotes;

    public void setCurrentATMState(ATMState atmState) {
        this.currentATMState = atmState;
    }

    public ATMState getCurrentATMState() {
        return currentATMState;
    }

    public static ATM getATMObject() {
        atmObject.setCurrentATMState(new IdleState());
        return atmObject;
    }

    public int getAtmBalance() {
        return atmBalance;
    }

    public void setAtmBalance(int atmBalance, int noOfTwoThousandsNotes, int noOfFiveHundredNotes, int noOfOneHundredNotes) {
        this.atmBalance = atmBalance;
        this.noOfTwoThousandsNotes = noOfTwoThousandsNotes;
        this.noOfFiveHundredNotes = noOfFiveHundredNotes;
        this.noOfOneHundredNotes = noOfOneHundredNotes;
    }

    public int getNoOfTwoThousandsNotes() {
        return noOfTwoThousandsNotes;
    }

    public int getNoOfFiveHundredNotes() {
        return noOfFiveHundredNotes;
    }

    public int getNoOfOneHundredNotes() {
        return noOfOneHundredNotes;
    }

    public void deductATMBalance(int amount) {
        this.atmBalance = this.atmBalance - amount;
    }

    public void deductTwoThousandsNotes(int number) {
        noOfTwoThousandsNotes = noOfTwoThousandsNotes - number;
    }

    public void deductFiveHundredNotes(int number) {
        noOfFiveHundredNotes = noOfFiveHundredNotes - number;
    }

    public void deductOneHundredNotes(int number) {
        noOfOneHundredNotes = noOfOneHundredNotes - number;
    }

    public void printCurrentATMStatus() {
        System.out.println("ATM Balance : " + atmBalance);
        System.out.println("2000 Notes : " + noOfTwoThousandsNotes);
        System.out.println("500 Notes : " + noOfFiveHundredNotes);
        System.out.println("100 Notes : " + noOfOneHundredNotes);
    }


}
