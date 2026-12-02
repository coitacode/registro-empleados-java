import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Persona> lista = new ArrayList<>();


        lista.add(new Empleado("01","Ivan", 32, 1.58,
                "CEO", 20000 ));
        lista.add(new Empleado("02","Gregorio", 35, 1.60,
                "ANALISTA", 80000));
        lista.add(new Empleado("03","Daniel", 45,
                1.99, "QA", 25000));
        lista.add(new Empleado("04","Alexander", 45,
                1.50, "Gerente", 7000));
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
