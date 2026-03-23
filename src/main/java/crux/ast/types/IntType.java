package crux.ast.types;

/**
 * Types for Integers values. This should implement the equivalent methods along with add, sub, mul,
 * div, and compare. The method equivalent will check if the param is an instance of IntType.
 */
public final class IntType extends Type implements java.io.Serializable {
  static final long serialVersionUID = 12022L;

  Type add(Type that) {
    if (that instanceof IntType)
      return new IntType();
    return new ErrorType("cannot add " + this + " with " + that);
  }
  @Override
  Type sub(Type that) {
    if (that instanceof IntType)
      return new IntType();
    return new ErrorType("cannot subtract " + this + " from " + that);
  }
  @Override
  Type mul(Type that) {
    if (that instanceof IntType)
      return new IntType();
    return new ErrorType("cannot multiply " + this + " with " + that);
  }
  @Override
  Type div(Type that) {
    if (that instanceof IntType)
      return new IntType();
    return new ErrorType("cannot divide " + this + " by " + that);
  }
  @Override
  Type compare(Type that) {
    if (that instanceof IntType)
      return new BoolType();
    return new ErrorType("cannot compare " + this + " with " + that);
  }
  @Override
  Type assign(Type source) {
    if (source instanceof IntType)
      return new IntType();
    return new ErrorType("cannot assign " + source + " to " + this);
  }
  @Override
  public boolean equivalent(Type that) {
    return that instanceof IntType;
  }
  @Override
  public String toString() {
    return "int";
  }
}
