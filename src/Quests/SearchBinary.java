public class Binario {

    public static void buscar(int[] number, int search) {

        System.out.println("BUSQUEDA BINARIA");

        int start = 0;
        int fin = number.length - 1;

        while (start <= fin) {

            int medio = (start + fin) / 2;

            System.out.println("Review: " + number[medio]);

            if (number[medio] == search) {

                System.out.println("Encontrado en posicion: " + medio);
                return;

            } else if (number[medio] < search) {

                start = medio + 1;

            } else {

                fin = medio - 1;
            }
        }

        System.out.println("No encontrado");
    }
}
