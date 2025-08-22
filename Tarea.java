public class Tarea extends Materia{
    private String descripcion;
    private String plazoEntrega;

    public Tarea(String nombreMateria, int codigo, int salon, String descripcion, String plazoEntrega){
      super(nombreMateria, codigo, salon);
      this.descripcion = descripcion;
      this.plazoEntrega = plazoEntrega;
    }
    public String getDescripcion(){
      return descripcion;
    }
    public String getPlazoEntrega(){
      return plazoEntrega;
    }
    public void setDescripcion(String descripcion){
      this.descripcion = descripcion;
    }
    public void setPlazoEntrega(String plazoEntrega){
      this.plazoEntrega = plazoEntrega;
    }
      @Override
      public void mostrarInformacion() {
        System.out.println("\nTAREAS PUESTAS");
        super.mostrarInformacion();
        System.out.println("Descripción: " + descripcion);
        System.out.println("Plazo de entrega: " + plazoEntrega);
      }
    }