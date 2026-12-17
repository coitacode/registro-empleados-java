import java.time.LocalDate;

public class Persona {
  //atributos
    private int id;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String email;

    public Persona(String nombre, String apellidoPaterno, String
                           apellidoMaterno, LocalDate fechaNacimiento,
                   String telefono, String email){


    }
    public Persona(int id, String nombre, String apellidoPaterno,
                   String apellidoMaterno,LocalDate fechaNacimiento,
                   String telefono, String email){
        
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
        if(id<=0){
            throw new IllegalArgumentException("ID debe ser mayor a cero");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El campo nombre no puede estar vacio o nullo");
        }
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        if(apellidoPaterno == null || apellidoPaterno.isBlank()){
            throw new IllegalArgumentException("El campo apellido paterno no puede " +
                    "estar vacio o nullo");
        }

        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {

        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {

        this.apellidoMaterno = apellidoMaterno;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        if(fechaNacimiento == null ||fechaNacimiento.isAfter(LocalDate.now()) ){
            throw new IllegalArgumentException("El campo fecha de nacimiento no puede ser " +
                    "mayor al dia de hoy, o estar vacio");
        }

        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if(telefono == null || telefono.isBlank()){
            throw new IllegalArgumentException("El campo telefono no puede estar vacio o nullo");
        }
        if (telefono.length()!=10){
                throw new IllegalArgumentException("El campo telefono debe tener 10 digitos");
        }
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email == null || email.isBlank()){
            throw new IllegalArgumentException("El campo email no puede estar vacio o nullo");
        }
        if (!email.contains("@")){
            throw new IllegalArgumentException("Foema ideal de un correo correo@dominio");

        }
        this.email = email;
    }
}
