package collections;

public class Console {
	private static final String RED = "\u001B[31m";
	private static final String RESET = "\u001B[0m";
	private static final String GREEN = "\u001b[4;92m";
	private static final String YELLOW = "\u001B[33m";

	public static void log(Object str) {
		System.out.println(GREEN + str + RESET);
	}

	public static void log(String str, Object... values) {
		System.out.printf(GREEN + str + RESET, values);
	}

	public static void err(Object str) {
		System.out.println(RED + str + RESET);
	}

	public static void err(String str, Object... values) {
		System.out.printf(RED + str + RESET, values);
	}

	public static void warn(Object str) {
		System.out.println(YELLOW + str + RESET);
	}

	public static void warn(String str, Object... values) {
		System.out.printf(YELLOW + str + RESET , values);
	}

}
