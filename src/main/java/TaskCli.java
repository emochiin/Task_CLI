import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

public class TaskCli {
    private static final List<Task> taskList = TaskRepository.loadAll();

    private static void saveTasks(){
        TaskRepository.saveAll(taskList);
    }

    private static Task findById(int id){
        if(taskList.isEmpty()) throw new RuntimeException("Es gibt keine Tasks");
        return taskList.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Diese Task existiert nicht"));
    }

    public static void add(String description){
        int id = taskList.stream().mapToInt(Task::getId).max().orElse(0) +1;
        Task newTask = new Task(id, description);
        taskList.add(newTask);
        saveTasks();
    }

    public static void update(int id, String description){
        Task toBeUpdated = findById(id);
        toBeUpdated.setDescription(description);
        toBeUpdated.setUpdatedAt();
        saveTasks();
    }
    public static void delete(int id){
        taskList.remove(findById(id));
        saveTasks();
    }

    public static void markInProgress(int id){
        Task progressToBeChanged = findById(id);
        progressToBeChanged.setStatus(Status.IN_PROGRESS);
        progressToBeChanged.setUpdatedAt();
        saveTasks();
    }
    public static void markDone(int id){
        Task progressToBeChanged = findById(id);
        progressToBeChanged.setStatus(Status.DONE);
        progressToBeChanged.setUpdatedAt();
        saveTasks();
    }

    public static void list(){
        for(Task task: taskList){
            System.out.println(task);
        }
    }
    public static void list(Status filter){
        taskList.stream().filter(task -> task.getStatus().equals(filter))
                .forEach(System.out::println);
    }
}
