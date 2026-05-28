package Lab10.Ex5;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelParser {

    static void main(String[] args) throws IOException{
        // Открываем файл Excel для чтения
        String filePath = "src/main/java/Lab10/Ex5/example.xlsx";
        String sheetName = "Товар";

        try (FileInputStream inputStream = new FileInputStream(new File(filePath));
             Workbook book = new XSSFWorkbook(inputStream)) {

            Sheet sheet = book.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Лист с названием '" +
                        sheetName + "' не найден в файле");
            }

            for (Row row : sheet) {
                for (Cell cell : row) {
                    System.out.print(cell.toString() + "\t");
                }
                System.out.println();
            }

        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден по пути: " + filePath);
            System.err.println("Пожалуйста, убедитесь, что файл создан " +
                    "и лежит в правильной директории.");
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода или файл поврежден " +
                    "(неверный формат Excel): " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}
