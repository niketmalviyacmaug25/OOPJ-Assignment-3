class Product{
	private int productId;
	private String name;
	private double price;
	Product(int productId,String name,double price){
		this.productId=productId;
		this.name=name;
		this.price=price;
	}
	//getter
	public int getId(){
		return productId;
	}
	public String getName(){
		return name;
	}
	public double getPrice(){
	    return price;
	}
	//setter
	public void setId(int productId){
		this.productId=productId;
	}
	public void setName(String name){
		this.name=name;
	}
	public void setPrice(double price){
		this.price=price;
	}
}

abstract class CartItem{
	abstract double calculateTotalPrice();
}
interface Discountable{
	void applyDiscount(double percentage);
}

class cart extends CartItem implements Discountable{
	private Product product;
	private int quantity;
	
	cart(Product product,int quantity){
		this.product=product;
		this.quantity=quantity;
	}
	@Override
	double calculateTotalPrice(){
	return product.getPrice()*quantity;
	}
	@Override
	public void applyDiscount(double percentage){
		double discountedPrice = product.getPrice() - (product.getPrice() * (percentage / 100.0));
		product.setPrice(discountedPrice);
	}
	@Override
	public String toString(){
		return product.getName()+" (Rs. "+product.getPrice()+")";
	}
	
	

}


class Ques28{
	public static void main(String[] args){
		Product p1 = new Product(1,"Laptop",50000);
		Product p2 = new Product(2,"Phone",20000);
		Product p3 = new Product(3,"Headphones",5000);
		
		cart c1=new cart(p1,1);
		cart c2=new cart(p2,1);
		cart c3=new cart(p3,2);
		
		c2.applyDiscount(10);
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		
		double total = c1.calculateTotalPrice() + c2.calculateTotalPrice() + c3.calculateTotalPrice();
        System.out.println("Total Cost = Rs. " + total);
	}
}