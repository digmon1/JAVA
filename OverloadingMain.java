class OverloadingMain{
	public static void main(){
		System.out.println("main with 0 parameter");
	}
	public static void main(String args){
		System.out.println("main with 1 string parameter");
	}
	public static void main(int a , String b){
		System.out.println("main with 2 (int, String) parameter");
	}
	public static void main(int a){
		System.out.println("main with 1 int parameter");
	}
	public static void main(String args []){
		System.out.println("main with 1 String... parameter");
		OverloadingMain.main();
		OverloadingMain.main("Sanjay");
	}
}
