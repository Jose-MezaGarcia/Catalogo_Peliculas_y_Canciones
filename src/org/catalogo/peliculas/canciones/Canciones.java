public class canciones {
   private int id;
   private String nombre;
   private String cantante;
   private int calificacion;
   private String notas;

   public canciones(){}

   public canciones(int id, String nombre,String cantante,int calificacion,String notas){
      this.id = id;
      this.nombre = nombre;
      this.cantante = cantante;
      this.calificacion = calificacion;
      this.notas = notas;
   }

   public int getId() {return id;}
   public void setId(int id) {this.id = id;}
   
   public String getNombre() {return nombre;}
   public void setNombre(String nombre) {this.nombre = nombre;}
   
   public String getCantante() {return cantante;}
   public void setCantante(String cantante) {this.cantante = cantante;}
  
   public int getCalificacion() {return calificacion;}
   public void setCalificacion(int calificacion) {this.calificacion = calificacion;}
  
   public String getNotas() {return notas;}
   public void setNotas(String notas) {this.notas = notas;}

   public String toString () {
      return nombre + "-" + cantante + "( + calificacion)";
   }
   


}