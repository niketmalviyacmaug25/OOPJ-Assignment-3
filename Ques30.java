class Book{
	private int BookId;
	private String title;
	private String author;
	
	public Book(int BookId,String title,String author){
		this.BookId=BookId;
		this.title=title;
		this.author=author;
	}
	//setter
	public void setId(int BookId){
		this.BookId=BookId;
	}
	public void setTitle(String title){
		this.title=title;
	}
	public void setAuthor(String author){
		this.author=author;
	}
}
abstract class LibraryManager{
	public int memberId;
	public String name;
	LibraryManager(int memberId,String name){
		this.memberId=memberId;
		this.name=name;
	}
	abstract void borrowBook(Book book);
}

interface Notifyable{
	void sendNotification(String message);
}

class StudentMember extends LibraryManager implements Notifyable{
	private int bBook=0;
	private static final int LIMIT=3;
	StudentMember(int memberId,String name){
		super(memberId,name);
	}
	void borrowBook(Book book){
		if(bBook< LIMIT){
			bBook++;
		}else{
			 System.out.println("Hit the Limit");
		}
	}
	public void sendNotification(String message){
		System.out.println("Notification to"+name+" : Return books in 7 days");
	}
}

class Facultymember extends LibraryManager implements Notifyable{
	private int bBook=0;
	private static final int LIMIT=5;
	Facultymember(int memberId,String name){
		super(memberId,name);
	}
	void borrowBook(Book book){
		if(bBook<LIMIT){
			bBook++;
		}else{
			System.out.println("Hit the limit");
		}
	}
	public void sendNotification(String message){
		System.out.println("Notification to Prof. "+name+" :return books in 14 days");
    }
}

class Ques30 {
	public static void main(String[] args){
		Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Data Structures", "Robert Lafore");
        Book b3 = new Book(103, "Operating Systems", "Silberschatz");
        Book b4 = new Book(104, "Database Systems", "C. J. Date");
		
		StudentMember student=new StudentMember(1,"Amit");
		Facultymember faculty=new Facultymember(2,"Dr. Sharma");
		
		student.borrowBook(b1);
		student.borrowBook(b2);
		
		faculty.borrowBook(b1);
		faculty.borrowBook(b2);
		faculty.borrowBook(b3);
		faculty.borrowBook(b4);
		
		student.sendNotification("return books in 7 days");
		faculty.sendNotification("return books in 14 days");
		
	}
}