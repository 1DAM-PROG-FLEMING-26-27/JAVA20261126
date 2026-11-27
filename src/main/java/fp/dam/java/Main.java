package fp.dam.java;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

	public static ArrayList<String> m1(String s) {
		ArrayList<String> l = new ArrayList<>();
		if (!s.isEmpty()) {
			String sub = String.valueOf(s.charAt(0));
			for (int i=1; i<s.length(); i++) {
				char c = s.charAt(i); 
				if (c == sub.charAt(0))
					sub += c;
				else {
					if (sub.length() > 1)
						l.add(sub);
					sub = String.valueOf(c);
				}
			}
			if (sub.length() > 1)
				l.add(sub);
		}
		return l;
	}
	
	public static ArrayList<String> m2(String s) {
		ArrayList<String> l = new ArrayList<>();
		if (!s.isEmpty()) {
			Matcher m = Pattern.compile("(.)\\1+").matcher(s);
			while (m.find())
				l.add(m.group());
		}
		return l;
	}
	
	public static Long m3a(int [][] m) {
		
		return null;
	}
	
	public static int[][] m3b(int tipo) {
		int[][] tablero = null;
		
		return tablero;		
	}
	
}
