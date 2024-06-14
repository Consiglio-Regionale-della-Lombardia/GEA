package com.sourcesense.crl.behaviour.test;

import org.junit.Test;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.sourcesense.crl.util.OpenDataCommand;

public class AttoFolderBehaviourTest {

    public OpenDataCommand openDataCommand = new OpenDataCommand();

    @Test
    public void testBuildSoapUpsertATTO() {
        // Dati di test
        String methodName = "UpsertATTO";
        String odAtto = "pdl-45-XII|XII|Pdl|45|...";
        String privateToken = "000111-c0c1de-werty1";
        String ambiente = "TEST";
        String url = "https://intranet.consiglio.regione.lombardia.it/OpenData";

        // Chiamata al metodo
        String soapEnvelope = openDataCommand.buildSoapEnvelope(methodName, odAtto, privateToken, ambiente, url);

        // Verifica dei risultati
        assertNotNull(soapEnvelope);
        assertTrue(soapEnvelope.contains("<open:UpsertATTO>"));
        assertTrue(soapEnvelope.contains("<open:ODAtto>" + odAtto + "</open:ODAtto>"));
        assertTrue(soapEnvelope.contains("<open:PRIVATE_TOKEN>" + privateToken + "</open:PRIVATE_TOKEN>"));
        assertTrue(soapEnvelope.contains("<open:ambiente>" + ambiente + "</open:ambiente>"));
    }
    
    @Test
    public void testBuildSoapDeleteATTO() {
        // Dati di test
        String methodName = "DeleteATTO";
        String idAtto = "pdl-45-XII|XII|Pdl|45|...";
        String privateToken = "000111-c0c1de-werty1";
        String ambiente = "TEST";
        String url = "https://intranet.consiglio.regione.lombardia.it/OpenData";

        // Chiamata al metodo
        String soapEnvelope = openDataCommand.buildSoapEnvelope(methodName, idAtto, privateToken, ambiente, url);

        // Verifica dei risultati
        assertNotNull(soapEnvelope);
        assertTrue(soapEnvelope.contains("<open:DeleteATTO>"));
        assertTrue(soapEnvelope.contains("<open:idAtto>" + idAtto + "</open:idAtto>"));
        assertTrue(soapEnvelope.contains("<open:PRIVATE_TOKEN>" + privateToken + "</open:PRIVATE_TOKEN>"));
        assertTrue(soapEnvelope.contains("<open:ambiente>" + ambiente + "</open:ambiente>"));
    }

    @Test
    public void testBuildSoapEnvelopeWithInvalidParams() {
        // Dati di test invalidi
        String methodName = "UpsertATTO";
        String odAtto = null;
        String privateToken = "";
        String ambiente = "TEST";
        String url = "https://intranet.consiglio.regione.lombardia.it/OpenData";

        // Chiamata al metodo con parametri invalidi
        String soapEnvelope = openDataCommand.buildSoapEnvelope(methodName, odAtto, privateToken, ambiente, url);

        // Verifica che il risultato sia nullo
        assertNull(soapEnvelope);
    }
}