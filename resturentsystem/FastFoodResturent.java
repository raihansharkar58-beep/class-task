package resturentsystem;

public class FastFoodResturent extends Resturent {
    int tax;

    FastFoodResturent(String name,int price,int tax){
        super(name,price);
        this.tax=tax;
    }

    public void fastDelivery(){
        System.out.println("fast delivery");
    }

    public void calculateTotalbill(){
        System.out.println("bill+taxbill");
    }
    
}
