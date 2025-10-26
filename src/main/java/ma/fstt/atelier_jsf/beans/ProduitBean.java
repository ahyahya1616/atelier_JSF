package ma.fstt.atelier_jsf.beans;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import ma.fstt.atelier_jsf.entities.Internaute;
import ma.fstt.atelier_jsf.entities.LignePanier;
import ma.fstt.atelier_jsf.entities.Produit;
import ma.fstt.atelier_jsf.services.CommandeService;
import ma.fstt.atelier_jsf.services.ProduitService;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
@Getter
@Setter
public class ProduitBean implements Serializable {

    @Inject
    private ProduitService produitService;
    @Inject
    private CommandeService commandeService;
    private List<Produit> produits;
    private List<Produit> panier = new ArrayList<>();
    @Named
    @Inject
    private InternauteBean internauteBean;

    // Charger les produits depuis la base
    public List<Produit> getProduits() {
        if (produits == null) {
            produits = produitService.getAllProduits();
        }
        return produits;
    }




    // Confirmer la commande
    public String confirmerCommande() {
        try {
            Internaute internaute = internauteBean.getInternauteConnecte();

            // Conversion du panier (produits simples) en lignes de panier
            List<LignePanier> lignesPanier = new ArrayList<>();
            for (Produit p : panier) {
                LignePanier ligne = new LignePanier();
                ligne.setProduit(p);
                ligne.setQuantite(1); // ou autre valeur selon ton interface
                ligne.setSousTotal(p.getPrix());
                lignesPanier.add(ligne);
            }

            // Appel du service pour enregistrer la commande
            commandeService.confirmerAchat(internaute, lignesPanier);

            panier.clear();

            return "/commande/confirmationCommande.xhtml?faces-redirect=true";
        } catch (Exception e) {
            e.printStackTrace();
            return null; // rester sur la page en cas d’erreur
        }
    }

    public boolean isPanierVide() {
        return panier.isEmpty();
    }

    // Ajoute ces méthodes / champs si ce n'est pas déjà le cas
    public double getTotalPanier() {
        double total = 0.0;
        if (panier != null) {
            for (Produit p : panier) {
                if (p != null && p.getPrix() != null) {
                    total += p.getPrix();
                }
            }
        }
        return total;
    }

    public void ajouterAuPanier(Produit produit) {
        if (panier == null) panier = new ArrayList<>();
        panier.add(produit);
    }

    public void retirerDuPanier(Produit produit) {
        if (panier != null) {
            panier.remove(produit);
        }
    }

}
