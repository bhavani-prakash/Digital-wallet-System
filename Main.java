// Digital Wallet System (Group Project )
// create account 
// add money 
// withdraw money 
// check Balence 

import java.util.Scanner;
import java.util.ArrayList;

public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        user user=new user();

        ArrayList<Wallet> walletList=new ArrayList<Wallet>();
        int option;
        while (true) {

            System.out.println("Wellcome to Digital Wallet System");
            System.out.println("Please Select the Option : ");

            System.out.println("1--> Create account");
            System.out.println("2--> Add Money ");
            System.out.println("3--> withdraw money ");
            System.out.println("4--> Check balence  ");
            System.out.println("--------------------------");

            option=sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.println("Create a new Account "); 
                    user.createAccount(sc, walletList);
                    // call create Account metod in the user class
                    System.out.println("------------------------");
                    break;
                case 2:
                    System.out.println("Add money to your Account ");
                    // call addMoney metod in the user class
                    user.addMoney(sc, walletList);
                    System.out.println("------------------------");
                   
                    break;
                case 3:
                    System.out.println("Withdraw your Money ");
                    // call withDraw method in the user class   
                   user.withDraw(sc, walletList);
                    break;

                case 4:
                    System.out.println("Check your Balance ");
                    // call checkBalance method in the user class
                    user.checkBalance(sc, walletList);

                    break;
                default:
                    System.out.println("Please Enter the Valid Option ");
                    break;
            }
    
        }
    }
}