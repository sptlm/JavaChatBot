package util;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Locale;

public class ExchangeService {
    private static final String API_KEY = System.getenv("OPENEXCHANGERATES_API_KEY");
    private static final String URL = "https://openexchangerates.org/api/latest.json";

    public static String getRateToRub(String currencyCode) {
        if (currencyCode == null || currencyCode.isBlank()) {
            return "Код валюты не указан.";
        }

        if (API_KEY == null || API_KEY.isBlank()) {
            return "Не задан API-ключ Open Exchange Rates. Установите переменную окружения OPENEXCHANGERATES_APP_ID.";
        }

        String code = currencyCode.trim().toUpperCase(Locale.ROOT);

        if ("RUB".equals(code)) {
            return "Курс RUB к RUB: 1.0000";
        }

        try {
            HttpClient client = HttpClient.newHttpClient();

            String url = URL + "?app_id=" + API_KEY;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                return "Ошибка при получении курса валют (Open Exchange Rates): HTTP " + response.statusCode();
            }

            String body = response.body();

            JSONObject root = new JSONObject(body);
            JSONObject rates = root.getJSONObject("rates");

            if (!rates.has("RUB")) {
                return "В ответе Open Exchange Rates нет курса RUB.";
            }
            if (!rates.has(code)) {
                return "Валюта " + code + " не найдена в Open Exchange Rates.";
            }

            double rubRate = rates.getDouble("RUB");
            double codeRate = rates.getDouble(code);

            double rateToRub = rubRate / codeRate;

            return String.format("Курс %s к RUB: %.4f (по данным Open Exchange Rates)", code, rateToRub);

        } catch (Exception e) {
            e.printStackTrace();
            return "Не удалось получить курс валют из Open Exchange Rates: " + e.getMessage();
        }
    }
}