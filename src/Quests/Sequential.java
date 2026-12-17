public class Search_sequential {
    public static void main(String[] args) {

        int[] number = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55};

        int search = 40;

        for (int i = 0; i < number.length; i++) {

            System.out.println("Review: " + number[i]);

            if (number[i] == search) {

                System.out.println("Find in position: " + i);

                break;
            }
        }
    }
}

