package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.URL;

public class ClientDemo {

    public static void main(String[] args) throws Exception {

        // 1️⃣ URL du WSDL
        URL wsdlURL = new URL("http://localhost:8080/services/hello?wsdl");

        // 2️⃣ QName = (targetNamespace, serviceName)
        QName qname = new QName(
                "http://api.cxf.acme.com/",
                "HelloServiceImplService"
        );

        // 3️⃣ Création du service
        Service service = Service.create(wsdlURL, qname);

        // 4️⃣ Récupération du proxy
        HelloService port = service.getPort(HelloService.class);

        // 5️⃣ Appels SOAP
        System.out.println(port.sayHello("Client Java"));
        System.out.println(port.findPersonById("P-777").getName());
    }
}
