import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Classe principal da aplicação backend
public class App {
    //Lista polimórfica em memória: armazena qualquer objeto que seja filho de Lancamento
    private static final List<Lancamento> lancamentos = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        lancamentos.add(new LancamentoAvulso("1", "Mercado", 320.0));
        lancamentos.add(new LancamentoParcelado("2", "Fone Bluetooth", 600.0, 6));

        //Cria o servidor HTTP escutando na porta 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Registra a rota raiz "/" para entregar a página HTML ao navegador
        server.createContext("/", exchange -> {
            byte[] html = Files.readAllBytes(Path.of("public/index.html"));
            enviar(exchange, 200, "text/html; charset=utf-8", html);
        });

        server.createContext("/api/lancamentos", exchange -> {
            String metodo = exchange.getRequestMethod();
            if ("GET".equalsIgnoreCase(metodo)) {
                enviar(exchange, 200, "application/json; charset=utf-8", toJson().getBytes(StandardCharsets.UTF_8));
            } else if ("POST".equalsIgnoreCase(metodo)) {
                String body = lerCorpo(exchange.getRequestBody());
                Lancamento novo = criarDeJson(body);
                lancamentos.add(novo);
                enviar(exchange, 201, "application/json; charset=utf-8", "{\"ok\":true}".getBytes(StandardCharsets.UTF_8));
            } else {
                enviar(exchange, 405, "text/plain; charset=utf-8", "Metodo nao permitido".getBytes(StandardCharsets.UTF_8));
            }
        });

        server.start();
        System.out.println("Rodando em http://localhost:8080");
    }

    private static Lancamento criarDeJson(String json) {
        String tipo = extrairTexto(json, "tipo");
        String descricao = extrairTexto(json, "descricao");
        double valorTotal = extrairNumero(json, "valorTotal", 0.0);
        int parcelas = (int) extrairNumero(json, "parcelas", 1.0);
        String id = UUID.randomUUID().toString().substring(0, 8);

        if ("PARCELADO".equalsIgnoreCase(tipo)) {
            return new LancamentoParcelado(id, descricao, valorTotal, parcelas);
        }
        return new LancamentoAvulso(id, descricao, valorTotal);
    }

    private static String toJson() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < lancamentos.size(); i++) {
            Lancamento l = lancamentos.get(i);
            if (i > 0) sb.append(",");
            sb.append("{")
              .append("\"id\":\"").append(escapar(l.getId())).append("\",")
              .append("\"tipo\":\"").append(l.getTipo()).append("\",")
              .append("\"descricao\":\"").append(escapar(l.getDescricao())).append("\",")
              .append("\"valorTotal\":").append(l.getValorTotal()).append(",")
              .append("\"valorMes\":").append(l.valorMes());
            if (l instanceof LancamentoParcelado lp) {
                sb.append(",\"parcelas\":").append(lp.getParcelas());
            }
            sb.append("}");
        }
        sb.append("]");
        return sb.toString();
    }

    private static String extrairTexto(String json, String chave) {
        Matcher m = Pattern.compile("\"" + chave + "\"\\s*:\\s*\"([^\"]*)\"").matcher(json);
        return m.find() ? m.group(1) : "";
    }

    private static double extrairNumero(String json, String chave, double padrao) {
        Matcher m = Pattern.compile("\"" + chave + "\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)").matcher(json);
        return m.find() ? Double.parseDouble(m.group(1)) : padrao;
    }

    private static String escapar(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static String lerCorpo(InputStream in) throws IOException {
        return new String(in.readAllBytes(), StandardCharsets.UTF_8);
    }

    private static void enviar(HttpExchange exchange, int status, String contentType, byte[] dados) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, dados.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(dados);
        }
    }
}