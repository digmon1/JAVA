class Overloading{
	public static void area(int breadth, int height){
		System.out.println("Area of triangle:"+(double)1/2*breadth*height);
	}
	public static void area(double length, double breadth){
		System.out.println("Area of Rectangle:"+length*breadth);
	}
	public static void area(double radius){
		System.out.println("Area of circle:"+(3.1416*radius*radius));
	}
	public static void area(int a){
		System.out.println("Area of square:"+a*a);
	}
}
class OverloadingAreaStatic{
	public static void main (String... args){
		Overloading.area(5,6);
		Overloading.area(5.2);
	}
}