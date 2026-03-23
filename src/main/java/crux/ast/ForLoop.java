package crux.ast;

import crux.ast.traversal.NodeVisitor;

import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Collectors;

/**
 * AST node for ForLoop.
 */
public final class ForLoop extends BaseNode implements Statement, java.io.Serializable {
  static final long serialVersionUID = 12022L;
  private final Statement initialization;
  private final Expression condition;
  private final Statement increment;
  private final StatementList body;

  /**
   * @param position is the position of the loop in the source code.
   * @param body is the StatementList for the body of the loop.
   */

  public ForLoop(Position position, Statement initialization, Expression condition,
      Statement increment, StatementList body) {
    super(position);
    this.initialization = initialization;
    this.condition = condition;
    this.increment = increment;
    this.body = body;
  }

  public Statement getInitialization() {
    return initialization;
  }

  public Expression getCondition() {
    return condition;
  }

  public Statement getIncrement() {
    return increment;
  }

  public StatementList getBody() {
    return body;
  }

  @Override
  public List<Node> getChildren() {
    return Stream.of(initialization, condition, increment, body).filter(node -> node != null)
        .collect(Collectors.toList());
  }

  @Override
  public <T> T accept(NodeVisitor<? extends T> visitor) {
    return visitor.visit(this);
  }
}
