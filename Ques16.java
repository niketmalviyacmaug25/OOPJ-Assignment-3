class Employee{
	String name;
	double salary;
	Employee(String name,double salary){
		this.name=name;
		this.salary=salary;
	}
	public void displaySalary(){
		System.out.println(name+" Total Salary ="+salary);
	}
}

class Manager extends Employee{
	Manager(String name,double salary){
		super(name,salary);
	}
	@Override
	public void displaySalary(){
		double bonus=salary*0.20;
		double totalSalary=bonus+salary;
		System.out.println(name+" Total Salary ="+totalSalary);
	}
}

class Developer extends Employee{
	Developer(String name,double salary){
		super(name,salary);
	}
	@Override
	public void displaySalary(){
		double bonus=salary*0.10;
		double totalSalary=bonus+salary;
		System.out.println(name+" Total Salary ="+totalSalary);
	}
}



class Ques16{
	public static void main(String [] args){
		Manager m =new Manager("Anita",50000);
		Developer d=new Developer("Rohit",40000);
		m.displaySalary();
		d.displaySalary();
		
	}
}