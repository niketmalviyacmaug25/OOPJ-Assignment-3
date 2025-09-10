interface LandVehicle{
	void driveOnLand();
}

interface WaterVehicle{
	void driveOnWater();
}

class AmphibiousVehicle implements LandVehicle,WaterVehicle{
	@Override
	public void driveOnLand(){
	    System.out.println("Driving on Land");
	}
	@Override
	public void driveOnWater(){
		System.out.println("Driving on Water");
	}
}


class Ques22{
	public static void main(String[] args){
		AmphibiousVehicle av=new AmphibiousVehicle();
		av.driveOnLand();
		av.driveOnWater();
	}
}