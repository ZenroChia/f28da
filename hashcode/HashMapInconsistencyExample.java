package hashcode;

import java.util.*;

class Coordinate implements Comparable<Coordinate> {
    private int x;
    private int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getters and setters

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Coordinate other = (Coordinate) obj;
        return x == other.x;
    }
    

    @Override
    public int hashCode() {
        return (31 * x + y);
    }

	@Override
	public int compareTo(Coordinate c) {
		if (x < c.x) {
			return -1;
		} else if (x == c.x) {
			return 0;
		} else {
			return 1;
		}
	}
}

public class HashMapInconsistencyExample {
    public static void main(String[] args) {
        // Create an implementation of sets via a HashSet
        Set<Coordinate> map = new HashSet<>();

        // Add two coordinates with the same 'x' but different 'y' values
        map.add(new Coordinate(1, 2));
        map.add(new Coordinate(1, 3));
        
        System.out.println(map.size());
        
        // Create an implementation of sets via trees
        Set<Coordinate> map2 = new TreeSet<>();

        // Add two coordinates with the same 'x' but different 'y' values
        map2.add(new Coordinate(1, 2));
        map2.add(new Coordinate(1, 3));
        
        System.out.println(map2.size());
    }
}