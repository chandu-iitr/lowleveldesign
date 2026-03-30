package DesignATM.AmountWithdrawal;

import DesignATM.ATM;

public class OneHundredWithdrawProcessor extends CashWithdrawalProcessor {

    public OneHundredWithdrawProcessor(CashWithdrawalProcessor nextCashWithdrawalProcessor) {
        super(nextCashWithdrawalProcessor);
    }

    @Override
    public void withdraw(ATM atm, int remainingAmount) {

        int required = remainingAmount/100;
        int balance = remainingAmount%100;

        if(required <= atm.getNoOfOneHundredNotes()) {
            atm.deductOneHundredNotes(required);
        } else {
            balance += (required - atm.getNoOfOneHundredNotes())*100;
            atm.deductOneHundredNotes(atm.getNoOfOneHundredNotes());
        }

        if(balance != 0) {
            System.out.println("Something Went Wrong, Balance is not zero. Balance: " + balance);
        }
    }
}
