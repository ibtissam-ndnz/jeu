package semaphore.util;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractModeleEcoutable implements ModeleEcoutable{
	
	public List<EcouteurModele> ecouteurs = new ArrayList<>();
	
	public void ajoutEcouteur(EcouteurModele e){
		if (!this.ecouteurs.contains(e)){
			this.ecouteurs.add(e);
		}
	}
	
	public void retraitEcouteur(EcouteurModele e){
		if (this.ecouteurs.contains(e)){
			this.ecouteurs.remove(e);
		}
	}
	
	protected void fireChangement() {
		for (EcouteurModele e : this.ecouteurs) {
		    e.modeleMisAJour(this); 
		}
    }
	
}
