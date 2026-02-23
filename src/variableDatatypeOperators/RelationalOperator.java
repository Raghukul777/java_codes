package variableDatatypeOperators;

public class RelationalOperator {

	public static void main(String[] args) {
		int a = 4;
		int b = 59;
		System.out.println(a-- > ++b);
		System.out.println(++a < b++);
		System.out.println(a++ >= --b);
		System.out.println(b++ <= a--);
		System.out.println(b++ != --a);
		System.out.println(--b == a--);
		System.out.println(++a >= b--);
		System.out.println(a);
		System.out.println(b);

	}

}
