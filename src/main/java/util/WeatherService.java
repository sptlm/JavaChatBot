package util;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class WeatherService {

    private static final String API_KEY = System.getenv("OPENWEATHER_API_KEY");
    private static final String URL = "http://api.openweathermap.org/data/2.5/weather";

    public static String getWeatherByCity(String city) {
        if (API_KEY == null || API_KEY.isBlank()) {
            return "Не задан API-ключ OpenWeatherMap. Установите переменную окружения OPENWEATHER_API_KEY.";
        }

        try {
            String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

            String url = URL +
                    "?q=" + encodedCity +
                    "&appid=" + API_KEY +
                    "&units=metric" +
                    "&lang=ru";

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                return "Ошибка при получении погоды: HTTP " + response.statusCode();
            }

            String body = response.body();

            JSONObject json = new JSONObject(body);

            JSONObject main = json.getJSONObject("main");
            double temp = main.getDouble("temp");
            int humidity = main.getInt("humidity");

            JSONArray weatherArray = json.getJSONArray("weather");
            JSONObject weather = weatherArray.getJSONObject(0);
            String description = weather.getString("description");

            String cityName = json.optString("name", city);

            return String.format(
                    "Погода в %s: %.1f°C, %s, влажность %d%%",
                    cityName, temp, description, humidity
            );

        } catch (Exception e) {
            e.printStackTrace();
            return "Не удалось получить погоду: " + e.getMessage();
        }
    }
}