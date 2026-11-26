package PHASE0.Module0.Topic2;

public class BankWithdrawal {
    public static void main(String[] args){
        //read two variable AccountBalance and withdrawAmount.
        int AccountBalance=10000;
        int withdrawAmount=3000;
        //check if balance is sufficient
        if(AccountBalance>=withdrawAmount){
            //if sufficient deduct withdraw amount and update
            AccountBalance-=withdrawAmount;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: " + AccountBalance);
        }else {
            System.out.println("Insufficient balance");
        }

    }
}
