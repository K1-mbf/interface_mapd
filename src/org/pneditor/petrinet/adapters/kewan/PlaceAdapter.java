package org.pneditor.petrinet.adapters.kewan;
import org.pneditor.petrinet.AbstractPlace;
import org.pneditor.petrinet.models.kewan.*;;

public class PlaceAdapter extends AbstractPlace {
    
    private Place modelPlace;

    public PlaceAdapter(String label) {
        super(label);
        this.modelPlace = new Place();
    }

    @Override
    public void addToken() {
        this.modelPlace.addTokens(1);
    }

    @Override
    public void removeToken() {
        this.modelPlace.removeTokens(1);
    }

    @Override
    public int getTokens() {
        return this.modelPlace.getTokens();
    
    }

    @Override
    public void setTokens(int tokens) {
        this.modelPlace.setTokens(tokens);
    }

    public Place getModelPlace() {
        return this.modelPlace;
    }
    
}
