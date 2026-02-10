import java.io.BufferedReader;
import java.io.InputStreamReader;


public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print("$ ");
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(System.in))){
            String s;
            while (true) {
                 s=reader.readLine().trim();
                 if(s.equals("exit")){
                    break;
                }
                if(s.isEmpty()) continue;
               String[] cmF = s.split("\\s+",2);
               if(cmF[0].equals("type")){
                    if(cmF[1].equals("echo")){
                        System.out.println(cmF[1]+" is a shell builtin");
                    }
                    else if(cmF[1].equals("type")){
                        System.out.println(cmF[1]+" is a shell builtin");
                    }
                    else if(cmF[1].equals("exit")){
                        System.out.println(cmF[1]+" is a shell builtin");
                    }
                    else{
                        System.out.println(cmF[1]+": not found");
                    }
               }
               else if(cmF[0].equals("echo")){
                   System.out.println(cmF[1]);
               }
               else{
                System.out.println(s+": not found");
               }

               
                System.out.print("$ ");
                
               
            }
        }
        
        
    }
}
