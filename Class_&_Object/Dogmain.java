class Dog{
	String name="Tyson", color;
	 int age, leg=4, ear;
	 static String  tail= "Yes" ;
	 public void eat(){
		 System.out.println("Dog is eating......");
	 }
	 public void sleep(){
		 System.out.println("Dog is sleeping......");
	 }
	 public void bark(){
		 System.out.println("Dog is barking......");
	 }
	 
}
class Dogmain{
	public static void main(String... args){
		Dog d1= new Dog();  // Dog d1 is OBJECT INTIALIZATION
							//new Dog()  IS OBJECT CREATION
		d1.name="Shreu";
		d1.color="Black";
		System.out.println(d1.name);
		System.out.println(d1.leg);
		System.out.println(d1.color);
		d1.sleep();
	}
}