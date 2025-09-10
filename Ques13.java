abstract class Shape{
	abstract void draw();
}

class Circle extends Shape{
	public int radius;
	Circle(int radius){
		this.radius=radius;
	}
	void draw(){
		System.out.println("Drawing circle of radius "+radius);
	}
	
}

class Rectangle extends Shape{
	public int length;
	public int breath;
	Rectangle(int length,int breath){
		this.length=length;
		this.breath=breath;
	}
	void draw(){
		System.out.println("Drawing rectangle of length"+length+" and breath "+breath);
	}
}

class Ques13{
	public static void main(String[] args){
		Circle c=new Circle(7);
		Rectangle r=new Rectangle(5,8);
		c.draw();
		r.draw();
		
	}
}