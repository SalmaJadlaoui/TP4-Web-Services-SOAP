
package server;

import jakarta.xml.ws.Endpoint;
import ws.EBankService;

public class JaxWSServer {

    public static void main(String[] args) {
        String url = "http://localhost:8142/";

        Endpoint.publish(url, new EBankService());

        System.out.println("Web service deployed with  " + url);
    }
}
