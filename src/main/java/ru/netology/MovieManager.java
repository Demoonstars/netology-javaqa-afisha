package ru.netology;

public class MovieManager {
    private String[] movies = new String[0];
    private int limit;

    // Конструктор без параметров (по умолчанию лимит 5)
    public MovieManager() {
        this.limit = 5;
    }

    // Конструктор с параметром (пользователь сам задает лимит)
    public MovieManager(int limit) {
        this.limit = limit;
    }

    // Метод добавления фильма
    public void add(String movie) {
        // Создаем новый массив на 1 больше, чем старый
        String[] tmp = new String[movies.length + 1];

        // Копируем все старые элементы в новый массив
        for (int i = 0; i < movies.length; i++) {
            tmp[i] = movies[i];
        }

        // Кладём новый фильм в последнюю ячейку
        tmp[tmp.length - 1] = movie;

        // Заменяем старый массив новым
        movies = tmp;
    }

    // Вывод всех фильмов в порядке добавления
    public String[] findAll() {
        return movies;
    }

    // Вывод последних добавленных фильмов в обратном порядке
    public String[] findLast() {
        int resultLength;

        // Если фильмов меньше, чем лимит, то выдаем сколько есть
        if (movies.length < limit) {
            resultLength = movies.length;
        } else {
            // Иначе выдаем ровно столько, сколько задано в лимите
            resultLength = limit;
        }

        String[] tmp = new String[resultLength];

        // Заполняем массив в обратном порядке
        // i - индекс для нового массива (с 0 до resultLength)
        // Но берем мы элементы из movies с конца!
        for (int i = 0; i < tmp.length; i++) {
            tmp[i] = movies[movies.length - 1 - i];
        }

        return tmp;
    }
}