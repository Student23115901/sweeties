import java.io.* ; 
import java.net.* ; 
import java.util.Scanner ; 


public class Client {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 6134); 

        System.out.println("Client connected to server") ; 

        System.out.println("Enter your message : ") ; 

        Scanner input = new Scanner(System.in) ; 
        String message = input.nextLine(); 

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true) ; 

        out.println(message) ; 

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()) ) ; 

        String client_rec = in.readLine() ; 

        System.out.println("SERVER ECHOED : " + client_rec) ; 

        socket.close() ; 
    }
}