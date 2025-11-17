import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

public class Task_2{

    private static ArrayList<Student> studentList =  new ArrayList <>();
       private static Scanner scanner = new Scanner(System.in);
       private static  int currentId = 1 ;

        private static void showMenu(){
    
    System.out.println("welcome  to the student record");
    System.out.println(" 1 : Adding student");
    System.out.println(" 2 : View student");
    System.out.println(" 3 : Update student");
    System.out.println(" 4 : Delete student");
    System.out.println(" 5 : Exit student");
    System.out.println("Choose number between 1 to 5 ");

 }
  private static int getinput(){
     try{
        return Integer.parseInt(scanner.nextLine());
     }catch (NumberFormatException e){
        return -1 ;
     }
  }

  private static void addStudent(){
    System.out.println("Add Student Record");
    System.out.print("Enter student name: ");
    String name = scanner.nextLine();
    System.out.print("Enter student marks: ");  
    double  marks = Double.parseDouble(scanner.nextLine());
    Student student = new Student(currentId, name, marks);
    
  studentList.add(student);
  System.out.println("Student  " + currentId +" added successfully." );
  currentId++;
   viewStudents();
  }


  private static void viewStudents(){   
    System.out.println("View Student Records");
    if(studentList.isEmpty()){
        System.out.println(" Student not  found");
    }
    else{
        System.out.println("Student records");
        for( Student student : studentList){
            System.out.println( student.getId() + " | " + student.getName() + " | " + student.getMarks());
        }
    }
  }

    private static void UpdateStudent(){
        System.out.println("Update Student Record");
     System.out.print("Enter student ID to update: ");
     int idToUpdate = Integer.parseInt(scanner.nextLine());

     Optional<Student> studentOptional = studentList.stream()
                .filter(student -> student.getId() == idToUpdate)
                .findFirst();

                if(studentOptional.isPresent()){
                    Student student = studentOptional.get();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new marks: ");
                    double newMarks = Double.parseDouble(scanner.nextLine());
                    student.setName(newName);
                    student.setMarks(newMarks);
                    System.out.println("Student updated successfully.");
                } else {
                    System.out.println("Student with ID " + idToUpdate + " not found.");
                }
                 viewStudents();
    }

    private static void deleteStudent(){
        System.out.println("Delete Student Record");
        System.out.println("Enter student ID to delete: ");
         int IdToDelete = Integer.parseInt(scanner.nextLine());
         Optional<Student> studentOptional = studentList.stream().filter(student-> student.getId()== IdToDelete).findFirst();

         if(studentOptional.isPresent()){
            studentList.remove(studentOptional.get());
            System.out.println("Student deleted successfully.");
         } else {
            System.out.println("Student with ID " + IdToDelete + " not found.");
         }
        viewStudents();
    }
    public static void main(String[] args) {
      
       boolean running  =  true ;

       while (running) {
        showMenu();
        int choice = getinput();
        switch (choice) {
            case 1:
                addStudent();
                break;
          case 2:
                viewStudents();
                break;  
                case 3:     
                UpdateStudent();
                break;
                case 4:
                deleteStudent();    
                break ;
                case 5:
                System.out.println("Exiting the program. ");
                running = false ;
              return ;
            
            default:
            System.out.println("Invalid choice. Please choose between 1 to 5.");
                  break ;
        }
       }

    }

 }

 class Student {
    private int Id ;
     private String  Name ;
     private double Marks ;

     public Student (int Id, String Name , double Marks){
        this.Id =  Id ;
        this.Name = Name ;
        this.Marks = Marks ;
     }
     public int getId(){
        return Id ;
     }
     public String getName(){
        return Name ;
     }
      public double getMarks(){
        return Marks ;
      }

      public void setName(String Name){
         this.Name =  Name ;
      }
       public void setMarks(double Marks){
        this.Marks =Marks ;
       }

}