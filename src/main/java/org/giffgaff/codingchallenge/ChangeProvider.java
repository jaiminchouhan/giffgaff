package org.giffgaff.codingchallenge;

import java.util.EnumMap;
import java.util.Map;

import static org.giffgaff.codingchallenge.Coin.*;

public class ChangeProvider {

    public String provideChange(final String totalAmount) {

        // Define the coin denominations
        final EnumMap<Coin, Integer> changeMap = new EnumMap<>(Coin.class);
        changeMap.put(TWO_POUNDS, 0);
        changeMap.put(ONE_POUND, 0);
        changeMap.put(FIFTY_PENCE, 0);
        changeMap.put(TWENTY_PENCE, 0);
        changeMap.put(TEN_PENCE, 0);
        changeMap.put(FIVE_PENCE, 0);
        changeMap.put(TWO_PENCE, 0);
        changeMap.put(ONE_PENCE, 0);

        final int valueInPence = getValueInPence(totalAmount);

        calculateAmountInChange(changeMap, valueInPence);

        final String changeAsString = getChangeAsString(changeMap);

        return changeAsString;
    }

    private static void calculateAmountInChange(final EnumMap<Coin, Integer> changeMap, int valueInPence) {
        // Calculate the change by iterating over the denominations
        for (final Coin denomination : changeMap.keySet()) {
            while (valueInPence >= denomination.getValueInPence()) {
                valueInPence -= denomination.getValueInPence();
                changeMap.put(denomination, changeMap.get(denomination) + 1);
            }
        }
    }

    private static int getValueInPence(final String totalAmount) {
        // Convert the input string into an int for pence
        int valueInPence;
        // Case where the amount is in pounds
        if (totalAmount.startsWith("£")) {
            final String subString = totalAmount.substring(1);
            valueInPence = Integer.parseInt(subString) * 100;
        // Case where the amount is in pence
        } else {
            try {
                valueInPence = Integer.parseInt(totalAmount);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Unable to parse input: " + totalAmount, e);
            }
        }
        return valueInPence;
    }

    // Return the coins and count of coins as a string
    private static String getChangeAsString(final EnumMap<Coin, Integer> changeDenominationCount) {
        final StringBuilder formattedCoin = new StringBuilder();

        // Iterate over the map and append the coin and count
        for (final Map.Entry<Coin, Integer> entry : changeDenominationCount.entrySet()) {
            final Coin coin = entry.getKey();
            final int count = entry.getValue();

            if (count == 0) {
                continue;
            }

            final String valueString = coin.getSymbol().equals("£")
                    ? String.valueOf(coin.getValueInPence() / 100)
                    : String.valueOf(coin.getValueInPence());

            if (coin.getSymbolCategory().equals("prefix")) {
                formattedCoin.append(coin.getSymbol())
                        .append(valueString);
            } else if (coin.getSymbolCategory().equals("postfix")) {
                formattedCoin.append(valueString)
                        .append(coin.getSymbol());
            }

            formattedCoin.append(": ")
                    .append(count)
                    .append("\n");
        }

        return formattedCoin.toString();
    }
}
