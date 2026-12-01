public class Empleado extends Persona{

    private String puesto;
    private double  sueldo;

    public Empleado(String id, String nombre, int edad, double estatura,
    String puesto, double sueldo){

        super(id, nombre,edad,estatura);
        setPuesto(puesto);
        setSueldo(sueldo);

    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        if(puesto == null ||puesto.isBlank()){
            throw new IllegalArgumentException("(PUESTO) = Dato null o vacio");
        }
        this.puesto = puesto;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        if(sueldo <=0){
            throw new IllegalArgumentException("(SUELDO) = negativo, cero");
        }
        this.sueldo = sueldo;
    }

    @Override
    public double calcularSueldo() {
        return getSueldo();
    }

    @Override
    public void presentarse(){
        super.presentarse();
        System.out.println("mi puesto es: " + getPuesto());

    }
    @Override
    public String toString() {
        return super.toString() + " { Empleado: "+
                "puesto='" + puesto + '\'' +
                ", sueldo=" + sueldo +
                '}';
    }

}
