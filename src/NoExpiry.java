public class NoExpiry extends Product{

        public NoExpiry(String name,double price,int quantity){
            super(name,price,quantity);
        }
        @Override
        public boolean isExpired(){
            return false;
        }
    }

