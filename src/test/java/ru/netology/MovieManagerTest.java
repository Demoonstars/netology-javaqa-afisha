package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MovieManagerTest {

    // --- Тесты на вывод всех фильмов (findAll) ---

    @Test
    public void shouldAddThreeMovies() {
        MovieManager manager = new MovieManager();
        manager.add("Film I");
        manager.add("Film II");
        manager.add("Film III");

        String[] expected = {"Film I", "Film II", "Film III"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    // --- Тесты на вывод последних (findLast) с лимитом по умолчанию (5) ---

    @Test
    public void shouldFindLastLessLimit() {
        MovieManager manager = new MovieManager(); // Лимит 5
        manager.add("Film I");
        manager.add("Film II");
        manager.add("Film III");

        String[] expected = {"Film III", "Film II", "Film I"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastEqualLimit() {
        MovieManager manager = new MovieManager(); // Лимит 5
        manager.add("Film I");
        manager.add("Film II");
        manager.add("Film III");
        manager.add("Film IV");
        manager.add("Film V");

        String[] expected = {"Film V", "Film IV", "Film III", "Film II", "Film I"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMoreLimit() {
        MovieManager manager = new MovieManager(); // Лимит 5
        manager.add("Film I");
        manager.add("Film II");
        manager.add("Film III");
        manager.add("Film IV");
        manager.add("Film V");
        manager.add("Film VI"); // 6-й фильм

        // Должен показать только последние 5
        String[] expected = {"Film VI", "Film V", "Film IV", "Film III", "Film II"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    // --- Тесты с кастомным лимитом (например, 3) ---

    @Test
    public void shouldFindLastWithCustomLimit() {
        MovieManager manager = new MovieManager(3); // Устанавливаем лимит 3
        manager.add("Film I");
        manager.add("Film II");
        manager.add("Film III");
        manager.add("Film IV");

        // Должен вернуть только последние 3
        String[] expected = {"Film IV", "Film III", "Film II"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }
}