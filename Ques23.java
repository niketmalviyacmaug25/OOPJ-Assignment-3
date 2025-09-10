class Member{
	public String name;
	public int id;
	Member(String name, int id){
		this.name=name;
		this.id=id;
	}
	public void displayInfo(){
	};
}

class Teacher extends Member{
	public String subject;
	Teacher(String name, int id,String subject){
		super(name,id);
		this.subject=subject;
	}
	@Override
	public void displayInfo(){
		System.out.println(name+ "→ ID="+id+", Subject="+subject);
	}
}
class Student extends Member{
	public String grade;
	Student(String name, int id,String grade){
		super( name, id);
		this.grade=grade;
	}
	@Override
	public void displayInfo(){
		System.out.println(name+ "→ ID="+id+", grade="+grade);
	}
}
class Staff extends Member{
	public String department;
	Staff(String name, int id,String department){
		super( name, id);
		this.department=department;
	}
	@Override
	public void displayInfo(){
		System.out.println(name+ "→ ID="+id+", Department="+department);
	}
}
class Ques23{
	public static void main(String[] args){
		Teacher t=new Teacher("Mr. Kumar",101,"English");
		Student s=new Student("Riya",201,"10");
		Staff st=new Staff("Mr. Das",301,"Maintenance");
		t.displayInfo();
		s.displayInfo();
		st.displayInfo();
	}
}