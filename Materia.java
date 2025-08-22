public class Materia {
    private String nombreMateria;
    private int codigo;
    private int salon;

    public Materia(String nombreMateria, int codigo, int salon) {
        this.nombreMateria = nombreMateria;
        this.codigo = codigo;
        this.salon = salon;
    }

    public void mostrarInformacion() {
        System.out.println("\nMATERIAS");
        System.out.println("Nombre: " + nombreMateria);
        System.out.println("Código: " + codigo);
        System.out.println("Salón: " + salon);
    }
}