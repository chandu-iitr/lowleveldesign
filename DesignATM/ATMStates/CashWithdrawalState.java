package DesignATM.ATMStates;

import DesignATM.ATM;
import DesignATM.AmountWithdrawal.CashWithdrawalProcessor;
import DesignATM.AmountWithdrawal.FiveHundredWithdrawProcessor;
import DesignATM.AmountWithdrawal.OneHundredWithdrawProcessor;
import DesignATM.AmountWithdrawal.TwoThousandsWithdrawProcessor;
import DesignATM.Card;

public class CashWithdrawalState extends ATMState {

    @Override
    public void cashWithdrawal(ATM atm, Card card, int amt) {
        if(card.getBankBalance() < amt) {
            System.out.println("Insufficient Balance in your account");
            exit(atm);
            card.deductBankBalance(amt);
        } else if(atm.getAtmBalance() < amt) {
            System.out.println("Insufficient Balance in ATM Machine");
            exit(atm);
        } else {
            atm.deductATMBalance(amt);
            card.deductBankBalance(amt);

            CashWithdrawalProcessor cashWithdrawalProcessor = new TwoThousandsWithdrawProcessor(new FiveHundredWithdrawProcessor(new OneHundredWithdrawProcessor(null)));

            cashWithdrawalProcessor.withdraw(atm, amt);
            exit(atm);
        }
    }

    @Override
    public void exit(ATM atm) {
        returnCard();
        atm.setCurrentATMState(new IdleState());
        System.out.println("Exit happened");
    }

    @Override
    public void  returnCard() {
        System.out.println("Please collect your card");
    }

}
