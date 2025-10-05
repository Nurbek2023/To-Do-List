import entity.Task;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean isRunning = true;

        loadTasksFromFile();
        while (isRunning ){
            showMenu();
            System.out.println("\nClick number: ");
            int request = scanner.nextInt();
            scanner.nextLine();

            switch (request){
                case 1 :
                    System.out.print("Enter task title : ");
                    String title = scanner.nextLine();
                    Task newTask = new Task( title);
                    tasks.add(newTask);
                    reindexTasks();
                    saveTasksToFile();


                    break;
                case 2:
                    //Show all tasks
                    if (tasks.isEmpty()){
                        System.out.println("There are not any task. ");
                    }else{
                        for (Task task : tasks){
                            System.out.println(task);
                        }
                    }

                    break;
                case 3:
                    //Mark the task as Done.
                    System.out.println("Enter the task number. ");
                    int doneId = scanner.nextInt();

                    if(0 < doneId && doneId <= tasks.size()){
                        tasks.get(doneId - 1).markAsDone();
                        saveTasksToFile();
                        System.out.println("Task marked as Done. ");
                    }else{
                        System.out.println("Invalid Number.");
                    }
                    break;
                //Delete task case
                case 4:
                    System.out.println("Enter the task number to delete. ");
                    int deleteId = scanner.nextInt();
                    if(0 < deleteId && deleteId <= tasks.size()){
                        tasks.remove(deleteId - 1);

                        reindexTasks();
                        saveTasksToFile();

                        System.out.println("The task was deleted successfully. ");
                    }else {
                        System.out.println("Invalid task number.");
                    }
                    break;
                case 5:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid input try again. ");
            }
        }
        scanner.close();
    }

    public static void showMenu(){
        System.out.println("\n======= TO DO LIST MENU =======");
        System.out.println("1. Add Task : ");
        System.out.println("2. Show Tasks : ");
        System.out.println("3. Mark Task As Done : ");
        System.out.println("4. Delete Task : ");
        System.out.println("5. Exit.");
    }

    public static void reindexTasks(){
        for(int i = 0; i < tasks.size(); i++){
            tasks.get(i).setId(i + 1);
        }
    }

    public static void saveTasksToFile(){
        try(FileWriter writer = new FileWriter("tasks.txt")){
            for(Task task : tasks){
                writer.write(task.getId() + "|" + task.getTitle() + "|" + task.isDone() + "\n");
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void loadTasksFromFile(){
        tasks.clear();
        try(BufferedReader reader =  new BufferedReader(new FileReader("tasks.txt"))){
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String title =  parts[1];
                boolean done = Boolean.parseBoolean(parts[2]);

                Task task = new Task(title);
                task.setId(id);
                if(done){
                    task.markAsDone();
                }

                tasks.add(task);
            }
        }catch (IOException e){
            System.out.println("No saved task.");
        }
    }
}