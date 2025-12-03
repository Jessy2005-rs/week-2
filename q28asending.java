public class q28asending{
    public static void main(String[] args) {
        int num = 1234;
        String str = String.valueOf(num);
        for (char ch : str.toCharArray()) {
            System.out.print(ch + " ");
        }
    }
}