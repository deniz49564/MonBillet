package com.example.monbillet.data

data class Airport(
    val iata: String,
    val city: String,
    val name: String,
    val country: String,
    val region: String // "EU" | "WORLD"
)

val MajorAirports = listOf(
    // FRANCE (EU)
    Airport("CDG","Paris","Charles de Gaulle","France","EU"),
    Airport("ORY","Paris","Orly","France","EU"),
    Airport("NCE","Nice","Côte d’Azur","France","EU"),
    Airport("LYS","Lyon","Saint-Exupéry","France","EU"),
    Airport("MRS","Marseille","Provence","France","EU"),
    Airport("TLS","Toulouse","Blagnac","France","EU"),
    Airport("BOD","Bordeaux","Mérignac","France","EU"),
    Airport("NTE","Nantes","Atlantique","France","EU"),
    Airport("LIL","Lille","Lesquin","France","EU"),

    // EUROPE (non-FR)
    Airport("LHR","Londres","Heathrow","Royaume-Uni","EU"),
    Airport("LGW","Londres","Gatwick","Royaume-Uni","EU"),
    Airport("AMS","Amsterdam","Schiphol","Pays-Bas","EU"),
    Airport("FRA","Francfort","Frankfurt Main","Allemagne","EU"),
    Airport("MUC","Munich","Franz Josef Strauss","Allemagne","EU"),
    Airport("ZRH","Zurich","Kloten","Suisse","EU"),
    Airport("VIE","Vienne","Schwechat","Autriche","EU"),
    Airport("MAD","Madrid","Barajas","Espagne","EU"),
    Airport("BCN","Barcelone","El Prat","Espagne","EU"),
    Airport("LIS","Lisbonne","Humberto Delgado","Portugal","EU"),
    Airport("FCO","Rome","Fiumicino","Italie","EU"),
    Airport("MXP","Milan","Malpensa","Italie","EU"),
    Airport("PRG","Prague","Václav Havel","Tchéquie","EU"),
    Airport("CPH","Copenhague","Kastrup","Danemark","EU"),
    Airport("ARN","Stockholm","Arlanda","Suède","EU"),
    Airport("OSL","Oslo","Gardermoen","Norvège","EU"),
    Airport("HEL","Helsinki","Vantaa","Finlande","EU"),
    Airport("BRU","Bruxelles","Brussels Airport","Belgique","EU"),
    Airport("DUB","Dublin","Dublin","Irlande","EU"),
    Airport("WAW","Varsovie","Chopin","Pologne","EU"),
    Airport("BUD","Budapest","Ferenc Liszt","Hongrie","EU"),
    Airport("IST","Istanbul","Istanbul Airport","Turquie","EU"),

    // WORLD (hors Europe)
    Airport("JFK","New York","JFK","États-Unis","WORLD"),
    Airport("EWR","New York","Newark","États-Unis","WORLD"),
    Airport("LAX","Los Angeles","LAX","États-Unis","WORLD"),
    Airport("SFO","San Francisco","SFO","États-Unis","WORLD"),
    Airport("MIA","Miami","MIA","États-Unis","WORLD"),
    Airport("ATL","Atlanta","ATL","États-Unis","WORLD"),
    Airport("YYZ","Toronto","Pearson","Canada","WORLD"),
    Airport("DXB","Dubaï","DXB","Émirats arabes unis","WORLD"),
    Airport("DOH","Doha","Hamad","Qatar","WORLD"),
    Airport("AUH","Abou Dabi","AUH","Émirats arabes unis","WORLD"),
    Airport("HND","Tokyo","Haneda","Japon","WORLD"),
    Airport("NRT","Tokyo","Narita","Japon","WORLD"),
    Airport("ICN","Séoul","Incheon","Corée du Sud","WORLD"),
    Airport("SIN","Singapour","Changi","Singapour","WORLD"),
    Airport("HKG","Hong Kong","Chek Lap Kok","Hong Kong","WORLD"),
    Airport("BKK","Bangkok","Suvarnabhumi","Thaïlande","WORLD"),
    Airport("DEL","Delhi","Indira Gandhi","Inde","WORLD"),
    Airport("BOM","Mumbai","Chhatrapati Shivaji","Inde","WORLD"),
    Airport("PEK","Pékin","Capital","Chine","WORLD"),
    Airport("PVG","Shanghai","Pudong","Chine","WORLD"),
    Airport("SYD","Sydney","Kingsford Smith","Australie","WORLD"),
    Airport("MEL","Melbourne","Tullamarine","Australie","WORLD"),
    Airport("GRU","São Paulo","Guarulhos","Brésil","WORLD"),
    Airport("CPT","Le Cap","Cape Town","Afrique du Sud","WORLD")
)
