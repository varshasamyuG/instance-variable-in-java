class BankAccount {
    String bankname;
    String accountholdername;
    long accountnumber;
    String accounttype;
    double balance;

    // Parameterized constructor
    BankAccount(String bankname, String accountholdername, long accountnumber,
                String accounttype, double balance) {
        this.bankname = bankname;
        this.accountholdername = accountholdername;
        this.accountnumber = accountnumber;
        this.accounttype = accounttype;
        this.balance = balance;
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount(
            "Indian Overseas Bank",
            "Varshini",
            31778855L,
            "Savings",
            9000.85
        );

        System.out.println("Bank name: " + b.bankname);
        System.out.println("Account holder name: " + b.accountholdername);
        System.out.println("Account number: " + b.accountnumber);
        System.out.println("Account type: " + b.accounttype);
        System.out.println("Balance: " + b.balance);
    }
}
p 