package ma.fstt.atelier_jsf.beans;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import ma.fstt.atelier_jsf.entities.Commande;
import ma.fstt.atelier_jsf.entities.Internaute;
import ma.fstt.atelier_jsf.services.CommandeService;

import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
@Getter
@Setter
public class CommandeBean implements Serializable {

    @Inject
    private CommandeService commandeService;

    @Inject
    private InternauteBean internauteBean;

    private List<Commande> commandes;

    public List<Commande> getCommandes() {
        if (commandes == null) {
            Internaute internaute = internauteBean.getInternauteConnecte();
            commandes = commandeService.getCommandesByInternaute(internaute);
        }
        return commandes;
    }
}
