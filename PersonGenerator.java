import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator {
    public static void main(String[] args) {
        ArrayList<Person> folks = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        // Ask what format we’ll save in
        String typeChoice = SafeInput.getChoice(in,
                "Choose file type to save (CSV/JSON/XML): ",
                new String[]{"CSV", "JSON", "XML"});

        // Pick correct file extension
        String extension = switch (typeChoice.toUpperCase()) {
            case "CSV" -> ".csv";
            case "JSON" -> ".json";
            case "XML" -> ".xml";
            default -> ".txt"; // fallback
        };

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\personData" + extension);

        boolean done = false;

        do {
            String ID = SafeInput.getNonZeroLenString(in,"Enter the ID [6 digits]: ");
            String firstName = SafeInput.getNonZeroLenString(in,"Enter the first name: ");
            String lastName = SafeInput.getNonZeroLenString(in,"Enter the last name: ");
            String title = SafeInput.getNonZeroLenString(in,"Enter the title [Mr., Mrs., Ms., Dr., etc.]: ");
            int YOB = SafeInput.getRangedInt(in, "Enter the year of birth: ",1940, 2010);

            // Create a Person object and add to ArrayList
            folks.add(new Person(firstName, lastName, ID, title, YOB));

            done = SafeInput.getYNConfirm(in, "Are you done? [Y/N]: ");
        } while(!done);

        // Save data to chosen format
        try (BufferedWriter writer = Files.newBufferedWriter(file, CREATE)) {
            for(Person p : folks) {
                switch(typeChoice.toUpperCase()) {
                    case "CSV" -> writer.write(p.toCSV());
                    case "JSON" -> writer.write(p.toJSON());
                    case "XML" -> writer.write(p.toXML());
                }
                writer.newLine();
            }
            System.out.println("Data file written to: " + file);
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
