import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class Todo {


    private String taskDescription;
    private Status taskStatus;
    private LocalDateTime dateCreated;

    enum Status {
        COMPLETED,
        NOT_COMPLETED
    }

    public Todo(String taskDescription) {
        this.taskDescription = taskDescription;
        this.taskStatus = Status.NOT_COMPLETED;
        this.dateCreated = LocalDateTime.now();
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public Status getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(Status taskStatus) {
        this.taskStatus = taskStatus;
    }

    @Override
    public String toString() {
        return "Task: " + getTaskDescription() + "\nStatus: " + getTaskStatus() + "\nCreated: " + getDateCreated();
    }
}
