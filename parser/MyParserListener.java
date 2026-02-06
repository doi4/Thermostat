// Generated from MyParser.g4 by ANTLR 4.9.2
package parser;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MyParser}.
 */
public interface MyParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MyParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(MyParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(MyParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#command}.
	 * @param ctx the parse tree
	 */
	void enterCommand(MyParser.CommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#command}.
	 * @param ctx the parse tree
	 */
	void exitCommand(MyParser.CommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#start}.
	 * @param ctx the parse tree
	 */
	void enterStart(MyParser.StartContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#start}.
	 * @param ctx the parse tree
	 */
	void exitStart(MyParser.StartContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(MyParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(MyParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#setStatement}.
	 * @param ctx the parse tree
	 */
	void enterSetStatement(MyParser.SetStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#setStatement}.
	 * @param ctx the parse tree
	 */
	void exitSetStatement(MyParser.SetStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#getStatement}.
	 * @param ctx the parse tree
	 */
	void enterGetStatement(MyParser.GetStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#getStatement}.
	 * @param ctx the parse tree
	 */
	void exitGetStatement(MyParser.GetStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#setCurrentTemperature}.
	 * @param ctx the parse tree
	 */
	void enterSetCurrentTemperature(MyParser.SetCurrentTemperatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#setCurrentTemperature}.
	 * @param ctx the parse tree
	 */
	void exitSetCurrentTemperature(MyParser.SetCurrentTemperatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#setDesiredTemperature}.
	 * @param ctx the parse tree
	 */
	void enterSetDesiredTemperature(MyParser.SetDesiredTemperatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#setDesiredTemperature}.
	 * @param ctx the parse tree
	 */
	void exitSetDesiredTemperature(MyParser.SetDesiredTemperatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#setCurrentHumidity}.
	 * @param ctx the parse tree
	 */
	void enterSetCurrentHumidity(MyParser.SetCurrentHumidityContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#setCurrentHumidity}.
	 * @param ctx the parse tree
	 */
	void exitSetCurrentHumidity(MyParser.SetCurrentHumidityContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#setDesiredHumidity}.
	 * @param ctx the parse tree
	 */
	void enterSetDesiredHumidity(MyParser.SetDesiredHumidityContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#setDesiredHumidity}.
	 * @param ctx the parse tree
	 */
	void exitSetDesiredHumidity(MyParser.SetDesiredHumidityContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#getCurrentTemperature}.
	 * @param ctx the parse tree
	 */
	void enterGetCurrentTemperature(MyParser.GetCurrentTemperatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#getCurrentTemperature}.
	 * @param ctx the parse tree
	 */
	void exitGetCurrentTemperature(MyParser.GetCurrentTemperatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#getDesiredHumidity}.
	 * @param ctx the parse tree
	 */
	void enterGetDesiredHumidity(MyParser.GetDesiredHumidityContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#getDesiredHumidity}.
	 * @param ctx the parse tree
	 */
	void exitGetDesiredHumidity(MyParser.GetDesiredHumidityContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#status}.
	 * @param ctx the parse tree
	 */
	void enterStatus(MyParser.StatusContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#status}.
	 * @param ctx the parse tree
	 */
	void exitStatus(MyParser.StatusContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#stop}.
	 * @param ctx the parse tree
	 */
	void enterStop(MyParser.StopContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#stop}.
	 * @param ctx the parse tree
	 */
	void exitStop(MyParser.StopContext ctx);
}