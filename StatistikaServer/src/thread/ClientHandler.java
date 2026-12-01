/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import communication.Sender;
import java.net.Socket;
import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.ResponseStatus;
import controller.ServerController;
import domain.Statisticar;

/**
 *
 * @author User
 */
public class ClientHandler extends Thread {
    //jedna nit po klijentu
    private final Socket socket;
    private final Sender sender;
    private final Receiver receiver;
    private boolean radi = true;
    
    //uvek prvo sender pa receiver
    public ClientHandler(Socket socket) throws Exception {
        this.socket = socket;
        sender = new Sender(socket);
        receiver = new Receiver(socket);
    }

    @Override
    public void run() {
       try{
           while(radi) {
               Request req = (Request) receiver.receive();
               Response res = obradi(req);
               sender.send(res);
           }
       } catch (Exception ex) {
           System.out.println("Klijent je prekinuo vezu.");
       } finally {
           zatvori();
       }
    }
    
    private Response obradi(Request req) {
        Response res = new Response();
        
        try{
            Object rezultat = null;
            switch(req.getOperation()) {
                case PRIJAVI_STATISTICAR:
                    rezultat = ServerController.getInstance().prijavi((Statisticar) req.getArgument());
                    break;
                default:
                    throw new Exception("Nepoznata operacija");
            }
            res.setResult(rezultat);
            res.setStatus(ResponseStatus.SUCCESS);
            
        } catch(Exception ex) {
            res.setException(ex);
            res.setStatus(ResponseStatus.ERROR);
        }
        return res;
    }
    
    public void zatvori() {
        radi = false;
        try{
            if(!(socket.isClosed())) socket.close();
        } catch(Exception ex) {}
    }
    
}
