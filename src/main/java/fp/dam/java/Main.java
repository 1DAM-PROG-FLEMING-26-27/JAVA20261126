package fp.dam.java;

import java.util.ArrayList;
import java.util.Random;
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
		if (m.length < 3)
			return null;
		int columnas = m[0].length;
		if (columnas < 3)
			return null;
		for (int i=1; i<m.length; i++)
			if (m[i].length != columnas)
				return null;
		long max = Integer.MIN_VALUE;
		for (int i=0; i<=m.length-3; i++)
			for (int j=0; j<=m[i].length-3; j++) {
				long suma = 0;
				for (int k=i; k<i+3; k++)
					for (int l=j; l<j+3; l++)
						suma += m[k][l];
				if (suma > max)
					max = suma;
			}
		return max;
	}
	
	private static Random r = new Random();
	
	public static int[][] m3b(int tipo) {
		if (tipo < 1 || tipo > 3)
			return null;
		int minas = tipo == 1 ? 10 : (tipo == 2 ? 40 : 99);
		int fil = tipo == 1 ? 8 : 16;
		int col = tipo == 1 ? 8 : (tipo == 2 ? 16 : 30);
		int[][] tablero = new int[fil][col];
		while (minas > 0) {
			int f, c;
			do {
				f = r.nextInt(fil);
				c = r.nextInt(col);
			} while (tablero[f][c] == -1);
			tablero[f][c] = -1;
			minas--;
			for (int i=f-1; i<=f+1; i++)
				for (int j=c-1; j<=c+1; j++)
					if (i>=0 && i<tablero.length && j>=0 && j<tablero[i].length && tablero[i][j] != -1)
						tablero[i][j]++;
		}
		return tablero;		
	}
	
//	public static int[][] m3b(int tipo) {
//		if (tipo < 1 || tipo > 3)
//			return null;
//		int minas = tipo == 1 ? 10 : (tipo == 2 ? 40 : 99);
//		int fil = tipo == 1 ? 8 : 16;
//		int col = tipo == 1 ? 8 : (tipo == 2 ? 16 : 30);
//		int[][] tablero = new int[fil][col];
//		while (minas > 0) {
//			int f, c;
//			do {
//				f = r.nextInt(fil);
//				c = r.nextInt(col);
//			} while (tablero[f][c] == -1);
//			tablero[f][c] = -1;
//			minas--;
//			for (int i=f-1; i<=f+1; i++)
//				for (int j=c-1; j<=c+1; j++)
//				try {
//					if (tablero[i][j] != -1)
//						tablero[i][j]++;
//				} catch (ArrayIndexOutOfBoundsException e) {
//				}
//		}
//		return tablero;		
//	}
	
}
