public class 17  {
    public static void main(String[] args) {
        String str = "12345";
        if (str.length() > 1) {
            char[] arr = str.toCharArray();
            char temp = arr[0];
            arr[0] = arr[arr.length - 1];
            arr[arr.length - 1] = temp;
            System.out.println(new String(arr));
        }
    }
}