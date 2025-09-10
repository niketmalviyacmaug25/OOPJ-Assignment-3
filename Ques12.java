abstract class Payment{
	 abstract void pay();
	
}

class CreditCardPayment extends Payment{
	public String cardNumber;
	public int amount;
	CreditCardPayment(String cardNumber,int amount){
		this.cardNumber=cardNumber;
		this.amount=amount;
	}
	void pay(){
		System.out.println("Payment via Credit Card "+cardNumber+"->"+"Rs "+amount+" Paid");
	}
	
}

class UPI extends Payment{
	public String upi;
	public int amount;
	UPI(String upi,int amount){
		this.upi=upi;
		this.amount=amount;
	}
	
	void pay(){
		System.out.println("Payment via UPI"+upi+"-> Rs. "+amount+" Paid");

	}
}

class Ques12{
	public static void main(String[] args){
		CreditCardPayment ccp=new CreditCardPayment("1231231233312354",2000);
		UPI i=new UPI("123@xyzbank.in",5000);
		ccp.pay();
		i.pay();
	}
}