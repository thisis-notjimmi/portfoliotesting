import java.util.Scanner;
public class studentGradeMan {
        static double GetAverage (double gr1, double gr2, double gr3){
         double ave = 0;
         ave = (gr1 + gr2 + gr3) /3;
         return ave;
        } 

        public static String GetRemarks (double ave) {
        if (ave>=60) {
            return "Passed";
        } else {
            return "Failed";
        }
        }
       
       public static void DisplayResults(double ave, char choice) {
       System.out.println("Average is\t" + ave);
        System.out.print("Grade Equivalent: ");
        getEquiv(ave, choice);

    System.out.println();
         System.out.println("Remarks\t\t" + GetRemarks(ave));
 
} 
       
        static void studInfo (String studentnum, String studentnam, String course, String yearlvl) {
            System.out.println("Student Number: " + studentnum);
            System.out.println("Student Name: " + studentnam);
            System.out.println("Course: " + course);
            System.out.println("Year Level: " + yearlvl);
        }

           public static void getEquiv(double ave, char choice){
        switch (choice){
            case 'L' : case 'l': {
                if (ave >= 90 && ave <= 100) {
                    System.out.print("A");
                } else if (ave >= 83 && ave <= 89) {
                    System.out.print("B");  
                } else if (ave >= 75 && ave <= 82) {
                    System.out.println("C");
                } else if (ave >= 60 && ave <= 74) {
                    System.out.println("D");
                } else if (ave <= 59) {
                    System.out.println("F");
                }
                break;    
            }
           
            case 'N': case 'n': {
                if (ave >= 96 && ave <= 100) {
                    System.out.print("4.00");
                } else if (ave >= 90 && ave <= 95){
                    System.out.print(3.50);
                } else if (ave >= 84 && ave <= 89){
                    System.out.print("3.00");
                } else if (ave >= 77 && ave <= 83){
                    System.out.print("2.50");
                } else if (ave >= 70 && ave <= 76){
                    System.out.print("2.00");
                } else if (ave <= 69){
                    System.out.print("1.00");
                }  break;
            }
            default: {
                System.out.println("No Match!!");
                break;
            }
         } 
      }   
 


        public static void main(String[] args) {
          double gr1,gr2,gr3;  
            
          Scanner in = new Scanner(System.in);
            
             System.out.print("Enter Student Number: ");
            String studentnum = in.nextLine(); 
             System.out.print("Enter Student Name: ");
            String studentnam = in.nextLine();
             System.out.print("Enter Course: ");
            String course = in.nextLine();
             System.out.print("Enter Year Level: ");
            String yearlvl = in.nextLine();
            System.out.println("================================");
            studInfo(studentnum, studentnam, course, yearlvl);
            System.out.println("================================");

            System.out.print("enter grade 1: ");
            gr1 = in.nextDouble();
             System.out.print("enter grade 2: ");
            gr2 = in.nextDouble();
             System.out.print("enter grade 3: ");
            gr3 = in.nextDouble();
            Double average = GetAverage(gr1, gr2, gr3);

             System.out.print("Display Letter Grade or Numeric Grade [L/N]: ");
            char choice = in.next().charAt(0);
            System.out.println("================================");
            DisplayResults(average, choice);
            System.out.println("================================");
        }
}

