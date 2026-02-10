import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        boolean b=true; 
        while(b){
            System.out.print("$ ");
            Scanner sc=new Scanner(System.in);
            String a=sc.next();
      
            System.out.println(a+": command not found");
        }
        
    }
}
