abstract class Employee{
	public String name;
	public  int salary;
	Employee(String name,int salary){
		this.name=name;
		this.salary=salary;
	}
	abstract void calculateBonus();
}
class Manager extends Employee{
	Manager(String name, int salary){
		super(name,salary);
	}
	void calculateBonus(){
		double bonus=0.20*salary;
		System.out.println(name +"Bonus = "+bonus);
}
}
class Developer extends Employee{
	Developer(String name, int salary){
		super(name,salary);
	}
	void calculateBonus(){
		double bonus=0.10*salary;
		System.out.println(name +"Bonus = "+bonus);
   }
	
}
class Ques14{
	public static void main(String[] args){
		Manager m =new Manager("Anita",50000);
		Developer d=new Developer("Rohit",40000);
		m.calculateBonus();
		d.calculateBonus();
	}
}