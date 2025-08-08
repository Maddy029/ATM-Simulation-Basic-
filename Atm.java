import java.util.Scanner;
public class Atm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //VARIBLES DECLARATION;
        int balance = 1000;
        int deposit_amount ;
        int withdraw_amount ;
        int pin = 1234;
        int check_pin;
        int new_pin;

         int attempt =0;
        while(attempt<3){
            System.out.println("ENTER THE PIN");
            pin = scanner.nextInt();
            if (pin==1234){
            System.out.println("CORRECT PIN");
    boolean runmenu=true;
    while(runmenu=true){
    System.out.println("choose your desired operation");
    System.out.println("1.CHECK BALANCE");
    System.out.println("2.DEPOSIT MONEY");
    System.out.println("3.WITHDRAW MONEY");
    System.out.println("4.CHANGE PIN");
    System.out.println("5.EXIT");
    int choice = scanner.nextInt();
    switch(choice){
        case 1: System.out.println("your balance is "+balance); 
                break;
        case 2: System.out.println("enter the deposit amount");
                 deposit_amount = scanner.nextInt();
                 System.out.println("Amount Deposited");
                 balance=deposit_amount+balance;break;
        case 3: System.out.println("enter the withdraw amount");
                withdraw_amount= scanner.nextInt();
                if(withdraw_amount<=balance){
                    System.out.println("withdraw successful");
                    balance= balance-withdraw_amount;
                }
                else{
                    System.out.println("insufficient funds");
                } break;
        case 4: System.out.println("ENTER THE OLD PIN");
                 check_pin = scanner.nextInt();
                if (pin==check_pin){
                    System.out.println("enter the NEW pin (Digits only)");
                    pin=scanner.nextInt();
                }
                else{
                    System.out.println("wrong pin entered");
                }
                break;
        case 5:  runmenu = false    ;  
                break; 

    }   
    }
    break;
}
    else {
            System.out.println("Invalid Pin ");
            attempt++;
        }
    }
    System.out.println("OUT OF ATTEMPTS");

     scanner.close();
 }

}
