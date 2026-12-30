import javax.lang.model.SourceVersion;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Scanner;

// Macht aus dem Template ein neues Plugin und löscht sich danach selbst:
// java Setup.java
public class Setup {

    private static final Path SOURCES = Path.of("src/main/java/net/heapdumb");

    // Farbverlauf vom Titel im Chat, vom ersten bis zum letzten Buchstaben
    private static final int[] FROM = {0xFF, 0x6A, 0x45};
    private static final int[] TO = {0xFF, 0xC8, 0x3D};

    public static void main(String[] args) throws IOException {

        if (!Files.exists(SOURCES.resolve("template/Template.java"))) {
            System.err.println("Starte das Setup im Ordner vom Template. Oder ist es hier schon gelaufen?");
            System.exit(1);
        }

        Scanner scanner = new Scanner(System.in);
        String name = args.length > 0 ? args[0] : ask(scanner, "Name vom Plugin, z. B. PactSMP: ");
        String description = args.length > 1 ? args[1] : ask(scanner, "Was macht es? Ein Satz auf Englisch: ");
        String id = name.toLowerCase();

        if (!name.matches("[A-Z][A-Za-z0-9]+") || id.equals("template") || !SourceVersion.isName("net.heapdumb." + id)) {
            System.err.println("Der Name muss groß anfangen und darf nur aus Buchstaben und Zahlen bestehen. Java-Wörter wie Class gehen nicht.");
            System.exit(1);
        }

        Path sources = SOURCES.resolve(id);
        Files.move(SOURCES.resolve("template"), sources);
        Files.move(sources.resolve("Template.java"), sources.resolve(name + ".java"));

        replaceAll(Path.of("src"), name, id);
        replaceAll(Path.of("pom.xml"), name, id);

        replace(sources.resolve("core/text/Messages.java"), "§x§F§F§6§A§4§5§l" + name, gradient(name));
        replace(Path.of("src/main/resources/plugin.yml"), "'Beschreibung'", "'" + description.replace("'", "''") + "'");

        Files.writeString(Path.of("README.md"), """
                # %s

                %s

                ## Build

                ```bash
                mvn
                ```

                The plugin is then in `target/%s-0.1.0.jar`.
                """.formatted(name, description, id));
        Files.deleteIfExists(Path.of("Setup.java"));

        System.out.println("Fertig! " + name + " liegt in " + sources);
    }

    private static String ask(Scanner scanner, String question) {
        System.out.print(question);
        return scanner.nextLine().trim();
    }

    private static void replaceAll(Path start, String name, String id) throws IOException {
        Files.walkFileTree(start, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attributes) throws IOException {
                if (file.toString().matches(".*\\.(java|yml|xml)")) {
                    replace(file, "Template", name);
                    replace(file, "template", id);
                }
                return FileVisitResult.CONTINUE;
            }
        });
    }

    private static void replace(Path file, String from, String to) throws IOException {
        Files.writeString(file, Files.readString(file).replace(from, to));
    }

    // Jeder Buchstabe bekommt seine eigene Farbe
    private static String gradient(String text) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            double share = (double) i / (text.length() - 1);
            result.append("§x");

            for (int c = 0; c < 3; c++) {
                String hex = "%02X".formatted(Math.round(FROM[c] + (TO[c] - FROM[c]) * share));
                result.append('§').append(hex.charAt(0)).append('§').append(hex.charAt(1));
            }

            result.append("§l").append(text.charAt(i));
        }

        return result.toString();
    }
}
