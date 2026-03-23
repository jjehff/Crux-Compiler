package crux.ast;

import crux.ast.traversal.NodeVisitor;

/**
 * AST node for LiteralInteger
 */
public final class LiteralInteger extends BaseNode implements Expression, java.io.Serializable {
  static final long serialVersionUID = 12022L;
  private final long value;

  /**
   * @param position is the position of the int literal in the code.
   * @param value is the 64-bit value of the literal.
   */

  public LiteralInteger(Position position, long value) {
    super(position);
    this.value = value;
  }

  public long getValue() {
    return value;
  }

  @Override
  public <T> T accept(NodeVisitor<? extends T> visitor) {
    return visitor.visit(this);
  }
}
