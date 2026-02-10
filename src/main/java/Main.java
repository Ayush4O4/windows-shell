import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print("$ ");
        Scanner sc=new Scanner(System.in);
        String a=sc.next();
        sc.close();
        System.out.println(a+": command not found");
    }
}
