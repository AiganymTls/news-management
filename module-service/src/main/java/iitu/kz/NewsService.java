package iitu.kz;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class NewsService {
    private final NewsRepository newsRepository = new NewsRepository();

    public NewsDTO addNews(String title, String content, Long authorId) {
        News news = newsRepository.addNews(title, content, authorId);
        return mapToDTO(news);

    }

    public List<NewsDTO> getAllNews() {
        return newsRepository.getAllNews().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public NewsDTO getNewsById(Long id) {
        Optional<News> optionalNews = newsRepository.getNewsById(id);
        return optionalNews.map(this::mapToDTO).orElse(null);
    }
    public NewsDTO updateNews(Long id, String title, String content) {
        Optional<News> updatedNews = newsRepository.updateNews(id, title, content);
        return updatedNews.map(this::mapToDTO).orElse(null);
    }
    public boolean deleteNews(Long id) {
        return newsRepository.deleteNews(id);
    }
    private NewsDTO mapToDTO(News news) {
        NewsDTO dto = new NewsDTO();
        dto.setId(news.getId());
        dto.setTitle(news.getTitle());
        dto.setContent(news.getContent());
        dto.setAuthorId(news.getAuthorId());
        dto.setCreatedDate(news.getCreatedDate());
        dto.setLastUpdatedDate(news.getLastUpdatedDate());
        return dto;
    }
}
