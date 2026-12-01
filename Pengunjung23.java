public class Pengunjung23 {

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Total 1 argumen: Rp " + hitungTotalBelanja(15000));
        System.out.println("Total 3 argumen: Rp " + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total 5 argumen: Rp " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}