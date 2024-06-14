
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
 *         &lt;element name="UpsertCALENDARIOResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    "upsertCALENDARIOResult"
})
@XmlRootElement(name = "UpsertCALENDARIOResponse")
public class UpsertCALENDARIOResponse {

    @XmlElement(name = "UpsertCALENDARIOResult")
    protected String upsertCALENDARIOResult;

    /**
     * Recupera il valore della proprietà upsertCALENDARIOResult.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUpsertCALENDARIOResult() {
        return upsertCALENDARIOResult;
    }

    /**
     * Imposta il valore della proprietà upsertCALENDARIOResult.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUpsertCALENDARIOResult(String value) {
        this.upsertCALENDARIOResult = value;
    }

}
