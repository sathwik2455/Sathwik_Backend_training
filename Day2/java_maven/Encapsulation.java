class Bank{
    private String Account_holder;
    private long Account_number;
    private double balance;

    public Bank(String name,long number,double balance){
        this.Account_holder = name;
        this.Account_number = number;
        this.balance = balance;
    }

    //getter methods

    public String getAccountHolder(){
        return Account_holder;
    }
    public long getAccountNumber(){
        return Account_number;
    }
    public double getBalance(){
        return balance;
    }

    // setter methods

    public void setAccountHolder(String name){
        if(name!=null && !name.isBlank()){
            Account_holder = name;
        }
    }

    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("amount deposited");
        }
        else{
            System.out.println("invalid amount");
        }
    }

    public void withdraw(double amount){
        if(amount>0){
            balance-=amount;
            System.out.println("amount with drawned");
        }
        else if(amount<=0){
            System.out.println("invalid withdran amount balance");
        }
        else{
            System.out.println("insufficient balance");
        }
    }

}



public class Encapsulation{
    public static void main(String[] args) {
        // encapsulation is wrappiing of the data combining the variables and methods
        // includes setters and getters and also access modifiers
        //restricting direct access to  the data
        Bank ac = new Bank("sathwik", 0123456, 50000);
        System.out.println(ac.getAccountHolder());
        System.out.println(ac.getAccountNumber());
        System.out.println(ac.getBalance());
        ac.deposit(50000);
        System.out.println(ac.getBalance());

    }
}

// steps to acheive the encapsulation
// declare varaibles as private
// create a getter method
// create a setter method
// add validation