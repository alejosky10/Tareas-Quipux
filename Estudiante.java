public class Estudiante extends Persona {
    private String grado;

    public Estudiante(String nombre, String apellido, int documento, String grado) {
        super(nombre, apellido, documento);
        this.grado = grado;
    }
    public String getGrado(){
        return grado;
    }
    public void setGrado(String grado){
        this.grado = grado;
    }
    //recordatorio 3: cuando se quiera agregar un metodo que se herede, es necesario poner "super.mostrarInformacion();" para que se muestre la informacion del padre.
    public void hacerTarea(){      
        System.out.println(getNombre() + " esta haciendo tarea");
    }
    public void programarAlgo(){      
        System.out.println(getNombre() + " esta programando objetos");
    }
    //recordatorio 4:el override es para que se pueda sobreescribir el metodo de la clase padre.
    @Override
    public void mostrarInformacion() {
        System.out.println("\nESTUDIANTES");
        super.mostrarInformacion();
        System.out.println("Grado: " + grado);
    }
}