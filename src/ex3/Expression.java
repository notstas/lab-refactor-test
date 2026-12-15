package ex3;

enum Operation {
	Const,
	Add,
	Sub,
	Mul,
	Div;

	public static Operation fromChar(char op) {
		return switch (op) {
			case 'c' -> Operation.Const;
			case '+' -> Operation.Add;
			case '-' -> Operation.Sub;
			case '*' -> Operation.Mul;
			case '/' -> Operation.Div;
			default -> throw new IllegalStateException();
		};
	}
}

// Code Smell: primitive obsession (lol)
// Fix: created separate enum class (cons: introduced a new switch :p )
public class Expression {

	private Operation op;

	private Expression left;

	private Expression right;

	private int constant;

	public Expression(int constant) {
		this.op = Operation.Const;
		this.constant = constant;
	}

	public Expression(char op, Expression left, Expression right) throws IllegalStateException {
		this.op = Operation.fromChar(op);
		this.left = left;
		this.right = right;
	}

	public int evaluate() {

        return switch (op) {
            case Const -> constant;
            case Add -> left.evaluate() + right.evaluate();
            case Sub -> left.evaluate() - right.evaluate();
            case Mul -> left.evaluate() * right.evaluate();
            case Div -> left.evaluate() / right.evaluate();
        };
	}
}
