import java.util.Scanner;

public class RekapLaundry23 {

    static Scanner input = new Scanner(System.in);

    public static void inputLayananDanHarga(String[] layanan, int[] hargaPerKg) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine();
            System.out.print("Harga per kg untuk " + layanan[i] + " (Rp): ");
            hargaPerKg[i] = input.nextInt();
            input.nextLine();
        }
    }

    public static void inputData(int[][] data, String[] layanan, int jumlahHari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian layanan: " + layanan[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, int jumlahHari) {
        System.out.println("\n--- Rekap Berat Cucian (kg) ---");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-11s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-8d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%-11d", data[i][j]);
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

    public static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg, int jumlahHari) {
        int totalPendapatan = 0;
        System.out.println("\n--- Pendapatan per Layanan ---");
        for (int i = 0; i < layanan.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            int pendapatan = totalKg * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s : %d kg x Rp%d = Rp%d%n",
                    layanan[i], totalKg, hargaPerKg[i], pendapatan);
        }
        System.out.println("Total pendapatan selama " + jumlahHari + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();
        input.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan jumlah hari harus lebih dari 0.");
            input.close();
            return;
        }

        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayananDanHarga(layanan, hargaPerKg);
        inputData(data, layanan, jumlahHari);

        tampilTabel(data, layanan, hargaPerKg, jumlahHari);
        tampilLayananTertinggi(data, layanan);

        int idxHariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxHariSibuk + 1));

        hitungPendapatan(data, layanan, hargaPerKg, jumlahHari);

        input.close();
    }
}