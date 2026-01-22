import java.util.Scanner;
import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        //Arrays
        String[] Students = new String[10];
        int count = 0;
        int[] Califications = new int[10];
        //Variables
        Scanner scanner = new Scanner(System.in);
        int opcion;
        String opcion1;
        String opcion2;
        
        do{
            //MenuSearch for a  student
            System.out.println("Student Management System");
            System.out.print("1.- Register a student \t");
            System.out.print("2.- Search for a  student\t");
            System.out.print("3.- Show a students\t");
            System.out.print("4.- Calculate the general average\t");
            System.out.println("5.- Exit program");
            System.out.print("Opcion:");
            opcion = scanner.nextInt();
            //Switch
            switch (opcion) {
                
                case 1:
                    if(count < Students.length){
                        scanner.nextLine();
                        System.out.print(" Name the student:");
                        opcion1 = scanner.nextLine().toUpperCase();
                        Students[count] = opcion1;
                    }
                     System.out.print("Enter student grade: ");
                     int grade = scanner.nextInt();
                     Califications[count] = grade;
                     count++;
                     System.out.println("Student registered successfully");
                    break;
                case 2:
                    System.out.print("Enter the student name:");
                    scanner.nextLine();
                    opcion2 = scanner.nextLine().toUpperCase();
                    boolean found = false;
                    for(int i = 0; i < count; i++){
                        if(Students[i].equals(opcion2)){
                            found = true;
                            System.out.println("The student found:" + Students[i]);
                            break;
                        }
                     }
                     if (!found){
                         System.out.println("Student not found");
                     }
                    break;
                case 3:
                    for(int i = 0; i < count; i++){
                        System.out.println(Students[i]);
                     }
                    break;
                case 4:
                    float sum= 0;
                    if(count == 0){
                        System.out.println("No students registered ");
                    }else{
                        for(int i = 0; i < Califications.length; i++){
                        sum += Califications[i];
                     }
                     float average = sum/Califications.length;
                     System.out.println(average);
                    }
                    break;
                case 5:
                    System.out.println("Byee");
                    break;
                default:
                     System.out.print("Select the correct opcion");

                    break;
            }

        }

        while(opcion != 4);
   }
   
}
