package org.pneditor.petrinet.adapters.kewan;

import org.pneditor.petrinet.AbstractArc;
import org.pneditor.petrinet.AbstractNode;
import org.pneditor.petrinet.AbstractPlace;
import org.pneditor.petrinet.ResetArcMultiplicityException;
import org.pneditor.petrinet.models.kewan.Arc;
import org.pneditor.petrinet.models.kewan.Place;
import org.pneditor.petrinet.models.kewan.Transition;  

public class ArcAdapter extends AbstractArc{

    private Arc modelArc;
    private String arcType; // "in" "out" "reset" "inhibitory"
    public ArcAdapter (Place place, Transition transition,String arcType) {
        super();
        
        //modelArc = new Arc(1, (Place) place, (Transition) transition,);
    }

    @Override
    public AbstractNode getSource() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSource'");
    }

    @Override
    public AbstractNode getDestination() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDestination'");
    }

    @Override
    public boolean isReset() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isReset'");
    }

    @Override
    public boolean isRegular() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isRegular'");
    }

    @Override
    public boolean isInhibitory() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isInhibitory'");
    }

    @Override
    public int getMultiplicity() throws ResetArcMultiplicityException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMultiplicity'");
    }

    @Override
    public void setMultiplicity(int multiplicity) throws ResetArcMultiplicityException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setMultiplicity'");
    }
    
}
