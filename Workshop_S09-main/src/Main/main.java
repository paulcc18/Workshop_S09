package Main;

import dataset.Dataset;
import Quests.SearchBinary;
import Quests.Sequential;

public class main {

    public static void main(String[] args) {

        int target = 40;

        int[] data = Dataset.getNumbers();

        Sequential.search(data, target);

        SearchBinary.search(data, target);
    }
}
