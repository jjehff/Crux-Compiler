// Generated from crux\pt\Crux.g4 by ANTLR 4.7.2
package crux.pt;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class CruxLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.7.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		Integer=1, True=2, False=3, And=4, Or=5, Not=6, Def=7, If=8, Else=9, For=10, 
		Break=11, Continue=12, Return=13, Open_paren=14, Close_paren=15, Open_brace=16, 
		Close_brace=17, Open_bracket=18, Close_bracket=19, Add=20, Sub=21, Mul=22, 
		Div=23, Greater_equal=24, Lesser_equal=25, Not_equal=26, Equal=27, Greater_than=28, 
		Less_than=29, Assign=30, Comma=31, Colon=32, Semicolon=33, Arrow=34, Identifier=35, 
		WhiteSpaces=36, Comment=37;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"Integer", "True", "False", "And", "Or", "Not", "Def", "If", "Else", 
			"For", "Break", "Continue", "Return", "Open_paren", "Close_paren", "Open_brace", 
			"Close_brace", "Open_bracket", "Close_bracket", "Add", "Sub", "Mul", 
			"Div", "Greater_equal", "Lesser_equal", "Not_equal", "Equal", "Greater_than", 
			"Less_than", "Assign", "Comma", "Colon", "Semicolon", "Arrow", "Identifier", 
			"WhiteSpaces", "Comment"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, "'true'", "'false'", "'and'", "'or'", "'not'", "'def'", "'if'", 
			"'else'", "'for'", "'break'", "'continue'", "'return'", "'('", "')'", 
			"'{'", "'}'", "'['", "']'", "'+'", "'-'", "'*'", "'/'", "'>='", "'<='", 
			"'!='", "'=='", "'>'", "'<'", "'='", "','", "':'", "';'", "'->'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "Integer", "True", "False", "And", "Or", "Not", "Def", "If", "Else", 
			"For", "Break", "Continue", "Return", "Open_paren", "Close_paren", "Open_brace", 
			"Close_brace", "Open_bracket", "Close_bracket", "Add", "Sub", "Mul", 
			"Div", "Greater_equal", "Lesser_equal", "Not_equal", "Equal", "Greater_than", 
			"Less_than", "Assign", "Comma", "Colon", "Semicolon", "Arrow", "Identifier", 
			"WhiteSpaces", "Comment"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public CruxLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Crux.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\2\'\u00db\b\1\4\2\t"+
		"\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\3\2\3\2\3\2\7\2Q\n\2\f\2\16\2T\13"+
		"\2\5\2V\n\2\3\3\3\3\3\3\3\3\3\3\3\4\3\4\3\4\3\4\3\4\3\4\3\5\3\5\3\5\3"+
		"\5\3\6\3\6\3\6\3\7\3\7\3\7\3\7\3\b\3\b\3\b\3\b\3\t\3\t\3\t\3\n\3\n\3\n"+
		"\3\n\3\n\3\13\3\13\3\13\3\13\3\f\3\f\3\f\3\f\3\f\3\f\3\r\3\r\3\r\3\r\3"+
		"\r\3\r\3\r\3\r\3\r\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\17\3\17\3\20\3"+
		"\20\3\21\3\21\3\22\3\22\3\23\3\23\3\24\3\24\3\25\3\25\3\26\3\26\3\27\3"+
		"\27\3\30\3\30\3\31\3\31\3\31\3\32\3\32\3\32\3\33\3\33\3\33\3\34\3\34\3"+
		"\34\3\35\3\35\3\36\3\36\3\37\3\37\3 \3 \3!\3!\3\"\3\"\3#\3#\3#\3$\3$\7"+
		"$\u00c5\n$\f$\16$\u00c8\13$\3%\6%\u00cb\n%\r%\16%\u00cc\3%\3%\3&\3&\3"+
		"&\3&\7&\u00d5\n&\f&\16&\u00d8\13&\3&\3&\2\2\'\3\3\5\4\7\5\t\6\13\7\r\b"+
		"\17\t\21\n\23\13\25\f\27\r\31\16\33\17\35\20\37\21!\22#\23%\24\'\25)\26"+
		"+\27-\30/\31\61\32\63\33\65\34\67\359\36;\37= ?!A\"C#E$G%I&K\'\3\2\b\3"+
		"\2\63;\3\2\62;\4\2C\\c|\6\2\62;C\\aac|\5\2\13\f\17\17\"\"\4\2\f\f\17\17"+
		"\2\u00df\2\3\3\2\2\2\2\5\3\2\2\2\2\7\3\2\2\2\2\t\3\2\2\2\2\13\3\2\2\2"+
		"\2\r\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2\23\3\2\2\2\2\25\3\2\2\2\2\27"+
		"\3\2\2\2\2\31\3\2\2\2\2\33\3\2\2\2\2\35\3\2\2\2\2\37\3\2\2\2\2!\3\2\2"+
		"\2\2#\3\2\2\2\2%\3\2\2\2\2\'\3\2\2\2\2)\3\2\2\2\2+\3\2\2\2\2-\3\2\2\2"+
		"\2/\3\2\2\2\2\61\3\2\2\2\2\63\3\2\2\2\2\65\3\2\2\2\2\67\3\2\2\2\29\3\2"+
		"\2\2\2;\3\2\2\2\2=\3\2\2\2\2?\3\2\2\2\2A\3\2\2\2\2C\3\2\2\2\2E\3\2\2\2"+
		"\2G\3\2\2\2\2I\3\2\2\2\2K\3\2\2\2\3U\3\2\2\2\5W\3\2\2\2\7\\\3\2\2\2\t"+
		"b\3\2\2\2\13f\3\2\2\2\ri\3\2\2\2\17m\3\2\2\2\21q\3\2\2\2\23t\3\2\2\2\25"+
		"y\3\2\2\2\27}\3\2\2\2\31\u0083\3\2\2\2\33\u008c\3\2\2\2\35\u0093\3\2\2"+
		"\2\37\u0095\3\2\2\2!\u0097\3\2\2\2#\u0099\3\2\2\2%\u009b\3\2\2\2\'\u009d"+
		"\3\2\2\2)\u009f\3\2\2\2+\u00a1\3\2\2\2-\u00a3\3\2\2\2/\u00a5\3\2\2\2\61"+
		"\u00a7\3\2\2\2\63\u00aa\3\2\2\2\65\u00ad\3\2\2\2\67\u00b0\3\2\2\29\u00b3"+
		"\3\2\2\2;\u00b5\3\2\2\2=\u00b7\3\2\2\2?\u00b9\3\2\2\2A\u00bb\3\2\2\2C"+
		"\u00bd\3\2\2\2E\u00bf\3\2\2\2G\u00c2\3\2\2\2I\u00ca\3\2\2\2K\u00d0\3\2"+
		"\2\2MV\7\62\2\2NR\t\2\2\2OQ\t\3\2\2PO\3\2\2\2QT\3\2\2\2RP\3\2\2\2RS\3"+
		"\2\2\2SV\3\2\2\2TR\3\2\2\2UM\3\2\2\2UN\3\2\2\2V\4\3\2\2\2WX\7v\2\2XY\7"+
		"t\2\2YZ\7w\2\2Z[\7g\2\2[\6\3\2\2\2\\]\7h\2\2]^\7c\2\2^_\7n\2\2_`\7u\2"+
		"\2`a\7g\2\2a\b\3\2\2\2bc\7c\2\2cd\7p\2\2de\7f\2\2e\n\3\2\2\2fg\7q\2\2"+
		"gh\7t\2\2h\f\3\2\2\2ij\7p\2\2jk\7q\2\2kl\7v\2\2l\16\3\2\2\2mn\7f\2\2n"+
		"o\7g\2\2op\7h\2\2p\20\3\2\2\2qr\7k\2\2rs\7h\2\2s\22\3\2\2\2tu\7g\2\2u"+
		"v\7n\2\2vw\7u\2\2wx\7g\2\2x\24\3\2\2\2yz\7h\2\2z{\7q\2\2{|\7t\2\2|\26"+
		"\3\2\2\2}~\7d\2\2~\177\7t\2\2\177\u0080\7g\2\2\u0080\u0081\7c\2\2\u0081"+
		"\u0082\7m\2\2\u0082\30\3\2\2\2\u0083\u0084\7e\2\2\u0084\u0085\7q\2\2\u0085"+
		"\u0086\7p\2\2\u0086\u0087\7v\2\2\u0087\u0088\7k\2\2\u0088\u0089\7p\2\2"+
		"\u0089\u008a\7w\2\2\u008a\u008b\7g\2\2\u008b\32\3\2\2\2\u008c\u008d\7"+
		"t\2\2\u008d\u008e\7g\2\2\u008e\u008f\7v\2\2\u008f\u0090\7w\2\2\u0090\u0091"+
		"\7t\2\2\u0091\u0092\7p\2\2\u0092\34\3\2\2\2\u0093\u0094\7*\2\2\u0094\36"+
		"\3\2\2\2\u0095\u0096\7+\2\2\u0096 \3\2\2\2\u0097\u0098\7}\2\2\u0098\""+
		"\3\2\2\2\u0099\u009a\7\177\2\2\u009a$\3\2\2\2\u009b\u009c\7]\2\2\u009c"+
		"&\3\2\2\2\u009d\u009e\7_\2\2\u009e(\3\2\2\2\u009f\u00a0\7-\2\2\u00a0*"+
		"\3\2\2\2\u00a1\u00a2\7/\2\2\u00a2,\3\2\2\2\u00a3\u00a4\7,\2\2\u00a4.\3"+
		"\2\2\2\u00a5\u00a6\7\61\2\2\u00a6\60\3\2\2\2\u00a7\u00a8\7@\2\2\u00a8"+
		"\u00a9\7?\2\2\u00a9\62\3\2\2\2\u00aa\u00ab\7>\2\2\u00ab\u00ac\7?\2\2\u00ac"+
		"\64\3\2\2\2\u00ad\u00ae\7#\2\2\u00ae\u00af\7?\2\2\u00af\66\3\2\2\2\u00b0"+
		"\u00b1\7?\2\2\u00b1\u00b2\7?\2\2\u00b28\3\2\2\2\u00b3\u00b4\7@\2\2\u00b4"+
		":\3\2\2\2\u00b5\u00b6\7>\2\2\u00b6<\3\2\2\2\u00b7\u00b8\7?\2\2\u00b8>"+
		"\3\2\2\2\u00b9\u00ba\7.\2\2\u00ba@\3\2\2\2\u00bb\u00bc\7<\2\2\u00bcB\3"+
		"\2\2\2\u00bd\u00be\7=\2\2\u00beD\3\2\2\2\u00bf\u00c0\7/\2\2\u00c0\u00c1"+
		"\7@\2\2\u00c1F\3\2\2\2\u00c2\u00c6\t\4\2\2\u00c3\u00c5\t\5\2\2\u00c4\u00c3"+
		"\3\2\2\2\u00c5\u00c8\3\2\2\2\u00c6\u00c4\3\2\2\2\u00c6\u00c7\3\2\2\2\u00c7"+
		"H\3\2\2\2\u00c8\u00c6\3\2\2\2\u00c9\u00cb\t\6\2\2\u00ca\u00c9\3\2\2\2"+
		"\u00cb\u00cc\3\2\2\2\u00cc\u00ca\3\2\2\2\u00cc\u00cd\3\2\2\2\u00cd\u00ce"+
		"\3\2\2\2\u00ce\u00cf\b%\2\2\u00cfJ\3\2\2\2\u00d0\u00d1\7\61\2\2\u00d1"+
		"\u00d2\7\61\2\2\u00d2\u00d6\3\2\2\2\u00d3\u00d5\n\7\2\2\u00d4\u00d3\3"+
		"\2\2\2\u00d5\u00d8\3\2\2\2\u00d6\u00d4\3\2\2\2\u00d6\u00d7\3\2\2\2\u00d7"+
		"\u00d9\3\2\2\2\u00d8\u00d6\3\2\2\2\u00d9\u00da\b&\2\2\u00daL\3\2\2\2\b"+
		"\2RU\u00c6\u00cc\u00d6\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}