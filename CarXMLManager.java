package application;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CarXMLManager {

    public static class Car {
        public final String make;
        public final String model;
        public final int capacity;
        public Car(String make, String model, int capacity) {
            this.make = make;
            this.model = model;
            this.capacity = capacity;
        }
        public String display() { // e.g. "Toyota Hilux 2.8 GD-6 Raider (80L)"
            return make + " " + model + " (" + capacity + "L)";
        }
    }

    private static final String ROOT = "Cars";
    private static final String NODE_CAR = "Car";
    private static final String NODE_MAKE = "Make";
    private static final String NODE_MODEL = "Model";
    private static final String NODE_CAPACITY = "FuelTankCapacityLitres";

    public static void ensureXml(File file) throws Exception {
        if (file.exists()) return;
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.newDocument();
        Element root = doc.createElement(ROOT);
        doc.appendChild(root);
        save(doc, file);
    }

    public static List<Car> readAll(File file) throws Exception {
        ensureXml(file);
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(file);
        doc.getDocumentElement().normalize();

        List<Car> cars = new ArrayList<>();
        NodeList nl = doc.getElementsByTagName(NODE_CAR);
        for (int i = 0; i < nl.getLength(); i++) {
            Node n = nl.item(i);
            if (n.getNodeType() != Node.ELEMENT_NODE) continue;
            Element e = (Element) n;

            String make = text(e, NODE_MAKE);
            String model = text(e, NODE_MODEL);
            String capStr = text(e, NODE_CAPACITY);
            int capacity = safeInt(capStr, 0);

            if (make != null && model != null && capacity > 0) {
                cars.add(new Car(make.trim(), model.trim(), capacity));
            }
        }
        return cars;
    }

    public static void append(File file, String make, String model, int capacity) throws Exception {
        ensureXml(file);
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(file);

        Element root = doc.getDocumentElement();
        Element car = doc.createElement(NODE_CAR);

        Element eMake = doc.createElement(NODE_MAKE);
        eMake.appendChild(doc.createTextNode(make));

        Element eModel = doc.createElement(NODE_MODEL);
        eModel.appendChild(doc.createTextNode(model));

        Element eCap = doc.createElement(NODE_CAPACITY);
        eCap.appendChild(doc.createTextNode(String.valueOf(capacity)));

        car.appendChild(eMake);
        car.appendChild(eModel);
        car.appendChild(eCap);
        root.appendChild(car);

        save(doc, file);
    }

    private static String text(Element e, String tag) {
        NodeList nl = e.getElementsByTagName(tag);
        if (nl.getLength() == 0) return null;
        Node n = nl.item(0);
        return n.getTextContent();
    }

    private static int safeInt(String s, int def) {
        try { return Integer.parseInt(s.trim()); } catch (Exception ex) { return def; }
    }

    private static void save(Document doc, File file) throws TransformerException {
        Transformer t = TransformerFactory.newInstance().newTransformer();
        t.setOutputProperty(OutputKeys.INDENT, "yes");
        t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        t.transform(new DOMSource(doc), new StreamResult(file));
    }
}
