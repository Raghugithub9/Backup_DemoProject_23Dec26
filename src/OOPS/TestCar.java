package OOPS;

public class TestCar extends RanaCar{

	public static void main(String[] args) {
		
		TestCar t=new TestCar();
		t.start();
		t.stop();
		t.steeringRightSide();
		
		encapExample e=new encapExample();
		System.out.println(e.a);

	}

	public void start() {
		System.out.println("Start");
		
	}

	@Override
	public void stop() {
		System.out.println("Stop");
		
	}

}
