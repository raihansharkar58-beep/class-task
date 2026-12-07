package employee;

class PartTimeWorker extends Employee{
    public double hourlyrate;
    public int hourworked;
    PartTimeWorker(String name,int id, String depertment,double hourlyrate,int hourworked){
        super(name,id,depertment);
        this.hourlyrate=hourlyrate;
        this.hourworked=hourworked;
    }
}