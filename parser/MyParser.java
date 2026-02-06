// Generated from MyParser.g4 by ANTLR 4.9.2
package parser;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class MyParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.9.2", RuntimeMetaData.VERSION); }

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
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitProgram(this);
		}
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
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << START) | (1L << SET_CURRENT_TEMPERATURE) | (1L << SET_DESIRED_TEMEPERATURE) | (1L << SET_CURRENT_HUMIDITY) | (1L << SET_DESIRED_HUMIDITY) | (1L << GET_CURRENT_TEMPERATURE) | (1L << GET_DESIRED_HUMIDITY) | (1L << STATUS) | (1L << STOP))) != 0)) {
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
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterCommand(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitCommand(this);
		}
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

	public static class StartContext extends ParserRuleContext {
		public TerminalNode START() { return getToken(MyParser.START, 0); }
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitStart(this);
		}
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
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitStatement(this);
		}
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
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterSetStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitSetStatement(this);
		}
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
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterGetStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitGetStatement(this);
		}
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

	public static class SetCurrentTemperatureContext extends ParserRuleContext {
		public TerminalNode SET_CURRENT_TEMPERATURE() { return getToken(MyParser.SET_CURRENT_TEMPERATURE, 0); }
		public TerminalNode NUM() { return getToken(MyParser.NUM, 0); }
		public SetCurrentTemperatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setCurrentTemperature; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterSetCurrentTemperature(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitSetCurrentTemperature(this);
		}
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

	public static class SetDesiredTemperatureContext extends ParserRuleContext {
		public TerminalNode SET_DESIRED_TEMEPERATURE() { return getToken(MyParser.SET_DESIRED_TEMEPERATURE, 0); }
		public TerminalNode NUM() { return getToken(MyParser.NUM, 0); }
		public SetDesiredTemperatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setDesiredTemperature; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterSetDesiredTemperature(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitSetDesiredTemperature(this);
		}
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

	public static class SetCurrentHumidityContext extends ParserRuleContext {
		public TerminalNode SET_CURRENT_HUMIDITY() { return getToken(MyParser.SET_CURRENT_HUMIDITY, 0); }
		public TerminalNode NUM() { return getToken(MyParser.NUM, 0); }
		public SetCurrentHumidityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setCurrentHumidity; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterSetCurrentHumidity(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitSetCurrentHumidity(this);
		}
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

	public static class SetDesiredHumidityContext extends ParserRuleContext {
		public TerminalNode SET_DESIRED_HUMIDITY() { return getToken(MyParser.SET_DESIRED_HUMIDITY, 0); }
		public TerminalNode NUM() { return getToken(MyParser.NUM, 0); }
		public SetDesiredHumidityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setDesiredHumidity; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterSetDesiredHumidity(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitSetDesiredHumidity(this);
		}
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

	public static class GetCurrentTemperatureContext extends ParserRuleContext {
		public TerminalNode GET_CURRENT_TEMPERATURE() { return getToken(MyParser.GET_CURRENT_TEMPERATURE, 0); }
		public GetCurrentTemperatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_getCurrentTemperature; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterGetCurrentTemperature(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitGetCurrentTemperature(this);
		}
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

	public static class GetDesiredHumidityContext extends ParserRuleContext {
		public TerminalNode GET_DESIRED_HUMIDITY() { return getToken(MyParser.GET_DESIRED_HUMIDITY, 0); }
		public GetDesiredHumidityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_getDesiredHumidity; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterGetDesiredHumidity(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitGetDesiredHumidity(this);
		}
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

	public static class StatusContext extends ParserRuleContext {
		public TerminalNode STATUS() { return getToken(MyParser.STATUS, 0); }
		public StatusContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_status; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterStatus(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitStatus(this);
		}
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

	public static class StopContext extends ParserRuleContext {
		public TerminalNode STOP() { return getToken(MyParser.STOP, 0); }
		public StopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).enterStop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MyParserListener ) ((MyParserListener)listener).exitStop(this);
		}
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
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3\rO\4\2\t\2\4\3\t"+
		"\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t\13\4"+
		"\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\3\2\7\2 \n\2\f\2\16\2#\13\2\3\3\3\3"+
		"\3\3\5\3(\n\3\3\4\3\4\3\5\3\5\3\5\5\5/\n\5\3\6\3\6\3\6\3\6\5\6\65\n\6"+
		"\3\7\3\7\5\79\n\7\3\b\3\b\3\b\3\t\3\t\3\t\3\n\3\n\3\n\3\13\3\13\3\13\3"+
		"\f\3\f\3\r\3\r\3\16\3\16\3\17\3\17\3\17\2\2\20\2\4\6\b\n\f\16\20\22\24"+
		"\26\30\32\34\2\2\2I\2!\3\2\2\2\4\'\3\2\2\2\6)\3\2\2\2\b.\3\2\2\2\n\64"+
		"\3\2\2\2\f8\3\2\2\2\16:\3\2\2\2\20=\3\2\2\2\22@\3\2\2\2\24C\3\2\2\2\26"+
		"F\3\2\2\2\30H\3\2\2\2\32J\3\2\2\2\34L\3\2\2\2\36 \5\4\3\2\37\36\3\2\2"+
		"\2 #\3\2\2\2!\37\3\2\2\2!\"\3\2\2\2\"\3\3\2\2\2#!\3\2\2\2$(\5\6\4\2%("+
		"\5\b\5\2&(\5\34\17\2\'$\3\2\2\2\'%\3\2\2\2\'&\3\2\2\2(\5\3\2\2\2)*\7\3"+
		"\2\2*\7\3\2\2\2+/\5\n\6\2,/\5\f\7\2-/\5\32\16\2.+\3\2\2\2.,\3\2\2\2.-"+
		"\3\2\2\2/\t\3\2\2\2\60\65\5\16\b\2\61\65\5\20\t\2\62\65\5\22\n\2\63\65"+
		"\5\24\13\2\64\60\3\2\2\2\64\61\3\2\2\2\64\62\3\2\2\2\64\63\3\2\2\2\65"+
		"\13\3\2\2\2\669\5\26\f\2\679\5\30\r\28\66\3\2\2\28\67\3\2\2\29\r\3\2\2"+
		"\2:;\7\4\2\2;<\7\13\2\2<\17\3\2\2\2=>\7\5\2\2>?\7\13\2\2?\21\3\2\2\2@"+
		"A\7\6\2\2AB\7\13\2\2B\23\3\2\2\2CD\7\7\2\2DE\7\13\2\2E\25\3\2\2\2FG\7"+
		"\b\2\2G\27\3\2\2\2HI\7\t\2\2I\31\3\2\2\2JK\7\n\2\2K\33\3\2\2\2LM\7\f\2"+
		"\2M\35\3\2\2\2\7!\'.\648";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}