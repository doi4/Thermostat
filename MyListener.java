import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import parser.*;

public class MyListener extends MyParserBaseListener {


	boolean is_started = false;	 // declaration goes in MyListener class
	int current_temperature;
	int desired_temperature;
	int current_humidity;
	int desired_humidity;

	public void enterStart(MyParser.StartContext ctx) {
		System.out.println(ctx.getText());
		if (is_started){
			System.out.println("    -- Error: System already running");
		} else {
			System.out.println("    -- Start command received");
		}
		is_started=true;
        
    }
	/**
	 * Exit a parse tree produced by {@link MyParser#start}.
	 * @param ctx the parse tree
	 */

    public void enterSetCurrentTemperature(MyParser.SetCurrentTemperatureContext ctx) {
		String command = "set current temperature " + ctx.NUM().getText();
		System.out.println(command);

		if (!is_started) {
			System.out.println("    -- Error: system is not running");
		} else {
			current_temperature = Integer.parseInt(ctx.NUM().getText());
			System.out.println("    -- Current Temperature set to " + current_temperature );
		}
		

	}
	/**
	 * Exit a parse tree produced by {@link MyParser#setCurrentTemperature}.
	 * @param ctx the parse tree
	 */

    public void enterSetDesiredTemperature(MyParser.SetDesiredTemperatureContext ctx) {
		String command = "set desired temperature " + ctx.NUM().getText();
		System.out.println(command);

		if (!is_started) {
			System.out.println("    -- Error: system is not running");
		} else {
			desired_temperature = Integer.parseInt(ctx.NUM().getText());
			System.out.println("    -- Desired Temperature set to " + desired_temperature );
		}
	}
	/**
	 * Exit a parse tree produced by {@link MyParser#setDesiredTemperature}.
	 * @param ctx the parse tree
	 */

    public void enterSetCurrentHumidity(MyParser.SetCurrentHumidityContext ctx) {
		String command = "set current humidity " + ctx.NUM().getText();
		System.out.println(command);

		if (!is_started) {
			System.out.println("	-- Error: system is not running");
		} else {
			current_humidity = Integer.parseInt(ctx.NUM().getText());
			System.out.println("	-- Current Humidity set to " + current_humidity );
		}
	}
	/**
	 * Exit a parse tree produced by {@link MyParser#setCurrentHumidity}.
	 * @param ctx the parse tree
	 */

    public void enterSetDesiredHumidity(MyParser.SetDesiredHumidityContext ctx) {
		String command = "set desired humidity " + ctx.NUM().getText();
		System.out.println(command);

		if (!is_started) {
			System.out.println("	-- Error: system is not running");
		} else {
			desired_humidity = Integer.parseInt(ctx.NUM().getText());
			System.out.println("	-- Desired Humidity set to " + desired_humidity );
		}
	}
	/**
	 * Exit a parse tree produced by {@link MyParser#setDesiredHumidity}.
	 * @param ctx the parse tree
	 */

    public void enterGetCurrentTemperature(MyParser.GetCurrentTemperatureContext ctx) {
		System.out.println(ctx.getText());
		if (!is_started) {
			System.out.println("	-- Error: system is not running");
		} else {
			System.out.println("	-- Current Temperature is " + current_temperature );
		}
	}
	/**
	 * Exit a parse tree produced by {@link MyParser#getCurrentTemperature}.
	 * @param ctx the parse tree
	 */

    public void enterGetDesiredHumidity(MyParser.GetDesiredHumidityContext ctx) {
		System.out.println(ctx.getText());
		if (!is_started) {
			System.out.println("    -- Error: system is not running");
		} else {
			System.out.println("    -- Desired Humidity is " + desired_humidity );
		}
	}
	/**
	 * Exit a parse tree produced by {@link MyParser#getDesiredHumidity}.
	 * @param ctx the parse tree
	 */

	public void enterStatus(MyParser.StatusContext ctx) {
		System.out.println(ctx.getText());

		if (!is_started) {
			System.out.println("    -- Error: system is not running");
			return;  // Exit early
    }
		if (current_temperature < desired_temperature) {
			System.out.println("    -- heating: yes");
		} else {
			System.out.println("    -- heating: no");
		}
		
		if (current_humidity < desired_humidity) {
			System.out.println("    -- humidifying: yes");
		} else {
			System.out.println("    -- humidifying: no");
		}
		
	}
	/**
	 * Exit a parse tree produced by {@link MyParser#status}.
	 * @param ctx the parse tree
	 */

    public void enterStop(MyParser.StopContext ctx) {
		System.out.println(ctx.getText());
		if (!is_started){
			System.out.println("    -- Error: System already stopped");
		} else {
			System.out.println("    -- Stop command received");
			is_started=false;
		}
    
    
    }
	/**
	 * Exit a parse tree produced by {@link MyParser#stop}.
	 * @param ctx the parse tree
	 */

}	
