package org.pneditor.petrinet.models.kewan;

/** Class representing a Cleaning Arc in a Petri Net.
 * <p>
 * A CleaningArc connects a Place to a Transition and removes all tokens from the Place when fired.
 * <p>
 * Inherits from the ArcIn class.
 */
public class CleaningArc extends ArcIn {
    /**
     * Constructor for CleaningArc.
     * 
     * @param weight     the weight of the arc
     * @param place      the place from which the arc comes
     * @param transition the transition to which the arc goes
     */
    public CleaningArc(Place place, Transition transition) {
        super(0, place, transition);
    }

    /**
     * Fires the arc, removing all tokens from the place.
     */
    @Override
    public void fire() {
        getPlace().setTokens(0);
    }

    /**
     * String representation of a CleaningArc.
     * <p>
     * The returned string includes the place's unique identifier and
     * its current number of tokens, formatted as:
     * <pre>
     * CleaningArc; Place (ID) --> Transition (ID)
     * </pre>
     * </p>
     * 
     * @return A string describing the arc.
     */
    @Override
    public String toString() {
        return "CleaningArc; Place (" + getPlace().getId() + ") --> Transition (" + getTransition().getId() + ")";
    }
}
