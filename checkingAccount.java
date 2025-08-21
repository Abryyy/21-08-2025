public class checkingAccount {
        public static void main(String[] args) {
            AccountTest sa0001 = new AccountTest();
            sa0001.balance = 1000;
            sa0001.name = "Damien";
            sa0001.interestRate = 0.02;

            AccountTest sa0002 = new AccountTest();
            sa0002.balance = 2000;
            sa0002.name = "Bill";

            System.out.println("You're name is: " + sa0001.name);
            System.out.println("You're balance is: " + sa0001.balance);

            System.out.println("You're name is: " + sa0002.name);
            System.out.println("You're balance is: " + sa0002.balance);
        }
}

