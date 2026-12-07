package resturentsystem;

public class Resturent{
    public String name;
    public int foodprice;
    Resturent(String name,int foodprice){
        this.foodprice=foodprice;
        this.name=name;
    }

    public void calculatebill(){
        System.out.println("bill calculated");
    }
    public void estimateDeliverytime(){
        System.out.println("40 minutes");
    }
}
