package ma.fstt.atelier_jsf.beans;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import ma.fstt.atelier_jsf.entities.Internaute;
import ma.fstt.atelier_jsf.services.InternauteService;

import java.io.Serializable;

@Named
@SessionScoped
@Getter
@Setter
public class InternauteBean implements Serializable {

    private String email;
    private String password;
    private String nom;
    private boolean connecte = false;

    private Internaute internauteConnecte;

    @Inject
    private InternauteService internauteService;

    public String login() {
        internauteConnecte = internauteService.connexion(email, password);
        if (internauteConnecte != null) {
            connecte = true;
            return "/internaute/accueil.xhtml?faces-redirect=true";
        } else {
            return "/internaute/login.xhtml?faces-redirect=true&error=true";
        }
    }

    public String register() {
        Internaute newUser = new Internaute();
        newUser.setNom(nom);
        newUser.setEmail(email);
        newUser.setPassword(password);

        internauteService.inscrire(newUser);
        internauteConnecte = newUser;
        return "/internaute/accueil.xhtml?faces-redirect=true";
    }


    public String logout() {
        internauteConnecte = null;
        email = null;
        password = null;
        connecte = false;

        return "/internaute/login.xhtml?faces-redirect=true";
    }

}
