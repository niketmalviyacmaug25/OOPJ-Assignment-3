interface Payment{
	
	 void pay(double amount);
}

class CreditcardPayemnt implements Payment{
	
	@Override
	public void pay(double amount){
		System.out.println("Processing Credit Card Payment of"+amount);
	}
}
class PayPalPayment implements Payment{
	
	@Override
	public void pay(double amount){
		System.out.println("Processing PayPal Payment of"+amount);
	}
}
class Ques24{
	public static void main(String[] args){
		CreditcardPayemnt c=new CreditcardPayemnt();
		PayPalPayment p=new PayPalPayment();
		c.pay(2500);
		p.pay(1500);
	}
}