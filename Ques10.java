class Staff{
	public String name;
	public double salary;
	Staff(String name,double salary){
		this.name=name;
		this.salary=salary;
	}
	
}

class TeachingStaff extends Staff{
	public String subject;
	TeachingStaff(String name,double salary,String subject){
		super(name,salary);
		this.subject=subject;
	}
	//getter
	public String getname(){
		return name;
	}
	public double getSalary(){
		return salary;
	}
	public String getSub(){
		return subject;
	}
}

class NonTeachingStaff extends Staff{
	public String department;
	NonTeachingStaff(String name,double salary,String department){
		super(name,salary);
		this.department=department;
	
	}
	//getter
	public String getname(){
		return name;
	}
	public double getSalary(){
		return salary;
	}
	public String getdepart(){
		return department;
	}
	
}


class Ques10{
	public static void main(String[] args){
		TeachingStaff ts=new TeachingStaff("Anita",50000.00,"Math");
		NonTeachingStaff nts=new NonTeachingStaff("Ramesh",40000.00,"Admin");
		System.out.println(ts.getname()+"->"+ts.getSub()+", "+ts.getSalary());
		System.out.println(nts.getname()+"->"+nts.getdepart()+", "+nts.getSalary());
	}
}