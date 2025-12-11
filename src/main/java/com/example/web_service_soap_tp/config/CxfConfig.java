package com.example.web_service_soap_tp.config;



import com.example.web_service_soap_tp.ws.CompteSoapService;
import lombok.AllArgsConstructor;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.xml.ws.Endpoint;

@Configuration
@AllArgsConstructor
public class CxfConfig {

    private CompteSoapService compteSoapService;
    private Bus bus;

    @Bean
    public Endpoint endpoint() {
        // Crée l'implémentation de l'endpoint CXF
        EndpointImpl endpoint = new EndpointImpl(bus, compteSoapService);

        // Publie le service sur le chemin "/ws"
        endpoint.publish("/ws");

        return endpoint;
    }
}