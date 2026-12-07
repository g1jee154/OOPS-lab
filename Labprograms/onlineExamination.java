import java.util.Scanner;

enum Result{
Pass,Fail,Absent;
}

class student{
   String USN,Name;
   Integer Marks;
   Result status;
   
   void accept(){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter Usn:");
         USN = sc.nextLine();
         System.out.print("Enter Name:");
         Name = sc.nextLine();
         System.out.print("Enter Marks:");
         int m = sc.nextInt();
         Marks = m;
         int marks = Marks;
         if(marks==-1){
         status = Result.Absent;
         }
         else if(marks>=40){
         status = Result.Pass;
         }
         else{
         status = Result.Fail;
         }          
      }
      
      void display(){
      System.out.println("\n---Examination Resulr---");
      System.out.println("\nName:"+Name);
      System.out.println("\nMarks:"+Marks);
      System.out.println("Result:-"+status);
      }
}


public class onlineExamination{
   public static void main(String []args){
   student s=new student();
   s.accept();
   s.display();
   }
}