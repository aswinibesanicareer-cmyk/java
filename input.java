import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class PolynomialConstantFinder {
    
    public static void main(String[] args) {
        try {
            File jsonFile = new File("polynomial.json"); 
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree(jsonFile);
            JsonNode keysNode = rootNode.get("keys");
            int n = keysNode.get("n").asInt();
            int k = keysNode.get("k").asInt();

            System.out.println("n: " + n + ", k: " + k);
            for (Iterator<String> fieldNames = rootNode.fieldNames(); fieldNames.hasNext(); ) {
                String key = fieldNames.next();
                if (!key.equals("keys")) {
                    JsonNode valueNode = rootNode.get(key);
                    String base = valueNode.get("base").asText();
                    String value = valueNode.get("value").asText();
                    int baseValue = Integer.parseInt(base);
                    int decimalValue = convertToDecimal(value, baseValue);

                    System.out.println("Entry " + key + " - Base: " + base + ", Value: " + value + " => Decimal: " + decimalValue);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static int convertToDecimal(String number, int base) {
        int decimalValue = 0;
        int length = number.length();
        for (int i = 0; i < length; i++) {
            char digit = number.charAt(length - 1 - i);  
            int digitValue = Character.digit(digit, base);
            decimalValue += digitValue * Math.pow(base, i);
        }
        return decimalValue;
    }
}
