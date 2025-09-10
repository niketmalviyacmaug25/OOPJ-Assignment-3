class shapeArea{
	public int side;
	public int length;
	public int breadth;
	public double radius;
	public double pi=3.14;
	
	public int calculateArea(int side){
		int area=side*side;
		return area;
	}
	public int calculateArea(int lenght,int breadth){
		int rectange=lenght*breadth;
		return rectange;
	}
	public double calculateArea(double radius){
		
		double circumfurance=pi*radius*radius;
		return circumfurance;
	}
	
}

class Ques15{
	public static void main(String[] args){
		shapeArea a=new shapeArea();
		System.out.println("Square area:"+a.calculateArea(5));
		System.out.println("Rectange area:"+a.calculateArea(4,6));
		System.out.println("circle area:"+a.calculateArea(3.0));
	}
}