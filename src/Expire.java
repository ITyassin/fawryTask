import java.time.LocalDate;
public class Expire extends Product{

private LocalDate expiryDate;

    public Expire(String name, double price, int quantity, LocalDate expiryDate){
        super(name,price,quantity);
        this.expiryDate=expiryDate;
    }
    @Override
    public boolean isExpired(){
        return LocalDate.now().isAfter(expiryDate);
    }

}
