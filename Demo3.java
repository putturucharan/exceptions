package lambda_expressions;
interface calculater{
	int multiply(int a,int b);
}
public class Demo3 {
	public static void main(String[] args) {
		calculater c=(a,b)-> a*b;

	System.out.println(c.multiply(10,10));
}
}


