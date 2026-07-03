var firmatariPath = "/app:company_home" +
	"/cm:"+search.ISO9075Encode("CRL") +
	"/cm:"+search.ISO9075Encode("Gestione Atti") +
	"/cm:"+search.ISO9075Encode("Anagrafica") +
	"/cm:"+search.ISO9075Encode("ConsiglieriAttivi") + "/*";
var luceneQuery = "PATH:\""+firmatariPath+"\"";
var queryDef = {
	query: luceneQuery, 
    language: "lucene",
	sort: [{
		column: "crlatti:cognomeConsigliereAnagrafica", 
		ascending: true
	}]
};
//var firmatariResults = search.query(queryDef);

var firmatariResults = search.luceneSearch(luceneQuery);

firmatariResults.sort(function (a,b){
	if(a.properties["crlatti:cognomeConsigliereAnagrafica"]<b.properties["crlatti:cognomeConsigliereAnagrafica"]){
		return -1;
	}
	if(a.properties["crlatti:cognomeConsigliereAnagrafica"]>b.properties["crlatti:cognomeConsigliereAnagrafica"]) {
		return 1;
	}
	return 0;	
});

model.firmatari = firmatariResults;
