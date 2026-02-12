import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print("$ ");
        System.out.flush();
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(System.in))){
            String s;
            while (true) {
                 s=reader.readLine().trim();
                 if(s.equals("exit")){
                    break;
                }
                if(s.isEmpty()) continue;
               String[] cmF = s.split("\\s+",2);
                String command=cmF[1];
               if(cmF[0].equals("type")){
                    if(cmF[1].equals("exit") || cmF[1].equals("echo") || cmF[1].equals("type")){
                        System.out.println(cmF[1]+" is a shell builtin");
                    }

                    else{

                       String result=FindInPath(command);
                       if(result==null){
                           System.out.println(command+": not found");
                       }
                       else{
                           System.out.println(command+ " is "+result);
                       }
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
    private static String FindInPath(String command){
        if(command.contains("/") || command.contains("\\")){
            Path p= Paths.get(command);
            if(Files.exists(p) && Files.isExecutable(p)){
                return p.toAbsolutePath().toString();
            }
            return null;
        }
       String pathEnv=System.getenv("PATH");
        if(pathEnv==null) return null;

        String[] dirs = pathEnv.split(File.pathSeparator);

        for(String dir:dirs){
            Path fullPath=Paths.get(dir).resolve(command);
            if(Files.exists(fullPath) && Files.isExecutable(fullPath)){
                return fullPath.toAbsolutePath().toString();
            }
        }
        return null;
    }
}
