package utility;

import java.util.LinkedHashMap;

public class Conversion {


    public static String getCountry(String shortCountry)
    {
        String fullFormCountry = "";

        LinkedHashMap<String, String> lhm = new LinkedHashMap<>();

        lhm.put("IN", "India");
        lhm.put("US", "United States");
        lhm.put("UK", "United Kingdom");
        lhm.put("CA", "Canada");
        lhm.put("AU", "Australia");
        lhm.put("NZ", "New Zealand");
        lhm.put("DE", "Germany");
        lhm.put("FR", "France");
        lhm.put("IT", "Italy");
        lhm.put("ES", "Spain");
        lhm.put("NL", "Netherlands");
        lhm.put("BE", "Belgium");
        lhm.put("CH", "Switzerland");
        lhm.put("AT", "Austria");
        lhm.put("SE", "Sweden");
        lhm.put("NO", "Norway");
        lhm.put("DK", "Denmark");
        lhm.put("FI", "Finland");
        lhm.put("IE", "Ireland");
        lhm.put("PT", "Portugal");
        lhm.put("PL", "Poland");
        lhm.put("CZ", "Czech Republic");
        lhm.put("HU", "Hungary");
        lhm.put("RO", "Romania");
        lhm.put("BG", "Bulgaria");
        lhm.put("GR", "Greece");
        lhm.put("TR", "Turkey");
        lhm.put("RU", "Russia");
        lhm.put("UA", "Ukraine");
        lhm.put("BR", "Brazil");
        lhm.put("AR", "Argentina");
        lhm.put("MX", "Mexico");
        lhm.put("CL", "Chile");
        lhm.put("CO", "Colombia");
        lhm.put("PE", "Peru");
        lhm.put("ZA", "South Africa");
        lhm.put("EG", "Egypt");
        lhm.put("NG", "Nigeria");
        lhm.put("KE", "Kenya");
        lhm.put("CN", "China");
        lhm.put("JP", "Japan");
        lhm.put("KR", "South Korea");
        lhm.put("SG", "Singapore");
        lhm.put("MY", "Malaysia");
        lhm.put("TH", "Thailand");
        lhm.put("ID", "Indonesia");
        lhm.put("PH", "Philippines");
        lhm.put("VN", "Vietnam");


        fullFormCountry = lhm.get(shortCountry);


        return fullFormCountry;
    }

    public static String getGender(String genderId)
    {
        LinkedHashMap<String, String> lhm = new LinkedHashMap<>();
        lhm.put("0","Male");
        lhm.put("1","Female");
        lhm.put("2","Other");

        return lhm.get(genderId);
    }
}
