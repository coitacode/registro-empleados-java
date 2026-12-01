public class Persona {
  //atributos
    private String id;
    private String nombre;
    private int edad;
    private double estatura;

    public Persona(String id, String nombre,
                   int edad, double estatura){
      setId(id);
      setEdad(edad);
      setNombre(nombre);
      setEstatura(estatura);

    }

  public String getId() {
    return id;
  }
  private void setId(String id) {
      if(id==null ||id.isBlank()){
          throw new IllegalArgumentException(" Id no puede estar vacio o null");
      }
    this.id = id;
  }
  public String getNombre() {
    return nombre;
  }
  public void setNombre(String nombre) {
      if(nombre == null || nombre.isBlank()){
          throw new IllegalArgumentException("Nombre no puede estar vacio o null");
      }
    this.nombre = nombre;
  }
  public int getEdad() {
    return edad;
  }
  public void setEdad(int edad) {
      if (edad<0 || edad >120){
          throw new IllegalArgumentException("Edad invalida");
      }
    this.edad = edad;
  }
  public double getEstatura() {
    return estatura;
  }
  public void setEstatura(double estatura) {
      if (estatura<=0 || estatura >2.5){
          throw new IllegalArgumentException("Estatura invalida");
      }
    this.estatura = estatura;
  }
  public double calcularSueldo(){
        return 0;
  }
  public int promedioEdad(){
        return edad;
  }

  public void presentarse(){
      System.out.println("Hola soy " + getNombre());
  }

  @Override
  public String toString() {
    return "Persona{" +
            "id='" + id + '\'' +
            ", nombre='" + nombre + '\'' +
            ", edad=" + edad +
            ", estatura=" + estatura +
            '}';
  }
}
