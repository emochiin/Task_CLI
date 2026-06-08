
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;

public class TaskRepository {
    private static final Path dateiPfad = Path.of(System.getProperty("user.home") + "/tasks.json");

    public static List<Task> loadAll() {

        try {
            if (!Files.exists(dateiPfad)) return new LinkedList<>();
            List<Task> taskList = new LinkedList<>();

            String inhalt = Files.readString(dateiPfad);
            inhalt = inhalt.trim();

            if (inhalt.equals("[]") || inhalt.isBlank()) return new LinkedList<>();
            int end = inhalt.indexOf("]");
            inhalt = inhalt.substring(1, end);

            String[] tasks = inhalt.split("},\\{");

            for (String s : tasks) {
                String task = s;
                if (!task.startsWith("{")) task = "{" + task;
                if (!task.endsWith("}")) task = task + "}";
                taskList.add(JsonParser.parseJSONStringToTask(task));
            }
            return taskList;
        } catch (IOException e) {
            System.out.println("Datei konnte nicht gelesen werden");
            return new LinkedList<>();
        }
    }

    public static void saveAll(List<Task> tasks) {
        try {
            if (tasks.isEmpty()) {
                Files.writeString(dateiPfad, "[]");
                return;
            }
            StringBuilder sb = new StringBuilder();

            sb.append("[");
            for (Task task : tasks) {
                sb.append(JsonParser.parseTaskToJSONString(task));
                sb.append(",");
            }
            String allTasks = sb.toString();
            int lastComma = allTasks.lastIndexOf(",");
            allTasks = allTasks.substring(0, lastComma) + "]";

            Files.writeString(dateiPfad, allTasks);
        } catch (IOException e) {
            System.out.println("Datei konnte nicht verarbeitet werden");
        }
    }
}
