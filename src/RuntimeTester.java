import java.util.Arrays;

public class RuntimeTester {
    static void main() {
        int[] arrA = {5,12,21,23,29,36,39,40,47,51,53,56,59,64,76,82,88,92,94,98,8};
        Sort.selectionSort(arrA);
        System.out.println(Arrays.toString(arrA));
        System.out.println();
        int[] arrB = {5,12,21,23,29,36,39,40,47,51,53,56,59,64,76,82,88,92,94,98,8};
        Sort.insertionSort(arrB);
        System.out.println(Arrays.toString(arrB));

    }
}
