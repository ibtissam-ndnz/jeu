package jeu.util;

/**
 * Interface `ModeleEcoutable` qui définit les comportements pour un modèle pouvant être écouté par des écouteurs.
 * Toute classe qui implémente cette interface doit pouvoir ajouter et retirer des écouteurs (observers) 
 * pour informer ces derniers des changements dans son état.
 */
public interface ModeleEcoutable {

    /**
     * Ajoute un écouteur à la liste des écouteurs du modèle.
     * Les écouteurs sont notifiés lorsqu'un changement se produit dans l'état du modèle.
     *
     * @param e L'écouteur à ajouter. Il doit implémenter l'interface `EcouteurModele` et réagir aux notifications du modèle.
     */
    public void ajoutEcouteur(EcouteurModele e);

    /**
     * Retire un écouteur de la liste des écouteurs du modèle.
     * Après avoir été retiré, l'écouteur ne sera plus notifié des changements dans l'état du modèle.
     *
     * @param e L'écouteur à retirer. Il doit implémenter l'interface `EcouteurModele`.
     */
    public void retraitEcouteur(EcouteurModele e);
}

