
package com.sourcesense.crl.webservice.opendata.client;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java per anonymous complex type.
 * 
 * <p>Il seguente frammento di schema specifica il contenuto previsto contenuto in questa classe.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="DeleteCOMPOSIZIONE_GRUPPOResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "deleteCOMPOSIZIONEGRUPPOResult"
})
@XmlRootElement(name = "DeleteCOMPOSIZIONE_GRUPPOResponse")
public class DeleteCOMPOSIZIONEGRUPPOResponse {

    @XmlElement(name = "DeleteCOMPOSIZIONE_GRUPPOResult")
    protected String deleteCOMPOSIZIONEGRUPPOResult;

    /**
     * Recupera il valore della proprietà deleteCOMPOSIZIONEGRUPPOResult.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeleteCOMPOSIZIONEGRUPPOResult() {
        return deleteCOMPOSIZIONEGRUPPOResult;
    }

    /**
     * Imposta il valore della proprietà deleteCOMPOSIZIONEGRUPPOResult.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeleteCOMPOSIZIONEGRUPPOResult(String value) {
        this.deleteCOMPOSIZIONEGRUPPOResult = value;
    }

}
