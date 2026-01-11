package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import org.apache.cxf.endpoint.Server;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;

import java.util.HashMap;
import java.util.Map;

public class App {

    public static void main(String[] args) {

        // Factory CXF
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setAddress("http://localhost:8080/services/hello");

        // 🔐 Propriétés de sécurité WS-Security
        Map<String, Object> inProps = new HashMap<>();
        inProps.put("action", "UsernameToken");
        inProps.put("passwordType", "PasswordText");
        inProps.put("passwordCallbackClass",
                "com.acme.cxf.security.ServerPasswordCallback");

        // Ajouter l’intercepteur AVANT la création
        factory.getInInterceptors().add(new WSS4JInInterceptor(inProps));

        // Création du serveur
        Server server = factory.create();

        System.out.println("Service démarré avec sécurité WS-Security");
        System.out.println("WSDL : http://localhost:8080/services/hello?wsdl");
    }
}
