public class ContohString {
    public static void main(String[] args) {
        String s = "Informatika";

        System.out.println(s.length());
        System.out.println(s.substring(0, 4));
        System.out.println(s.toUpperCase());
        System.out.println(s.equalsIgnoreCase("INFORMATIKA"));
        System.out.println(new StringBuilder(s).reverse());
    }
}
