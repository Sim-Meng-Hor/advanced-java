package CollectionFrameWork;

import javax.crypto.spec.PSource;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentApplication {
    private static ArrayList<String> names = new ArrayList<>();
    private static void thumbnail(){
        System.out.println("""
                ============| Student's name Management |============
                1. Insert New Student's Name
                2. Update Student's Name
                3. Delete Student's Name
                4. Search Student's Name
                5. List Student's Name
                0. Exit
                """);
    }
    public static int chooseOption(){
        System.out.print("[+] Insert Option :");
        return new Scanner(System.in).nextInt();
    }
    public static void insertStudentName(){
        System.out.print("[+] Insert Student's Name :");
        String name = new Scanner(System.in).nextLine();
        names.add(name);
        System.out.println("[+] Insert Name Successfully!");
    }
    public static void listStudentName(){
        System.out.println("--------------");
        if (names.size()==0){
            System.out.println("[+] No Student Names Found!!".toUpperCase());
            return;
        }
        for(String name : names){
            System.out.print(names.indexOf(name) + ".");
            System.out.println(name);
        }
    }
    public static void PressEnter(){
        System.out.print("Press Enter to Continue...");
        new Scanner(System.in).nextLine();
    }
    public static void deleteStudentName(){
        System.out.print("[+] Insert Student's Name to Delete:");
        String name = new Scanner(System.in).nextLine();
        boolean isDeleted = names.remove(name); //remove by object
        if (isDeleted){
            System.out.println("[+] Delete Name Successfully!");
            return;
        }
        System.out.println("[!] Student's Name is Not Found!!");
    }
    public static void searchStudentName(){
        System.out.println("--------------");
        if (names.size()==0){
            System.out.println("[+] No Student Names Found!!".toUpperCase());
            return;
        }
        System.out.println("[!] Insert Name to Search:");
        String name = new Scanner(System.in).nextLine();
        boolean isFound = false;
        for (String n: names){
            if (n.equalsIgnoreCase(name) || n.toLowerCase()
            .startsWith(name.toLowerCase())){
                System.out.println("--->" + n);
                isFound = true;
            }
        }
        if (!isFound){
            System.out.println("[!] Student Name Not Found!!");
        }
    }
    public static void updateStudentName(){
        System.out.print("[+] Insert Old Student's Name :");
        String oldName = new Scanner(System.in).nextLine();
        for (String name : names){
            if (oldName.equals(name)){
                System.out.println("[+] Insert New Student's Name :");
                String newName = new Scanner(System.in).nextLine();
                //find the index of old name
                int oldNameIndex = names.indexOf(oldName);
                names.set(oldNameIndex, newName);
                System.out.println("[+] Update Student's Name Successfully!");
                return;
            }
        }
        System.out.println("[!] Student Name Does Not Found!!");
    }
    public static void main(String[] args) {
        while (true){
            thumbnail();
            int op = chooseOption();
            switch (op){
                case 0 -> {
                    System.out.println("[!] System Exit...");
                    System.exit(0);
                }
                case 1 -> {
                    // Insert Student's Name
                    insertStudentName();
                    PressEnter();
                }
                case 2 -> {
                    // Update Student's Name
                    updateStudentName();
                    PressEnter();
                }
                case 3 -> {
                    // Delete Student
                    deleteStudentName();
                    PressEnter();
                }
                case 4 -> {
                    searchStudentName();
                    PressEnter();
                }
                case 5 -> {
                    listStudentName();
                    PressEnter();
                }
                default ->{
                    System.out.println("Invalid Option!");
                }
            }
        }
    }
}
