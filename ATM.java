import java.util.Scanner;
public class ATM{
    int balance = 1000;
    int a,b;
    Scanner sc = new Scanner(System.in);
    void withdraw(){
        if(balance>500){
          System.out.println("Enter no. of 500 notes : "+a);
           a = sc.nextInt();
          System.out.println("Enter no. of 100 notes : "+b);
           b = sc.nextInt();
           int wt=(a*500)+(b*100);
           balance = balance-wt;
           System.out.println("Amount Withdraw is : " +wt);
        }
        else{
            System.out.println(("Invalid balance"));
        }
    }
    void deposit(){
          System.out.println("Enter no. of 500 notes : "+a);
           a = sc.nextInt();
          System.out.println("Enter no. of 100 notes : "+b);
           b = sc.nextInt();
           int dp=(a*500)+(b*100);
           balance = balance + dp;
           System.out.println("Amount Withdraw is : " +dp);
        }
    void display(){
        System.out.println("Amount Balanced is : " +balance);
    }
    public static void main(String args[]){
    ATM atm = new ATM();
    Scanner sc = new Scanner(System.in);

        System.out.println("ATM Menu:");
        System.out.println("1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Display Balance");
        System.out.print("Enter your choice: ");
         int choice = sc.nextInt();
        
      switch(choice){
        case 1: atm.withdraw();
        break;
        case 2: atm.deposit();
        break;
        case 3: atm.display();
        break;
      }
    }
}