/******************************
Program No	: 14
Program name	: Student.java
Author		: B.Lasya
Date		: 22-07-2025
Purpose		: Classes and Objects
*********************************/

//Logic Class
public class Student
{

	//Add instance variables inside a class
	public String name;
	public int rollNo;
	public char grade;


	
}

//Drive Class
class StudentTest
{
	public static void main(String args[])
	{
		Student s1=new Student()  //here we are using constructer and object reference name is called as reference
		Student s2=new Student();  //'new' operator will figure out how much space is needed for this obj(in Heap),constructer will replace the garbage values assigned to the instance  varialbles with default values and return the addresses of these variables(from stack) and then stores them in s1(the object)
		
		s1.name = "Lasya";//goes to the address location of this particular obj reference and accesing varialbles from one class to another class
		s1.rollNo= 101;
		s1.grade= 'A';

		s2.name = "Prasad";
		s2.rollNo= 102;
		s2.grade = 'B';
	}

}
