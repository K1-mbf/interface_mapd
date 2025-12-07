package org.pneditor.petrinet.models.kewan;

/** Class representing an Arc in a Petri Net, an Arc can be either an input arc or an output arc.
 * <p>
 * Parameters:
 * <ul>
 * <li> Weight: number of tokens to be consumed or produced by the arc </li>
 * <li> Transition: the Transition object connected to this arc </li>
 * <li> Place: the Place object connected to this arc </li>
 * <li> Id: unique identifier for the arc </li>
 * </ul>
 *  
*/
public class Arc {
    private int weight;
    private Place place;
    private Transition transition;
    private int id;
    private static int idCounter = 1;

    /**
    * Initializes an Arc, takes a weight, a place, and a transition as arguments
    * @param weight
    * @param place 
    * @param transition
    */
    public Arc(int weight, Place place, Transition transition) {
        this.weight = weight;
        this.place = place;
        this.transition = transition;
        this.id = idCounter++;
    }

    /**
     * Function for getting the weight of an Arc
     */
    public int getWeight() {
        return weight;
    }
    
    /**
    * Function for updating the weight of an Arc 
    */
    public void setWeight(int weight) {
        this.weight = weight;
    }

    /**
     * Function for getting the Place connected to an Arc
     */ 
    public Place getPlace() {
        return place;
    }
    
    
    /**
	 * Function for getting the Transition connected to an Arc
	 */
    public Transition getTransition() {
        return transition;
    }
    
	/**
	 * Function for getting the id of an Arc
	 */
    public int getId() {
        return id;
    }

}
