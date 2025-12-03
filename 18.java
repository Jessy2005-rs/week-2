import java.util.Scanner;
public class 18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        char digit = sc.next().charAt(0);
        int first = num.indexOf(digit) + 1;
        int last = num.lastIndexOf(digit) + 1;
        System.out.println("First=" + first + ", Last=" + last);
    }
}