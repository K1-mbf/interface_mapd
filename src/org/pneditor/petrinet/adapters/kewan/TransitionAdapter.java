package org.pneditor.petrinet.adapters.kewan;

import org.pneditor.petrinet.AbstractTransition;
import org.pneditor.petrinet.models.kewan.Transition;

public class TransitionAdapter extends AbstractTransition{

    Transition modelTransition;

    public TransitionAdapter(String label) {
        super(label);
        this.modelTransition = new Transition();
    }

    public Transition getModelTransition() {
        return this.modelTransition;
    }
    
}
