class Overloading{
	public void area(int breadth, int height){
		System.out.println("Area of triangle:"+(double)1/2*breadth*height);
	}
	public void area(double length, double breadth){
		System.out.println("Area of Rectangle:"+length*breadth);
	}
	public void area(double radius){
		System.out.println("Area of circle:"+(3.1416*radius*radius));
	}
	public void area(int a){
		System.out.println("Area of square:"+a*a);
	}
}
class OverloadingArea{
	public static void main (String... args){
		Overloading o1 = new Overloading();
		o1.area(5,6);
		o1.area(5.2);
	}
}

/* write a program to calculate area of any 4 figure circle, triangle, rectangle, square, circle*/