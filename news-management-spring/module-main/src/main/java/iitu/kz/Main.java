package iitu.kz;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        NewsRepository newsRepository = new NewsRepository();
        newsRepository.loadDataFromFiles(); // Load data from files
        NewsService newsService = new NewsService(newsRepository);
        NewsController newsController = new NewsController(newsService);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Choose an option:");
            System.out.println("1. List all news");
            System.out.println("2. Add news");
            System.out.println("3. Update news");
            System.out.println("4. Delete news");
            System.out.println("5. Find news by ID");
            System.out.println("6. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    newsController.listAllNews();
                    break;
                case 2:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter content: ");
                    String content = scanner.nextLine();
                    System.out.print("Enter author ID: ");
                    Long authorId = scanner.nextLong();
                    newsService.addNews(title, content, authorId);

                    break;
                case 3:
                    System.out.print("Enter news ID to update: ");
                    Long newsIdToUpdate = scanner.nextLong();
                    scanner.nextLine(); // Consume the newline character
                    System.out.print("Enter new title: ");
                    String newTitle = scanner.nextLine();
                    System.out.print("Enter new content: ");
                    String newContent = scanner.nextLine();
                    newsService.updateNews(newsIdToUpdate, newTitle, newContent);

                    break;
                case 4:
                    System.out.print("Enter news ID to delete: ");
                    Long newsIdToDelete = scanner.nextLong();
                    if (newsService.deleteNews(newsIdToDelete)) {
                        System.out.println("News deleted successfully.");
                    } else {
                        System.out.println("News not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter news ID to find: ");
                    Long newsIdToFind = scanner.nextLong();
                    NewsResponse foundNews = newsService.getNewsById(newsIdToFind);
                    if (foundNews != null) {
                        System.out.println("Found news: " + foundNews);
                    } else {
                        System.out.println("News not found.");
                    }
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }

        scanner.close();
    }
}