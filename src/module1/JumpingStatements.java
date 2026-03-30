package module1;

public class JumpingStatements {
    public static void main(String[] args) {

        int n = 0;
        System.out.println(checkNum(n));
        System.out.println(Forloop());

    }

    private static boolean checkNum(int n) {

        if(n == 0)
            return true;
        else
            return false;
    }
    private static boolean Forloop(){
        for(int i= 0; i<10; i++){   // 0 1, 2, 3, 4, 5, 6, 7, 8, 9
            if(i == 5)              // 1 2  3  4  5  6  7  8  9  10
                continue;
            System.out.println(i);
        }

        return false;
    }
}
