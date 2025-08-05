package iitu.kz;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NewsRepository {
    private final List<News> newsList = new ArrayList<>();
    private final List<Author> authorsList = new ArrayList<>();
    private long currentId = 1;

    // Load data from files
    public void loadDataFromFiles() {
        loadAuthors();
        loadNews();
    }

    private void loadAuthors() {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream("/authors.txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    Long authorId = Long.parseLong(parts[0].trim());
                    String authorName = parts[1].trim();
                    authorsList.add(new Author(authorId, authorName));
                }
            }
        } catch (IOException e) {
            throw new NewsException("Failed to load authors", 1001);
        }
    }

    private void loadNews() {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream("/news.txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String title = parts[0].trim();
                    String content = parts[1].trim();
                    Long authorId = Long.parseLong(parts[2].trim());
                    addNews(title, content, authorId);
                }
            }
        } catch (IOException e) {
            throw new NewsException("Failed to load news", 1002);
        }
    }

    public News addNews(String title, String content, Long authorId) {
        validateTitle(title);
        validateContent(content);

        News news = new News(currentId++, title, content, authorId);
        newsList.add(news);
        return news;
    }

    public Optional<News> updateNews(Long id, String title, String content) {
        validateTitle(title);
        validateContent(content);

        Optional<News> optionalNews = getNewsById(id);
        if (optionalNews.isPresent()) {
            News news = optionalNews.get();
            news.setTitle(title);
            news.setContent(content);
            news.setLastUpdatedDate(LocalDateTime.now());
            return Optional.of(news);
        }
        throw new NewsException("News not found for ID: " + id, 1003);
    }

    // Validation methods
    private void validateTitle(String title) {
        if (title == null || title.length() < 5 || title.length() > 30) {
            throw new NewsException("Title must be between 5 and 30 characters.", 2001);
        }
    }

    private void validateContent(String content) {
        if (content == null || content.length() < 5 || content.length() > 255) {
            throw new NewsException("Content must be between 5 and 255 characters.", 2002);
        }
    }

    public List<News> getAllNews() {
        return new ArrayList<>(newsList);
    }

    public Optional<News> getNewsById(Long id) {
        return newsList.stream().filter(news -> news.getId().equals(id)).findFirst();
    }

    public boolean deleteNews(Long id) {
        boolean removed = newsList.removeIf(news -> news.getId().equals(id));
        if (!removed) {
            throw new NewsException("News not found for ID: " + id, 1004);
        }
        return removed;
    }
}

