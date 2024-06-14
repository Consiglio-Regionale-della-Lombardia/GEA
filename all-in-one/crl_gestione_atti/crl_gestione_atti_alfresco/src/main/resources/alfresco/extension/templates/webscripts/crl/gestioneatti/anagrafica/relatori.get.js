var relatoriPath = "/app:company_home" +
	"/cm:"+search.ISO9075Encode("CRL") +
	"/cm:"+search.ISO9075Encode("Gestione Atti") +
	"/cm:"+search.ISO9075Encode("Anagrafica") +
	"/cm:"+search.ISO9075Encode("ConsiglieriAttivi") + "/*";
var luceneQuery = "PATH:\""+relatoriPath+"\"";
var relatoriResults = search.luceneSearch(luceneQuery);
relatoriResults.sort(function (a,b){
	if(a.properties["crlatti:cognomeConsigliereAnagrafica"]<b.properties["crlatti:cognomeConsigliereAnagrafica"]){
		return -1;
	}
	if(a.properties["crlatti:cognomeConsigliereAnagrafica"]>b.properties["crlatti:cognomeConsigliereAnagrafica"]) {
		return 1;
	}
	return 0;	
});
model.relatori = relatoriResults;