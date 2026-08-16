package studentmanagementsystem;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collection;

public class Main {
public static void main(String[] args) {
	StudentService m=new StudentService();
	int choice,stop=0;
	System.out.println("-------welcome to student Management System---------");
	System.out.print("Please select your choice for managing students details");
	while(stop!=1)
	{
	System.out.println("\n"+"1.Add details"+"\n"+"2.Update details"+"\n"+"3.delete details"+"\n"+"4.view details");
	Scanner sc = new Scanner(System.in);
choice=sc.nextInt();
    switch(choice)
    {
    case 1:
    	m.nextStudent();
        break; 
    case 2:
   m.update();
        break;
    case 3:
    	m.Delete();
    	break;
    case 4:
    	m.View();
    	break;
    case 5:
    	System.out.println("Process finished");
    	stop++;
    
    	
    }
	
	}
    
    }
	}


