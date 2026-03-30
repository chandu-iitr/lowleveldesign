package DesignATM.AmountWithdrawal;

import DesignATM.ATM;

public class FiveHundredWithdrawProcessor extends CashWithdrawalProcessor {

    public FiveHundredWithdrawProcessor(CashWithdrawalProcessor nextCashWithdrawalProcessor) {
        super(nextCashWithdrawalProcessor);
    }

    @Override
    public void withdraw(ATM atm, int remainingAmount) {

        int required = remainingAmount/500;
        int balance = remainingAmount%500;

        if(required <= atm.getNoOfFiveHundredNotes()) {
            atm.deductFiveHundredNotes(required);
        } else {
            balance += (required - atm.getNoOfTwoThousandsNotes())*500;
            atm.deductFiveHundredNotes(atm.getNoOfFiveHundredNotes());
        }

        if(balance != 0) {
            super.withdraw(atm, balance);
        }
    }
}
