package project6;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * the purpose of this class is to test the
 * isPrime method, checking for prime numbers and
 * non prime numbers
 * @author Tim Kanz
 * @version 1 
 */

class PrimeNumberMethodTest 
{
	/**
	 * creating the tests for prime numbers
	 */
	@Test
	public void testPrimeNums() 
	{
		assertTrue(PrimeNumberMethod.isPrime(2));
		assertTrue(PrimeNumberMethod.isPrime(3));
		assertTrue(PrimeNumberMethod.isPrime(5));
		assertTrue(PrimeNumberMethod.isPrime(7));
		assertTrue(PrimeNumberMethod.isPrime(11));
	}
	
	/**
	 * creating the tests for non prime numbers
	 */
	@Test
	public void testNonPrimeNums()
	{
		assertFalse(PrimeNumberMethod.isPrime(4));
		assertFalse(PrimeNumberMethod.isPrime(6));
		assertFalse(PrimeNumberMethod.isPrime(8));
		assertFalse(PrimeNumberMethod.isPrime(9));
		assertFalse(PrimeNumberMethod.isPrime(15));
	}
	
	/**
	 * creating test for larger prime numbers
	 */
	@Test
	public void testLargePrimeNums()
	{
		assertTrue(PrimeNumberMethod.isPrime(17));
		assertTrue(PrimeNumberMethod.isPrime(29));
		assertTrue(PrimeNumberMethod.isPrime(97));
	}
	
	/**
	 * creating test for larger non prime numbers
	 */
	@Test
	public void testLargerNonPrimeNum()
	{
		assertFalse(PrimeNumberMethod.isPrime(100));
		assertFalse(PrimeNumberMethod.isPrime(121));
		assertFalse(PrimeNumberMethod.isPrime(200));
	}
	
	/**
	 * creating test for other prime and non prime numbers
	 */
	@Test
	public void testAdditionalNums()
	{
		assertTrue(PrimeNumberMethod.isPrime(13));
		assertTrue(PrimeNumberMethod.isPrime(19));
		assertFalse(PrimeNumberMethod.isPrime(21));
		assertFalse(PrimeNumberMethod.isPrime(25));
	}
}
