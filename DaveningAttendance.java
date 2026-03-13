import java.util.Scanner;

public class DaveningAttendance {
    static String[] names = {"Yehuda", "shmuel", "donnie", "rabbi hametz", "mr witztum"};
    static Boolean[] presences = new Boolean[names.length];
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        for(int i = 0; i < presences.length; i++){
            presences[i] = false;
        }
        System.out.println("INSTRUCTIONS: WRITE THE NAME OF A PERSON TO MARK THEM PRESENT (case sensitive)");
        printListOfNames();
        while(true)
        {
            inputName();
        }
    }
    static void printListOfNames()
    {
        for(int i = 0; i < names.length; i++){
            System.out.println(names[i] + " is here? " + String.valueOf(presences[i]));
        }
    }
    static void inputName()
    {
        String name = scanner.nextLine();
        for(int i = 0; i < names.length; i++)
        {
            if(names[i].equals(name))
            {
                presences[i] = true;
            }
        }
        printListOfNames();
    }
}
