package org.pneditor.petrinet.adapters.kewan;

import javax.lang.model.util.AbstractAnnotationValueVisitor14;
import javax.swing.AbstractAction;
import org.pneditor.petrinet.AbstractTransition;
import org.pneditor.petrinet.PetriNetInterface;
import org.pneditor.petrinet.ResetArcMultiplicityException;
import org.pneditor.petrinet.UnimplementedCaseException;
import org.pneditor.petrinet.AbstractArc;
import org.pneditor.petrinet.AbstractNode;
import org.pneditor.petrinet.AbstractPlace;

public class PetriNetAdapter extends  PetriNetInterface {

	public PetriNetAdapter() {
		super();
	}

	@Override
	public AbstractPlace addPlace() {
		AbstractPlace place = new PlaceAdapter("");
		this.getPlaces().add(place);
		return place;
	}

	@Override
	public AbstractTransition addTransition() {
		AbstractTransition transition = new TransitionAdapter("");
		this.getTransitions().add(transition);
		return transition;
	}

	@Override
	public AbstractArc addRegularArc(AbstractNode source, AbstractNode destination) throws UnimplementedCaseException {
		if (source.isPlace()){
			AbstractArc arc = new ArcAdapter(((PlaceAdapter) source).getModelPlace(), ((TransitionAdapter) destination).getModelTransition(),"in");
			return arc;
		}
		else {
			AbstractArc arc = new ArcAdapter(((PlaceAdapter) destination).getModelPlace(), ((TransitionAdapter) source).getModelTransition(),"out");
			return arc;
		}
	}

	@Override
	public AbstractArc addInhibitoryArc(AbstractPlace place, AbstractTransition transition)
			throws UnimplementedCaseException {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'addInhibitoryArc'");
	}

	@Override
	public AbstractArc addResetArc(AbstractPlace place, AbstractTransition transition)
			throws UnimplementedCaseException {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'addResetArc'");
	}

	@Override
	public void removePlace(AbstractPlace place) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'removePlace'");
	}

	@Override
	public void removeTransition(AbstractTransition transition) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'removeTransition'");
	}

	@Override
	public void removeArc(AbstractArc arc) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'removeArc'");
	}

	@Override
	public boolean isEnabled(AbstractTransition transition) throws ResetArcMultiplicityException {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'isEnabled'");
	}

	@Override
	public void fire(AbstractTransition transition) throws ResetArcMultiplicityException {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'fire'");
	}
	

	


	

}
