package ClassAbstract;

public class Customer extends Person {
    /*Cliente*/

    private String acoountN;

    public Customer(String name,int age,String acoountN){
        super(name,age);
        this.acoountN=acoountN;
    }

    public String getAcoountN() {
        return acoountN;
    }

    public void setAcoountN(String acoountN) {
        this.acoountN = acoountN;
    }

    @Override
    public void presentation(){
        System.out.println("Hi! , my name is "+getName()+" , I'm "+getAge()+" years old and my acoount number is "+acoountN+".");
    }
}
