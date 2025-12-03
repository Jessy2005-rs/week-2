public class 14 {
    public static void main(String[] args) {
        String str = "12345";
        System.out.println(str.length() % 2 == 1 ? str.charAt(str.length() / 2) : -1);
    }
}