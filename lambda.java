package lambda_expressions;

public class lambda {
	public static void main(String[] args) {
		@SuppressWarnings("unused")
		Runnable r=()->{
			System.out.println("hello");
		};
		Thread t=new Thread();
		t.start();
	}

}
