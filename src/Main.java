import java.time.LocalDate;

public class Main {
    public static void checkout(User customer, Cart cart){
        if(cart.isEmpty()){
            System.out.println("Error: cart is empty.");
            return;
        }

        for(int i = 0; i < cart.size; i++){
            Product p = cart.products[i];
            int qty = cart.quantities[i];
            if(p.isExpired()){
                System.out.println("Error: " + p.getName() + " is expired.");
                return;
            }
            if(p.getQuantity()<qty){
                System.out.println("Error: " +p.getName()+" is out of stock.");
                return;
            }
        }

        Shipping[] shippableItems=new Shipping[100];
        int[] shippableQtys=new int[100];
        int shippableSize = 0;

        for(int i=0;i<cart.size;i++){
            Product p = cart.products[i];
            if(p instanceof Shipping){
                shippableItems[shippableSize] = (Shipping) p;
                shippableQtys[shippableSize] = cart.quantities[i];
                shippableSize++;
            }
        }

        double shippingFee = 0;
        if(shippableSize > 0){
            shippingFee = ShipItems.ship(shippableItems, shippableQtys, shippableSize);
        }

        double subtotal = 0;
        for(int i=0;i<cart.size;i++){
            subtotal +=cart.products[i].getPrice()*cart.quantities[i];
        }

        double total=subtotal+shippingFee;
        if(customer.getBalance()<total){
            System.out.println("Error: insufficient balance.");
            return;
        }

        for(int i = 0; i < cart.size; i++){
            cart.products[i].reduceQuantity(cart.quantities[i]);
        }
        customer.deduct(total);

        System.out.println("\nCheckout receipt");
        for(int i=0;i<cart.size;i++){
            System.out.println(cart.quantities[i]+"x"+cart.products[i].getName() + " " + (cart.products[i].getPrice() * cart.quantities[i]));
        }
        System.out.println("----------------------");
        System.out.println("Subtotal  " + subtotal);
        System.out.println("Shipping  " + shippingFee);
        System.out.println("Amount    " + total);
        System.out.println("Balance   " + customer.getBalance());
        System.out.println("END.");
    }

    public static void main(String[] args){
        Cheese cheese = new Cheese(100, 10, LocalDate.of(2026, 12, 31), 0.2);
        Biscuits biscuits = new Biscuits(150, 5, LocalDate.of(2026, 11, 30), 0.7);
        ScratchCard scratchCard = new ScratchCard(50, 20);

        User customer = new User("Ibrahim", 5000);

        Cart cart = new Cart();
        cart.add(cheese, 1);
        cart.add(biscuits, 1);
        cart.add(scratchCard, 1);

        checkout(customer, cart);
    }
}