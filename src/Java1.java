public class Java1 {
    static void main(String[] args) {
        int a = 4, b = 5;
        System.out.println(add(4, 5));
        System.out.println(sub(5, 3));
    }

    public static int add(int a, int b)
    {
        int c = a + b;
        return c;
    }

    public static int sub(int a, int b)
    {
        int c = a - b;
        return c;
    }
}
