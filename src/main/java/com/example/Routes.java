package com.example;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.jackson.JacksonDataFormat;
import org.apache.camel.model.rest.RestBindingMode;
import com.example.model.Envio; 
import com.example.repo.EnvioRepo;

import java.nio.file.*; 
import java.util.*; 
import java.util.stream.*;

public class Routes extends RouteBuilder {
  private final EnvioRepo repo = new EnvioRepo();

  @Override 
  public void configure() {
    // REST config
    restConfiguration().component("undertow").host("0.0.0.0").port(8082).bindingMode(RestBindingMode.json);

    // 1) Carga inicial CSV (raíz del proyecto: envios.csv) -> memoria
    from("timer:boot?repeatCount=1")
      .process(ex -> {
        Path p = Paths.get("envios.csv");
        if (!Files.exists(p)) throw new IllegalStateException("No se encontró envios.csv en la raíz del proyecto");
        
        List<String> lines = Files.readAllLines(p);
        List<Envio> envios = lines.stream().skip(1).map(l -> {
          String[] r = l.split(",", -1);
          return new Envio(r[0], r[1], r[2], r[3]);
        }).collect(Collectors.toList());
        
        repo.addAll(envios);
        log.info("Archivo cargado con {} registros.", envios.size());
        log.info("Datos transformados a formato JSON.");
      });

    // 2) API REST
    rest("/envios")
      .get().outType(Envio[].class).to("direct:getAllEnvios")
      .get("/{id}").outType(Envio.class).to("direct:getEnvioById")
      .post().type(Envio.class).outType(Envio.class).to("direct:createEnvio");

    from("direct:getAllEnvios")
      .setBody(x -> repo.all());

    from("direct:getEnvioById")
      .setBody(x -> repo.get(x.getIn().getHeader("id", String.class)));

    from("direct:createEnvio")
      .process(x -> {
        Envio envio = x.getMessage().getBody(Envio.class);
        repo.add(envio);
        x.getMessage().setBody(envio);
      });

    from("timer:ready?repeatCount=1").process(x -> log.info("API iniciada en http://localhost:8082"));
  }
}
