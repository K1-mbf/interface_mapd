package org.pneditor.petrinet.models.kewan;

/** Class representing an output Arc in a Petri Net
 * <p>
 * An ArcOut connects a Transition to a Place and adds tokens to the Place when fired.
 * <p>
 * Inherits from the Arc class.
 */
public class ArcOut extends Arc{
    /**
     * Constructor for ArcOut
     * 
     * @param weight     the weight of the arc
     * @param place      the place to which the arc goes
     * @param transition the transition from which the arc comes
     */
    public ArcOut(int weight, Place place, Transition transition) {
        super(weight, place, transition);
    }

    /**
     * Fires the arc, adding tokens to the associated place.
     */
    public void fire() {
        getPlace().setTokens(getPlace().getTokens() + getWeight());
    }

    /**
     * String representation of the ArcOut
     * <p>
     * The returned string includes the weight of the arc, the unique identifier of the transition,
     * and the unique identifier of the place, formatted as:
     * <pre>
     * ArcOut with weight WEIGHT; Transition (ID) --> Place (ID)
     * </pre>
     * </p>
     * 
     * @return A string describing the arc
     */
    @Override
    public String toString() {
        return "ArcOut with weight " + getWeight() + "; Transition (" + getTransition().getId() + ") --> Place (" + getPlace().getId() + ")";
    }
}
