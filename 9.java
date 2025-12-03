public class 9{
    public static void main(String[] args) {
        int num = 9;
        int square = num * num;
        int sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        System.out.println(sum == num ? "Neon Number" : "Not Neon Number");
    }
}