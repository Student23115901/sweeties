import java.util.*;
import java.net.* ; 
import java.io.*;

public class Server2 {
    
    //list of all the client's outbuffer 
    static ArrayList<PrintWriter> clients = new ArrayList<>(); 
    
    public static void main(String[] args) throws Exception {
        ServerSocket serversocket = new ServerSocket(6134) ; 
        
        System.out.println("server started..."); 
        
        while(true) {
            Socket client = serversocket.accept() ; 
            
            System.out.println("new client connected") ; 
            
            //assign a new handler to the client 
            ClientHandler handler = new ClientHandler(client); 
            
            //create a separate thread for the ClientHandler
            Thread t = new Thread(handler) ; 
            t.start(); 
        }
    }
    
    public static synchronized void broadcast(String message){
        for(PrintWriter client : clients){
            client.println(message) ; 
        }
    }
    
}

class ClientHandler implements Runnable {
    Socket socket ; //this is client's socket handled by ClientHandler
    BufferedReader in ; 
    PrintWriter out ; 
    String name ; //this is the user name of the client 
    
    ClientHandler(Socket client){
        this.socket = client ; 
    }
    
    public void run(){
        try{
            in = new BufferedReader(new InputStreamReader(socket.getInputStream())) ; 
            
            out = new PrintWriter(socket.getOutputStream(), true) ; 
            
            //add this client to client list 
            
            synchronized(Server2.clients) {
                Server2.clients.add(out) ; //add the printwriter to the list 
            }
            
            name = in.readLine() ; 
            System.out.println(name + "joined the chat ") ; 
            Server2.broadcast(name + "joined the chat") ; 
            
            String message ; //whatever is message of client 
            
            while( (message = in.readLine()) != null){
                
                if(message.equalsIgnoreCase("exit")) {
                    break ; 
                }
                
                System.out.println(name + ":" + message) ; 
                Server2.broadcast(name + ":" + message) ; 
            }
        } catch(Exception e){
            System.out.println("client disconnected") ; 
        }
        
    }
}
