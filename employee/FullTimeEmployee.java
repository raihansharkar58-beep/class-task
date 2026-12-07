package employee;

class FullTimeEmployee extends Employee {
    public double fixedsalary;

    FullTimeEmployee(String name, int id, String department,double fixedsalary) {
        super(name, id, department);
        this.fixedsalary=fixedsalary;
    }
    
}
