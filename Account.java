public class Account {
    //create blueprint private
    //create constructor
    //return string blueprint
    //create methods
    //create objects and print

    private String name;
    private int balance;

    public Account(String myName, int myBalance) {
        this.name = myName;
        this.balance = myBalance;
    }

    @Override
    public String toString() {
        return this.name + " balance: " + this.balance;
    }

    public void deposit(int amount) {
        this.balance += amount;
    }
    public void withdraw(int amount) {
        this.balance -= amount;

    }


    public static void main(String[] args) {
        Account myAccount = new Account("Oke", 100);
        Account newAccount = new Account("Sam", 0);

        myAccount.withdraw(30);
        newAccount.deposit(30);

        System.out.println(myAccount);
        System.out.println(newAccount);
    }
}