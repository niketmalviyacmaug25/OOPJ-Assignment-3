interface Shape{
	void calculateArea();
}

class Circle implements Shape{
	public int radius;
	final float pi=3.14f;
	Circle(int radius) {
        this.radius = radius;
    }
	@Override
	public void calculateArea(){
		float area=pi*radius*radius;
		System.out.println("Circle Area = "+area);
	}
	
}
class Square implements Shape {
	public int side;
	Square(int side) {
        this.side = side;
    }
	@Override
    public void calculateArea(){
	int area=side*side;
	System.out.println("Rectangle Area ="+area);
}
}
class Rectangle implements Shape{
	public int length;
	public int breadth;
	Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }
	@Override
    public void calculateArea(){
		int area= length*breadth;
		System.out.println("Square Area ="+area);
	}
}


class Ques27{
	public static void main(String[] args){
		Circle c=new Circle(5);
		Rectangle r=new Rectangle(10,5);
		Square s=new Square(4);
		c.calculateArea();
		r.calculateArea();
		s.calculateArea();
	}
}