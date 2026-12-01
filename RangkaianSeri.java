
import java.util.Scanner;

public class RangkaianSeri {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input jumlah resistor
        System.out.print("Masukkan jumlah resistor: ");
        int jumlah = input.nextInt();

        double[] resistor = new double[jumlah];
        double totalR = 0;

        // Input nilai resistor
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai R" + (i + 1) + " (Ohm): ");
            resistor[i] = input.nextDouble();

            totalR += resistor[i];
        }

        // Input tegangan sumber
        System.out.print("Masukkan tegangan sumber (Volt): ");
        double tegangan = input.nextDouble();

        // Menghitung arus
        double arus = tegangan / totalR;

        // Menampilkan hasil
        System.out.println("\n=== HASIL ANALISIS RANGKAIAN SERI ===");

        System.out.println("Jumlah resistor: " + jumlah);
        System.out.println("Resistansi total: " + totalR + " Ohm");
        System.out.println("Tegangan sumber: " + tegangan + " Volt");
        System.out.printf("Arus rangkaian: %.2f Ampere\n", arus);

        // Menghitung tegangan setiap resistor
        System.out.println("\n=== PEMBAGIAN TEGANGAN ===");

        for (int i = 0; i < jumlah; i++) {
            double teganganResistor = arus * resistor[i];

            System.out.printf(
                "R%d = %.2f Ohm, Tegangan = %.2f Volt\n",
                (i + 1), resistor[i], teganganResistor
            );
        }

        input.close();
    }
}
