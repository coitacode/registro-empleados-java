public class Becario extends Persona {

    private double beca;

    public Becario(String id, String nombre,
                   int edad, double estatura, double beca){
        super(id,nombre,edad, estatura);
            setBeca(beca);
    }

    public double getBeca() {
        return beca;
    }

    public void setBeca(double beca) {
        if(beca <=0){
            throw new IllegalArgumentException("Beca debe ser mayor a cero");
        }
        this.beca = beca;
    }
    @Override
    public double calcularSueldo(){
        return getBeca();
    }

    @Override
    public String toString() {
        return super.toString() + "Beca: " + beca;

    }
}
