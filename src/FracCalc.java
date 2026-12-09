import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			while (true) {
				System.out.println("Type a fraction and operation (+, -, * or /) and another fraction: ");
				String imp = s.nextLine();
				String op = "no";
				if(imp.indexOf("/")!=-1&&imp.indexOf("/")!=imp.lastIndexOf("/")) {
					op = imp.substring(imp.indexOf("/")+1,imp.lastIndexOf("/"));
					op = (op.contains("+"))?"+":((op.contains("-"))?"-":((op.contains("*"))?"*":((op.contains("/"))?"/":"no")));
				}

				if(op.equals("no")||imp.indexOf("/")==-1||imp.indexOf("/")==imp.lastIndexOf("/")||(op.equals("/")&&imp.indexOf("/")==(imp.indexOf("/")+1+imp.substring(imp.indexOf("/")+1).indexOf("/")))) {
					System.out.println("Invalid input");
				}else {
					int y = imp.substring(imp.indexOf("/")+1).trim().indexOf(op);
					try {
						Integer.parseInt(imp.substring(0,imp.indexOf("/")).trim());
						Integer.parseInt(imp.substring(imp.indexOf("/")+1,y+imp.indexOf("/")+1).trim() );
						Integer.parseInt(imp.substring(imp.indexOf(op)+1,imp.lastIndexOf("/")).trim().substring(imp.substring(imp.indexOf(op)+1,imp.lastIndexOf("/")).trim().indexOf(op)+1).trim());
						Integer.parseInt(imp.substring(imp.lastIndexOf("/")+1).trim());
						Rational thing = new Rational(Integer.parseInt(imp.substring(0,imp.indexOf("/")).trim()), Integer.parseInt( imp.substring(imp.indexOf("/")+1,y+imp.indexOf("/")+1).trim() ));
						Rational other = new Rational(Integer.parseInt(imp.substring(imp.indexOf(op)+1,imp.lastIndexOf("/")).trim().substring(imp.substring(imp.indexOf(op)+1,imp.lastIndexOf("/")).trim().indexOf(op)+1).trim()), Integer.parseInt(imp.substring(imp.lastIndexOf("/")+1).trim()));
						String answer = (op.equals("+"))?thing.add(other).toString():( (op.equals("-"))?thing.add(other.neg()).toString():( (op.equals("*"))?thing.mul(other).toString():( thing.mul(other.inv()).toString() ) ) );
						System.out.println(thing+" "+op+" "+other+" = "+answer+"\n");
					}catch(Throwable e) {
						System.out.println("Invalid input");
					}
				}
			}
		}

	}

}
