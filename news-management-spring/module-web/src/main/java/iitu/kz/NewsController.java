

package iitu.kz;

import java.util.List;

public class NewsController {
    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    public void listAllNews() {
        List<NewsResponse> newsResponses = newsService.getAllNews();
        if (newsResponses.isEmpty()) {
            System.out.println("No news available.");
        } else {
            newsResponses.forEach(System.out::println);
        }
    }
}