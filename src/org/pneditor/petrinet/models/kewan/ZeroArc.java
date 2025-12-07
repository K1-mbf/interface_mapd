package org.pneditor.petrinet.models.kewan;

/**
 * Represents a Zero Arc in a Petri Net, which allows a transition to fire
 * only when the connected place has zero tokens.
 * the fire() method does nothing if the weight is at zero so it is not overridden here.
 */
public class ZeroArc extends ArcIn{
    /**
     * Constructor for ZeroArc
     * 
     * @param place      the place from which the arc comes
     * @param transition the transition to which the arc goes
     */
    public ZeroArc(Place place, Transition transition) {
        super(0, place, transition);
    }
    /**
     * Checks if the arc is fireable
     * 
     * @return true if the place has zero tokens, false otherwise
     */
    @Override
    public boolean isFireable() {
        return getPlace().getTokens() == 0;
    }
    /**
     * String representation of the ZeroArc
     * <p>
     * The returned string includes the unique identifier of the place and the transition,
     * formatted as:
     * <pre>
     * ZeroArc; Place (ID) --> Transition (ID)
     * </pre>
     * </p>
     * @return a string describing the arc
     */
    @Override
    public String toString() {
        return "ZeroArc; Place (" + getPlace().getId() + ") --> Transition (" + getTransition().getId() + ")";
    }
}
