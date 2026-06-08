import java.time.LocalDateTime;


public class JsonParser {

    public static String parseTaskToJSONString(Task task) {
        int id = task.getId();
        String description = task.getDescription();
        Status status = task.getStatus();
        LocalDateTime createdAt = task.getCreatedAt();
        LocalDateTime updatedAt = task.getUpdatedAt();
        String updatedAtValue = updatedAt != null ? "\"" + updatedAt + "\"" : "null";

        return "{\"id\":" + id + "," +
                "\"description\":" + "\"" + description + "\"," +
                "\"status\":" + "\"" + status + "\"," +
                "\"createdAt\":" + "\"" + createdAt + "\"," +
                "\"updatedAt\":" + updatedAtValue + "}";

    }

    public static Task parseJSONStringToTask(String jsonString) {
        String trimmed = jsonString.trim();
        int start = trimmed.indexOf("{");
        int end = trimmed.lastIndexOf("}");

        if (start != -1 && end != -1 && start < end) {
            String innerJson = trimmed.substring(start + 1, end);
            int id = extractIntegerValue(innerJson, "id");
            String description = extractStringValue(innerJson, "description");
            Status status = Status.parseStringToStatusEnum(extractStringValue(innerJson, "status"));
            LocalDateTime createdAt = LocalDateTime.parse(extractStringValue(innerJson, "createdAt"));
            String updatedAtString = extractNullableStringValue(innerJson, "updatedAt");
            LocalDateTime updatedAt = updatedAtString.equals("null") ? null : LocalDateTime.parse(updatedAtString);
            return new Task(id, description, status, createdAt, updatedAt);
        }
        throw new IllegalArgumentException("JSONstring falsch aufgebaut");
    }

    public static String extractStringValue(String jsonString, String key) {
        int keyPos = jsonString.indexOf("\"" + key + "\":");
        int valueStart = jsonString.indexOf("\"", keyPos + key.length() + 3) + 1;
        int valueEnd = jsonString.indexOf("\"", valueStart);
        return jsonString.substring(valueStart, valueEnd);
    }

    public static int extractIntegerValue(String jsonString, String key) {
        int keyPos = jsonString.indexOf("\"" + key + "\":");
        int valueStart = jsonString.indexOf(":", keyPos + key.length()) + 1;
        int commaPos = jsonString.indexOf(",", valueStart);
        int valueEnd = commaPos != -1 ? commaPos : jsonString.length();
        return Integer.parseInt(jsonString.substring(valueStart, valueEnd).trim());
    }

    public static String extractNullableStringValue(String jsonString, String key) {
        int keyPos = jsonString.indexOf("\"" + key + "\":");
        int afterColon = keyPos + key.length() + 3;
        String rest = jsonString.substring(afterColon).trim();
        if (rest.startsWith("null")) return "null";
        return extractStringValue(jsonString, key);
    }

}

