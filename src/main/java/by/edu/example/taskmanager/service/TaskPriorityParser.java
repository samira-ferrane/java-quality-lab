package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Компонент для преобразования строкового значения приоритета в перечисление TaskPriority.
 */
@Component
public class TaskPriorityParser {

    /**
     * Парсит строку в приоритет задачи.
     *
     * @param rawValue строковое значение приоритета
     * @return объект TaskPriority
     * @throws InvalidTaskPriorityException если передан некорректный приоритет
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) return null;
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
