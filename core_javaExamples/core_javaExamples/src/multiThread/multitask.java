package multiThread;
class Task1{
	public void message() {
		System.out.println("working on elicpls");
	}
}
class Task2{
	public void message() {
		System.out.println("working vs code");
	}
}
class Task3{
	public void work() {
		System.out.println("runing the youtube videos");
	}
}

public class multitask {

	public static void main(String[] args) {
		Task1 t1=new Task1();
		Task2 t2=new Task2();
		Task3 t3=new Task3();
		t1.message();
		t2.message();
		t3.work();
		

	}

}
