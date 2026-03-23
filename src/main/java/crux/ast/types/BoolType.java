package crux.ast.types;

/**
 * Types for Booleans values This should implement the equivalent methods along with and,or, and not
 * equivalent will check if the param is instance of BoolType
 */
public final class BoolType extends Type implements java.io.Serializable {
  static final long serialVersionUID = 12022L;

  @Override
  Type and(Type that) {
    if (that instanceof BoolType)
      return new BoolType();
    return new ErrorType("cannot compute " + this + " and " + that);
  }
  @Override
  Type or(Type that) {
    if (that instanceof BoolType)
      return new BoolType();
    return new ErrorType("cannot compute " + this + " or " + that);
  }
  @Override
  Type not() {
    return new BoolType();
  }
  @Override
  Type compare(Type that) {
    if (that instanceof BoolType)
      return new BoolType();
    return new ErrorType("cannot compare " + this + " with " + that);
  }
  @Override
  Type assign(Type source) {
    if (source instanceof BoolType)
      return new BoolType();
    return new ErrorType("cannot assign " + source + " to " + this);
  }
  @Override
  public boolean equivalent(Type that) {
    return that instanceof BoolType;
  }

  @Override
  public String toString() {
    return "bool";
  }
}
