public class Cart {
        Product[] products=new Product[100];
        int[] quantities=new int[100];
        int size=0;

        public void add(Product product,int qty){
            if(qty > product.getQuantity()){
                System.out.println("Error: not enough stock for " + product.getClass().getName());
                return;
            }
            products[size]=product;
            quantities[size]=qty;
            size++;
        }

        public boolean isEmpty(){
            return size==0;
        }
    }

