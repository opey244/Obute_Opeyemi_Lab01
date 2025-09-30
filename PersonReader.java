import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec;

        ArrayList<Person> people = new ArrayList<>(); // object representation

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                String fileName = selectedFile.getName().toLowerCase();
                String fileType = fileName.substring(fileName.lastIndexOf('.') + 1); // csv, json, xml

                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                switch (fileType) {
                    case "csv" -> {
                        while (reader.ready()) {
                            rec = reader.readLine();
                            String[] fields = rec.split(",");
                            if (fields.length == 5) {
                                String ID = fields[0].trim();
                                String firstName = fields[1].trim();
                                String lastName = fields[2].trim();
                                String title = fields[3].trim();
                                int YOB = Integer.parseInt(fields[4].trim());
                                people.add(new Person(firstName, lastName, ID, title, YOB));
                            }
                        }
                    }

                    case "json" -> {
                        while (reader.ready()) {
                            rec = reader.readLine().trim();
                            // Example: {"ID":"123456","firstName":"John","lastName":"Doe","title":"Mr.","YOB":1985}
                            rec = rec.replace("{", "")
                                    .replace("}", "")
                                    .replace("\"", "");
                            String[] fields = rec.split(",");
                            String ID = "", firstName = "", lastName = "", title = "";
                            int YOB = 0;
                            for (String f : fields) {
                                String[] kv = f.split(":");
                                String key = kv[0].trim();
                                String value = kv[1].trim();
                                switch (key) {
                                    case "ID" -> ID = value;
                                    case "firstName" -> firstName = value;
                                    case "lastName" -> lastName = value;
                                    case "title" -> title = value;
                                    case "YOB" -> YOB = Integer.parseInt(value);
                                }
                            }
                            people.add(new Person(firstName, lastName, ID, title, YOB));
                        }
                    }

                    case "xml" -> {
                        // Each person assumed to be one line: <Person><ID>123456</ID><firstName>John</firstName>...</Person>
                        while (reader.ready()) {
                            rec = reader.readLine().trim();
                            if (rec.startsWith("<Person>")) {
                                String ID = getTagValue(rec, "ID");
                                String firstName = getTagValue(rec, "firstName");
                                String lastName = getTagValue(rec, "lastName");
                                String title = getTagValue(rec, "title");
                                int YOB = Integer.parseInt(getTagValue(rec, "YOB"));
                                people.add(new Person(firstName, lastName, ID, title, YOB));
                            }
                        }
                    }

                    default -> System.out.println("Unsupported file type: " + fileType);
                }

                reader.close();

                // Now print people in a nice format
                System.out.printf("%-10s %-15s %-15s %-10s %-5s\n",
                        "ID", "FirstName", "LastName", "Title", "YOB");
                System.out.println("----------------------------------------------------------");
                for (Person p : people) {
                    System.out.printf("%-10s %-15s %-15s %-10s %-5d\n",
                            p.ID, p.firstName, p.lastName, p.title, p.YOB);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!!!");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Helper method to extract XML tag values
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
