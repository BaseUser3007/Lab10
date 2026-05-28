package Lab10.Ex2;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.Scanner;

import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

public class ChangeXMLFile {
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            // Парсинг файла
            File inputFile = new File("src/main/java/Lab10/Ex2/MyXML.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(inputFile);
            doc.getDocumentElement().normalize();
            RemoveEmptyTextNodes(doc.getDocumentElement());

            AddNewTask(doc);
            FindTask(doc);
            DeleteTask(doc);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void DeleteTask(Document doc) {
        System.out.println("Удаление задачи");
        System.out.print("Введи имя: ");
        String deleted = in.nextLine();

        NodeList nodeList = doc.getElementsByTagName("task");
        for (int i = 0; i < nodeList.getLength(); i++) {
            Element element = (Element) nodeList.item(i);
            String name = element.getElementsByTagName("title")
                    .item(0).getTextContent();

            if(name.equals(deleted)){
                Node parent = element.getParentNode();
                parent.removeChild(element);
                SaveXML(doc);
                System.out.println("Элемент удален");
                return;
            }
        }
        System.out.println("Элемент не найден");
    }

    private static void FindTask(Document doc) {
        System.out.println("Поиск задачи");
        System.out.print("Введи издателя или ид: ");
        String finded = in.nextLine();

        NodeList nodeList = doc.getElementsByTagName("task");
        for (int i = 0; i < nodeList.getLength(); i++) {
            Element element = (Element) nodeList.item(i);
            String publisher = element.getElementsByTagName("publisher")
                    .item(0).getTextContent();
            String id = element.getElementsByTagName("id")
                    .item(0).getTextContent();

            if(publisher.equals(finded) || id.equals(finded)){
                String name = element.getElementsByTagName("title")
                        .item(0).getTextContent();
                System.out.println("Имя: " + name);
                System.out.println("Издатель: " + publisher);
                System.out.println("ИД: " + id);
                System.out.println();
            }
        }
    }

    public static void AddNewTask(Document doc) {
        System.out.println("Добавление задачи");

        System.out.print("Имя: ");
        String title = in.nextLine();

        System.out.print("Издатель: ");
        String publisher = in.nextLine();

        System.out.print("ИД: ");
        String id = in.nextLine();

        Element rootElement = doc.getDocumentElement();

        Element task = doc.createElement("task");
        rootElement.appendChild(task);

        Element elemTitle = doc.createElement("title");
        elemTitle.appendChild(doc.createTextNode(title));
        task.appendChild(elemTitle);

        Element elemPublisher = doc.createElement("publisher");
        elemPublisher.appendChild(doc.createTextNode(publisher));
        task.appendChild(elemPublisher);

        Element elemId = doc.createElement("id");
        elemId.appendChild(doc.createTextNode(id));
        task.appendChild(elemId);

        SaveXML(doc);

        System.out.println("Задача добавлена");
    }

    public static void SaveXML(Document doc){
        try{
            doc.setXmlStandalone(true);
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(
                    new File("src/main/java/Lab10/Ex2/MyXML.xml"));
            transformer.transform(source, result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Метод для отчистки лишних пробелов OutputKeys.INDENT
    private static void RemoveEmptyTextNodes(Element element) {
        org.w3c.dom.NodeList nodeList = element.getChildNodes();
        for (int i = nodeList.getLength() - 1; i >= 0; i--) {
            org.w3c.dom.Node node = nodeList.item(i);
            if (node.getNodeType() == org.w3c.dom.Node.TEXT_NODE && node.getNodeValue().trim().isEmpty()) {
                element.removeChild(node);
            } else if (node.getNodeType() == org.w3c.dom.Node.ELEMENT_NODE) {
                RemoveEmptyTextNodes((Element) node);
            }
        }
    }
}
