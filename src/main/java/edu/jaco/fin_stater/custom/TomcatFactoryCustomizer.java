package edu.jaco.fin_stater.custom;

import org.apache.tomcat.util.descriptor.web.ContextEnvironment;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.embedded.tomcat.TomcatWebServer;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.stereotype.Component;

@Component
public class TomcatFactoryCustomizer implements WebServerFactoryCustomizer<TomcatServletWebServerFactory> {

    @Override
    public void customize(TomcatServletWebServerFactory server) {
        ((TomcatWebServer)server.getWebServer()).getTomcat().enableNaming();
        ContextEnvironment environment = new ContextEnvironment();
        environment.setName("authservices/url");
        environment.setType(String.class.getName());
        environment.setValue("java:/comp/env/authservices/url");
        ((TomcatWebServer)server.getWebServer()).getTomcat().getServer().getGlobalNamingResources().addEnvironment(environment);
    }
}
