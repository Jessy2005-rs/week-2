public class 6 {
    public static void main(String[] args) {
        int num = 26;
        while (num != 1) {
            System.out.print(num + ", ");
            num = (num % 2 == 0) ? num / 2 : num * 3 + 1;
        }
        System.out.println("1");
    }
}