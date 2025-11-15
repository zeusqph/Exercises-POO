public class Empleado  extends  Persona{
    private String cargo;
    private double salario;

    public Empleado(String nombre,int edad ,String cargo,double salario) {
        super(nombre,edad);
        setCargo(cargo);
        setSalario(salario);
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (cargo == null || cargo.trim().isEmpty()){
            throw new IllegalArgumentException("El cargo no puede estar vacio");
        }
        this.cargo=cargo.trim();
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario>0){
            this.salario=salario;
        }else{
            System.out.println("El salario no puede estar en negativo");
            this.salario=0.0;
        }
    }

    @Override
    public void presentarse(){
        System.out.println("Hola soy "+getNombre()+ ", tengo "+getEdad()+" años , mi cargo es "+cargo+
                " y mi salario es "+salario+"$");
    }
}
