package basicprogram;

public class Global_variable3 {
	int a = 100;
	int b = 90;

	public static void main(String[] args) {
		//int a = 500;
		//System.out.println(a);
		Global_variable3 gv2 = new Global_variable3();//creating object then call non static variables
		gv2.a = 700;
		System.out.println(gv2.a);

		System.out.println(gv2.b);

	}
}