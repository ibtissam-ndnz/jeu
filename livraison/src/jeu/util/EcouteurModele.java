package jeu.util;

/**
 * Interface `EcouteurModele` qui définit un écouteur pour un modèle. 
 * Cette interface doit être implémentée par toutes les classes qui souhaitent écouter et réagir 
 * aux changements dans un modèle. Lorsque l'état d'un modèle change, l'écouteur est notifié via la méthode
 * `modeleMisAJour`.
 */
public interface EcouteurModele {
    
    /**
     * Méthode appelée pour notifier l'écouteur qu'un changement a eu lieu dans le modèle.
     * 
     * @param source L'objet source du changement, généralement l'instance du modèle qui a changé.
     * Cette information permet à l'écouteur de savoir quel modèle a subi une modification.
     */
    public void modeleMisAJour(Object source);
}

