package practica.herencia;

public class Main {

    static void main() {

Animal mianimal;
// gato
        mianimal = new Gato();
        mianimal.setName("Mari");
        mianimal.hacersonido();

 // peero
        mianimal = new Perro();
        mianimal.setName("Laika");
        mianimal.hacersonido();












        /*      ato gato = new Gato();
        gato.setName("mari");
        gato.setType("mamifero");
        System.out.println(gato.getName());
        System.out.println(gato.getType());

        Perro perro = new Perro();
        perro.setName("king");
        perro.setType("mamifero");
        System.out.println(perro.getName());
        System.out.println(perro.getType());*/


    }
}
