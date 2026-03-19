import java.util.Scanner;

public class App {
    public static void main(String[] args){
  //Java Slot machine
  //declare variables     
Scanner sc = new Scanner(System.in);
int balance = 100;
int bet;
int payout;
Slot slot1 = new Slot();
       //Display welcome message
System.out.println("**************************");
System.out.println("   WELCOME TO JAVA SLOTS  ");
System.out.println("Symbols: +  *  /  º");
System.out.println("**************************");

       //Play if valance > 0
       while(balance > 0){
        System.out.println("Currenct balance: $" + balance );

        //Enter bet amounnt
        System.out.print("Place ur bet amount: ");
        bet = sc.nextInt();

                //     verify if bet id > balance
                if (bet > balance) {
                    System.out.println("INSUFFICIENT FUNDS");
                    System.out.println();
                    continue;
                }
                //     verify if bet > 0
                else if (bet <= 0) {
                    System.out.println("Bet must be greater than 0");
                    System.out.println();
                    continue;

                //     subtract bet from balance  
                }else{
                    balance -= bet;
                    System.out.println();
                }

       // Spin row
       System.out.println("Spinning...");
       //Print row
       String [] ro = slot1.spinRow();
       slot1.printRow(ro);
       payout = slot1.getPayout(ro, bet);
       if (payout > 0){
        System.out.println("You won $" + payout);
        balance += payout;
        
       }else{
        System.out.println("Sorry you lost this row");
       }
       /**for (int i = 0; i < ro.length; i++) {
                    System.out.print(ro[i] + " ");
                    
                }
        System.out.println();
       }
          **/ 
       
       //Ask to play again
       //Display exit message

       
       
    }
    sc.close();
  }
}