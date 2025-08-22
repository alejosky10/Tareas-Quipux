public class Profesor extends Persona {
    private String area;
    
    public Profesor(String nombre, String apellido, int documento, String area) {
        super(nombre, apellido, documento);
        this.area = area;
    }
    public void darClase(){
        System.out.println("Estoy dando clase");
    }
    public void colocarNotas(){
        System.out.println("Estoy colocando notas");
    }
    @Override
    public void mostrarInformacion() {
        System.out.println("\nPROFESORES");
        super.mostrarInformacion();
        System.out.println("Area: " + area);
    }
}