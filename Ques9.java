class Animal{
	public void makeSound(){
	}
	
}
class Dog extends Animal{
	@Override
	public void makeSound(){
		System.out.println("Dog->Bark");
	}
}

class Cat extends Animal{
	@Override
	public void  makeSound(){
		System.out.println("Cat->Meow");
	}
}



class Ques9{
	public static void main(String[] args){
		Dog d=new Dog();
		Cat c=new Cat();
		d.makeSound();
		c.makeSound();
	}
}