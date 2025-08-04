import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class NominaMiniWeb {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        // Servimos el formulario con CSS embebido
        server.createContext("/", ex -> {
            String html = """
                <!DOCTYPE html>
                <html>
                <head>
                  <meta charset="UTF-8">
                  <title>Calculadora de Nómina</title>
                  <style>
                    body { font-family: Arial, sans-serif; background: #f0f2f5; padding: 20px; }
                    h1 { color: #333; }
                    form { background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); max-width: 400px; }
                    label { display: block; margin: 10px 0 5px; }
                    input { width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px; }
                    button { margin-top: 15px; padding: 10px; width: 100%; background: #2c3e50; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
                    button:hover { background: #1a242f; }
                  </style>
                </head>
                <body>
                  <h1>Calculadora de Nómina</h1>
                  <form action="/calcular" method="post">
                    <label>Documento:</label>
                    <input name="documento" type="text" placeholder="Número de documento" required>
                    <label>Nombre:</label>
                    <input name="nombre" type="text" placeholder="Nombre" required>
                    <label>Apellido:</label>
                    <input name="apellido" type="text" placeholder="Apellido" required>
                    <label>Días laborados:</label>
                    <input name="dias" type="number" placeholder="0–30" required>
                    <label>Horas extras diurnas:</label>
                    <input name="diurnas" type="number" placeholder="Cantidad" required>
                    <label>Horas extras nocturnas:</label>
                    <input name="nocturnas" type="number" placeholder="Cantidad" required>
                    <button type="submit">Calcular Nómina</button>
                  </form>
                </body>
                </html>
              """;
            byte[] resp = html.getBytes(StandardCharsets.UTF_8);
            ex.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            ex.sendResponseHeaders(200, resp.length);
            ex.getResponseBody().write(resp);
            ex.close();
        });

        // Procesamos el POST y mostramos el desglose
        server.createContext("/calcular", ex -> {
            if (!"post".equalsIgnoreCase(ex.getRequestMethod())) {
                ex.sendResponseHeaders(405, -1);
                return;
            }

            String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            Map<String, String> p = new HashMap<>();
            for (String pair : body.split("&")) {
                String[] kv = pair.split("=", 2);
                p.put(kv[0], URLDecoder.decode(kv[1], StandardCharsets.UTF_8));
            }

            String doc = p.get("documento");
            String nom = p.get("nombre");
            String ape = p.get("apellido");
            int dias = Integer.parseInt(p.get("dias"));
            int diurnas = Integer.parseInt(p.get("diurnas"));
            int nocturnas = Integer.parseInt(p.get("nocturnas"));

            double salarioBase = 1_423_500;
            double salarioBruto = salarioBase / 30 * dias;
            double auxTrans = 200_000.0 / 30 * dias;
            double vDiurna = salarioBase / 240 * 1.25;
            double vNocturna = salarioBase / 240 * 1.75;
            double totDiurna = diurnas * vDiurna;
            double totNocturna = nocturnas * vNocturna;

            double comision;
            if (dias == 30) comision = 300_000;
            else if (dias == 27) comision = 500_000;
            else if (dias == 25) comision = 400_000;
            else if (dias == 23) comision = 280_000;
            else comision = 0;

            double totalDev = salarioBruto + auxTrans + totDiurna + totNocturna + comision;
            double eps = salarioBruto * 0.04;
            double pension = salarioBruto * 0.04;
            double prestamo = 50_000;
            double totalDed = eps + pension + prestamo;
            double totalPagar = totalDev - totalDed;

            String res = String.format("""
                <!DOCTYPE html>
                <html>
                <head>
                  <meta charset="UTF-8">
                  <title>Resultado Nómina</title>
                  <style>
                    body { font-family: Arial, sans-serif; background: #f0f2f5; padding: 20px; }
                    h1 { color: #333; }
                    .box { background: #fff; padding: 20px; border-radius: 8px; 
                           box-shadow: 0 2px 5px rgba(0,0,0,0.1); max-width: 500px; margin: auto; }
                    .box p { margin: 8px 0; }
                    .box .total { font-size: 1.2em; font-weight: bold; margin-top: 15px; }
                    a { display: inline-block; margin-top: 20px; color: #2c3e50; text-decoration: none; }
                  </style>
                </head>
                <body>
                  <h1>Resultado de la Nómina</h1>
                  <div class="box">
                    <p><strong>Empleado:</strong> %s %s</p>
                    <p><strong>Documento:</strong> %s</p>
                    <p><strong>Salario bruto:</strong> $%.2f</p>
                    <p><strong>Auxilio transporte:</strong> $%.2f</p>
                    <p><strong>Horas extra diurnas:</strong> %d × $%.2f = $%.2f</p>
                    <p><strong>Horas extra nocturnas:</strong> %d × $%.2f = $%.2f</p>
                    <p><strong>Comisión:</strong> $%.2f</p>
                    <p><strong>Total devengado:</strong> $%.2f</p>
                    <hr>
                    <p><strong>Deducción EPS (4%%):</strong> $%.2f</p>
                    <p><strong>Deducción Pensión (4%%):</strong> $%.2f</p>
                    <p><strong>Préstamo:</strong> $%.2f</p>
                    <p class="total"><strong>Total a pagar:</strong> $%.2f</p>
                    <a href="/">← Volver</a>
                  </div>
                </body>
                </html>
              """,
                nom, ape, doc,
                salarioBruto, auxTrans,
                diurnas, vDiurna, totDiurna,
                nocturnas, vNocturna, totNocturna,
                comision, totalDev,
                eps, pension, prestamo,
                totalPagar
            );

            byte[] out = res.getBytes(StandardCharsets.UTF_8);
            ex.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            ex.sendResponseHeaders(200, out.length);
            ex.getResponseBody().write(out);
            ex.close();
        });

        server.setExecutor(null);
        server.start();
        System.out.println("Servidor corriendo en http://localhost:8000/");
    }
}
