package crux.ast;

import crux.ast.Position;
import crux.ast.types.*;


import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Symbol table will map each symbol from Crux source code to its declaration or appearance in the
 * source. The symbol table is made up of scopes, Each scope is a map which maps an identifier to
 * it's symbol. Scopes are inserted to the table starting from the first scope (Global Scope). The
 * Global scope is the first scope in each Crux program and it contains all the built in functions
 * and names. The symbol table is an ArrayList of scops.
 */
public final class SymbolTable {

  /**
   * Symbol is used to record the name and type of names in the code. Names include function names,
   * global variables, global arrays, and local variables.
   */
  static public final class Symbol implements java.io.Serializable {
    static final long serialVersionUID = 12022L;
    private final String name;
    private final Type type;
    private final String error;

    /**
     *
     * @param name String
     * @param type the Type
     */
    private Symbol(String name, Type type) {
      this.name = name;
      this.type = type;
      this.error = null;
    }

    private Symbol(String name, String error) {
      this.name = name;
      this.type = null;
      this.error = error;
    }

    /**
     *
     * @return String the name
     */
    public String getName() {
      return name;
    }

    /**
     *
     * @return the type
     */
    public Type getType() {
      return type;
    }

    @Override
    public String toString() {
      if (error != null) {
        return String.format("Symbol(%s:%s)", name, error);
      }
      return String.format("Symbol(%s:%s)", name, type);
    }

    public String toString(boolean includeType) {
      if (error != null) {
        return toString();
      }
      return includeType ? toString() : String.format("Symbol(%s)", name);
    }
  }

  private final PrintStream err;
  private final ArrayList<Map<String, Symbol>> symbolScopes = new ArrayList<>();

  private boolean encounteredError = false;

  SymbolTable(PrintStream err) {
    this.err = err;
    // Add global scope built-in functions
    enter();
    //def readInt() -> int - Prompts the user for an integer.
    var readInt = new FuncType(new TypeList(), new IntType());
    symbolScopes.get(0).put("readInt", new Symbol("readInt", new FuncType(new TypeList(), new IntType())));

    //def readChar() -> int - Reads a character as an integer.
    var readChar = new FuncType(new TypeList(), new IntType());
    symbolScopes.get(0).put("readChar", new Symbol("readChar", new FuncType(new TypeList(), new IntType())));

    // def printBool(arg bool) -> void - Prints a bool value to the screen.
    var printBool = new FuncType(new TypeList(), new VoidType());
    symbolScopes.get(0).put("printBool", new Symbol("printBool", new FuncType(TypeList.of(new BoolType()), new VoidType())));

    //def printInt(arg int) -> void - Prints an integer value to the screen.
    var printInt = new FuncType(new TypeList(), new VoidType());
    symbolScopes.get(0).put("printInt", new Symbol("printInt", new FuncType(TypeList.of(new IntType()), new VoidType())));

    //def printChar(arg int) -> void - Prints an integer value as an ASCII character to the screen.
    var printChar = new FuncType(new TypeList(), new VoidType());
    symbolScopes.get(0).put("printChar", new Symbol("printChar", new FuncType(TypeList.of(new IntType()), new VoidType())));

    //def println() -> void - Prints newline character to the screen.
    var println = new FuncType(new TypeList(), new VoidType());
    symbolScopes.get(0).put("println", new Symbol("println", new FuncType(new TypeList(), new VoidType())));


  }

  boolean hasEncounteredError() {
    return encounteredError;
  }

  /**
   * Called to tell symbol table we entered a new scope.
   */

  void enter() {
    Map<String, Symbol> newScope = new HashMap<>();
    symbolScopes.add(newScope);
  }

  /**
   * Called to tell symbol table we are exiting a scope.
   */

  void exit() {
    symbolScopes.remove(symbolScopes.size()- 1);
  }

  /**
   * Insert a symbol to the table at the most recent scope. if the name already exists in the
   * current scope that's a declareation error.
   */
  Symbol add(Position pos, String name, Type type) {
    Map<String, Symbol> currentScope = symbolScopes.get(symbolScopes.size() - 1);
    if (currentScope.containsKey(name)) {
      err.printf("Declaration Error\n");
      encounteredError = true;
      return new Symbol(name, "DeclareSymbolError");
    }
    Symbol temp = new Symbol(name, type);
    currentScope.put(name, temp);
    return temp;
  }

  /**
   * lookup a name in the SymbolTable, if the name not found in the table it shouold encounter an
   * error and return a symbol with ResolveSymbolError error. if the symbol is found then return it.
   */
  Symbol lookup(Position pos, String name) {
    var symbol = find(name);
    if (symbol == null) {
      err.printf("ResolveSymbolError%s[Could not find %s.]%n", pos, name);
      encounteredError = true;
      return new Symbol(name, "ResolveSymbolError");
    } else {
      return symbol;
    }
  }

  /**
   * Try to find a symbol in the table starting form the most recent scope.
   */
  private Symbol find(String name) {
    for (int i = symbolScopes.size()-1; i >= 0; --i) {
      Map<String, Symbol> currScope = symbolScopes.get(i);
      if (currScope.containsKey(name)) {
        return currScope.get(name);
      }
    }
    return null;
  }
}
