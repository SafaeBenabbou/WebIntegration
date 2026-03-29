
package com.example.banqueclient;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour consulterSolde complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="consulterSolde"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="idCompte" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "consulterSolde", propOrder = {
    "idCompte"
})
public class ConsulterSolde {

    protected int idCompte;

    /**
     * Obtient la valeur de la propriété idCompte.
     * 
     */
    public int getIdCompte() {
        return idCompte;
    }

    /**
     * Définit la valeur de la propriété idCompte.
     * 
     */
    public void setIdCompte(int value) {
        this.idCompte = value;
    }

}
