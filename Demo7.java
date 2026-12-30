package lambda_expressions;
import java.util.function.Consumer;
public class Demo7 {
	public static void main(String[] args) {
		Consumer<String> s=name ->System.out.println("Student "+name);
		s.accept("Aadhi");
	}
}
