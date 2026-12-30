package lambda_expressions;
interface Message1{
	void show();
}
public class Demo4 {
	public static void main(String[] args) {
		Message1 m=new Message1() {
			public void show() {
				
				System.out.println("i am charan");
			}
		};
		m.show();
	}

}
