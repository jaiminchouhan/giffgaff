package org.giffgaff.codingchallenge;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class ChangeProviderTest {

    private final ChangeProvider giffgaffChangeProvider = new ChangeProvider();

    @Test
    public void testAmountWithNoPrefixOrSuffixReturnsCorrectValueInPence() {
        final String totalAmount = "2";

        final String change = giffgaffChangeProvider.provideChange(totalAmount);

        assertEquals("2p: 1\n", change);
    }

    @Test
    public void test£2ValueReturnsSingleCoin() {
        final String input = "£2";

        final String change = giffgaffChangeProvider.provideChange(input);

        assertEquals("£2: 1\n", change);
    }

    @Test
    public void test253ReturnsCorrectChange() {
        final String input = "253";

        final String change = giffgaffChangeProvider.provideChange(input);

        assertEquals("£2: 1\n" +
                "50p: 1\n" +
                "2p: 1\n" +
                "1p: 1\n", change);
    }

    @Test
    public void testInvalidCharacterInputThrowsIllegalArgumentException() {
        final String input = "$25";

        assertThrows(IllegalArgumentException.class, () -> {
            String change = giffgaffChangeProvider.provideChange(input);

            assertEquals("", change);
        });
    }
}
