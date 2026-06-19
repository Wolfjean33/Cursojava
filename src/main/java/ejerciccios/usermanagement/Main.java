package ejerciccios.usermanagement;

import ejerciccios.usermanagement.util.Constants;

public class Main {

    static void main() {
    User user = new User();
    user.setTel("1127071008");
    user.setNombre("Wolf Jean Woodmy");
    user.setPellido("Nonnon");
    user.setEdad("32");
    user.setEstado("ACTIVE");

    if (user.getEstado().equals(Constants.ACTIVE)){
        System.out.println("El usuario tiene acceso");

    }else{
        System.out.println("El usuario no tiene acceso");

    }



    }

}
