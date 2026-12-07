package employee;

public class Employee {
    public String name;
    public int id;
    public String department;

    public Employee(String name,int id,String depertment){
        this.name=name;
        this.id=id;
        this.department=depertment;
    }
public void calculatePay(){
    System.out.println("payment calculated");
}
}
