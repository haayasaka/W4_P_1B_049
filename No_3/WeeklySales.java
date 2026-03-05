import java.util.Scanner;

public class WeeklySales {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Menggunakan nextInt() agar bisa menerima input jumlah staf langsung
        if (!scan.hasNextInt()) {
            scan.close();
            return;
        }
        int size = scan.nextInt();

        Salesperson[] salesStaff = new Salesperson[size];

        for (int i = 0; i < size; i++) {
            // Menggunakan next() dan nextInt() agar lebih fleksibel terhadap
            // whitespace/pasting
            String firstName = scan.next();
            String lastName = scan.next();
            int sales = scan.nextInt();

            salesStaff[i] = new Salesperson(firstName, lastName, sales);
        }

        Sorting.insertionSort(salesStaff);

        System.out.println("\nRanking of Sales for the Week\n");
        for (Salesperson s : salesStaff) {
            System.out.println(s);
        }

        scan.close();
    }
}