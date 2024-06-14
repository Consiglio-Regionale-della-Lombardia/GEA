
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
 *         &lt;element name="UpsertDUPResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    "upsertDUPResult"
})
@XmlRootElement(name = "UpsertDUPResponse")
public class UpsertDUPResponse {

    @XmlElement(name = "UpsertDUPResult")
    protected String upsertDUPResult;

    /**
     * Recupera il valore della proprietà upsertDUPResult.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUpsertDUPResult() {
        return upsertDUPResult;
    }

    /**
     * Imposta il valore della proprietà upsertDUPResult.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUpsertDUPResult(String value) {
        this.upsertDUPResult = value;
    }

}
