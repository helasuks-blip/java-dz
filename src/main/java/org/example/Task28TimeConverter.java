package org.example;

import java.util.function.Function;

public class Task28TimeConverter {

    // СВОЙ интерфейс
    public String convertCustom(String time12, MyTransformer<String, String> transformer) {
        return transformer.transform(time12);
    }

    //СТАНДАРТНЫЙ интерфейс Function
    public String convertStandard(String time12, Function<String, String> transformer) {
        return transformer.apply(time12);
    }

    // Вспомогательная логика
    public static String timeLogic(String time12) {
        if (time12 == null || time12.isEmpty()) return time12;

        String period = time12.substring(time12.length() - 2); // AM или PM
        String timePart = time12.substring(0, time12.length() - 2); // ЧЧ:ММ:СС
        String[] parts = timePart.split(":");

        int hour = Integer.parseInt(parts[0]);

        if (period.equalsIgnoreCase("PM") && hour != 12) {
            hour += 12;
        } else if (period.equalsIgnoreCase("AM") && hour == 12) {
            hour = 0;
        }

        String hourStr = String.format("%02d", hour);
        return hourStr + ":" + parts[1] + ":" + parts[2];
    }
}