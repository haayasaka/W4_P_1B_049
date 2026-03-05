public class Sorting {
    // Mengurutkan array objek menggunakan algoritma selection sort (Ascending)
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static void selectionSort(Comparable[] list) {
        int min;
        Comparable temp;

        for (int index = 0; index < list.length - 1; index++) {
            min = index;
            for (int scan = index + 1; scan < list.length; scan++) {
                if (list[scan].compareTo(list[min]) < 0) {
                    min = scan;
                }
            }
            // Swap values
            temp = list[min];
            list[min] = list[index];
            list[index] = temp;
        }
    }

    // Mengurutkan array objek menggunakan algoritma insertion sort (Dimodifikasi
    // menjadi Descending)
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static void insertionSort(Comparable[] list) {
        for (int index = 1; index < list.length; index++) {
            Comparable key = list[index];
            int position = index;

            // Mengubah tanda menjadi > 0 untuk descending order
            while (position > 0 && key.compareTo(list[position - 1]) > 0) {
                list[position] = list[position - 1];
                position--;
            }
            list[position] = key;
        }
    }
}