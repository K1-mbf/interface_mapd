package org.pneditor.petrinet.models.kewan;

/** Class representing an input Arc in a Petri Net
 * <p>
 * An input Arc connects a Place to a Transition 
 * and consumes tokens from the Place when the Transition fires.
 * <p>
 * Inherits from the Arc class.
 * 
 */
public class ArcIn extends Arc {
    /**
     * Constructor for ArcIn
     * 
     * @param weight     the weight of the arc
     * @param place      the origin of the arc
     * @param transition the destination of the arc
     */
    public ArcIn(int weight, Place place, Transition transition) {
        super(weight, place, transition);
    }

    /**
     * Checks if the arc is fireable
     * 
     * @return true if the place has enough tokens to fire the arc, false otherwise
     */
    public boolean isFireable() {
        return this.getPlace().getTokens() >= getWeight();
    }

    /**
     * Fires the arc, removing tokens from the place
     */
    public void fire() {
        getPlace().setTokens(getPlace().getTokens() - getWeight());
    }

    /**
     * Used for printing the ArcIn object
     * 
     * @return a string describing the arc
     */
    @Override
    public String toString() {
        return "ArcIn with weight " + getWeight() + "; Place(" + getPlace().getId() + ") --> Transition (" + getTransition().getId() + ")";
    }
}