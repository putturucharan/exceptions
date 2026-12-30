package lambda_expressions;
import java.util.function.Predicate;
public class Demo5 {
	public static void main(String[] args) {
		Predicate<Integer> c=n -> n%2 ==0;
		System.out.println(c.test(10));
		System.out.println(c.test(15));
	}

}
