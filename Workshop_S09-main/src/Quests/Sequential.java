package Quests;

public class Sequential {

    public static void search(int[] number, int search) {
        System.out.println("SEQUENTIAL SEARCH");

        for (int i = 0; i < number.length; i++) {
            System.out.println("Review: " + number[i]);

            if (number[i] == search) {
                System.out.println("Found at index: " + i);
                return;
            }
        }

        System.out.println("Not found");
    }
}
