package lambda_expressions;
import java.util.function.Supplier;
import java.util.Random;
public class Otp {
	public static void main(String[] args) {
		Supplier<Integer> random=() -> new Random().nextInt(250000);
		System.out.println(random.get());
	}

}
