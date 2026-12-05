import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Persona> lista = new ArrayList<>();
        try{    //objeto válido
            Persona p = new Empleado("01", "Jorge",25, 1.58,
                    "Contador", 80000);
            System.out.println(p);
            System.out.println("Objeto creado con exito");


        }catch (IllegalArgumentException e){
            System.out.println("Error " + e.getMessage());
        }

        try {
            //Edad inválida
            Persona p = new Empleado("02","", -5, 1.78,"Recursos humanos", 60000 );
        } catch (IllegalArgumentException e) {
            System.out.println("Error " + e.getMessage());
        }
        try{
            //Error de estatura invalida 3 metros
            Persona p = new Empleado("03", "Jose",25, 1.58,
                    "Gerente", 59000);
            p.setEstatura(3.0);

        }catch (IllegalArgumentException e){
            System.out.println("Error " + e.getMessage());
        }
        try{
            Empleado e = new Empleado("100", "Jose Luis Ramirez",
                    25, 1.58, "QA", 2000);
            System.out.println(e);
            System.out.println("Empleado creado exitosamente ");

        } catch (IllegalArgumentException e) {
            System.out.println("Error" + e.getMessage());
        }
        try {
            Empleado e = new Empleado("125", "Juan Quintana", 28,1.50,
            "Dev", 0);
        }catch (IllegalArgumentException e){
            System.out.println("Error" + e.getMessage());
        }
        try {
            Empleado e = new Empleado(" ", "Cristhian", 28,1.50,
                    "Soporte", 0);
        }catch (IllegalArgumentException e){
            System.out.println("Error" + e.getMessage());
        }

        lista.add(new Empleado("01","Ivan", 32, 1.58,
                "CEO", 20000 ));
        lista.add(new Empleado("02","Gregorio", 35, 1.60,
                "ANALISTA", 80000));
        lista.add(new Empleado("03","Daniel", 45,
                1.99, "QA", 25000));
        lista.add(new Empleado("04","Alexander", 45,
                1.50, "Gerente", 7000));
        lista.add(new Becario("B-01", "van hollen", 25, 1.58, 5000));
        lista.add(new Becario("B-02", "Joan", 89, 1.45, 800));

        double totalSueldo=0;

        for (Persona p: lista){
            System.out.println(p);
            if(p instanceof Empleado e){
                totalSueldo += e.getSueldo();

            }

        }
        System.out.println("Total sueldos " +  totalSueldo);
        double totalSueldo2=0;

        for (Persona p: lista){
            totalSueldo2 += p.calcularSueldo();

        }
        System.out.println(totalSueldo2);


    }
}
