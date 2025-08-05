package iitu.kz;

import java.util.List;
import java.util.Scanner;

public class NewsController {
    private final NewsService newsService = new NewsService();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("1. Add News");
            System.out.println("2. Show All News");
            System.out.println("3. Find News by ID");
            System.out.println("4. Update News");
            System.out.println("5. Delete News");
            System.out.println("0. Exit");

            int choice = getUserChoice();
            if (choice == -1) {
                continue; // Если ошибка при вводе, повторяем цикл
            }

            switch (choice) {
                case 1:
                    addNews();
                    break;

                case 2:
                    showAllNews();
                    break;

                case 3:
                    findNewsById();
                    break;

                case 4:
                    updateNews();
                    break;

                case 5:
                    deleteNews();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return -1; // Возвращаем -1 для индикации ошибки
        }
    }

    private void addNews() {
        System.out.println("Enter Title:");
        String title = scanner.nextLine();
        System.out.println("Enter Content:");
        String content = scanner.nextLine();
        Long authorId = getAuthorId();
        if (authorId != null) {
            newsService.addNews(title, content, authorId);
        }
    }

    private Long getAuthorId() {
        System.out.println("Enter Author ID:");
        try {
            return Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Author ID (numbers only).");
            return null; // Возвращаем null для индикации ошибки
        }
    }

    private void showAllNews() {
        List<NewsDTO> newsList = newsService.getAllNews();
        for (NewsDTO news : newsList) {
            System.out.println(news);
        }
    }

    private void findNewsById() {
        System.out.println("Enter News ID to find:");
        Long newsIdToFind = getNewsId();
        if (newsIdToFind != null) {
            NewsDTO foundNews = newsService.getNewsById(newsIdToFind);
            if (foundNews != null) {
                System.out.println(foundNews);
            } else {
                System.out.println("News not found.");
            }
        }
    }

    private Long getNewsId() {
        System.out.println("Enter News ID:");
        try {
            return Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid News ID (numbers only).");
            return null; // Возвращаем null для индикации ошибки
        }
    }

    private void updateNews() {
        Long newsIdToUpdate = getNewsId();
        if (newsIdToUpdate != null) {
            System.out.println("Enter new Title:");
            String newTitle = scanner.nextLine();
            System.out.println("Enter new Content:");
            String newContent = scanner.nextLine();
            newsService.updateNews(newsIdToUpdate, newTitle, newContent);
        }
    }

    private void deleteNews() {
        Long newsIdToDelete = getNewsId();
        if (newsIdToDelete != null) {
            newsService.deleteNews(newsIdToDelete);
        }
    }
}
