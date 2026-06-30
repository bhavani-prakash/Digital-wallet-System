public class Wallet {
    private String name;
    private String adharNumber;
    private String password;
    private double balance;

    public Wallet(String name, String adharNumber, String password) {
        this.name = name;
        this.adharNumber = adharNumber;
        this.password = password;
        this.balance = 0.0; 
    }
    public void addMoney(double amount){
        this.balance+=amount;
    }
    public void withDraw(double amount){
        // condition if the amount id less than the currrent balance i want t show like 
        // insffeciant amount in you account ....
        if(amount>this.balance){
            System.out.println("Insufesiant amount , Please try again ");
            return;
        }

        this.balance-=amount;
         // here i want to display the new balance after adding the amount 
        System.out.println("Money withDraw successfully! current balance: " + this.balance);
    }
    public String getAdhar() {

        return adharNumber;
    }
    public String getPassword() {
        return password;
    }
    public double getBalance() {
        return balance;
    }

    
}