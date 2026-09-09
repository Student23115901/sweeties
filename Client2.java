import java.io.* ; 
import java.net.* ; 
import java.util.* ; 


public class Client2 { 
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 6134); 
        
        System.out.println("Connected to chat server ") ; 
        
        Scanner input = new Scanner(System.in); 
        
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true); 
        
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())) ; 
        
        System.out.print("enter your name : ") ; 
        String name = input.nextLine(); 
        
        out.println(name) ; 
        
        //receiveing thread 
        
        Thread receiveThread = new Thread( () -> {
            
            try{
                String message ; 
                
                while( (message = in.readLine()) != null) {
                    System.out.println(message) ; //print the received message 
                }
            } catch( Exception e){
                System.out.println("disconnected from server.."); 
            }
        }); 
        
        receiveThread.start(); 
        
        while(true) {
            String message = input.nextLine(); 
            out.println(message) ; 
            
            if(message.equalsIgnoreCase("exit")){
                break ; 
            }
        }
        
        socket.close();
        input.close(); 
    }
}

