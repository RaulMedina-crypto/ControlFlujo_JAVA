import java.util.Scanner;

public class IfElseDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Ingresa tu edad: ");
        byte age = in.nextByte();
        String msg;

    /*
        if (age >= 0) {
            if (age >= 18) {
                System.out.println("Eres mayor de edad");
            } else {
                System.out.println("Eres menor de edad");
            }
        } else {
            System.out.println("La edad [" + age + "] no es válida. Introduce un valor positivo");
        }
    }

    */

        if (age >= 0) {
            msg = (age >= 18) ? "Mayor de edad" : "Menor de edad";
        } else {
            msg = "La edad [" + age + "] no es válida. Introduce un valor positivo";
        }

        System.out.println("Tu edad: " + age + " , Resultado: " + msg);
    }
}
