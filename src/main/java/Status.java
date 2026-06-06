
public enum Status {
    TODO, IN_PROGRESS, DONE;

    @Override
    public String toString() {
        return switch (this) {
            case TODO -> "todo";
            case IN_PROGRESS -> "in-progress";
            case DONE -> "done";
        };
    }
    
    public static Status parseStringToStatusEnum(String string){
        String trimmed = string.trim();
        return switch (trimmed) {
            case "todo" -> Status.TODO;
            case "in-progress" -> Status.IN_PROGRESS;
            case "done" -> Status.DONE;
            default -> throw new IllegalStateException("Unexpected value: " + trimmed);
        };
    }
}
