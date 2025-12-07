package org.pneditor.petrinet.models.kewan;

import java.util.ArrayList;
import java.util.List;

public class Transition {

    private List<ArcIn> arcsIn = new ArrayList<>(); 
    private List<ArcOut> arcsOut = new ArrayList<>();
    private String id;
    private static int idCounter = 1;
    
    /**
     * Constructor for Transition
     * 
     */
    public Transition() {
        this.id = "T" + Transition.idCounter++;
    }


    /** 
     * Checks if the transition is fireable.
     * <p>
     * A transition is considered fireable if all its input arcs are fireable.
     * </p>
     */
    public boolean isFireable() {
        boolean fireable = true;
        for (ArcIn arc : arcsIn) {
            fireable &= arc.isFireable();
        }
        return fireable;
    }


    /**
     * Fires all input and output arcs of the transition.
     */
    public void fire() {
    	if (!this.isFireable()) {
			throw new IllegalStateException("Transition "+this.getId()+" is not fireable.");
		}
    	
        for (ArcIn arc : arcsIn) {
            arc.fire();
        }
        for (ArcOut arc : arcsOut) {
            arc.fire();
        }
    }


    /**
     * Removes an arc with the given id from the transition.
     * <p>
     * Searches for all arcs of the transition and removes the one with the matching id.
     * </p>
     * @param id the id of the arc to be removed
     * @throws NullPointerException if no arc with the given id is found
     */
    public void removeArc(int id){
        int flag = 0;
        for (ArcIn arc : arcsIn) {
            if (arc.getId() == id) {
                arcsIn.remove(arc);
                return;
            }
        }
        for (ArcOut arc : arcsOut) {
            if (arc.getId() == id) {
                arcsOut.remove(arc);
                return;
            }
        }
        if (flag == 0){
            throw new NullPointerException("No arc with the given id found.");
        }
    }

    /**
     * Gets the list of input arcs.
     */
    public List<ArcIn> getArcsIn() {
        return arcsIn;
    }

    /**
     * Gets the list of output arcs.
     */
    public List<ArcOut> getArcsOut() {
        return arcsOut;
    }

    /**
     * Returns a string representation of this {@code Transition}.
     * <p>
     * The returned string includes the transition's number of input and output arcs,
     * formatted as:
     * <pre>
     * Transition with X input arcs and Y output arcs.
     * arcsIn:
     * [list of input arcs]
     * arcsOut:
     * [list of output arcs]
     * </pre>
     * </p>
     *
     * @return a string describing this Transition, including its input and output arc count
    */
    @Override
    public String toString() {
        String stringToReturn = "Transition " + this.id + ":{";
        
        if (arcsIn.isEmpty() && arcsOut.isEmpty()) {
			stringToReturn += "No arcs associated.";
		}
        else stringToReturn += "\n";
        
        if (!arcsIn.isEmpty()) {
        	stringToReturn += "arcsIn:\n";
            for (Arc arc : arcsIn) {
                stringToReturn += "  " +  arc.toString() + "\n";
            }
		}
        
        if (!arcsOut.isEmpty()) {
        	stringToReturn += "arcsOut:\n";
            for (Arc arc : arcsOut) {
                stringToReturn += "  " + arc.toString() + "\n";
            }
        }
        
        stringToReturn += "}";
        return stringToReturn;
    }

    /** 
     * Gets the id of the transition.
     */
    public String getId() {
        return id;
    }
}
