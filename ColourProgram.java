import java.util.List;
import java.util.ArrayList;

public class ColourProgram extends Colour{


    //Constructor
    public ColourProgram(String name, int red, int green, int blue) {
        super(name, red, green, blue);
    }
    
	public static void main(String[] args) {
		
		// create an arralist for Colour objects
		List<Colour> colours = new ArrayList<Colour>();
		
		// add to the list 5 newly created objects
		Colour red = new Colour("red", 255, 0, 0);
		colours.add(red);
		colours.add(new Colour("blue", 0, 255, 0));
		colours.add(new Colour("green", 0, 0, 255));
		colours.add(new Colour("magenta", 255, 255, 0));
		colours.add(new Colour("orange", 255, 165, 0));

		//Print all the colours
		System.out.println("ALL THE COLOURS");
		for (Colour c : colours) {
			System.out.println(c);
		}
		System.out.println();

		// print the colour in position 2
		System.out.println("In position 2: " + colours.get(2));
		System.out.println();
		// find and print the colour(s) with the maximum blue value and their position inside the arraylist
		int maxBlue = 0;
		for (Colour c : colours) {
			if(c.getBlue() > maxBlue)
				maxBlue = c.getBlue();
		}

		for (Colour c : colours) {
			if(c.getBlue() == maxBlue) {
				System.out.println(c + "has a max blue value of: " + maxBlue);
				System.out.println("and is located in position: " + colours.indexOf(c));
				System.out.println();
			}
		}
		System.out.println();
		
		//Create a new violet colour
		Colour violet = new Colour("violet", 127, 0, 255);			

		//Add it to the arralist
		colours.add(violet);

		//print the position of this last colour using its reference (name)
		System.out.println("Object violet is located in position: " + colours.indexOf(violet));
		
		
	}

}