package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int a = 30;
			int b = 30;
			int c = 3;
			int d = 0;   // Zähler für erfüllte eigenschaften
	
			if (a == b) {
				d++;
				if (a == b || a == c) {
				d++;
				if (a+b >= c) {	
					d++;
				}
					if (a+b+c >=100) {
						
					}System.out.println(d);
				}
			}
	}

	}
