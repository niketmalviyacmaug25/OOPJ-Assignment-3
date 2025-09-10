class Staff{
	public String name;
	public int staffId;
	Staff(String name,int staffId){
		this.name=name;
		this.staffId=staffId;
	}
	void displayDetails(){
	};
}
class Doctor extends Staff{
	public String specialization;
	Doctor(String name,int staffId,String specialization){
		super(name,staffId);
		this.specialization=specialization;
	}
	@Override
	void displayDetails(){
		System.out.println(name+"-> Staff ID="+staffId+", Specialization="+specialization);
	}
}

class Nurse extends Staff{
	public String shift;
	Nurse(String name,int staffId,String shift){
		super(name,staffId);
		this.shift=shift;
	}
	@Override
	void displayDetails(){
		System.out.println(name+"-> Staff ID="+staffId+", Shift="+shift);
	}
}

class Ques21{
	public static void main(String[] args){
		Doctor d=new Doctor("Dr. Reddy",101,"Cardiology");
		Nurse n=new  Nurse("Nisha",101,"Night");
		d.displayDetails();
		n.displayDetails();
	}
}