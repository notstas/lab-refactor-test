package ex4;

// #1 smells of inappropriate intimacy
// Fix: Restraint order on class fields

// #2 code duplication
// Fix: created two formatting methods
public class Person {
	private String last;

	private String first;

	private String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	String toEuropean() {
		var out = new StringBuilder();
		out.append(first);
		out.append(" ");
		if (middle != null) {
			out.append(middle);
			out.append(" ");
		}
		out.append(last);
		return out.toString();
	}

	String toAmerican() {
		String result = last + ", " + first;
		if (middle != null)
			result += " " + middle;
		return result;
	}
}