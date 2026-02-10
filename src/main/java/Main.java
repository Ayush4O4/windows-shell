import java.io.BufferedReader;
import java.io.InputStreamReader;


public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print("$ ");
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(System.in))){
            String s;
            while (true) {
                 s=reader.readLine();
                if(s.equals("exit")){
                    break;
                }
                System.err.println(s + ": command not found");
                System.out.print("$ ");
               
            }
        }
        
        
    }
}
