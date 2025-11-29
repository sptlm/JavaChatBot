package service;

import util.ExchangeService;
import util.WeatherService;

public class ChatBot {
    public String processMessage(String message) {
        if (message == null || message.isBlank()) {
            return "Введите команду. Для списка команд наберите: list";
        }

        String[] parts = message.trim().split("\\s+", 2);
        String command = parts[0].toLowerCase();
        String args = parts.length > 1 ? parts[1].trim() : "";

        return switch (command) {
            case "list" -> getCommandList();
            case "weather" -> {
                if (args.isEmpty()) {
                    yield "Использование: weather <город>";
                }
                yield WeatherService.getWeatherByCity(args);
            }
            case "exchange" -> {
                if (args.isEmpty()) {
                    yield "Использование: exchange <код_валюты>, например: exchange USD";
                }
                yield ExchangeService.getRateToRub(args);
            }
            case "quit" -> "__QUIT__";
            default -> "Неизвестная команда. Введите 'list' для списка доступных команд.";
        };
    }

    private String getCommandList() {
        return """
               Доступные команды:
               - list - показать список команд
               - weather <город> - показать погоду в указанном городе
               - exchange <валюта> - курс указанной валюты к рублю (например, USD, EUR)
               - quit - выход на главную страницу
               """;
    }
}