package lambda_expressions;
import java.util.function.Predicate;
public class Demo6 {
	public static void main(String[] args) {
		Predicate<Integer> result = marks -> marks >=40 ;
		System.out.println("student 1" + result.test(30));
		System.out.println("student 2" + result.test(50));
		System.out.println("student 3" + result.test(39));
				}

}
