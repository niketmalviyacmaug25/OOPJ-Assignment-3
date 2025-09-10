import java.util.Scanner;

class Student{
	private int marks;
	
	//getter
	public int getmarks(){
		return marks;
	}
	//setter
	public void setMarks(int marks){
		if((marks>0 )&& (marks<100)){
			this.marks=marks;
		}else{
			System.out.println("print valid marks");
		}
	}
	
	
}

	

class Ques2{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		Student s1 =new Student();
		System.out.println("Enter the marks");
		
		int mark =sc.nextInt();
		
		s1.setMarks(mark);
		System.out.println("Marks= "+s1.getmarks());
		
	}
}