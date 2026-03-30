package module1;

public class Calculator {
    public static void main(String[] args) {
        Addition a = new Addition();
        Substraction s = new Substraction();
        int x = a.add(3, 6);
        int y = s.sub(10, 6);

        System.out.println(x);
        System.out.println(y);

    }
}
