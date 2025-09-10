class Shape{
	public double area(){
		return 0.0;
	}
}
class Rectangle extends Shape{
	private double length;
	private double breath;
	public Rectangle(double length,double breath){
		this.length=length;
		this.breath=breath;
	}
	@Override
	public double area(){
		return length*breath;
	}
	
}

class Circle extends Shape{
	private double radius;
	final double pi =3.14;
	public Circle(double radius){
		this.radius=radius;
	}
	@Override
	public double area(){
		return pi*radius*radius;
		
	}
	
}



class Ques6{
	public static void main(String[] args){
		Circle c1=new Circle(4.00);
		Rectangle r1=new Rectangle(4.00,5.00);
		
		
		double area1=c1.area();
		double area2=r1.area();
		System.out.println("area of circle :"+area1);
		System.out.println("area of Rectangle :"+area2);
	}
}