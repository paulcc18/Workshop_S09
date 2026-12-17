public class Secuencial {

    public static void buscar(int[] number, int search) {

        System.out.println("BUSQUEDA SECUENCIAL");

        for (int i = 0; i < number.length; i++) {

            System.out.println("Review: " + number[i]);

            if (number[i] == search) {

                System.out.println("Encontrado en posicion: " + i);
                return;
            }
        }

        System.out.println("No encontrado");
    }
}
