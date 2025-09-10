class Employee{
	private int age ;
	//getter
	public  int getAge(){
		return age;
	}
	//setter
	public void setAge(int age){
		if(age>=18){
			this.age=age;
		}else{
			System.out.println("Invalid Age");
		}
	}
}

class Ques3{
	public static void main(String[] args){
		Employee e=new Employee();
		e.setAge(18);
		System.out.println("Age= "+ e.getAge());
	}
}