
package com.example.banqueclient;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.example.banqueclient package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _Exception_QNAME = new QName("http://ws.example.org/", "Exception");
    private final static QName _ConsulterSolde_QNAME = new QName("http://ws.example.org/", "consulterSolde");
    private final static QName _ConsulterSoldeResponse_QNAME = new QName("http://ws.example.org/", "consulterSoldeResponse");
    private final static QName _Depot_QNAME = new QName("http://ws.example.org/", "depot");
    private final static QName _DepotResponse_QNAME = new QName("http://ws.example.org/", "depotResponse");
    private final static QName _GetCompte_QNAME = new QName("http://ws.example.org/", "getCompte");
    private final static QName _GetCompteResponse_QNAME = new QName("http://ws.example.org/", "getCompteResponse");
    private final static QName _Retrait_QNAME = new QName("http://ws.example.org/", "retrait");
    private final static QName _RetraitResponse_QNAME = new QName("http://ws.example.org/", "retraitResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.example.banqueclient
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Exception }
     * 
     */
    public Exception createException() {
        return new Exception();
    }

    /**
     * Create an instance of {@link ConsulterSolde }
     * 
     */
    public ConsulterSolde createConsulterSolde() {
        return new ConsulterSolde();
    }

    /**
     * Create an instance of {@link ConsulterSoldeResponse }
     * 
     */
    public ConsulterSoldeResponse createConsulterSoldeResponse() {
        return new ConsulterSoldeResponse();
    }

    /**
     * Create an instance of {@link Depot }
     * 
     */
    public Depot createDepot() {
        return new Depot();
    }

    /**
     * Create an instance of {@link DepotResponse }
     * 
     */
    public DepotResponse createDepotResponse() {
        return new DepotResponse();
    }

    /**
     * Create an instance of {@link GetCompte }
     * 
     */
    public GetCompte createGetCompte() {
        return new GetCompte();
    }

    /**
     * Create an instance of {@link GetCompteResponse }
     * 
     */
    public GetCompteResponse createGetCompteResponse() {
        return new GetCompteResponse();
    }

    /**
     * Create an instance of {@link Retrait }
     * 
     */
    public Retrait createRetrait() {
        return new Retrait();
    }

    /**
     * Create an instance of {@link RetraitResponse }
     * 
     */
    public RetraitResponse createRetraitResponse() {
        return new RetraitResponse();
    }

    /**
     * Create an instance of {@link Compte }
     * 
     */
    public Compte createCompte() {
        return new Compte();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Exception }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Exception }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "Exception")
    public JAXBElement<Exception> createException(Exception value) {
        return new JAXBElement<Exception>(_Exception_QNAME, Exception.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsulterSolde }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsulterSolde }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "consulterSolde")
    public JAXBElement<ConsulterSolde> createConsulterSolde(ConsulterSolde value) {
        return new JAXBElement<ConsulterSolde>(_ConsulterSolde_QNAME, ConsulterSolde.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsulterSoldeResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsulterSoldeResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "consulterSoldeResponse")
    public JAXBElement<ConsulterSoldeResponse> createConsulterSoldeResponse(ConsulterSoldeResponse value) {
        return new JAXBElement<ConsulterSoldeResponse>(_ConsulterSoldeResponse_QNAME, ConsulterSoldeResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Depot }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Depot }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "depot")
    public JAXBElement<Depot> createDepot(Depot value) {
        return new JAXBElement<Depot>(_Depot_QNAME, Depot.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DepotResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DepotResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "depotResponse")
    public JAXBElement<DepotResponse> createDepotResponse(DepotResponse value) {
        return new JAXBElement<DepotResponse>(_DepotResponse_QNAME, DepotResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetCompte }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetCompte }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "getCompte")
    public JAXBElement<GetCompte> createGetCompte(GetCompte value) {
        return new JAXBElement<GetCompte>(_GetCompte_QNAME, GetCompte.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetCompteResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetCompteResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "getCompteResponse")
    public JAXBElement<GetCompteResponse> createGetCompteResponse(GetCompteResponse value) {
        return new JAXBElement<GetCompteResponse>(_GetCompteResponse_QNAME, GetCompteResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Retrait }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Retrait }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "retrait")
    public JAXBElement<Retrait> createRetrait(Retrait value) {
        return new JAXBElement<Retrait>(_Retrait_QNAME, Retrait.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RetraitResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RetraitResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.example.org/", name = "retraitResponse")
    public JAXBElement<RetraitResponse> createRetraitResponse(RetraitResponse value) {
        return new JAXBElement<RetraitResponse>(_RetraitResponse_QNAME, RetraitResponse.class, null, value);
    }

}
