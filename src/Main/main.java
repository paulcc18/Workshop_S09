package Workshop_S09;

import dataset.Dataset;
import Quests.Search_Binary;
import Quests.Sequential;

public class Main {

    public static void main(String[] args) {

        int search = 40;

        int[] datos = Dataset.number;

        Secuencial.buscar(datos, search);

        Binario.buscar(datos, search);

    }
}
