public class Banco {
    private String nombre;
    private String ubicacion;
    private int inaugurado;
    private double valorDolar;

    public String presentar(){
        return "Nombre: "+nombre + ", Ubicacion: "+ubicacion+ ", Inaugurado :"+inaugurado+ ", Valor del Dolar :"+valorDolar;
    }

    public Banco(String nombre, String ubicacion, int inaugurado, double valorDolar) {
        setNombre(nombre);
        setUbicacion(ubicacion);
        setInaugurado(inaugurado);
        setValorDolar(valorDolar);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre=nombre;
        }else {
            System.out.println("El nombre del banco no puede estar vacio");
            this.nombre="Desconocido";
        }
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        /*if(ubicacion != null && !ubicacion.trim().isEmpty()) {
            this.ubicacion=ubicacion;
        }else{
            System.out.println("El nombre de la ubicacion no puede estar vacio");
            this.ubicacion="Desconocido";
        }*/

        if(ubicacion == null || ubicacion.trim().isEmpty()){
            throw  new IllegalArgumentException("El nombre de la ubicacion no puede estar vacio");
        }
        this.ubicacion=ubicacion.trim();
    }

    public int getInaugurado() {
        return inaugurado;
    }

    public void setInaugurado(int inaugurado) {
        if(inaugurado>0){
            this.inaugurado=inaugurado;
        }else {
            System.out.println("La fecha de la inauguracion no puede estar en negativo o cero");
            this.inaugurado=0;
        }
    }

    public double getValorDolar() {
        return valorDolar;
    }

    public void setValorDolar(double valorDolar) {
        if(valorDolar>0.0){
            this.valorDolar=valorDolar;
        }else{
            System.out.println("El valor del dolar no puede ser menor que cero");
            this.valorDolar=0.0;
        }
    }
}
