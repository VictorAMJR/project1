import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    Scanner myObj = new Scanner(System.in);
    public List<String> toDo = new ArrayList<>();
    public void main(String[] args){
        System.out.println("0-Add task\n1-Delete task\n2-Edit task\n3-List all tasks\n4-Exit");
        int choice = myObj.nextInt();
        myObj.nextLine();
        while(true){
            if (choice == 0){
                add();
            } else if (choice == 1){
                delete();
            }else if (choice == 2){
                edit();
            } else if (choice == 3){
                listAll();
            } else if (choice == 4){
                System.out.println("Bye!");
                break;
            }
            System.out.println("0-Add task\n1-Delete task\n2-Edit task\n3-List all tasks\n4-Exit");
            choice = myObj.nextInt();
            myObj.nextLine();
        }

    }

    void add(){
        System.out.println("Enter the task you want to add:");
        String task = myObj.nextLine();
        toDo.add(task);
    }

    void delete(){
        System.out.println("Enter the task you want to delete:");
        String task = myObj.nextLine();
        if (!toDo.contains(task)){
            System.out.println("Task not found");
        } else {
            toDo.remove(task);
        }
    }

    void edit(){
        System.out.println("Enter the task you want to edit:");
        String task1 = myObj.nextLine();
        System.out.println("Enter what you want it to say:");
        String task2 = myObj.nextLine();
        int index = toDo.indexOf(task1);
        toDo.remove(index);
        toDo.add(index, task2);

    }



    void listAll(){
        for (int i = 0; i < toDo.size(); i++) {
            System.out.println(i+1 + ". " + toDo.get(i));
        }

    }
}