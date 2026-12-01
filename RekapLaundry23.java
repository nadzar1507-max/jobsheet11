import java.util.Scanner;

public class RekapLaundry23 {

    static Scanner input = new Scanner(System.in);
    static final String[] HARI = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    public static void inputData(int[][] data, String[] layanan) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + HARI[j] + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n--- Rekap Berat Cucian (kg) ---");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (String h : HARI) {
            System.out.printf("%-8s", h);
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-8d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxTotal = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxTotal) {
                maxTotal = total;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan berat cucian tertinggi: " + layanan[idxMax]
                + " (" + maxTotal + " kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int jumlahLayanan = data.length;
        int jumlahHari = data[0].length;
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < jumlahLayanan; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < jumlahLayanan; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }

        return idxHariMax;
    }

    public static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        int totalPendapatan = 0;
        System.out.println("\n--- Pendapatan per Layanan ---");
        for (int i = 0; i < layanan.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            int pendapatan = totalKg * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s : %d kg x Rp%d = Rp%d%n",
                    layanan[i], totalKg, hargaPerKg[i], pendapatan);
        }
        System.out.println("Total pendapatan selama " + data[0].length + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] hargaPerKg = {6000, 8000, 5000, 12000};
        int[][] data = new int[layanan.length][HARI.length];

        inputData(data, layanan);

        tampilTabel(data, layanan, hargaPerKg);
        tampilLayananTertinggi(data, layanan);

        int idxHariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + HARI[idxHariSibuk]);

        hitungPendapatan(data, layanan, hargaPerKg);

        input.close();
    }
}