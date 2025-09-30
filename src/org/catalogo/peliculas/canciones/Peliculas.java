public class Peliculas{
    private int id;
    private string nombre;
    private int año;
    private double calificacion;
    private string notas;

    public Peliculas(){}

    public Peliculas(int id, string nombre, int año, double calificacion, string notas ){
        this.id= id;
        this.nombre= nombre;
        this.año= año;
        this.calificacion= calificacion;
        this.notas= notas;
    }

    public int getId(){ return id; }
    public void setId(int id){ this.id= id; }
    
    public string getNombre(){return nombre; }
    public void setNombre(string nombre){ this.nombre= nombre; }

    public int getAño(){return año; }
    public void setAño(int año){ this.año= año; }

    public double getCalificacion() { return calificacion; }
    public void setCalificacion(double calificacion) { this.calificacion = calificacion; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }

    @Override
    public String toString() {
        return "Pelicula [id=" + id + ", nombre=" + nombre + ", año=" + año +
               ", calificación=" + calificacion + ", notas=" + notas + "]";
    }
}