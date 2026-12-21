public class ContohPercabangan {
    public static void main(String[] args) {
        int nilai = 75;

        if (nilai >= 80) {
            System.out.println("Grade A");
        } else if (nilai >= 70) {
            System.out.println("Grade B");
        } else {
            System.out.println("Grade C");
        }

        String status = (nilai % 2 == 0) ? "genap" : "ganjil";
        System.out.println(nilai + " itu " + status);
    }
}
