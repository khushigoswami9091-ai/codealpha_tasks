import java.util.Scanner;
import java.util.ArrayList;
class student{
    String name;
    ArrayList<Integer>grades;
    student(String name){
        this.name=name;
        grades=new ArrayList<>();
    }
    void addgrade(int grade){
        grades.add(grade);
    }
    double getAverage(){
        int sum = 0;
        for(int grade:grades){
            sum+=grade;
        }
        return (double)sum/grades.size();
    }
    int highest(){
        int highest=grades.get(0);
        for(int grade:grades){
            if(grade>highest)highest=grade;
        }
        return highest;
    }
    int lowest(){
        int lowest=grades.get(0);
        for(int grade:grades){
            if(grade<lowest)lowest=grade;
        }
        return lowest;
    }
    void displayReport(){
        System.out.println("\nStudent Name:"+name);
        System.out.println("Grades:"+grades);
        System.out.println("Average:"+getAverage());
        System.out.println("Highest Score:"+highest());
        System.out.println("Lowest Score:"+lowest());
    }
}
public class Studenttracker{
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      ArrayList<student>std=new ArrayList<>();
      System.out.print("Enter the number of Students:");
      int n = sc.nextInt();
      sc.nextLine();
      for(int i = 0;i<n;i++){
        System.out.print("\nEnter Student name:");
        String name = sc.nextLine();
        student st=new student(name);
        System.out.print("Enter number of subjects:");
        int subjects=sc.nextInt();
        for(int j = 0 ;j<subjects;j++){
            System.out.print("Enter marks for subject"+(j+1)+":");
            int marks = sc.nextInt();
            st.addgrade(marks);
        }
        sc.nextLine();
        std.add(st);

      }
      System.out.println("/n--REPORT--");
      for(student students:std){
        students.displayReport();

      }
      sc.close();
       
         
    }
}