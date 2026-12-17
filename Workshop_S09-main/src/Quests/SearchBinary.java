package Quests;

public class SearchBinary {

    public static void search(int[] number, int search) {
        System.out.println("BINARY SEARCH");

        int start = 0;
        int end = number.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            System.out.println("Review: " + number[mid]);

            if (number[mid] == search) {
                System.out.println("Found at index: " + mid);
                return;
            } else if (number[mid] < search) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        System.out.println("Not found");
    }
}
