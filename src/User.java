public class User {
        private String name;
        private double balance;

        public User(String name, double balance){
            this.name = name;
            this.balance = balance;
        }

        public String getName(){
            return name;
        }
        public double getBalance(){
            return balance;
        }
        public void deduct(double amount){
            this.balance-=amount;
        }
    }

