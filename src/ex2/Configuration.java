package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	public Integer parseIntProperty(Properties props, String name) throws ConfigurationException {
		String valueString = props.getProperty(name);
		if (valueString == null) {
			throw new ConfigurationException(name);
		}
		int value = Integer.parseInt(valueString);
		if (value <= 0 ) {
			throw new ConfigurationException(name + " > 0");
		}
		return value;
	}

	// Code Smell: Duplicated code
	// Refactored: create new method `parseIntProperty`
	public void load(Properties props) throws ConfigurationException {
		interval = parseIntProperty(props, "interval");

		duration = parseIntProperty(props, "duration");
		if ((duration % interval) != 0) {
			throw new ConfigurationException("duration % interval");
		}

		departure = parseIntProperty(props, "departure");
		if ((departure % interval) != 0) {
			throw new ConfigurationException("departure % interval");
		}
	}
}
