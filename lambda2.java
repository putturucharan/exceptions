package lambda_expressions;
import java.util.function.Consumer;
public class lambda2 {
	public static void main(String[] args) {
		Consumer<String> s= name1 -> System.out.println("Student "+name1);
		s.accept("Aadhi");
		Consumer<Integer> i=marks -> System.out.println("Marks "+marks);
		i.accept(90);
	}

}
