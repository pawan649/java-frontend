package multiThread;
class Letter1 implements Runnable{
	public void run() {
		for(char c='A';c<'L';c++) {
			System.out.println(c);
		}
	}
	
}
class Letter2 implements Runnable{
	public void run() {
		for(char c='a';c<'l';c++) {
			System.out.println(c);
		}
	}
	
}
public class MultithreadingWithRunnable {

	
	public static void main(String[] args) {
		Thread t1=new Thread(new Letter1());
		Thread t2=new Thread(new Letter2());
		//Letter2 l2=new Letter2();
		t1.start();
		t2.start();
		

	}

}
