package iitu.kz;

import java.time.LocalDateTime;

public class News {
    public void setId(Long id) {
        this.id = id;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public void setLastUpdatedDate(LocalDateTime lastUpdatedDate) {
        this.lastUpdatedDate = lastUpdatedDate;
    }

    private Long id;
    private String title;
    private String content;
    private Long authorId;
    private LocalDateTime createdDate; // поле для хранения даты создания
    private LocalDateTime lastUpdatedDate; // поле для хранения даты последнего обновления

    // Конструктор для создания новостей без указания даты
    public News(Long id, String title, String content, Long authorId) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.authorId = authorId;
        this.createdDate = LocalDateTime.now(); // устанавливаем дату создания по умолчанию
        this.lastUpdatedDate = LocalDateTime.now(); // устанавливаем дату последнего обновления по умолчанию
    }

    // Новый конструктор для создания новостей с указанием дат
    public News(Long id, String title, String content, Long authorId, LocalDateTime createdDate, LocalDateTime lastUpdatedDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.authorId = authorId;
        this.createdDate = createdDate;
        this.lastUpdatedDate = lastUpdatedDate;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public LocalDateTime getLastUpdatedDate() {
        return lastUpdatedDate; // добавлен метод получения даты последнего обновления
    }

    public void setTitle(String title) {
        this.title = title;
        this.lastUpdatedDate = LocalDateTime.now(); // обновляем дату последнего обновления при изменении заголовка
    }

    public void setContent(String content) {
        this.content = content;
        this.lastUpdatedDate = LocalDateTime.now(); // обновляем дату последнего обновления при изменении контента
    }
}
