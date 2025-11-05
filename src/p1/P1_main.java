package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int wuerfel = 1;
		
		if (wuerfel == 1) {
		System.out.println("Sie haben gewonnen");
		}
		else if(wuerfel == 4) {
			System.out.println("Sie haben gewonnen");
		}
		else if(wuerfel == 2) {
			System.out.println ("Sie haben gewonnen");
		}
		else if(wuerfel == 5) { 
			System.out.println ("Das Spiel endet unentschieden");
		}
		else {
			System.out.println ("Es konnte kein Ausgang vom Spiel festgestellt werden");
		}
	}

}
