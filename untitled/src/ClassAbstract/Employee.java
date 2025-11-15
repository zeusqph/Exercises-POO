package ClassAbstract;

public class Employee extends Person implements Payments {

    private String position;
    private double salary;

    public Employee(String name,int age,String position,double salary){
        super(name,age);
        this.position=position;
        this.salary=salary;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public void presentation(){
        System.out.println("Hi!,My name is "+getName()+", I'm "+getAge()+" years old, my position in this company is "
                +position+" and my salary is "+salary+"$ .");
    }

    @Override
    public double calculatePayment(){
        return salary;
    }
}
