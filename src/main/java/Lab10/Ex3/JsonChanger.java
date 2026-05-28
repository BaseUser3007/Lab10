package Lab10.Ex3;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Iterator;
import java.util.Scanner;

public class JsonChanger {
    static Scanner in = new Scanner(System.in);
    static JSONParser parser = new JSONParser();

    public static void main(String[] args) {
        try {
            Object obj = parser.parse(
                    new FileReader("src/main/java/Lab10/Ex3/MyJSON.json"));
            JSONObject jsonObject = (JSONObject) obj;
            JSONArray tasksArray = (JSONArray) jsonObject.get("tasks");

            FindTask(tasksArray);
            AddTask(tasksArray);
            SaveJson(jsonObject);
            DeleteTask(tasksArray);
            SaveJson(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void DeleteTask(JSONArray tasksArray) {
        System.out.println("Удаление задачи");
        System.out.print("Введи имя: ");
        String deleted = in.nextLine();

        Iterator iterator = tasksArray.iterator();
        while (iterator.hasNext()) {
            JSONObject task = (JSONObject) iterator.next();
            if (deleted.equals(task.get("title"))) {
                iterator.remove();
                System.out.println("Задача удалена.");
                return;
            }
        }
        System.out.println("Задача не найдена.");
    }

    private static void AddTask(JSONArray tasksArray) {
        System.out.println("Добавление задачи");

        System.out.print("Имя: ");
        String title = in.nextLine();

        System.out.print("Издатель: ");
        String publisher = in.nextLine();

        System.out.print("ИД: ");
        String id = in.nextLine();

        JSONObject newTask = new JSONObject();
        newTask.put("title", title);
        newTask.put("publisher", publisher);
        newTask.put("id", id);
        tasksArray.add(newTask);
    }

    private static void FindTask(JSONArray tasksArray) {
        System.out.println("Поиск задачи");
        System.out.print("Введи издателя: ");
        String finded = in.nextLine();

        tasksArray.stream()
                .filter(task -> task instanceof JSONObject)
                .filter(task -> finded.equals(((JSONObject) task).get("publisher")))
                .forEach(task -> {
                    System.out.println("\nТекущий элемент: task");
                    System.out.println("Задача: " + ((JSONObject) task).get("title"));
                    System.out.println("Издатель: " + ((JSONObject) task).get("publisher"));
                    System.out.println("ИД: " + ((JSONObject) task).get("id"));
                });
    }

    private static void SaveJson(JSONObject jsonObject) {
        try (FileWriter file = new FileWriter("src/main/java/Lab10/Ex3/MyJSON.json")) {
            file.write(jsonObject.toJSONString());
            file.flush();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

}
