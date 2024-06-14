var legislatura = args.legislatura;
var firmatariStoriciPath = "/app:company_home" +
	"/cm:"+search.ISO9075Encode("CRL") +
	"/cm:"+search.ISO9075Encode("Gestione Atti") +
	"/cm:"+search.ISO9075Encode("Anagrafica") +
	"/cm:"+search.ISO9075Encode("ConsiglieriStorici");
var luceneQuery = "PATH:\""+firmatariStoriciPath+"/*\" AND @crlatti\\:legislaturaConsigliereAnagrafica:\""+legislatura+"\"";
var queryDef = {
	query: luceneQuery, 
    language: "lucene",
	sort: [{
		column: "crlatti:cognomeConsigliereAnagrafica", 
		ascending: true
	}]
};
var firmatariStoriciResults = search.query(queryDef);

firmatariStoriciResults.sort(function (a,b){
	if(a.properties["crlatti:cognomeConsigliereAnagrafica"]<b.properties["crlatti:cognomeConsigliereAnagrafica"]){
		return -1;
	}
	if(a.properties["crlatti:cognomeConsigliereAnagrafica"]>b.properties["crlatti:cognomeConsigliereAnagrafica"]) {
		return 1;
	}
	return 0;	
});
model.firmatari = firmatariStoriciResults;