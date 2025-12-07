package org.pneditor.petrinet.models.kewan;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a Petri Net consisting of Places, Transitions, and Arcs.
 * <p>
 * This class provides methods to add, delete, and manipulate the components of the Petri Net,
 * as well as to fire transitions based on the current state of the net.
 * </p>
 * 
 * @author MARBEUF Kewan, SARDINHA Heitor
 */
public class PetriNet {
	
	private List<Transition> transitions;
	private List<Place> places;
	private List<Arc> arcs;

	
	//----------------CONSTRUCTORS-----------------//
	
	public PetriNet(List<Place> places, List<Transition> transitions, List<Arc> arcs){
		this.places = places;
		this.transitions = transitions;
		this.arcs = arcs;
	};
	
	public PetriNet(){
		this.transitions = new ArrayList<Transition>();
		this.places = new ArrayList<Place>();
		this.arcs = new ArrayList<Arc>();
	};

	//-----------------HELPER METHODS-----------------//
	
	/**
	 * Checks if there already is an Arc with the same origin and destination in the PetriNet.
	 * 
	 * @param candidate the Arc to be checked for duplication
	 * @return {@code True} if the Arc is a duplicate, false otherwise
	 */
	public boolean isArcDuplicate(Arc candidate) {
	    if (candidate == null) return false;

	    Place p = candidate.getPlace();
	    Transition t = candidate.getTransition();

	    for (Arc arc : this.arcs) {

	        // Must be the same endpoints to even be considered a duplicate
	        if (!arc.getPlace().equals(p) || !arc.getTransition().equals(t)) continue;

	        // Duplicate only if direction/kind matches (P->T vs T->P)
	        boolean sameDirection =
	                (arc instanceof ArcIn  && candidate instanceof ArcIn) ||
	                (arc instanceof ArcOut && candidate instanceof ArcOut);

	        if (sameDirection) {
	            return true; // same endpoints + same direction => duplicate
	        }
	    }
	    return false;
	}
	
	//-----------------ADD METHODS-----------------//
	
	/**
	 * Adds a Place to the PetriNet
	 * @param tokenNumber
	 * @return an object representing the newly created Place
	 */
	public Place addPlace(int tokenNumber) {
		Place newPlace = new Place(tokenNumber);
		this.places.add(newPlace);
		return newPlace;
	};
	
	/**
	 * Adds a Transition to the PetriNet
	 * @return an object representing the newly created Transition
	 */
	public Transition addTransition() {
		Transition newTransition = new Transition();
		this.transitions.add(newTransition);
		return newTransition;
	};
	
	/**
	 * Adds an ArcIn to the PetriNet
	 * <p>
	 * An ArcIn connects a Place to a Transition, its weight must be positive.
	 * @param weight
	 * @param origin
	 * @param destination
	 * @return
	 */
	public ArcIn addArcIn(int weight, Place origin, Transition destination) {
		ArcIn newArc = new ArcIn(weight, origin, destination);
		
		
		if (this.isArcDuplicate(newArc)){
			throw new IllegalArgumentException("Duplicate ArcIn cannot be added.");
		}
		
		if (weight <= 0) {
			throw new IllegalArgumentException("ArcIn weight must be positive.");
		}
		
		
		this.arcs.add(newArc);
		origin.getArcs().add(newArc);
		destination.getArcsIn().add(newArc);
		return newArc;
	};
	
	/**
	 * Adds an ArcOut to the PetriNet
	 * <p>
	 * An ArcOut connects a Transition to a Place. Its weight must be non-negative.
	 * @param weight
	 * @param destination
	 * @param origin
	 * @return
	 */
	public ArcOut addArcOut(int weight, Place destination, Transition origin) {
		ArcOut newArc = new ArcOut(weight, destination, origin);
		
		if (this.isArcDuplicate(newArc)){
			throw new IllegalArgumentException("Duplicate ArcOut cannot be added.");
		}
		
		if (weight < 0) {
			throw new IllegalArgumentException("ArcOut weight must be non-negative.");
		}
		
	
		this.arcs.add(newArc);
		destination.getArcs().add(newArc);
		origin.getArcsOut().add(newArc);
		return newArc;
	};
	
	/**
	 * Adds a ZeroArc to the PetriNet
	 * <p>
	 * A ZeroArc connects a Place to a Transition. It does not have a weight.
	 * @param origin
	 * @param destination
	 * @return
	 */
	public ZeroArc addZeroArc(Place origin, Transition destination) {
		ZeroArc newArc = new ZeroArc(origin, destination);
		
		
		if (this.isArcDuplicate(newArc)){
			throw new IllegalArgumentException("Duplicate ArcIn cannot be added.");
		}
	
	
		this.arcs.add(newArc);
		origin.getArcs().add(newArc);
		destination.getArcsIn().add(newArc);
		return newArc;
	};
	
	/**
	 * Adds a CleaningArc to the PetriNet
	 * <p>
	 * A CleaningArc connects a Place to a Transition. It does not have a weight.
	 * @param origin
	 * @param destination
	 * @return
	 */
	public CleaningArc addCleaningArc(Place origin, Transition destination) {
		CleaningArc newArc = new CleaningArc(origin, destination);
		
		if (this.isArcDuplicate(newArc)){
			throw new IllegalArgumentException("Duplicate CleaningArc cannot be added.");
		}
		
		this.arcs.add(newArc);
		origin.getArcs().add(newArc);
		destination.getArcsIn().add(newArc);
		return newArc;
	};
	

	//-----------------SET METHODS-----------------//

	/**
	 * Sets the weight of an Arc in the PetriNet
	 * @param arc the Arc whose weight is to be set
	 * @param weight the new weight for the Arc
	*/
	public void setWeightArc(Arc arc, int weight) {
		arc.setWeight(weight);
	};
	
	/**
	 * Sets the number of tokens in a Place in the PetriNet
	 * @param place the Place whose tokens are to be set
	 * @param tokens the new number of tokens for the Place
	*/
	public void setTokenPlace(Place place, int tokens) {
		place.setTokens(tokens);
	}
	
	//-----------------DELETE METHODS-----------------//


	/**
	 * Removes an Arc from the PetriNet
	 * 
	 * <p>
	 * Also removes it from its respective transition and place
	 * </p>
	 * 
	 * @param arcId the id of the arc that is being removed.
	*/
	public void deleteArc(int arcId) {
		Arc arcToDelete = getArc(arcId);
		Transition transition = arcToDelete.getTransition();
		Place place = arcToDelete.getPlace();
		// remove arc references from place, transition	and the petri net
		transition.removeArc(arcId);
		place.removeArc(arcId);
		this.arcs.remove(arcToDelete);
	}
	
	/**
	 * Deletes a Place and all its associated Arcs from the Petri net.
	 * <p>
	 * This method performs a complete removal of the specified place:
	 * <ul>
	 *   <li>Finds the place in the Petri net by its unique ID.</li>
	 *   <li>Removes all arcs connected to it from their respective Transitions.</li>
	 *   <li>Removes those arcs from the Petri net's global arc list.</li>
	 *   <li>Finally, removes the place itself from the Petri net.</li>
	 * </ul>
	 * </p>
	 *
	 * @param place the Place to be deleted
	 * @throws NullPointerException if the given place is null
	*/
	public void deletePlace(String placeId) {
		Place placeToDelete = getPlace(placeId);
		//delete all the Arcs to nearby transition 
		for(Arc arc : placeToDelete.getArcs()) {
			Transition transition = arc.getTransition();
			transition.removeArc(arc.getId());
		}
		// delete all arcs from petri net
		for(Arc arc : placeToDelete.getArcs()) {
			this.arcs.remove(arc);
		}
		// remove place from petri net
		this.places.remove(placeToDelete);
	}
	
	/**
	 * Deletes a Transition and all its associated Arcs from the Petri net.
	 * <p>
	 * This method performs a complete removal of the specified transition:
	 * <ul>
	 *   <li>Finds the transition in the Petri net by its unique ID.</li>
	 *   <li>Removes all incoming and outgoing arcs connected to it from their respective Places.</li>
	 *   <li>Removes those arcs from the Petri net's global arc list.</li>
	 *   <li>Finally, removes the transition itself from the Petri net.</li>
	 * </ul>
	 * </p>
	 *
	 * @param transition the Transition to be deleted
	 * @throws NullPointerException if the given {@code transition} is {@code null}
	*/
	public void deleteTransition(String id) {
		Transition transitionToDelete = getTransition(id);
		//delete all the Arcs to nearby places 
		for(Arc arc : transitionToDelete.getArcsIn()) {
			Place place = arc.getPlace();
			place.removeArc(arc.getId());
		}
		for(Arc arc : transitionToDelete.getArcsOut()) {
			Place place = arc.getPlace();
			place.removeArc(arc.getId());
		}
		// delete all arcs from petri net
		for(Arc arc : transitionToDelete.getArcsIn()) {
			this.arcs.remove(arc);
		}
		for(Arc arc : transitionToDelete.getArcsOut()) {
			this.arcs.remove(arc);
		}
		// remove transition from petri net
		this.transitions.remove(transitionToDelete);
	}

	
	//-----------------FIRE -----------------//
	/**
	 * Fires a given transition in the Petri net.
	 * <p>
	 * Checks if the transition is fireable and fires it.
	 * Firing a transition consumes tokens from its input places and produces tokens in its output places
	 * according to the weights of the connecting arcs.
	 * </p>
	 *
	 * @param target the {@link Transition} to be fired
	 * @throws IllegalStateException if the transition is not fireable
	 * @see Transition#isFireable()
	 * @see Transition#fire()
	*/
	public void fire(Transition target) {
		boolean fireable = target.isFireable();
		if(fireable) {
			target.fire();
		}
	}
	

	//-----------------GET METHODS-----------------//
	/**
	 * Retrieves the list of places in the Petri net.
	 */
	public List<Place> getPlaces(){
		return this.places;
	}

	/**
	 * Retrieves a Place by its unique identifier.
	 * 
	 * @param id the unique identifier of the Place
	 * @return the Place with the specified id
	 * @throws NullPointerException if no Place with the specified id is found
	 */
	public Place getPlace(String id) {
		for(Place p : this.places) {
			if(p.getId().equals(id)) {
				return p;
			}
		}
		throw new NullPointerException("No place found with id: " + id);
	}
	
	/**
	 * Retrieves the list of transitions in the Petri net.
	 */
	public List<Transition> getTransitions(){
		return this.transitions;
	}

	/**
	 * Retrieves a Transition by its unique identifier.
	 * 
	 * @throws NullPointerException if no Transition with the specified id is found
	 */
	public Transition getTransition(String id) {
		for(Transition t : this.transitions) {
			if(t.getId().equals(id)) {
				return t;
			}
		}
		throw new NullPointerException("No transition found with id: " + id);
	}
	
	/**
	 * Retrieves the list of arcs in the Petri net.
	 */
	public List<Arc> getArcs(){
		return this.arcs;
	}

	/**
	 * Retrieves an Arc by its unique identifier.
	 * 
	 * @throws NullPointerException if no Arc with the specified id is found
	 */
	public Arc getArc(int id) {
		for(Arc a : this.arcs) {
			if(a.getId() == id) {
				return a;
			}
		}
		throw new NullPointerException("No arc found with id: " + id);
	}
	
	@Override
	public String toString() {
		String stringToReturn = "Petri Net with " + this.places.size() + " places, " + this.transitions.size() + " transitions, and " + this.arcs.size() + " arcs.\n";
		stringToReturn += "Places:\n";
		for (Place place : this.places) {
			stringToReturn += place.toString() + "\n";
		}
		stringToReturn += "Transitions:\n";
		for (Transition transition : this.transitions) {
			stringToReturn += transition.toString() + "\n";
		}
		return stringToReturn;
	}
	
	//-----------------MAIN METHOD FOR TESTING-----------------//
	public static void main(String[] args) {
		PetriNet pn = new PetriNet();
		
		Place p1 = pn.addPlace(5);
		Place p2 = pn.addPlace(0);
		Place p3 = pn.addPlace(0);
		Place p4 = pn.addPlace(0);
		Place p5 = pn.addPlace(0);
		Place p6 = pn.addPlace(0);
		
		Transition t1 = pn.addTransition();
		Transition t2 = pn.addTransition();
		Transition t3 = pn.addTransition();
		Transition t4 = pn.addTransition();
		
		ArcIn ai1 = pn.addArcIn(1, p1, t1);
		ArcOut ao1 = pn.addArcOut(1, p2, t1);
		ArcOut ao2 = pn.addArcOut(2, p3, t1);
		ArcOut ao7 = pn.addArcOut(2, p6, t1);
		
		ArcIn ai2 = pn.addArcIn(1, p2, t2);
		ArcIn ai3 = pn.addArcIn(1, p3, t2);
		ArcOut ao3 = pn.addArcOut(1, p4, t2);
		ArcOut ao4 = pn.addArcOut(1, p5, t2);
		
		ArcIn ai4 = pn.addArcIn(1, p5, t3);
		ArcOut ao5 = pn.addArcOut(1, p1, t3);
		
		ZeroArc za1 = pn.addZeroArc(p1, t4);
		ArcOut ao6 = pn.addArcOut(3, p6, t4);
		

		System.out.println("Petrinet state before firing:");
		System.out.println(pn.toString());
		System.out.println("Firing all transitions...\n");
		
		for (Transition t : pn.getTransitions()) {
			pn.fire(t);
		}
		
		System.out.println("Petrinet state after firing:");
		System.out.println(pn.toString());
		
	}
}
