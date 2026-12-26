package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients; 

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		this.coefficients = new double[] {0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		int n = coefficients.length;
		this.coefficients = new double[n];
		for (int i = 0; i < n; i++) {
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int n = coefficients.length;
		for (int i = n-1; i >= 0; i--) {
			if (coefficients[i] != 0) {
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n < coefficients.length) {return coefficients[n];}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		int m = this.coefficients.length;
		if (c == 0.0 && n >= m) {return;}
		if (n >= m) {
			double[] newCoefficients = new double[n+1];
			for (int i = 0; i < m; i++) {
				newCoefficients[i] = this.coefficients[i];
			}
			this.coefficients = newCoefficients;
		}
		this.coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(this.getDegree(), polynomial.getDegree());
		double[] newCoefficients = new double[maxDegree + 1];
		for (int i = 0; i <= maxDegree; i++) {
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0.0) {return new Polynomial();}
		int deg = this.getDegree();
		double[] newCoefficients = new double[deg + 1];
		for (int i = 0; i <= deg; i++) {
			newCoefficients[i] = this.getCoefficient(i) * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		if (x == 0.0) {return this.getCoefficient(0);}
		int deg = this.getDegree();
		double res = 0.0;
		for (int i = 0; i <= deg; i++) {
			res += this.getCoefficient(i) * Math.pow(x, i);
		}
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		int deg = this.getDegree();
		if (deg == 0) {return new Polynomial();}
		double[] newCoefficients = new double[deg];
		for (int i = 0; i < deg; i++) {
			newCoefficients[i] = this.getCoefficient(i+1) * (i+1);
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		double a = firstDerivative.computePolynomial(x);
		double b = firstDerivative.getFirstDerivation().computePolynomial(x);
		return a == 0.0 && b != 0.0;
	}
}
