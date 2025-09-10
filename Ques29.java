abstract class Employee{
	protected String name;
	protected int id;
	
	public Employee(String name,int id){
		this.name=name;
		this.id=id;
	}
	//getter
	public String getName(){
		return name;
	}
	public int getId(){
		return id;
	}
	abstract void calculateSalary();	
}

class PermanentEmployee extends Employee implements BonusEligible{
	public double basicSalary;
	public double hra;
	public double salary;
	PermanentEmployee(String name,int id,double basicSalary,double hra){
		super(name,id);
		this.basicSalary=basicSalary;
		this.hra=hra;
	}
	public void calculateSalary(){
		salary=basicSalary+hra;
		System.out.println(getName()+" salary= "+salary);
	}
	public void calculateBonus(){
		double bonus=basicSalary * 0.10;
		System.out.println(getName() + "Salary= "+salary+" Bonus = " + bonus);
	}
}

class ContractEmployee extends Employee{
	public int hourlyRate;
	public int hourWorked;
	ContractEmployee(String name,int id,int hourlyRate,int hourWorked){
		super(name,id);
		this.hourlyRate=hourlyRate;
		this.hourWorked=hourWorked;
	}
	public void calculateSalary(){
		int salary=hourWorked * hourlyRate;
		System.out.println(getName()+" Salary ="+salary);
	}
}
interface BonusEligible{
	void calculateBonus();
}

class Ques29{
	public static void main(String[] args){
		PermanentEmployee pe =new  PermanentEmployee("Amit",101,50000,5000);
		ContractEmployee ce=new ContractEmployee("Neha",102,300,100);
		pe.calculateSalary();
		pe.calculateBonus();
		ce.calculateSalary();
	}
}

