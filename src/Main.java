import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Todo> allTasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.println("Welcome the todo  app");
            System.out.println("What would you like to do?");
            System.out.println("1. Add Task");
            System.out.println("2. View Task");
            System.out.println("3. Edit Task");
            System.out.println("4. Remove Task");
            System.out.println("5. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            //switch statement
            switch (choice) {

                case 1:
                    System.out.println("Enter task description:");
                    String taskName = scanner.nextLine();
                    Todo newTask = new Todo(taskName);
                    allTasks.add(newTask);
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    System.out.println("View Task");
                    if (!allTasks.isEmpty()) {
                        int index = 1;
                        for (Todo task : allTasks) {
                            System.out.println(index + ". " + task);
                            index++;
                        }
                    } else {
                        System.out.println("No tasks yet!");
                    }
                    break;

                case 3:
                    System.out.println("Edit task");
                    System.out.println("your current tasks are: " + allTasks);
                    System.out.println("Which task number would you like to edit");
                    String edit = scanner.nextLine();
                    for (int i = 0; i < allTasks.size(); i++) {
                        allTasks.get(i);
                    }


                    break;

                case 4:
                    System.out.println("Remove Task");
                    break;

                case 5:
                    System.out.println("Exit");
                    break;
            }
        }
    }
}
