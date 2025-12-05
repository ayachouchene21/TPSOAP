package org.example;

import org.example.service.ECommerceService;

import javax.xml.ws.Endpoint;

public class ServerJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8081/ECommerceService";
        Endpoint.publish(url, new ECommerceService());
        System.out.println("SOAP Service running at : " + url + "?wsdl");
    }
}

