import com.sun.net.httpserver.HttpServer;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class HelloWorld {

    static String message() {
        return "Hello World";
    }

    static String renderPage(String template) {
        return template.replace("{{MESSAGE}}", message());
    }

    public static void main(String[] args) throws Exception {
        String template;
        try (InputStream in = HelloWorld.class.getResourceAsStream("/index.html")) {
            template = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        byte[] body = renderPage(template).getBytes(StandardCharsets.UTF_8);

        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        server.createContext("/", exchange -> {
            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, body.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(body);
            }
        });

        server.start();
        System.out.println("Serving on http://localhost:8000");
    }
}