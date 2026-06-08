import java.util.Arrays;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No Arguments..");
            return;
        }
        try {
            switch (args[0]) {
                case "add" -> TaskCli.add(String.join(" ", Arrays.copyOfRange(args, 1, args.length)));
                case "update" -> TaskCli.update(Integer.parseInt(args[1]), String.join(" ", Arrays.copyOfRange(args, 2, args.length)));
                case "delete" -> TaskCli.delete(Integer.parseInt(args[1]));
                case "mark-in-progress" -> TaskCli.markInProgress(Integer.parseInt(args[1]));
                case "mark-done" -> TaskCli.markDone(Integer.parseInt(args[1]));
                case "list" -> {
                    if (args.length > 1) TaskCli.list(Status.parseStringToStatusEnum(args[1]));
                    else TaskCli.list();
                }
                case "help" -> System.out.println("""
                            Verfügbare Befehle:
                            add <beschreibung>         - Task hinzufügen
                            update <id> <beschreibung> - Task aktualisieren
                            delete <id>                - Task löschen
                            mark-in-progress <id>      - Task in Bearbeitung setzen
                            mark-done <id>             - Task abschließen
                            list                       - Alle Tasks anzeigen
                            list todo                  - Nur offene Tasks
                            list in-progress           - Nur Tasks in Bearbeitung
                            list done                  - Nur erledigte Tasks
                            """);
                case null, default -> System.out.println("Unbekannter Befehl: " + args[0]);
            }
        }catch (NumberFormatException e) {
            System.out.println("Ungültige ID: " + args[1]);
        } catch (NoSuchElementException e) {
            System.out.println("Task nicht gefunden");
        }
    }
}
