package module1.ControlStatement;

public class IfElse {
    public static void main(String[] args){
        System.out.println("Hello World");
        boolean isLogin = false;

//        if(isLogin){
//            System.out.println("Login Successful");
//        }
//        else {
//            System.out.println("Login Unsuccessfull");
//       }

//Ternery
        String result  = isLogin ? "Login Successful" : "Login Failed";
        System.out.println("Hello Rajni!! "+result);
    }
}
