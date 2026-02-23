package controlFlowstatement;

public class BreakStatement1 {

	public static void main(String[] args) {
		char grade = 'f';
		switch(grade) {
		case 'A':
		case 'a':
			
			System.out.println("Excellent");
			break;
		case 'B':
		case 'b':
			System.out.println("Good");
			break;
		case 'C':
		case 'c':
			System.out.println("Fair");
			break;
		case 'D':
		case 'd':
			System.out.println("poor");
			break;
		case 'F':
		case 'f':
			System.out.println("Good Try Better Luck Next Time  :(");
			break;
			
		}

	}

}
