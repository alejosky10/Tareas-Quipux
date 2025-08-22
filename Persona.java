public class Persona {
    private String nombre;
    private String apellido;
    private int documento;
//este es el objeto padre, donde se colocan los datos que se van a heredar a los hijos
    public Persona(String nombre, String apellido, int documento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
    }
    public String getNombre(){
        return nombre;
    }
    public String getApellido(){
        return apellido;
    }  
    public int getDocumento(){
        return documento;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public void setDocumento(int documento){
        this.documento = documento;
    }
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Documento: " + documento);
    }
}