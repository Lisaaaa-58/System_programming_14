package com.example.simvolfile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class MaxConsecutiveDifferentChars {
    public static void main(String[] args) {
        try {
            // Чтение файла
            String content = Files.readString(Paths.get("C:\\Users\\Lissaa\\Desktop\\college\\Frolova\\zadanie24_2.txt"));

            int maxLength = 0;
            int currentLength = 1; // Минимальная длина последовательности - 1 символ

            // Проходим по строке, начиная со второго символа
            for (int i = 1; i < content.length(); i++) {
                // Если текущий символ отличается от предыдущего
                if (content.charAt(i) != content.charAt(i - 1)) {
                    currentLength++;
                } else {
                    // Обновляем максимум и сбрасываем текущую длину
                    if (currentLength > maxLength) {
                        maxLength = currentLength;
                    }
                    currentLength = 1; // Начинаем новую последовательность
                }
            }

            // Проверяем последнюю последовательность
            if (currentLength > maxLength) {
                maxLength = currentLength;
            }

            System.out.println("Максимальное количество идущих подряд символов: " + maxLength);

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}