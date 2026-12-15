package ex1;

public class Matcher {
    public Matcher() {
    }

	//
    public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

        // Check for length differences
        if (actual.length != expected.length)
            return false;

        // Check that each entry within expected +/- delta
		// Refactored: combine two for loops
        for (int i = 0; i < actual.length; i++) {
			// Clip "too-large" values
			if (actual[i] > clipLimit)
				actual[i] = clipLimit;

			if (Math.abs(expected[i] - actual[i]) > delta)
				return false;
		}

        return true;
    }
}