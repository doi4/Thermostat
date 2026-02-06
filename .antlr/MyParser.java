// Generated from /home/doi4/CS214/proj01-doi4/MyParser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class MyParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		START=1, SET_CURRENT_TEMPERATURE=2, SET_DESIRED_TEMEPERATURE=3, SET_CURRENT_HUMIDITY=4, 
		SET_DESIRED_HUMIDITY=5, GET_CURRENT_TEMPERATURE=6, GET_DESIRED_HUMIDITY=7, 
		STATUS=8, NUM=9, STOP=10, WS=11;
	public static final int
		RULE_program = 0, RULE_command = 1, RULE_start = 2, RULE_statement = 3, 
		RULE_setStatement = 4, RULE_getStatement = 5, RULE_setCurrentTemperature = 6, 
		RULE_setDesiredTemperature = 7, RULE_setCurrentHumidity = 8, RULE_setDesiredHumidity = 9, 
		RULE_getCurrentTemperature = 10, RULE_getDesiredHumidity = 11, RULE_status = 12, 
		RULE_stop = 13;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "command", "start", "statement", "setStatement", "getStatement", 
			"setCurrentTemperature", "setDesiredTemperature", "setCurrentHumidity", 
			"setDesiredHumidity", "getCurrentTemperature", "getDesiredHumidity", 
			"status", "stop"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'start'", "'set current temperature'", "'set desired temperature'", 
			"'set current humidity'", "'set desired humidity'", "'get current temperature'", 
			"'get desired humidity'", "'status'", null, "'stop'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "START", "SET_CURRENT_TEMPERATURE", "SET_DESIRED_TEMEPERATURE", 
			"SET_CURRENT_HUMIDITY", "SET_DESIRED_HUMIDITY", "GET_CURRENT_TEMPERATURE", 
			"GET_DESIRED_HUMIDITY", "STATUS", "NUM", "STOP", "WS"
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

	@Override
	public String getGrammarFileName() { return "MyParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public MyParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<CommandContext> command() {
			return getRuleContexts(CommandContext.class);
		}
		public CommandContext command(int i) {
			return getRuleContext(CommandContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(31);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1534L) != 0)) {
				{
				{
				setState(28);
				command();
				}
				}
				setState(33);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CommandContext extends ParserRuleContext {
		public StartContext start() {
			return getRuleContext(StartContext.class,0);
		}
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public StopContext stop() {
			return getRuleContext(StopContext.class,0);
		}
		public CommandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_command; }
	}

	public final CommandContext command() throws RecognitionException {
		CommandContext _localctx = new CommandContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_command);
		try {
			setState(37);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case START:
				enterOuterAlt(_localctx, 1);
				{
				setState(34);
				start();
				}
				break;
			case SET_CURRENT_TEMPERATURE:
			case SET_DESIRED_TEMEPERATURE:
			case SET_CURRENT_HUMIDITY:
			case SET_DESIRED_HUMIDITY:
			case GET_CURRENT_TEMPERATURE:
			case GET_DESIRED_HUMIDITY:
			case STATUS:
				enterOuterAlt(_localctx, 2);
				{
				setState(35);
				statement();
				}
				break;
			case STOP:
				enterOuterAlt(_localctx, 3);
				{
				setState(36);
				stop();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public TerminalNode START() { return getToken(MyParser.START, 0); }
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			match(START);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public SetStatementContext setStatement() {
			return getRuleContext(SetStatementContext.class,0);
		}
		public GetStatementContext getStatement() {
			return getRuleContext(GetStatementContext.class,0);
		}
		public StatusContext status() {
			return getRuleContext(StatusContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_statement);
		try {
			setState(44);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SET_CURRENT_TEMPERATURE:
			case SET_DESIRED_TEMEPERATURE:
			case SET_CURRENT_HUMIDITY:
			case SET_DESIRED_HUMIDITY:
				enterOuterAlt(_localctx, 1);
				{
				setState(41);
				setStatement();
				}
				break;
			case GET_CURRENT_TEMPERATURE:
			case GET_DESIRED_HUMIDITY:
				enterOuterAlt(_localctx, 2);
				{
				setState(42);
				getStatement();
				}
				break;
			case STATUS:
				enterOuterAlt(_localctx, 3);
				{
				setState(43);
				status();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetStatementContext extends ParserRuleContext {
		public SetCurrentTemperatureContext setCurrentTemperature() {
			return getRuleContext(SetCurrentTemperatureContext.class,0);
		}
		public SetDesiredTemperatureContext setDesiredTemperature() {
			return getRuleContext(SetDesiredTemperatureContext.class,0);
		}
		public SetCurrentHumidityContext setCurrentHumidity() {
			return getRuleContext(SetCurrentHumidityContext.class,0);
		}
		public SetDesiredHumidityContext setDesiredHumidity() {
			return getRuleContext(SetDesiredHumidityContext.class,0);
		}
		public SetStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setStatement; }
	}

	public final SetStatementContext setStatement() throws RecognitionException {
		SetStatementContext _localctx = new SetStatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_setStatement);
		try {
			setState(50);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SET_CURRENT_TEMPERATURE:
				enterOuterAlt(_localctx, 1);
				{
				setState(46);
				setCurrentTemperature();
				}
				break;
			case SET_DESIRED_TEMEPERATURE:
				enterOuterAlt(_localctx, 2);
				{
				setState(47);
				setDesiredTemperature();
				}
				break;
			case SET_CURRENT_HUMIDITY:
				enterOuterAlt(_localctx, 3);
				{
				setState(48);
				setCurrentHumidity();
				}
				break;
			case SET_DESIRED_HUMIDITY:
				enterOuterAlt(_localctx, 4);
				{
				setState(49);
				setDesiredHumidity();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GetStatementContext extends ParserRuleContext {
		public GetCurrentTemperatureContext getCurrentTemperature() {
			return getRuleContext(GetCurrentTemperatureContext.class,0);
		}
		public GetDesiredHumidityContext getDesiredHumidity() {
			return getRuleContext(GetDesiredHumidityContext.class,0);
		}
		public GetStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_getStatement; }
	}

	public final GetStatementContext getStatement() throws RecognitionException {
		GetStatementContext _localctx = new GetStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_getStatement);
		try {
			setState(54);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case GET_CURRENT_TEMPERATURE:
				enterOuterAlt(_localctx, 1);
				{
				setState(52);
				getCurrentTemperature();
				}
				break;
			case GET_DESIRED_HUMIDITY:
				enterOuterAlt(_localctx, 2);
				{
				setState(53);
				getDesiredHumidity();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetCurrentTemperatureContext extends ParserRuleContext {
		public TerminalNode SET_CURRENT_TEMPERATURE() { return getToken(MyParser.SET_CURRENT_TEMPERATURE, 0); }
		public TerminalNode NUM() { return getToken(MyParser.NUM, 0); }
		public SetCurrentTemperatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setCurrentTemperature; }
	}

	public final SetCurrentTemperatureContext setCurrentTemperature() throws RecognitionException {
		SetCurrentTemperatureContext _localctx = new SetCurrentTemperatureContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_setCurrentTemperature);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(56);
			match(SET_CURRENT_TEMPERATURE);
			setState(57);
			match(NUM);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetDesiredTemperatureContext extends ParserRuleContext {
		public TerminalNode SET_DESIRED_TEMEPERATURE() { return getToken(MyParser.SET_DESIRED_TEMEPERATURE, 0); }
		public TerminalNode NUM() { return getToken(MyParser.NUM, 0); }
		public SetDesiredTemperatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setDesiredTemperature; }
	}

	public final SetDesiredTemperatureContext setDesiredTemperature() throws RecognitionException {
		SetDesiredTemperatureContext _localctx = new SetDesiredTemperatureContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_setDesiredTemperature);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(59);
			match(SET_DESIRED_TEMEPERATURE);
			setState(60);
			match(NUM);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetCurrentHumidityContext extends ParserRuleContext {
		public TerminalNode SET_CURRENT_HUMIDITY() { return getToken(MyParser.SET_CURRENT_HUMIDITY, 0); }
		public TerminalNode NUM() { return getToken(MyParser.NUM, 0); }
		public SetCurrentHumidityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setCurrentHumidity; }
	}

	public final SetCurrentHumidityContext setCurrentHumidity() throws RecognitionException {
		SetCurrentHumidityContext _localctx = new SetCurrentHumidityContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_setCurrentHumidity);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(62);
			match(SET_CURRENT_HUMIDITY);
			setState(63);
			match(NUM);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetDesiredHumidityContext extends ParserRuleContext {
		public TerminalNode SET_DESIRED_HUMIDITY() { return getToken(MyParser.SET_DESIRED_HUMIDITY, 0); }
		public TerminalNode NUM() { return getToken(MyParser.NUM, 0); }
		public SetDesiredHumidityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setDesiredHumidity; }
	}

	public final SetDesiredHumidityContext setDesiredHumidity() throws RecognitionException {
		SetDesiredHumidityContext _localctx = new SetDesiredHumidityContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_setDesiredHumidity);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(65);
			match(SET_DESIRED_HUMIDITY);
			setState(66);
			match(NUM);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GetCurrentTemperatureContext extends ParserRuleContext {
		public TerminalNode GET_CURRENT_TEMPERATURE() { return getToken(MyParser.GET_CURRENT_TEMPERATURE, 0); }
		public GetCurrentTemperatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_getCurrentTemperature; }
	}

	public final GetCurrentTemperatureContext getCurrentTemperature() throws RecognitionException {
		GetCurrentTemperatureContext _localctx = new GetCurrentTemperatureContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_getCurrentTemperature);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(68);
			match(GET_CURRENT_TEMPERATURE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GetDesiredHumidityContext extends ParserRuleContext {
		public TerminalNode GET_DESIRED_HUMIDITY() { return getToken(MyParser.GET_DESIRED_HUMIDITY, 0); }
		public GetDesiredHumidityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_getDesiredHumidity; }
	}

	public final GetDesiredHumidityContext getDesiredHumidity() throws RecognitionException {
		GetDesiredHumidityContext _localctx = new GetDesiredHumidityContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_getDesiredHumidity);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(70);
			match(GET_DESIRED_HUMIDITY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatusContext extends ParserRuleContext {
		public TerminalNode STATUS() { return getToken(MyParser.STATUS, 0); }
		public StatusContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_status; }
	}

	public final StatusContext status() throws RecognitionException {
		StatusContext _localctx = new StatusContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_status);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(72);
			match(STATUS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StopContext extends ParserRuleContext {
		public TerminalNode STOP() { return getToken(MyParser.STOP, 0); }
		public StopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stop; }
	}

	public final StopContext stop() throws RecognitionException {
		StopContext _localctx = new StopContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_stop);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(74);
			match(STOP);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u000bM\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0005\u0000\u001e\b\u0000\n\u0000"+
		"\f\u0000!\t\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001&\b\u0001"+
		"\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003"+
		"-\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004"+
		"3\b\u0004\u0001\u0005\u0001\u0005\u0003\u00057\b\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b"+
		"\u0001\b\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0001\u000b"+
		"\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0000\u0000\u000e\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u0000\u0000"+
		"G\u0000\u001f\u0001\u0000\u0000\u0000\u0002%\u0001\u0000\u0000\u0000\u0004"+
		"\'\u0001\u0000\u0000\u0000\u0006,\u0001\u0000\u0000\u0000\b2\u0001\u0000"+
		"\u0000\u0000\n6\u0001\u0000\u0000\u0000\f8\u0001\u0000\u0000\u0000\u000e"+
		";\u0001\u0000\u0000\u0000\u0010>\u0001\u0000\u0000\u0000\u0012A\u0001"+
		"\u0000\u0000\u0000\u0014D\u0001\u0000\u0000\u0000\u0016F\u0001\u0000\u0000"+
		"\u0000\u0018H\u0001\u0000\u0000\u0000\u001aJ\u0001\u0000\u0000\u0000\u001c"+
		"\u001e\u0003\u0002\u0001\u0000\u001d\u001c\u0001\u0000\u0000\u0000\u001e"+
		"!\u0001\u0000\u0000\u0000\u001f\u001d\u0001\u0000\u0000\u0000\u001f \u0001"+
		"\u0000\u0000\u0000 \u0001\u0001\u0000\u0000\u0000!\u001f\u0001\u0000\u0000"+
		"\u0000\"&\u0003\u0004\u0002\u0000#&\u0003\u0006\u0003\u0000$&\u0003\u001a"+
		"\r\u0000%\"\u0001\u0000\u0000\u0000%#\u0001\u0000\u0000\u0000%$\u0001"+
		"\u0000\u0000\u0000&\u0003\u0001\u0000\u0000\u0000\'(\u0005\u0001\u0000"+
		"\u0000(\u0005\u0001\u0000\u0000\u0000)-\u0003\b\u0004\u0000*-\u0003\n"+
		"\u0005\u0000+-\u0003\u0018\f\u0000,)\u0001\u0000\u0000\u0000,*\u0001\u0000"+
		"\u0000\u0000,+\u0001\u0000\u0000\u0000-\u0007\u0001\u0000\u0000\u0000"+
		".3\u0003\f\u0006\u0000/3\u0003\u000e\u0007\u000003\u0003\u0010\b\u0000"+
		"13\u0003\u0012\t\u00002.\u0001\u0000\u0000\u00002/\u0001\u0000\u0000\u0000"+
		"20\u0001\u0000\u0000\u000021\u0001\u0000\u0000\u00003\t\u0001\u0000\u0000"+
		"\u000047\u0003\u0014\n\u000057\u0003\u0016\u000b\u000064\u0001\u0000\u0000"+
		"\u000065\u0001\u0000\u0000\u00007\u000b\u0001\u0000\u0000\u000089\u0005"+
		"\u0002\u0000\u00009:\u0005\t\u0000\u0000:\r\u0001\u0000\u0000\u0000;<"+
		"\u0005\u0003\u0000\u0000<=\u0005\t\u0000\u0000=\u000f\u0001\u0000\u0000"+
		"\u0000>?\u0005\u0004\u0000\u0000?@\u0005\t\u0000\u0000@\u0011\u0001\u0000"+
		"\u0000\u0000AB\u0005\u0005\u0000\u0000BC\u0005\t\u0000\u0000C\u0013\u0001"+
		"\u0000\u0000\u0000DE\u0005\u0006\u0000\u0000E\u0015\u0001\u0000\u0000"+
		"\u0000FG\u0005\u0007\u0000\u0000G\u0017\u0001\u0000\u0000\u0000HI\u0005"+
		"\b\u0000\u0000I\u0019\u0001\u0000\u0000\u0000JK\u0005\n\u0000\u0000K\u001b"+
		"\u0001\u0000\u0000\u0000\u0005\u001f%,26";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}