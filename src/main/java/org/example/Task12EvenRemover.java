package org.example;

import java.util.function.UnaryOperator;

public class Task12EvenRemover {

    // СВОЙ интерфейс
    public int[] processCustom(int[] arr, MyTransformer<int[], int[]> transformer) {
        return transformer.transform(arr);
    }

    // СТАНДАРТНЫЙ интерфейс UnaryOperator
    public int[] processStandard(int[] arr, UnaryOperator<int[]> transformer) {
        return transformer.apply(arr);
    }

    // Вспомогательная логика
    public static int[] removerLogic(int[] arr) {
        if (arr == null) return null;
        int[] result = new int[arr.length];
        int index = 0;
        // Записываем только нечетные элементы
        for (int num : arr) {
            if (num % 2 != 0) {
                result[index++] = num;
            }
        }
        // Остальные ячейки автоматически заполнены нулями
        return result;
    }
}