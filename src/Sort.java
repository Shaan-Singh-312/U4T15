import java.util.ArrayList;

public class Sort {

    // PART A. implementing selection sort
    public static void selectionSort(int[] elements) {
        int counter = 0;
        for (int i = 0; i < elements.length; i++) {
            int minIndex =i;
            for(int j = i+1; j< elements.length; j++){
                if(elements[j] < elements[minIndex]){
                    minIndex = j;
                }
                counter++;
            }

            if (minIndex != i){
                int temp = elements[minIndex];
                elements[minIndex] = elements[i];
                elements[i] = temp;
            }

        }
        System.out.println(counter);
    }

    // PART B. sorting a 1000-word list
    public static void selectionSortWordList(ArrayList<String> words) {
        int counter = 0;
        for (int i = 0; i < words.size(); i++) {
            int minIndex =i;
            for(int j = i+1; j< words.size(); j++){
                if(words.get(j).compareTo(words.get(minIndex)) < 0){
                    minIndex = j;
                }
                counter++;
            }

            if (minIndex != i){
               String temp = words.get(i);
               words.set(i,words.get(minIndex));
               words.set(minIndex, temp);
            }

        }
        System.out.println(counter);
    }

    // PART A. implementing insertion sort
    public static void insertionSort(int[] elements) {
        int counter =0;
        for (int i = 1; i < elements.length; i++){
            int temp = elements[i];
            int j = i;
            while (j > 0 && elements[j-1] > temp){
                elements[j] = elements[j-1];
                j--;
                counter++;
            }
            elements[j] = temp;
        }
        System.out.println(counter);
    }

    // PART B. sorting a word list
    public static void insertionSortWordList(ArrayList<String> words) {
        int counter = 0;
        for (int i = 1; i < words.size(); i++) {
            String temp = words.get(i);
            int j = i;
            while(j >0 && words.get(j-1).compareTo(temp) > 0){
                words.set(j, words.get(j-1));
                counter++;
                j--;
            }
            words.set(j, temp);
        }
        System.out.println(counter);
    }
}