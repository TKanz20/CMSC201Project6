package project6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The purpose of this class is to test the methods
 * from the java string class, methods like length
 * charAt substring and indexOf
 * @author Tim Kanz
 * @version 1
 */

class StringTest 
{
	//declaring my instance variable
	private String m;
	
	/**
	 * using the before each to create a string 
	 * before each of the test methods
	 */
	@BeforeEach
	public void setUp()
	{
		m = "Hello Java";
	}
	
	/**
	 * creating the test method for length
	 */
	@Test
	public void testLength()
	{
		assertEquals(10, m.length());
		assertEquals(0, "".length());
		assertEquals(4, "Java".length());
	}
	
	/**
	 * creating the test method for charAt
	 */
	@Test
	public void testCharAt()
	{
		assertEquals('H', m.charAt(0));
		assertEquals('J', m.charAt(6));
		assertEquals('a', m.charAt(9));
	}
	
	/**
	 * creating the test method for substring
	 */
	@Test
	public void testSubstring()
	{
		assertEquals("Hello", m.substring(0, 5));
		assertEquals("Java", m.substring(6));
		assertEquals("ell", m.substring(1, 4));
	}
	
	/**
	 * creating the test method for indexOf
	 */
	@Test
	public void testIndexOf()
	{
		assertEquals(0, m.indexOf('H'));
		assertEquals(6, m.indexOf('J'));
		assertEquals(6, m.indexOf("Java"));
		assertEquals(-1, m.indexOf('z'));
	}
}
