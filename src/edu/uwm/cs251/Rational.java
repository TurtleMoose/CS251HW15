package edu.uwm.cs251;

/**
 * An immutable class representing rational numbers.
 * It can only represent rationals in which both the 
 * numerator and denominator are 32 bit integers, 
 * and the denominator positive.
 */
public final class Rational implements Comparable<Rational> {

	private final int num, den;
	// Data Structure invariant:
	// den must be positive and if num is zero, must be 1.
	// If num is not zero than the gcd of the two
	// must be one.

	/**
	 * Create the rational number n/1.
	 * @param n integer value
	 */
	public Rational(int n) {
		num = n;
		den = 1;
	}

	/**
	 * Return the (positive) greatest common divisor
	 * of two non-negative integers.
	 * If one (or both) are 0, return the largest of the absolute
	 * values of the two numbers.
	 * In other words, return the largest positive number n
	 * such that n divides both a and b.  
	 * For example the GCD of -12 and 18 is 6.
	 * As a special case: the gcd of Long.MIN_VALUE and itself, is itself.
	 * @param a first number
	 * @param b second number
	 * @return GCD of the two arguments
	 */
	public static long gcd(long a, long b) {
		//for some reason
		a=Math.abs(a);
		b=Math.abs(b);
		if(a==0||b==0) {return Math.max(Math.abs(a), Math.abs(b));}
		if(a==Long.MIN_VALUE&&b==Long.MIN_VALUE) {return Long.MIN_VALUE;}
		long l = Math.max(Math.abs(a), Math.abs(b));
		long s = Math.min(Math.abs(a), Math.abs(b));
		long remainder = l%s;
		long lastDivisor = s;
		while(remainder!=0) {
			long t = remainder;
			remainder = lastDivisor%remainder;
			lastDivisor = t;
		}
		return Math.abs(lastDivisor); // TODO
	}

	/**
	 * Create the representation of m/n as a rational number.
	 * @param m numerator
	 * @param n denominator, must not be zero
	 * @exception ArithmeticException if m/n cannot be represented as a ration of two ints,
	 * where the denominator is positive.  For example, if n is zero, or if m is 1, and
	 * n is Integer.MIN_VALUE.
	 * 
	 */
	public Rational(int m, int n) {
		this((long)m, (long)n); // let the private constructor handle all the work.
	}

	// Internal constructor so that intermediate computatiosn can get bigger than
	// the size of an int.
	private Rational (long m, long n) {
		// TODO: Error checks and canonicalization (n cannot be negative and m,n must be in lowest terms)
		// Leave these last lines in place:
		if(n==0) {throw new ArithmeticException("Constructor 0");}
		
		if(n<0) {n=-n; m=-m;}
		long l = Rational.gcd(m,n);;
		m/=l;
		n/=l;
		if(n==Integer.MIN_VALUE) {throw new ArithmeticException("Constructor Min Value Error");}
		num = Math.toIntExact(m); // will throw ArithmeticException if out of range
		den = Math.toIntExact(n);
	}

	public static final Rational ZERO = new Rational(0,1);
	public static final Rational ONE = new Rational(1,1); // TODO
	public static final Rational TWO = new Rational(2,1); // TODO
	public static final Rational HALF = new Rational(1,2); // TODO;	

	@Override
	public String toString() {
		return num + "/" + den;
	}

	/**
	 * Return the rational with the given output.
	 * This method should accept strings of the form m/n
	 * so that <code>r.equals(fromString(r.toString())</code> returns true
	 * @param s string, must not be null
	 * @exception IllegalArgumentException if there is no '/' in the string, or the denominator is zero
	 * @exception NumberFormatException if either number is badly formatted
	 * @return rational described by the string
	 * @exception ArithmeticException if the rational number cannot be represented.
	 */
	public static Rational fromString(String s) {
		if(s!=s.trim()) {
			throw new NumberFormatException("String starts or ends with ' ' ");
		}
		if(s.indexOf("/")==-1) {
			throw new IllegalArgumentException("String needs '/' ");
		}
		if(s.indexOf("/")==0||s.indexOf("/")==s.length()-1) {
			throw new NumberFormatException("String needs something on both sides of '/' ["+s+"] "+s.indexOf("/"));
		}
		if(Integer.parseInt(s.substring(s.indexOf("/")+1))==0) {
			throw new ArithmeticException("Denom can not be 0");
		}
		try{
			return new Rational( Integer.parseInt(s.substring(0,s.indexOf("/"))), Integer.parseInt(s.substring(s.indexOf("/")+1)) );
		}catch(ArithmeticException e) {
			throw new ArithmeticException("Rational number cannot be represented");
		}
	}

	/**
	 * Convert this rational to its closest double approximation.
	 * @return the closest double approximation
	 */
	public double asDouble() {
		return (double)num/(double)den; // TODO
	}

	@Override
	public boolean equals(Object x) {
		// TODO
		if(x==null||!(x instanceof Rational)) {
			return false;
		}
		return ((Rational)x).asDouble()==this.asDouble();
	}

	@Override
	public int hashCode() {
		return Double.hashCode(asDouble());
	}

	@Override
	public int compareTo(Rational r) {
		return (int)( (this.asDouble()-r.asDouble()>0)?Math.ceil(this.asDouble()-r.asDouble()):Math.floor(this.asDouble()-r.asDouble()) );
	}

	/**
	 * Return the sum of this rational and the argument.
	 * @param r rational to add, must not be null
	 * @return rational that is the number of this and r.
	 * @exception ArithmeticException if the resulting rational cannot be
	 * represented as m/n where both m and n are ints and n is positive.
	 */
	public Rational add(Rational r) {
		int a = Integer.parseInt(r.toString().substring(0,r.toString().indexOf("/")));
		int b = Integer.parseInt(r.toString().substring(r.toString().indexOf("/")+1));
		int c = Integer.parseInt(this.toString().substring(0,this.toString().indexOf("/")));
		int d = Integer.parseInt(this.toString().substring(this.toString().indexOf("/")+1));
		if(b*d==0) {throw new ArithmeticException("cannot have 0 denominator");}
		
		return new Rational((long)a*(long)d+(long)b*(long)c,(long)b*(long)d);
	}
	
	/** 
	 * Return the negative of this rational
	 * @return the negative of this rational
	 * @exception ArithmeticException if the negation cannot be represented.
	 */
	public Rational neg() {
		int c = Integer.parseInt(this.toString().substring(0,this.toString().indexOf("/")));
		int d = Integer.parseInt(this.toString().substring(this.toString().indexOf("/")+1));
		if(c==Integer.MIN_VALUE) {throw new ArithmeticException("cannot negate rational containing min value");}
		
		return new Rational(-c,d);
	}
	
	/** 
	 * Return the product of this and the argument rational numbers. 
	 * @return rational that is the product of this and r
	 * @param rational to multiply, must not be null
	 * @exception ArithmeticException if the product cannot be represented. 
	 * @exception NullPointerException if the argument is null. 
	 */
	public Rational mul(Rational r) {
		int a = Integer.parseInt(r.toString().substring(0,r.toString().indexOf("/")));
		int b = Integer.parseInt(r.toString().substring(r.toString().indexOf("/")+1));
		int c = Integer.parseInt(this.toString().substring(0,this.toString().indexOf("/")));
		int d = Integer.parseInt(this.toString().substring(this.toString().indexOf("/")+1));
		return new Rational((long)a*(long)c, (long)b*(long)d);
	}
	
	/** 
	 * Return the multiplicative inverse of this rational
	 * @return inverse of this rational
	 * @exception ArithmeticException if cannot be represented
	 */
	public Rational inv() {
		int c = Integer.parseInt(this.toString().substring(0,this.toString().indexOf("/")));
		int d = Integer.parseInt(this.toString().substring(this.toString().indexOf("/")+1));
		return new Rational(d,c);
	}
}
