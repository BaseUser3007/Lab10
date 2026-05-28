package Lab10.Ex4;
//так как новостной сайт http://fat.urfu.ru/index.html не открывается,
//выполнил запись в файл для https://itlearn.ru/first-steps
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.SocketTimeoutException;

public class HTML {
    public static void main(String[] args) {
        String urlIT = "https://itlearn.ru";
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/Lab10/Ex4/output.txt"))) {
            Document doc = Jsoup.connect(urlIT).get();
            Elements links = doc.select("a[href]");
            for (Element link : links) {
                String title = link.attr("abs:href");
                writer.write(title);
                writer.newLine();
            }

            System.out.println("Файл создан");
        } catch (IOException e) {
            e.printStackTrace();
        }

        String urlNews = "http://fat.urf.ru/index.html";
        Document doc = TestURL(urlNews);
    }

    private static Document TestURL(String urlNews) {
        for(int attempts = 1; attempts <= 5; attempts++) {
            try {
                Document doc = Jsoup.connect(urlNews)
                        .timeout(10000)
                        .get();
                return doc;

            } catch (SocketTimeoutException e) {
                System.err.println("Превышено время ожидания");
            } catch (IOException e) {
                // Ошибки сети, DNS, либо HTTP-ошибки, если не указано ignoreHttpErrors
                System.err.println("Ошибка сети или сервера - " + e.getMessage());
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
