
class Solution {
    public String discountPrices(String sentence, int discount) {

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {

            String word = words[i];

            // Check whether the word represents a price
            if (word.startsWith("$") && word.length() > 1) {

                String number = word.substring(1);

                boolean isValid = true;

                for (int j = 0; j < number.length(); j++) {
                    if (!Character.isDigit(number.charAt(j))) {
                        isValid = false;
                        break;
                    }
                }

                if (isValid) {
                    double price = Double.parseDouble(number);

                    double newPrice = price * (100 - discount) / 100.0;

                    words[i] = String.format(
                        java.util.Locale.US, "$%.2f", newPrice
                    );
                }
            }
        }

        return String.join(" ", words);
    }
}
