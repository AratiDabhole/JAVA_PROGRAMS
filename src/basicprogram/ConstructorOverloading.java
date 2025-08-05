package basicprogram;

public class ConstructorOverloading {
	
	ConstructorOverloading()
	{
		System.out.println("1st");
	}
	ConstructorOverloading(int a)
	{
		System.out.println("2nd");
		System.out.println("Value of a is:" +a);
	}
	public static void main(String[] args) 
	{
		new ConstructorOverloading();
		 new ConstructorOverloading(300);
		 

	}

}
