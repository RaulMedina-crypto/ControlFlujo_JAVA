public class SwitchDemo {
    public static void main(String[] args) {
        char grade = 'b';
        /*
        switch (grade) {

            case 'a': res = "Aprobado";
            break;
            case 'b': res = "Aprobado";
                break;
            case 'c': res = "Aprobado";
                break;
            case 'd': res = "Aprobado";
                break;
            case 'e': res = "Aprobado";
                break;
            case 'f': res = "Aprobado";
                break;
            default: res = "Calificación no reonocida";
        }
        System.out.println(res);
        */

        /*
        switch(grade){
    case 'a':
    case 'b':
    case 'c':
    case 'd':
    case 'e':
    res = "aprobado";
    break;
    case 'f':
    res = "reprobado";
    break;
    default: res = "Calificación no reconocida. Ingresa un valor de [a - f]";
}// switch
         */
        String res = switch (grade)
        {
            case 'a', 'b', 'c', 'd', 'e' ->"Aprobado";
            case 'f' -> "Reprobado";
            default ->  "Calificación inválida";
        };
            System.out.println(res);
        }
    }

