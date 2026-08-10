package multiThread;

public class ExampleOfmultitasking {

	public static void main(String[] args) {
		ProcessBuilder p1=new ProcessBuilder("notepad");
		ProcessBuilder p2=new ProcessBuilder("calC");
		try {
			
		
		p1.start();
		
		p2.start();
		}catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("p1 and p2 are running successfully");
	}

}
