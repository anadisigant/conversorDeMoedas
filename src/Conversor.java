import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Conversor {
    private static final String API_KEY = "7bd51d60e2e183b978ea1334"; // coloque sua chave aqui
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static double converter(String from, String to, double valor) throws Exception {
        // Fazendo a requisição HTTP
        URL url = new URL(API_URL + from);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputLine;
        StringBuilder content = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();
        conn.disconnect();

        // Busca simples do campo "to": taxa
        String json = content.toString();
        String chave = "\"" + to + "\":";
        int index = json.indexOf(chave);

        if (index == -1) {
            throw new RuntimeException("Moeda não encontrada na resposta da API.");
        }

        int start = index + chave.length();
        int end = json.indexOf(",", start);
        if (end == -1) {
            end = json.indexOf("}", start);
        }

        String valorStr = json.substring(start, end).trim();
        double taxa = Double.parseDouble(valorStr);

        return valor * taxa;
    }
}