
public class SearchBinary {

    public static void binarySearch(int search) {

        // Llamamos al dataset
        int[] number = DataSet.numbers;

        int start = 0;
        int end = number.length - 1;

        int comparisons = 0;

        while (start <= end) {

            int medium = (start + end) / 2;

            comparisons++;

            System.out.println("Review: " + number[medium]);

            if (number[medium] == search) {

                System.out.println("Number found at index: " + medium);
                System.out.println("Comparisons: " + comparisons);

                return;

            } else if (number[medium] < search) {

                start = medium + 1;

            } else {

                end = medium - 1;
            }
        }

        System.out.println("Number not found");
        System.out.println("Comparisons: " + comparisons);
    }

    public static void main(String[] args) {

        binarySearch(15);

    }
}

