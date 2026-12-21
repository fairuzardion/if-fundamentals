public class ContohDataTypes {
    public static void main(String[] args) {
        int mahasiswa = 40;
        long penduduk = 280_000_000L;
        double ipk = 3.75;
        char grade = 'A';
        boolean lulus = true;

        System.out.println(mahasiswa + " mahasiswa, " + penduduk + " penduduk");
        System.out.println("IPK " + ipk + " grade " + grade + " lulus " + lulus);
        System.out.println("IPK dibuang desimalnya: " + (int) ipk);
    }
}
