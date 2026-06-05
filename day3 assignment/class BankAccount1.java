class BankAccount {
    int accountNumber;
    double balance;
    static String bankName = "State Bank";

    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    void display() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, 5000);
        BankAccount a2 = new BankAccount(1002, 8000);

        a1.display();
        a2.display();
    }
}