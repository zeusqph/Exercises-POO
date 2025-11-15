public class Cliente extends Persona{
    public String numeroCuenta;
    private double saldo;

    public Cliente (String nombre,int edad,String numeroCuenta,double saldo){
        super(nombre,edad);
        setNumeroCuenta(numeroCuenta);
        setSaldo(saldo);
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.trim().isEmpty()){
            throw new IllegalArgumentException("El numero de cuenta no puede estar vacio.");
        }if (numeroCuenta.length()<10){
            throw  new IllegalArgumentException("El numero de cuenta no puede exceder de 15 digitos.");
        }if (!numeroCuenta.matches("\\d+")){
            throw new IllegalArgumentException("El numero de cuenta solo pueden ser digitos (1-9).");
        }
        this.numeroCuenta=numeroCuenta;

    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo >0){
            this.saldo=saldo;
        }else {
            System.out.println("El saldo no puede estar en negativo");
            this.saldo=0.0;
        }
    }

    public void mostrarSaldo(){
        System.out.println("El saldo de "+getNombre() +" es $"+getSaldo());
    }

    @Override
    public  void presentarse(){
        System.out.println("Soy el cliente "+getNombre()+", tengo "+getEdad()+" y mi numero de cuenta es "+getNumeroCuenta()+".");
    }
}
