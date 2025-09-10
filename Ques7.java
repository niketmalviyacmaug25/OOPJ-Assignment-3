class Employee{
	public String name;
	public double basicSalary;
	Employee(String name,double basicSalary){
		this.name=name;
		this.basicSalary=basicSalary;
	}
		
	double display(){
		return 0.0;
	}
}
class RegularEmployee extends Employee{
	RegularEmployee(String name,double basicSalary){
		super( name,basicSalary);
	}
	public double display(){
		double HRA= basicSalary * 0.1;
		return HRA+basicSalary;
		
	}
}
class ContractEmployee extends Employee{
	ContractEmployee(String name,double basicSalary){
		super(name,basicSalary);
	}
	public double display(){
		double allow= basicSalary * 0.05;
		return allow+basicSalary;
	}
}

class Ques7{
	public static void main(String[] args){
		RegularEmployee re=new RegularEmployee("Rahul",20000.00);
		ContractEmployee ce=new ContractEmployee("Riya",15000.00);
		double re1=re.display();
		double ce1=ce.display();
		System.out.println(re.name+" Net Salary ="+re1);
		System.out.println(ce.name+" Net Salary ="+ce1);
		
		
	}
}