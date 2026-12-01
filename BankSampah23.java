import java.util.Scanner;

public class BankSampah23 {

    static Scanner input = new Scanner(System.in);

    public static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    public static void tampilSetoran(double[] setoran) {
        System.out.println("\n--- Daftar Berat Setoran Nasabah ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    public static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }

    // e. Fungsi nasabahTerbanyak
    public static int nasabahTerbanyak(double[] setoran) {
        int indexMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indexMax]) {
                indexMax = i;
            }
        }
        return indexMax;
    }

    public static void main(String[] args) {
        final double HARGA_PER_KG = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            input.close();
            return;
        }

        // Input & tampilkan setoran
        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        // Total setoran seluruh nasabah
        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah: " + totalBerat + " kg");

        // Hitung dan tampilkan saldo tiap nasabah (Rp3.000/kg)
        System.out.println("\n--- Saldo Nasabah (Rp3.000/kg) ---");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah ke-%d: Rp%.0f%n", (i + 1), saldo);
        }

        // Nasabah dengan setoran terbanyak
        int idxTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("\nSetoran terbanyak dimiliki oleh Nasabah ke-" + (idxTerbanyak + 1)
                + " dengan berat " + dataSetoran[idxTerbanyak] + " kg.");

        input.close();
    }
}