package com.example;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.main.Main;

public class FileTransferRoute extends RouteBuilder {
    public static void main(String[] args) throws Exception {
        Main main = new Main();
        main.configure().addRoutesBuilder(new FileTransferRoute());
        main.run();
    }

    @Override
    public void configure() throws Exception {
        from("file:D:/IntegracionSistemas/camel-lab/tiendasol/input?noop=true")
                .filter(simple("${file:name} ends with '.csv'"))
                .log("Procesando archivo CSV: ${file:name} a las ${date:now:yyyy-MM-dd HH:mm:ss}")
                .convertBodyTo(String.class)
                .transform().simple("${body.toUpperCase()}")
                .to("file:D:/IntegracionSistemas/camel-lab/tiendasol/output")
                .to("file:D:/IntegracionSistemas/camel-lab/tiendasol/archived")
                // Guardar log en carpeta logs
                .setBody(simple("Archivo procesado: ${file:name} a las ${date:now:yyyy-MM-dd HH:mm:ss}"))
                .to("file:D:/IntegracionSistemas/camel-lab/tiendasol/logs?fileName=procesos.log&fileExist=Append");

    }

}