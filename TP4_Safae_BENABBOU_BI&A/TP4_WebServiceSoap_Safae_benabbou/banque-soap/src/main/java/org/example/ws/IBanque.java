package org.example.ws;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService
public interface IBanque {

    @WebMethod
    double consulterSolde(@WebParam(name = "idCompte") int idCompte);

    @WebMethod
    double depot(@WebParam(name = "idCompte") int idCompte,
                 @WebParam(name = "montant") double montant);

    @WebMethod
    double retrait(@WebParam(name = "idCompte") int idCompte,
                   @WebParam(name = "montant") double montant) throws Exception;

    @WebMethod
    Compte getCompte(@WebParam(name = "idCompte") int idCompte);
}
