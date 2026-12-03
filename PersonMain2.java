class Person{
	String name;
	int age, id;
	
	Person(String name, int a, int i){
		this.name = name;
		this.age = a;
		this.id = i;
		{
			System.out.println("Object Created....");
		}
		static{
			System.out.println("Static block is here....");
		}
	}
	public void display(){
		System.out.println("Name:"+ this.name);
		System.out.println("Age:"+ this.age);
		System.out.println("id:"+ this.id);
	}
	}
class PersonMain2{
	public static void main(String... args){
		Person p1 = new Person("Roshan", 23, 1011); 
		p1.display();
		
		Person p2 = new Person("Niraj", 23, 1221); 
		p2.display();
		
	}
}