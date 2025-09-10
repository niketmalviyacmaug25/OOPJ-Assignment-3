class Employee{
	public String name;
	public  int salary;
	Employee(String name,int salary){
		this.name=name;
		this.salary=salary;
	}
	void displaySalary(){
	};
}
class TeachingStaff extends Employee{
	public String subject;
	TeachingStaff(String name,int salary,String subject){
		super( name, salary);
		this.subject=subject;
	}
	@Override
	void displaySalary(){
		System.out.println(name+"-> Subject="+subject+", Salary="+salary);
	}
}

class Professor extends TeachingStaff{
	public String specialization;
	Professor(String name,int salary,String subject,String specialization){
		super(name,salary,subject);
		this.specialization=specialization;
	}
	@Override 
	void displaySalary(){
		System.out.println(name+"-> Subject="+subject+", Specializaation="+specialization+", Salary="+salary);
	}
	
}

class Lecturer extends TeachingStaff{
	public String department;
	Lecturer(String name,int salary,String subject,String department){
		super(name,salary,subject);
		this.department=department;
	}
	@Override
	void displaySalary(){
		System.out.println(name+"-> Subject="+subject+", Department="+department+", Salary="+salary);
	}
}


class Ques20{
	public static void main(String[] args){
		Professor p =new Professor("Dr. Sharma",80000,"Math","Algebra");
		Lecturer l=new Lecturer("Ms. Mehta",50000,"Physics","Science");
		p.displaySalary();
		l.displaySalary();
	}
}