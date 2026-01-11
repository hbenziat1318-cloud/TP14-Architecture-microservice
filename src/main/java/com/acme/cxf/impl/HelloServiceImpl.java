package com.acme.cxf.impl;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.model.Person;
import jakarta.jws.WebService;

@WebService(
        endpointInterface = "com.acme.cxf.api.HelloService",
        targetNamespace = "http://api.cxf.acme.com/"
)
public class HelloServiceImpl implements HelloService {

    public String sayHello(String name) {
        return "Bonjour, " + name;
    }

    public Person findPersonById(String id) {
        return new Person(id, "Ada Lovelace", 36);
    }
}
