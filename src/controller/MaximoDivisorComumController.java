package controller;

public class MaximoDivisorComumController {
	public MaximoDivisorComumController() {
		super();
	}
	
	public int maximoDivisorComum(int a, int b) {
		if(b == 0) {
			return a;
		}
		else {
			return maximoDivisorComum(b, a % b);
		}
	}
}
