

public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre,int edad) {
        setNombre(nombre);
        setEdad(edad);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()){
            this.nombre=nombre;
        }else{
            System.out.println("El nombre no puede estar vacio");
            this.nombre="Desconocido";
        }
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >0){
            this.edad=edad;
        }else {
            System.out.println("La edad no puede estar en negativo");
            this.edad=0;
        }
    }

    public void presentarse(){
        System.out.println("Hola soy "+nombre+ ", y tengo "+edad+ " años.");
    }
}
