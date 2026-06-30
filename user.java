import java.util.*;

public class user {

    public void createAccount(Scanner sc, ArrayList<Wallet> walletList) {
        System.out.println("-----------------------------");

        System.out.println("Enter your name :");
        String name = sc.nextLine();
        System.out.println("Enter your Adhar number : ");
        String adharNumber = sc.nextLine();
         // if account already exixst withe same adhar number i want to display 
        // account already exist with this adhar number please try again with different adhar number
        for(Wallet wallet: walletList){
            if(wallet.getAdhar().equals(adharNumber)){
                System.out.println("Account already exist with this adhar number please try again with different adhar number");
                return;
            }
        }
        System.out.println("Create a password for your account : ");
        String password = sc.nextLine();
       

        walletList.add(new Wallet(name, adharNumber, password));

        System.out.println("Account Created Sucessfuly !!!");

    }

    public void addMoney(Scanner sc,ArrayList<Wallet> walletList){
        System.out.println("Enter your Adhar number :");
        String adharNumber = sc.nextLine();
        System.out.println("Enter your passsword :");
        String password = sc.nextLine();

        // i want to check if the adhar number and the password is correct or not 
        boolean isValidUser = false;
        for(Wallet wallet: walletList){
            if(wallet.getAdhar().equals(adharNumber) && wallet.getPassword().equals(password)){
                isValidUser = true;
                System.out.println("Login Successful!");
                System.out.println("Enter the amount you want to add :");
                  double amount = sc.nextDouble();
                // add money to wallet 
                wallet.addMoney(amount);
                // here i ant to display the new balance after adding the amount 
                System.out.println("Money added successfully! Current balance: " + wallet.getBalance());
                sc.nextLine();
                break;
            }
        }
        if(!isValidUser){
            System.out.println("please enter  the Valid adharNumber and password !!!");
        }

    }

    public void withDraw(Scanner sc,ArrayList<Wallet> walletList){
        System.out.println("Enter your Adhar number :");
        String adharNumber = sc.nextLine();
        System.out.println("Enter your passsword :");
        String password = sc.nextLine();

        // i want to check if the adhar number and the password is correct or not 
        boolean isValidUser = false;
        for(Wallet wallet: walletList){
            if(wallet.getAdhar().equals(adharNumber) && wallet.getPassword().equals(password)){
                isValidUser = true;
                System.out.println("Login Successful!");
                System.out.println("Enter the amount you want to Withdraw  :");
                double amount = sc.nextDouble();
                wallet.withDraw(amount);
                sc.nextLine();
                break;
            }
        }
        if(!isValidUser){
            System.out.println("Invalid credentials please enter  the Valid adharNumber and password !!!");
        }


    }

    public void checkBalance(Scanner sc,ArrayList<Wallet> walletList){
        System.out.println("Enter your Adhar number :");
        String adharNumber = sc.nextLine();
        System.out.println("Enter your passsword :");
        String password = sc.nextLine();

        // i want to check if the adhar number and the password is correct or not 
        boolean isValidUser = false;
        for(Wallet wallet: walletList){
            if(wallet.getAdhar().equals(adharNumber) && wallet.getPassword().equals(password)){
                isValidUser = true;
                System.out.println("Login Successful!");
                
                double balance=wallet.getBalance();
                System.out.println("Your current Baance is : "+ balance);
                break;
            }
        }
        if(!isValidUser){
            System.out.println("Invalid credentials .please enter  the Valid adharNumber and password !!!");
        }


    }

   


}
