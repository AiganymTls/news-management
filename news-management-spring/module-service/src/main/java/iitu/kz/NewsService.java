package iitu.kz;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class NewsService {
    private final NewsRepository newsRepository;

    public NewsService(NewsRepository newsRepository) {
        this.newsRepository = newsRepository;
    }

    public NewsResponse addNews(String title, String content, Long authorId) {
        try {
            return mapToResponse(newsRepository.addNews(title, content, authorId));
        } catch (NewsException e) {
            System.out.println("Error: " + e.getErrorMessage() + " (Code: " + e.getErrorCode() + ")");
            return null;
        }
    }

    public List<NewsResponse> getAllNews() {
        return newsRepository.getAllNews().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public NewsResponse getNewsById(Long id) {
        try {
            Optional<News> optionalNews = newsRepository.getNewsById(id);
            return optionalNews.map(this::mapToResponse).orElse(null);
        } catch (NewsException e) {
            System.out.println("Error: " + e.getErrorMessage() + " (Code: " + e.getErrorCode() + ")");
            return null;
        }
    }

    public NewsResponse updateNews(Long id, String title, String content) {
        try {
            Optional<News> updatedNews = newsRepository.updateNews(id, title, content);
            return updatedNews.map(this::mapToResponse).orElse(null);
        } catch (NewsException e) {
            System.out.println("Error: " + e.getErrorMessage() + " (Code: " + e.getErrorCode() + ")");
            return null;
        }
    }

    public boolean deleteNews(Long id) {
        try {
            return newsRepository.deleteNews(id);
        } catch (NewsException e) {
            System.out.println("Error: " + e.getErrorMessage() + " (Code: " + e.getErrorCode() + ")");
            return false;
        }
    }

    private NewsResponse mapToResponse(News news) {
        NewsResponse response = new NewsResponse();
        response.setId(news.getId());
        response.setTitle(news.getTitle());
        response.setContent(news.getContent());
        response.setAuthorId(news.getAuthorId());
        response.setCreatedDate(news.getCreatedDate());
        response.setLastUpdatedDate(news.getLastUpdatedDate());
        return response;
    }
}
