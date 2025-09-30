import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec;

        ArrayList<Product> products = new ArrayList<>();

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                String fileName = selectedFile.getName().toLowerCase();
                String fileType = fileName.substring(fileName.lastIndexOf('.') + 1);

                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                switch (fileType) {
                    case "csv" -> {
                        while (reader.ready()) {
                            rec = reader.readLine();
                            String[] fields = rec.split(",");
                            if (fields.length == 4) {
                                String name = fields[0].trim();
                                String description = fields[1].trim();
                                String ID = fields[2].trim();
                                double cost = Double.parseDouble(fields[3].trim());
                                products.add(new Product(name, description, ID, cost));
                            }
                        }
                    }

                    case "json" -> {
                        while (reader.ready()) {
                            rec = reader.readLine().trim();
                            // Example: {"name":"Widget","description":"A useful tool","ID":"123456","cost":19.99}
                            rec = rec.replace("{", "")
                                    .replace("}", "")
                                    .replace("\"", "");
                            String[] fields = rec.split(",");
                            String name = "", description = "", ID = "";
                            double cost = 0.0;
                            for (String f : fields) {
                                String[] kv = f.split(":");
                                String key = kv[0].trim();
                                String value = kv[1].trim();
                                switch (key) {
                                    case "name" -> name = value;
                                    case "description" -> description = value;
                                    case "ID" -> ID = value;
                                    case "cost" -> cost = Double.parseDouble(value);
                                }
                            }
                            products.add(new Product(name, description, ID, cost));
                        }
                    }

                    case "xml" -> {
                        while (reader.ready()) {
                            rec = reader.readLine().trim();
                            if (rec.startsWith("<Product>")) {
                                String name = getTagValue(rec, "name");
                                String description = getTagValue(rec, "description");
                                String ID = getTagValue(rec, "ID");
                                double cost = Double.parseDouble(getTagValue(rec, "cost"));
                                products.add(new Product(name, description, ID, cost));
                            }
                        }
                    }

                    default -> System.out.println("Unsupported file type: " + fileType);
                }

                reader.close();

                // Print table of Products
                System.out.printf("%-10s %-20s %-30s %-10s\n",
                        "ID", "Name", "Description", "Cost");
                System.out.println("--------------------------------------------------------------------------");
                for (Product p : products) {
                    System.out.printf("%-10s %-20s %-30s %-10.2f\n",
                            p.ID, p.name, p.description, p.cost);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!!!");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Helper to extract XML tag values
    private static String getTagValue(String line, String tag) {
        String open = "<" + tag + ">";
        String close = "</" + tag + ">";
        int start = line.indexOf(open) + open.length();
        int end = line.indexOf(close);
        if (start >= 0 && end > start) {
            return line.substring(start, end);
        }
        return "";
    }
}