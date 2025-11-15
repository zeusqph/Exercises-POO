import ClassAbstract.Customer;
import ClassAbstract.Employee;
import ClassAbstract.Payments;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Tienda tienda1 = new Tienda("Don Pepe","Abarrotes","Villa el Salvador",-1997);
        //tienda1.presentar();

        //Tienda tienda2 = new Tienda("Queseria","Lacteos","Villa Maria del Triunfo",2001);
        //tienda2.presentar();

        /*Banco banco1 = new Banco("BCP","Centro de Lima",1977,3.34);
        //banco1.presentar();
        String info = banco1.presentar();
        System.out.println(info);*/

        /*Persona p1 = new Persona("Zeus",21);
        Cliente c1 = new Cliente("Jesus",31,"1234567890",1130.0);
        Empleado e1 = new Empleado("Jorge",25,"Jefe de Almacen",1890.0);

        p1.presentarse();
        System.out.println();
        c1.presentarse();
        c1.mostrarSaldo();
        System.out.println();
        e1.presentarse();*/

        /*Customer c= new Customer("Zeus",21,"308864747");
        c.presentation();*/

        Payments p = new Employee("Zeus",21,"Systems Engineer",1800.0);
        System.out.println("Payments :" + p.calculatePayment());

        Employee p1= new Employee("Zeus",21,"Systems Engineer",1800.0);
        p1.presentation();


    }
}