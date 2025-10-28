import java.util.Arrays;

public class Lab6_Variant10 {

    // --- Сортування бульбашкою (Bubble sort) по спаданню ---
    public static void bubbleSort(double[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] < arr[j + 1]) { // по спаданню
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // --- Сортування вибором (Selection sort) по спаданню ---
    public static void selectionSort(double[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            double temp = arr[maxIndex];
            arr[maxIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        double[] numbers1 = {4.2, 1.9, 7.5, 3.3, 2.8, 9.1};
        double[] numbers2 = Arrays.copyOf(numbers1, numbers1.length);

        System.out.println("Початковий масив:");
        System.out.println(Arrays.toString(numbers1));

        bubbleSort(numbers1);
        System.out.println("\nПісля сортування бульбашкою (по спаданню):");
        System.out.println(Arrays.toString(numbers1));

        selectionSort(numbers2);
        System.out.println("\nПісля сортування вибором (по спаданню):");
        System.out.println(Arrays.toString(numbers2));
    }
}
