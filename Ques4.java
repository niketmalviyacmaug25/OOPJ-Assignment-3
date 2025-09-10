class Book{
	private int copiesAvaialble;
	//getter
	public int getCopies(){
		return copiesAvaialble;
	}
	//setter
	public void setCopies(int copiesAvaialble){
		this.copiesAvaialble=copiesAvaialble;
	}
	public int addCopies(int n){
		copiesAvaialble =copiesAvaialble+n;
		//System.out.println("total Copies :"+copiesAvaialble);
		return copiesAvaialble;
	}
	public int  removeCopies(int n){
		copiesAvaialble=copiesAvaialble - n;
		//System.out.println("total Copies :"+copiesAvaialble);
		return n;
	}
	public int getCopiesAvailable(){
		//System.out.println("Copies available="+copiesAvaialble);
		return copiesAvaialble;
    }
	
}

class Ques4{
	public static void main(String[] args){
		Book b=new Book();
		//b.setCopies(4);
		int get=b.getCopiesAvailable();
		System.out.println("Copies available= "+get);
		int add=b.addCopies(3);
		int remove=b.removeCopies(1);
		int gett=b.getCopiesAvailable();
		System.out.println("add "+add+" ,remove"+remove+" copy");
		System.out.println("Copies available= "+gett);
	}
}