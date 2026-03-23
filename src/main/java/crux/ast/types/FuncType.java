package crux.ast.types;

/**
 * The field args is a TypeList with a type for each param. The type ret is the type of the function
 * return. The function return could be int, bool, or void. This class should implement the call
 * method.
 */
public final class FuncType extends Type implements java.io.Serializable {
  static final long serialVersionUID = 12022L;

  private TypeList args;
  private Type ret;

  public FuncType(TypeList args, Type returnType) {
    this.args = args;
    this.ret = returnType;
  }

  public Type getRet() {
    return ret;
  }

  public TypeList getArgs() {
    return args;
  }

  @Override
  Type call(Type aTypes) {
    if (!(aTypes instanceof TypeList))
      return new ErrorType("cannot call " + this + " using " + aTypes);

    TypeList callArgs = (TypeList)aTypes;
    if (!args.equivalent(callArgs))
      return new ErrorType("cannot call " + this + " using " + callArgs);
    return ret;
  }

  @Override
  public boolean equivalent(Type that) {
    if (!(that instanceof FuncType))
      return false;
    FuncType f = (FuncType)that;
    return args.equivalent(f.args) && ret.equivalent(f.ret);
  }

  @Override
  public String toString() {
    return "func(" + args + "):" + ret;
  }
}
