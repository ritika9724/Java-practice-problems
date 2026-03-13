
                        // calculate grade system

import java.util.Scanner;
public class gradesystem {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int marks = sc.nextInt();

        if(marks>90){
            System.out.print("Grade A ");
        }
        else if(marks>70){
            System.out.print("Grade B");
        }
        else if(marks>40){
            System.out.print("Grade C");
        }
        else{
            System.out.print("Grade D");
        }
    }
}
