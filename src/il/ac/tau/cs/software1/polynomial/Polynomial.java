package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	static final int GROWTH_RATE = 2;
	static final int DEFAULT_LEN = 5;

	double[] coeffs;
	int deg;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coeffs = new double[DEFAULT_LEN];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coeffs) {
		deg = computeLowerDegree(coeffs, coeffs.length - 1);
		this.coeffs = Arrays.copyOf(coeffs, deg + 1);
	}

	// Unprotected polynomial creation. Does not copy coeffs!
	private Polynomial(double[] coeffs, int deg) {
		this.deg = deg;
		this.coeffs = coeffs;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return deg;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		return n > deg ? 0.0 : coeffs[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (c == 0.0) {
			if (n == deg && deg > 0) {
				deg = computeLowerDegree(coeffs, deg - 1);
			} else if (n <= deg) {
				coeffs[n] = 0.0;
			}
		} else {
			if (n >= coeffs.length) {
				int newLen = Math.max(coeffs.length * GROWTH_RATE, n + 1);
				var tmp = new double[newLen];
				System.arraycopy(coeffs, 0, tmp, 0, deg + 1);
				coeffs = tmp;
			}
			coeffs[n] = c;
			if (n > deg) {
				// Zero-out garbage values between deg+1 and n-1:
				for (int i = deg + 1; i < n; i++) {
					coeffs[i] = 0.0;
				}
				deg = n;
			}
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial p) {
		return deg > p.deg ? add(p, this) : add(this, p);
	}

	private static Polynomial add(Polynomial shorter, Polynomial longer) {
		int resultLen = longer.deg + 1;
		var resultCoeffs = new double[resultLen];

		System.arraycopy(longer.coeffs, 0, resultCoeffs, 0, resultLen);
		for (int i = 0; i <= shorter.deg; i++) {
			resultCoeffs[i] += shorter.coeffs[i];
		}

		// Deg could change if leading coefficients cancel out. It is still better to
		// invoke the unprotected ctor to avoid copying resultCoeffs.
		int resultDeg = computeLowerDegree(resultCoeffs, longer.deg);
		return new Polynomial(resultCoeffs, resultDeg);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0.0) {
			return new Polynomial();
		}

		var resultCoeffs = new double[deg + 1];

		System.arraycopy(coeffs, 0, resultCoeffs, 0, resultCoeffs.length);
		for (int i = 0; i <= deg; i++) {
			resultCoeffs[i] *= a;
		}

		return new Polynomial(resultCoeffs, deg);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		double powerOfX = 1.0;

		for (double c : coeffs) {
			result += c * powerOfX;
			powerOfX *= x;
		}

		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (deg == 0) {
			return new Polynomial();
		}

		var resultCoeffs = new double[deg];

		for (int i = 1; i <= deg; i++) {
			resultCoeffs[i - 1] = coeffs[i] * i;
		}

		return new Polynomial(resultCoeffs, deg - 1);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDeriv = getFirstDerivation();
		return firstDeriv.computePolynomial(x) == 0 &&
				firstDeriv.getFirstDerivation().computePolynomial(x) != 0;
	}

	private static int computeLowerDegree(double[] coeffs, int oldDeg) {
		int deg = oldDeg;
		while (deg > 0 && coeffs[deg] == 0.0) {
			deg--;
		}

		return deg;
	}
}
