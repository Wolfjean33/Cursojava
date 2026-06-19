import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        Coche coche = new Coche("pirelli", "4", "toyota", "corolla", "2026", "PGW693");



/*
        System.out.println("********* coche ****** ");
        System.out.println("ruedas: " + coche.ruedas);
        System.out.println("cantidad: " + coche.cantidad);
        System.out.println("marca: " + coche.marca);
        System.out.println("modelo: " + coche.modelo);
        System.out.println("anio: " + coche.anio);
        System.out.println("matricula: " + coche.matricula);

 */




        Persona persona = new Persona();
        persona.setNombre("wolf");
        persona.setApellido("Nonnon");
        persona.setEdad("32");
        persona.setCedula("19108135");
        persona.setEmail("wolfjean@gma.com");
        persona.setTelefono("1127071008");

        Persona persona1 = new Persona();
        persona1.setNombre("thiery");
        persona1.setApellido("emilien");
        persona1.setEdad("34");
        persona1.setCedula("1234567");
        persona1.setEmail("emilien@gmail.com");
        persona1.setTelefono("1456789");

        Persona persona2 = new Persona();
        persona2.setNombre("jimmy");
        persona2.setApellido("pierre");
        persona2.setEdad("34");
        persona2.setCedula("34567");
        persona2.setEmail("jimmy@gmail.com");
        persona2.setTelefono("90876");


       /* System.out.println("********** persona *************");
        System.out.println("nombre:" + persona.getNombre());
        System.out.println("apellido:" + persona.getApellido());
        System.out.println("edad:" + persona.getEdad());
        System.out.println("cedula:" + persona.getCedula());
        System.out.println("email:" + persona.getEmail());
        System.out.println("telefono:" + persona.getTelefono());

        System.out.println("**********  otra persona *************");
        System.out.println("nombre:" + persona1.getNombre());
        System.out.println("apellido:" + persona1.getApellido());
        System.out.println("edad:" + persona1.getEdad());
        System.out.println("cedula:" + persona1.getCedula());
        System.out.println("email:" + persona1.getEmail());
        System.out.println("telefono:" + persona1.getTelefono());

        System.out.println("**********  otra persona *************");
        System.out.println("nombre:" + persona2.getNombre());
        System.out.println("apellido:" + persona2.getApellido());
        System.out.println("edad:" + persona2.getEdad());
        System.out.println("cedula:" + persona2.getCedula());
        System.out.println("email:" + persona2.getEmail());
        System.out.println("telefono:" + persona2.getTelefono());*/

        List<Persona> lista = new ArrayList<>();
        lista.add(persona);
        lista.add(persona1);
        lista.add(persona2);

        for (Persona per : lista){
            System.out.println(per.getNombre());
            System.out.println(per.getApellido());
            System.out.println(per.getEdad());
            System.out.println(per.getCedula());
            System.out.println(per.getEmail());
            System.out.println(per.getTelefono());

            System.out.println("-----------------");

        }




    }
}

