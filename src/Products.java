import java.time.LocalDate;

    class Cheese extends Expire implements Shipping{
        private double weight;

        public Cheese(double price,int quantity,LocalDate expiryDate,double weight){
            super("Cheese",price,quantity,expiryDate);
            this.weight = weight;
        }

        @Override
        public double getWeight(){
            return weight;
        }
    }

    class Biscuits extends Expire implements  Shipping{
        private double weight;

        public Biscuits(double price, int quantity, LocalDate expiryDate, double weight) {
            super("Biscuits",price,quantity,expiryDate);
            this.weight=weight;
        }

        @Override
        public double getWeight(){
            return weight; }
    }

    class TV extends NoExpiry implements Shipping{
        private double weight;

        public TV(double price,int quantity,double weight){
            super("TV",price,quantity);
            this.weight=weight;
        }

        @Override
        public double getWeight(){
            return weight;
        }
    }

    class ScratchCard extends NoExpiry{

        public ScratchCard(double price, int quantity){
            super("ScratchCard", price, quantity);
        }
    }

