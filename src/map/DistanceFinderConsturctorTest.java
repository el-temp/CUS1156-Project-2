package map;

/* Project: Lab2
* Class: 	DistanceFinderTest.java
* Author: 	Elvin Pagan
* Date: 	October 24, 2026
* This program tests the methods in the DistanceFinder class
*/

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.io.FileNotFoundException;
class DistanceFinderConsturctorTest {

	DistanceFinder test1 = new DistanceFinder("cities1.txt");
	DistanceFinder test2 = new DistanceFinder("cities2.txt");
	DistanceFinder test3 = new DistanceFinder("cities3.txt");
	DistanceFinder test4 = new DistanceFinder("cities4.txt");

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	
	//-----------------------------------------------------------------
	//Tests error thrown by constructor if text file not found
	@Test
	void testConstructorThrowsFileNotFoundException() {
        // Assert that the constructor throws the specific exception
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new DistanceFinder("qwerty");
        });
	}
	
	//-----------------------------------------------------------------------
	//tests that starting city is retrieved correctly from each file
	@Test
	void testGetStartingCity() {
		assertEquals("Pierre", test1.getStartingCity());
		assertEquals("Phoenix", test2.getStartingCity());
		assertEquals("Princeton", test3.getStartingCity());
		assertEquals("Pendleton", test4.getStartingCity());

	}

	//-------------------------------------------------------------------
	//Test that ShortestDistances returns correct values for select cities 
	@Test
	void testShortestDistances() {
		assertEquals(0,test1.shortestDistances().get("Pierre"));
		assertEquals(3,test1.shortestDistances().get("Pueblo"));
		assertEquals(6,test1.shortestDistances().get("Peoria"));
		assertEquals(13,test1.shortestDistances().get("Princeton"));
		
		assertEquals(0,test3.shortestDistances().get("Princeton"));
		assertEquals(2,test3.shortestDistances().get("Pittsburgh"));
		assertEquals(12,test3.shortestDistances().get("Phoenix"));
	}

}
