package DesignATM.AmountWithdrawal;

import DesignATM.ATM;

public class TwoThousandsWithdrawProcessor extends CashWithdrawalProcessor {

    public TwoThousandsWithdrawProcessor(CashWithdrawalProcessor nextCashWithdrawalProcessor) {
        super(nextCashWithdrawalProcessor);
    }

    @Override
    public void withdraw(ATM atm, int remainingAmount) {

        int required = remainingAmount/2000;
        int balance = remainingAmount%2000;

        if(required <= atm.getNoOfTwoThousandsNotes()) {
            atm.deductTwoThousandsNotes(required);
        } else {
            balance += (required - atm.getNoOfTwoThousandsNotes())*2000;
            atm.deductTwoThousandsNotes(atm.getNoOfTwoThousandsNotes());
        }

        if(balance != 0) {
            super.withdraw(atm, balance);
        }
    }
}
