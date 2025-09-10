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
		System.out.println("Payment via Credit Card "+cardNumber+"-> Rs. "+amount+" Paid");
		
	}
}

class UPIPayment extends Payment{
	public String upiId;
	public int amount;
	UPIPayment(String upiId,int amount){
		this.upiId=upiId;
		this.amount=amount;
	}
	void pay(){
		System.out.println("Payment via upi  "+upiId+"-> Rs. "+amount+" Paid");
	}
}

class Ques18{
	public static void main(String[] args){
		Payment p= new CreditCardPayment("1234567890123456",5000);
		Payment p1=new UPIPayment("rahul@upi",2000);
		p.pay();
		p1.pay();
	}
}