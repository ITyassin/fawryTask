public class ShipItems{
public static double ship(Shipping[] items,int[] quantities,int size){
    System.out.println("Shipment notice");
    double totalWeight = 0;

    for(int i = 0; i < size; i++){
        totalWeight += items[i].getWeight() * quantities[i];
        System.out.println(quantities[i]+"x "+items[i].getName()+" "+ (int)(items[i].getWeight()*1000) + "g");
    }

    System.out.printf("Total package weight %.1f kg%n", totalWeight);
    return Math.max(30,totalWeight*10);
}

}
