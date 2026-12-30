package lambda_expressions;
import java.util.function.Function;
public class lambda1 {
	public static void main(String[]args) {
		Function<Integer,Integer> s=n -> n*n;
		System.out.println(s.apply(50));
		System.out.println(s.apply(25));
	}
}
