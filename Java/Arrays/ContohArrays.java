public class ContohArrays {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        int total = 0;

        for (int nilai : angka) {
            total += nilai;
        }

        System.out.println("Jumlah data: " + angka.length);
        System.out.println("Total: " + total);
    }
}
