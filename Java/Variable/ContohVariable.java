public class ContohVariable {
    public static void main(String[] args) {
        String nama = "Budi";
        int umur = 19;
        final double PI = 3.14;

        umur = umur + 1; // nilai variable bisa diubah
        System.out.println("Nama: " + nama);
        System.out.println("Umur tahun depan: " + umur);
        System.out.println("PI: " + PI);
    }
}
