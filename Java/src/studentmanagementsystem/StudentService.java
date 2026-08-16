package studentmanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {


		static ArrayList<Student> userList = new ArrayList<>();
		public static Student nextStudent() {
			 Scanner sc = new Scanner(System.in);
		    	int count,i;
		      System.out.println("Enter no.of students to be added");
		        count=sc.nextInt();
		       
	for(i=0;i<count;i++)
	{ 
		System.out.println("Enter Roll Number: ");
	    int rollno = sc.nextInt();
	    System.out.println("Enter Student Name: ");
	    String name = sc.next();
	     System.out.println("Enter age: ");
	   String age = sc.next();
	    System.out.println("Enter Standard: ");
	    String standard = sc.next();
	    System.out.println("Enter totalfees: ");
	    String totalfees = sc.next();
	   userList.add(new Student(rollno,name,age,standard,totalfees));
	    }
	return null;
		}
		public static Student update()
		{
			Scanner sc = new Scanner(System.in);
			int sno;
			String olddetail = null,newdetail=null;
			System.out.println("enter the student unique roll number");
			sno=sc.nextInt();
			for (Student s : userList) {
				if(sno==s.rollno)
				{
					System.out.println("Please enter the detail to be updated");
					olddetail=sc.next();
					System.out.println("Please enter the newdetail");
					newdetail=sc.next();
					if(s.name.equals(olddetail))
					{
					s.name=	newdetail;
					System.out.println("Detail updated");
					}
					else if(s.age.equals(olddetail))
					{
						s.age=newdetail;
						System.out.println("Detail updated");
					}else if(s.standard.equals(olddetail))
					{
						s.standard=newdetail;
						System.out.println("Detail updated");
					}
						else 
						{
							s.totalfees=newdetail;
							System.out.println("Detail updated");
						}
		    }
			}
			return null;
			
		}
		public static Student Delete()
		{
			Scanner sc = new Scanner(System.in);
			int sno;
			System.out.println("enter the student unique roll number");
			sno=sc.nextInt();
			for (Student s : userList) {
			   	 if(s.rollno==sno)
			   	 {
			   		userList.remove(s);
			   		System.out.println("Sucessfully removed");
			   		break;
			   	 }
			   }
			return null;
		}
		public static Student View()
		{
			System.out.println("\n--- Student List ---");
			 for(Student s: userList)
			    {
			    	System.out.println(s.name + " is " + s.age + " years old "+" studying in "+ s.standard +" standard."+"\n"+"The total fees for the student is "+s.totalfees);
			    
			    }
			 return null;

			
		}

}
