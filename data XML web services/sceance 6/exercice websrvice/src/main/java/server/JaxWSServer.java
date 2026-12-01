package server;

import jakarta.xml.ws.Endpoint;
import ws.EbankService;

public class JaxWSServer {
    public static void main(String[] args){
        String url = "http://localhost:8142/";
        Endpoint.publish(url,new EbankService());
        System.out.println("web service deployed with "+url);
    }
}
