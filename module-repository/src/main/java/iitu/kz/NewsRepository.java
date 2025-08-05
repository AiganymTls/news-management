package iitu.kz;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NewsRepository {
    private static final String FILE_PATH = "/Users/appakova/Desktop/news.txt"; // Путь к файлу для хранения новостей
    private final List<News> newsList;

    public NewsRepository() {
        this.newsList = new ArrayList<>();
        loadNewsFromFile(); // Загружаем новости при создании репозитория
    }

    public News addNews(String title, String content, Long authorId) {
        Long id = (long) (newsList.size() + 1); // Простой способ генерировать ID
        News news = new News(id, title, content, authorId);
        newsList.add(news);
        saveNewsToFile(); // Сохраняем в файл после добавления
        return news;
    }

    public List<News> getAllNews() {
        return newsList;
    }

    public Optional<News> getNewsById(Long id) {
        return newsList.stream().filter(news -> news.getId().equals(id)).findFirst();
    }

    public Optional<News> updateNews(Long id, String title, String content) {
        Optional<News> optionalNews = getNewsById(id);
        if (optionalNews.isPresent()) {
            News news = optionalNews.get();
            news.setTitle(title);
            news.setContent(content);
            saveNewsToFile(); // Сохраняем в файл после обновления
            return Optional.of(news);
        }
        return Optional.empty();
    }

    public boolean deleteNews(Long id) {
        boolean removed = newsList.removeIf(news -> news.getId().equals(id));
        if (removed) {
            saveNewsToFile(); // Сохраняем в файл после удаления
        }
        return removed;
    }

    private void loadNewsFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("File not found, starting with an empty news list.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Пропускаем строки с заголовками и разделителями
                if (line.startsWith("ID") || line.startsWith("-----------------------------------------------------------------------------------------")) {
                    continue;
                }

                // Используем "|" как разделитель
                String[] parts = line.split("\\|"); // Используйте двойной обратный слэш, чтобы экранировать символ "|"
                if (parts.length == 6) { // Проверяем количество элементов
                    Long id = Long.valueOf(parts[0].trim());
                    String title = parts[1].trim();
                    String content = parts[2].trim();
                    Long authorId = Long.valueOf(parts[3].trim());
                    LocalDateTime createdDate = LocalDateTime.parse(parts[4].trim());
                    LocalDateTime lastUpdatedDate = LocalDateTime.parse(parts[5].trim());
                    newsList.add(new News(id, title, content, authorId, createdDate, lastUpdatedDate));
                } else {
                    System.err.println("Invalid line format: " + line); // Ошибка формата строки
                }
            }
        } catch (IOException e) {
            System.err.println("Error in upload news: " + e.getMessage());
        }
    }



    private void saveNewsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            // Записываем заголовки
            writer.write(String.format("%-5s | %-20s | %-50s | %-10s | %-20s | %-20s", "ID", "Title", "Content", "Author ID", "Created Date", "Last Updated"));
            writer.write("\n");
            writer.write("-----------------------------------------------------------------------------------------");
            writer.write("\n");

            // Записываем каждую новость
            for (News news : newsList) {
                writer.write(String.format("%-5d | %-20s | %-50s | %-10d | %-20s | %-20s",
                        news.getId(), news.getTitle(), news.getContent(), news.getAuthorId(),
                        news.getCreatedDate(), news.getLastUpdatedDate()));
                writer.newLine();
            }
            System.out.println("News successfully added to file.");
        } catch (IOException e) {
            System.err.println("Error in save: " + e.getMessage());
        }
    }
}
