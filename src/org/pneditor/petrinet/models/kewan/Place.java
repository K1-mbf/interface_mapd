package org.pneditor.petrinet.models.kewan;
import java.util.ArrayList;
import java.util.List;


/** Class representing a Place in a Petri Net.
 * <p>
 * Holds tokens and is connected to Transitions via Arcs.
 * <p>
 * Parameters:
 * <ul>
 * <li> id: Unique identifier for the Place. </li>
 * <li> tokens: Stores the number of tokens in a Place. </li>
 * <li> arcs: List of all the arcs that either enter or leave the Place. </li>
 * </ul>
 * 
*/
public class Place {
    
    private String id; //Unique identifier for the Place.
    private static int nextID = 1;
    private int tokens; //Stores the number of tokens in a Place.
    private List<Arc> arcs = new ArrayList<>(); //List of all the arcs that either enter or leave the Place.


    /**
     * Initializes a {@link Place} from the Petri with its unique identifier.
     * <p>
     * This method starts a Place with a specified number of tokens and a unique ID.
     * </p>
     *
     * @param tokens the number of tokens in the Place when it is created.
     * 
    */
    public Place(int tokens) {
        this.id = "P" + Place.nextID++;
        this.tokens = tokens;
    }

    /**Initializes a {@link Place} with 0 tokens if a number of tokens was not specified
    */
    public Place() {
        this(0);
    }

    /**
     * Removes an {@link Arc} from the Petri net by its unique identifier.
     * <p>
     * This method iterates through the list of arcs in the Petri net and removes
     * the first one that matches the specified ID. If no matching arc is found,
     * an error message is printed to the standard output.
     * </p>
     *
     * @param arcId the unique identifier of the {@link Arc} to remove
     *
     * @throws NullPointerException if {@code arcId} is {@code null}
     *
    */
    public void removeArc(int arcId) {
        int flag = 0;
        for (Arc arc : arcs) {
            if (arc.getId() == arcId) {
                arcs.remove(arc);
                flag++;
                break;
            }
        }
        if (flag == 0) {
            throw new NullPointerException("No arc found with id: " + arcId);
        }
    }
    
    /**
     * Returns the id of the Place.
    */
    public String getId() {
        return id;
    }

    /**
     * Returns the current number of tokens in a Place.
    */
    public int getTokens() {
        return tokens;
    }

    /**
     * Returns all Arcs associated with a Place.
    */
    public List<Arc> getArcs() {
        return arcs;
    }

    /**
     * Changes the current number of tokens in a Place.
    */
    public void setTokens(int tokens) {
        if (tokens < 0) {
			throw new IllegalArgumentException("Number of tokens cannot be negative.");
		}
    	this.tokens = tokens;
    }
    
    /**
	 * Adds tokens to the Place.
	 *  
	 * @param tokens The number of tokens to add
	 * @throws IllegalArgumentException If the number of tokens to add is negative
	 */
    public void addTokens(int tokens) {
    	if(tokens >= 0) this.setTokens(this.getTokens() + tokens);
    	else throw new IllegalArgumentException("Number of tokens to add must be non-negative.");
    }
    
    /**
     * Removes tokens from the Place.
     * 
     * @param tokens The number of tokens to remove
     * @throws IllegalArgumentException If the number of tokens to remove is negative
     */
    public void removeTokens(int tokens) {
    	if(tokens >= 0)this.setTokens(this.getTokens() - tokens);
    	else throw new IllegalArgumentException("Number of tokens to remove must be non-negative.");
    }

    /**
     * String representation of a Place.
     * <p>
     * The returned string includes the place's unique identifier and
     * its current number of tokens, formatted as:
     * <pre>
     * Place{id=PLACE_ID, tokens=TOKEN_COUNT}
     * </pre>
     * </p>
     * 
     * @return a string describing this {@code Place}, including its ID and token count
    */
    @Override
    public String toString() {
        return "Place{" + "id=" + id + ", tokens=" + tokens + '}';
    }
}
