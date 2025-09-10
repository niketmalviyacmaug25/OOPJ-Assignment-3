class TemperatureSensor{
	private int temperature;
	public int setTemperature(int t){
		if((t>0) &&(t<100)){
			this.temperature=t;
			return temperature;
		}else{
			System.out.println("Temperature out of range");
			return 0;
		}
	}
	public int getTemperature(){
		return temperature;
	}
}



class Ques5{
	public static void main(String[] args){
		TemperatureSensor t1=new TemperatureSensor();
		System.out.println("temperature= "+t1.setTemperature(-5));
		//System.out.println("temperature= "+t1.getTemperature());
	}
}