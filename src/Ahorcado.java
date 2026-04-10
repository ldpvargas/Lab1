import java.util.Scanner;

public class Ahorcado {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        String palabraSecreta = "alajuelence";
        int intentosMaximos = 10;
        int intentos = 0;
        boolean palabraAdivinada = false;

        //Arreglos
        // capturar las letras en una variable String
        char[] letrasAdivinadas = new char[palabraSecreta.length()];

        for (int i = 0; i < letrasAdivinadas.length; i++){
            letrasAdivinadas[i] = '_';
        }

        //Estructura de control: Iterativa bucle while

        while (!palabraAdivinada && intentos < intentosMaximos) {
            System.out.println("Palabra a adivinar" + String.valueOf(letrasAdivinadas));
        
            System.out.println("Introduce una letra por favor");

            char letra = scanner.next().charAt(0);

            boolean letraCorrecta = false;

            //Estructura de control: Iterativa bucle while

            for (int i = 0; i < palabraSecreta.length(); i++){
                if(palabraSecreta.charAt(i) == letra){
                    letrasAdivinadas[i] = letra;
                    letraCorrecta = true;
                }
            }

            if (!letraCorrecta) {
                intentos++;
                System.err.println("Incorrecto, te quedan: " + (intentosMaximos - intentos) + "intentos.");
            }

            if (String.valueOf(letrasAdivinadas).equals(palabraSecreta)) {
                palabraAdivinada = true;
                System.out.println("Felicidades, ganó");
            }
        }

        if (!palabraAdivinada) {
            System.out.println("Falló");
        }

        scanner.close();
    }
}
