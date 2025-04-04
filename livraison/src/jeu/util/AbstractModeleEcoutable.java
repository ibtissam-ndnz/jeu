package jeu.util;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe abstraite `AbstractModeleEcoutable` représente un modèle qui peut être écouté par des objets 
 * qui implémentent l'interface `EcouteurModele`. Cette classe fournit des méthodes pour ajouter ou retirer 
 * des écouteurs, et pour notifier ces écouteurs en cas de changement dans l'état du modèle.
 * Elle sert de base pour d'autres classes qui nécessitent un système de notification de type observateur.
 */
public abstract class AbstractModeleEcoutable implements ModeleEcoutable {
    
    public List<EcouteurModele> ecouteurs = new ArrayList<>();

    /**
     * Ajoute un écouteur à la liste des écouteurs si celui-ci n'est pas déjà présent.
     * Cela permet de suivre les changements du modèle en temps réel.
     *
     * @param e L'écouteur à ajouter. Celui-ci doit implémenter l'interface `EcouteurModele`.
     */
    public void ajoutEcouteur(EcouteurModele e) {
        if (!this.ecouteurs.contains(e)) {
            this.ecouteurs.add(e);
        }
    }

    /**
     * Retire un écouteur de la liste des écouteurs si celui-ci est présent.
     * Cela arrête la notification des changements pour cet écouteur.
     *
     * @param e L'écouteur à retirer. Celui-ci doit implémenter l'interface `EcouteurModele`.
     */
    public void retraitEcouteur(EcouteurModele e) {
        if (this.ecouteurs.contains(e)) {
            this.ecouteurs.remove(e);
        }
    }

    /**
     * Notifie tous les écouteurs enregistrés qu'un changement a eu lieu dans l'état du modèle.
     * Chaque écouteur est appelé pour mettre à jour son état en fonction des changements.
     * Cette méthode est généralement appelée lorsqu'un changement significatif a eu lieu dans le modèle.
     */
    protected void fireChangement() {
        for (EcouteurModele e : this.ecouteurs) {
            e.modeleMisAJour(this);  
        }
    }
}

