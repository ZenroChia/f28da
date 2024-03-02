package Tiling;
/**
 * 
 */

public class Tiling {
	public static void main(String[] args) {
  	String result = square(3, 5, 2);
  	System.out.println(result);
  }
  
  //Takes in the square size with 2^n * 2^n being the size of the square and the coordinate x and y of the missing tile, returns a string of all the coordinates of the filled 1x1 tiles (using the L shaped tile) in groups of 3 (in which each group of 3 coordinates will make an L shape on the square) and the entire square of truth values (true represents "filled" or the 1 "missing tile"; false represents "not filled")
  private static String square(int n, int x, int y) {
  	//Initiates the square with size 2^n * 2^n
  	boolean[][] square = new boolean[(int)(Math.pow(2, n))][(int)(Math.pow(2, n))];
  	
  	//Marks the provided x and y coordinate to true to indicate that the coordinate in the square has a removed(missing) tile
  	square[x][y] = true;
  	
  	//Initializes the variable coordinatesAndTruthVal with the string representation of the square with each coordinate represented with a truth value (true indicates "filled" or the 1 "missing tile"; false represents "not filled")
  	String coordinatesAndTruthVal = "Initial square: " + '\n';
  	for (int i = 0; i < square.length; i++) {
  		for (int j = 0; j < square.length; j++) {
  			coordinatesAndTruthVal += String.valueOf(square[i][j]) + " ";
  		}
  		coordinatesAndTruthVal += '\n';
  	}
  	
  	//Calls the tiling method to fill(tile) the constructed square with size 2^n * 2^n with L shaped tiles and assigns into the variable "coordinatesAndTruthVal" the coordinates of all the filled 1x1 tiles in the square, in related groups of 3
  	coordinatesAndTruthVal += '\n' + "Tiling the entire square with L shaped tiles (showing tiled positions' coordinates): " + '\n' + tiling(square, 0, 0, (int)(Math.pow(2, n))) + '\n' + "Final Square: " + '\n';
  	
  	//Adds to the variable coordinateAndTruthVal the string representation of the square with each coordinate represented with a truth value (true indicates "filled" or the 1 "missing tile"; false represents "not filled")
  	for (int i = 0; i < square.length; i++) {
  		for (int j = 0; j < square.length; j++) {
  			coordinatesAndTruthVal += String.valueOf(square[i][j]) + " ";
  		}
  		coordinatesAndTruthVal += '\n';
  	}
  	
  	//Returns the string of all the coordinates of the filled 1x1 tiles (using the L shaped tile) in groups of 3 (in which each group of 3 coordinates will make an L shape on the square) and the entire square of truth values (true represents "filled" or the 1 "missing tile"; false represents "not filled")
  	return coordinatesAndTruthVal;
  }
  
  //Takes in the entire square(entire 2D array) and the top left coordinate i and j of the current quadrant as well as the dimension length of the current quadrant and returns all the coordinates of the filled 1x1 tiles (using the L shaped tile) in groups of 3 (in which each group of 3 coordinates will make an L shape on the square)
  private static String tiling(boolean[][] square, int i, int j, int currentDimLength) {
  	//Initiates the string that prints out all the coordinates of placed tiles on the square, in groups of 3 (L shaped)
  	String coordinates = "";
  	
  	//Base case 2x2 tile, where 1 of the 1x1 tile is marked(true)
  	if (currentDimLength == 2) {
  		//Sets the 3 consecutive 1X1 unmarked(false) tiles of the 2x2 square (which makes an L shape) to true
  		//Places the L shaped tile at the 2x2 square where the tiles are unmarked(false)
  		if (square[i][j] == false) {
  			square[i][j] = true;
  			//Add to coordinates the filled 1x1 tile's coordinate 
  			coordinates += "(" + i + ", " + j + ") ";
  		}
  		if (square[i][j + 1] == false) {
  			square[i][j + 1] = true;
  			//Add to coordinates the filled 1x1 tile's coordinate 
  			coordinates += "(" + i + ", " + (j + 1) + ") ";
  		}
  		if (square[i+1][j] == false) {
  			square[i + 1][j] = true;
  			//Add to coordinates the filled 1x1 tile's coordinate 
  			coordinates += "(" + (i + 1) + ", " + j + ") ";
  		}
  		if (square[i + 1] [j + 1] == false) {
  			square[i + 1][j + 1] = true;
  			//Add to coordinates the filled 1x1 tile's coordinate 
  			coordinates += "(" + (i + 1) + ", " + (j + 1) + ") ";
  		}
  		
  		//Divider for grouping coordinates into related groups of 3 
  		coordinates += ";  " + '\n';
  		
  	}
  	
  	//Recursive case
  	else {
  		//Initializes the variable breakEntire to false, sets it to true whenever a 1x1 marked(true) tile within the square is found 
  		boolean breakEntire = false;
  		
  		//Finds the coordinate of the 1x1 tile in the square which is marked(true) in which that position(coordinate) cannot be placed with any tiles
  		int trueX = 0;
  		int trueY = 0;
  		for (int p = i; p < i + currentDimLength; p++) {
  			int q;
  			for (q = j; q < j + currentDimLength; q++) {
  				if (square[p][q]) {
  					trueX = p;
  					trueY = q;
  					breakEntire = true;
  					break;
  				}
  			}
  			//Breaks the entire loop once the 1x1 marked(true) tile within the square is found 
  			if (breakEntire)
  				break;
  		}
  		
  		//Top left quadrant contains the marked(true) tile 
  		if (trueX >= i && trueX < (i + currentDimLength/2) && trueY >= j && trueY < (j + currentDimLength/2)) {
  			//Sets the 3 consecutive 1X1 tiles (which makes an L shape) to true at the center most of the square where the quadrants have no marked tile to true
  			//Places an L shaped tile at the center of square where it does not cover the quadrant that already has a marked tile
  			square[i + (currentDimLength/2)][j + (currentDimLength/2)] = true;
  			square[i + (currentDimLength/2) - 1][j + (currentDimLength/2)] = true;
  			square[i + (currentDimLength/2)][j + (currentDimLength/2) - 1] = true;
  			
  			//Add to coordinates the 3 related coordinates of the filled tiles using the L shaped tile, followed by a divider
  			coordinates += "(" + (i + (currentDimLength/2)) + ", " + (j + (currentDimLength/2)) + ") " + "(" + (i + (currentDimLength/2) - 1) + ", " + (j + (currentDimLength/2)) + ") " + "(" + (i + (currentDimLength/2)) + ", " + (j + (currentDimLength/2) - 1) + ") " + ";  " + '\n';
  			
  		}
  		
  		//Top right quadrant contains the marked(true) tile
  		else if (trueX >= i && trueX < (i + currentDimLength/2) && trueY >= (j + currentDimLength/2) && trueY < (j + currentDimLength)) {
  			//Sets the 3 consecutive 1X1 tiles (which makes an L shape) to true at the center most of the square where the quadrants have no marked tile to true
  			//Places an L shaped tile at the center of square where it does not cover the quadrant that already has a marked tile
  			square[i + (currentDimLength/2) - 1][j + (currentDimLength/2) - 1] = true;
  			square[i + (currentDimLength/2)][j + (currentDimLength/2) - 1] = true;
  			square[i + (currentDimLength/2)][j + (currentDimLength/2)] = true;
  			
  			//Add to coordinates the 3 related coordinates of the filled tiles using the L shaped tile, followed by a divider
  			coordinates += "(" + (i + (currentDimLength/2) - 1) + ", " + (j + (currentDimLength/2) - 1) + ") " + "(" + (i + (currentDimLength/2)) + ", " + (j + (currentDimLength/2) - 1) + ") " + "(" + (i + (currentDimLength/2)) + ", " + (j + (currentDimLength/2)) + ") " + ";  " + '\n';
  		}
  		
  		//Bottom left quadrant contains the marked(true) tile
  		else if (trueX >= (i + currentDimLength/2) && trueX < (i + currentDimLength) && trueY >= j && trueY < (j + currentDimLength/2)) {
  			//Sets the 3 consecutive 1X1 tiles (which makes an L shape) to true at the center most of the square where the quadrants have no marked tile to true
  			//Places an L shaped tile at the center of square where it does not cover the quadrant that already has a marked tile
  			square[i + (currentDimLength/2) - 1][j + (currentDimLength/2) - 1] = true;
  			square[i + (currentDimLength/2) - 1][j + (currentDimLength/2)] = true;
  			square[i + (currentDimLength/2)][j + (currentDimLength/2)] = true;
  			
  			//Add to coordinates the 3 related coordinates of the filled tiles using the L shaped tile, followed by a divider
  			coordinates += "(" + (i + (currentDimLength/2) - 1) + ", " + (j + (currentDimLength/2) - 1) + ") " + "(" + (i + (currentDimLength/2) - 1) + ", " + (j + (currentDimLength/2)) + ") " + "(" + (i + (currentDimLength/2)) + ", " + (j + (currentDimLength/2)) + ") " + ";  " + '\n';
  		}
  		
  		//Bottom right quadrant contains the marked(true) tile
  		else {
  			//Sets the 3 consecutive 1X1 tiles (which makes an L shape) to true at the center most of the square where the quadrants have no marked tile to true
  			//Places an L shaped tile at the center of square where it does not cover the quadrant that already has a marked tile
  			square[i + (currentDimLength/2) - 1][j + (currentDimLength/2) - 1] = true;
  			square[i + (currentDimLength/2)][j + (currentDimLength/2) - 1] = true;
  			square[i + (currentDimLength/2) - 1][j + (currentDimLength/2)] = true;
  			
  			//Add to coordinates the 3 related coordinates of the filled tiles using the L shaped tile, followed by a divider
  			coordinates += "(" + (i + (currentDimLength/2) - 1) + ", " + (j + (currentDimLength/2) - 1) + ") " + "(" + (i + (currentDimLength/2)) + ", " + (j + (currentDimLength/2) - 1) + ") " + "(" + (i + (currentDimLength/2) - 1) + ", " + (j + (currentDimLength/2)) + ") " + ";  " + '\n';
  		}
  		
  		//Recursively call the tiling method on all 4 quadrants of the square 
			coordinates += tiling(square, i, j, currentDimLength/2) + tiling(square, i, j + currentDimLength/2, currentDimLength/2) + tiling(square, i + currentDimLength/2, j, currentDimLength/2) + tiling(square, i + currentDimLength/2, j + currentDimLength/2, currentDimLength/2);
  	}
  	
  	//Returns the coordinates of all filled tiles in the square, in related groups of of 3 
  	return coordinates;
  }
}
