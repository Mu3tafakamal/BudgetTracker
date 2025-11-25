import java.util.*;
public class Main{
    public static double newbalance;
//    public static void updateBalance(double newbalance) {
//        newbalance += balance;
//    }
        public static void addexpense(double expense){
            newbalance -= expense;
        }
        public static void viewBalance(){
        System.out.println("Current balance : $" + newbalance);
        }
        public static void main(String[] args) {
            while (true) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Choose an option : \n1. update the balance \n2. Enter expense amount  \n3.view the balance \n4. Exit");
                int option = sc.nextInt();
                switch (option) {

                    case 1:
                        System.out.println("Enter the new balance");
                         newbalance = sc.nextDouble();
                        System.out.println("the balance updated, the new balance is : " + newbalance);
                        break;

                    case 2:
                        System.out.println("Enter the the new expense");
                        double expense = sc.nextDouble();
                        addexpense(expense);
                        System.out.println("your new balance is " + newbalance);
                        break;

                    case 3:
                        System.out.println("your balance is " + newbalance);
                        break;

                    case 4:
                        System.out.println("Exiting..");
                        return;
                    default:
                        System.out.println("invalid option. try again");
                }
            }
        }
}