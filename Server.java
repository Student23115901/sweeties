import java.io.* ; 
import java.net.* ; 
import java.util.Date ; 

public class Server {
    public static void main(String[] args) throws Exception{
        //creater server socket 
        System.out.println(new Date());

        ServerSocket serversocket = new ServerSocket(6134); 

        System.out.println("server started...waiting for client") ; 

        Socket client = serversocket.accept() ; 
        

        System.out.println("client connected .... ") ; 

        BufferedReader clientIn = new BufferedReader(new InputStreamReader(client.getInputStream())) ; 

        String message = clientIn.readLine() ; 

        System.out.println("CLIENT SAID : " + message) ; //this is printed in the server terminal 

        PrintWriter out = new PrintWriter(client.getOutputStream(), true) ; 

        out.println(message) ; //the server simply sends the message to the client ... 

        client.close() ; 
        serversocket.close() ; 
    }
}
