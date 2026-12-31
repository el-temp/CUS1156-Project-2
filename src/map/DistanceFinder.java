package map;

/* Project: Lab2
* Class: 	DistanceFinder.java
* Author: 	Elvin Pagan
* Date: 	October 24, 2026
* This program reads a file comprising rows of cities and the distance between them. It is then able to calculate 
* the shortest distance from the origin( the first city in the file) to your selected city.
*/

import java.util.*;
import java.io.*;

/**
 * Class for simulating finding the shortest distance from a city to all other
 * cities.
 */
public class DistanceFinder {
	private String startFrom;
	private Map<String, HashSet<DistanceTo>> directConnections;

	// -------------------------------------------------------
	/**
	 * Construct a Distance finder.
	 * 
	 * @param filename the file containing the connections.
	 */
	public DistanceFinder(String filename) {
		// Read the file and intialize the instance variables
		// . . .
		// use HashMap
		Scanner in;
		try {
			in = new Scanner(new File(filename));
			directConnections = new HashMap<>();
			boolean is_First_Iteration = true;

			while (in.hasNext()) {
				String city = in.next();
				String destination = in.next();
				int distance = in.nextInt();
				HashSet<DistanceTo> distances = new HashSet<DistanceTo>();

				if (is_First_Iteration) {
					startFrom = city;
					is_First_Iteration = false;
				}

				distances.add(new DistanceTo(destination, distance));
				directConnections.putIfAbsent(city, distances);
				directConnections.get(city).add(new DistanceTo(destination, distance));
			}

		} catch (FileNotFoundException e) {
			System.out.println("File could not be found");
			throw new IllegalArgumentException(e.getMessage());
		}

	}

	// -----------------------------------------------------
	/**
	 * Return the city that we start from.
	 */
	public String getStartingCity() {
		return startFrom;
	}

	// ------------------------------------------------------------
	/**
	 * Return the shortest distances.
	 * 
	 * @return the shortest distances.
	 */
	public Map<String, Integer> shortestDistances() {
		// Follow the algorithm in the instruction
		// Remember the starting point is the first city in the file.
		// . . .
		// use TreeMap
		PriorityQueue<DistanceTo> queue = new PriorityQueue<DistanceTo>();
		queue.add(new DistanceTo(startFrom, 0));

		TreeMap<String, Integer> shortestKnownDistance = new TreeMap<String, Integer>();

		while (!queue.isEmpty()) {
			DistanceTo currentDistance = queue.poll();
			String target = currentDistance.getTarget();

			if (!shortestKnownDistance.containsKey(target)) {
				int d = currentDistance.getDistance();
				shortestKnownDistance.put(target, d);

				HashSet<DistanceTo> neighbors = directConnections.get(target);
				if (neighbors != null) {
					for (DistanceTo entry : neighbors) {
						queue.add(new DistanceTo(entry.getTarget(), d + entry.getDistance()));
					}
				}

			}
		}

		return shortestKnownDistance;

	}
}
