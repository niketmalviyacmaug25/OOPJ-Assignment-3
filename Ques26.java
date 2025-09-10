interface Callable{
	void makeCall(String number);
}
interface Messaging{
	void sendMessage(String number,String message);
}
interface Internet{
	void browse(String website);
}
class SmartPhone implements Callable,Messaging,Internet{
	@Override
	public void makeCall(String number){
		System.out.println("calling"+number);
	}
	@Override
	public  void sendMessage(String number,String message){
		System.out.println("Sending mesasge to :"+number+":"+message);
		
	}
	@Override
	public void browse(String website){
		System.out.println("Browsing website: "+website);
	}
}
class Ques26{
	public static void main(String[] args){
		SmartPhone sm=new SmartPhone();
		sm.makeCall("234324324");
		sm.sendMessage("97452468332","Hello!");
		sm.browse("www.google.com");
		
	}
}