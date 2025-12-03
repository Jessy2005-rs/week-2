public class 13 {
    public static void main(String[] args) {
        int num = 1729;
        int sum = 0, temp = num;
        while (temp > 9) {
            sum = 0;
            while (temp > 0) {
                sum += temp % 10;
                temp /= 10;
            }
            temp = sum;
        }
        System.out.println(temp == 1 ? "Magic Number" : "Not Magic Number");
    }
}