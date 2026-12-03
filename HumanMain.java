class Human{
	String name;
	int age;
	Human(){
		System.out.println("Default Constructor")
	}
	Human(String name, int age){
		this ();
		System.out.println("Parametrized Constructor")
		this.name = name;
		this.age = age;			
		
	}
	public void display(){ //INSTANCE
		System.out.println("Name :"+this.name);
		System.out.println("Age :"+ this.age);
	}
	public void greet(){
		System.out.println("Hello I am Human class I have two member name and age");
	}
	
}
class HumanMain{
	public static void main (String... args){
		Human h1  = new Human("PCPS",20);
		h1.display();
		
	}
}