import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import parser.*;

public class ParserTest {
    public static void main(String[] args) throws Exception {
        CharStream input = CharStreams.fromFileName(args[0]);
        MyLexer lexer = new MyLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        MyParser parser = new MyParser(tokens);
        ParseTree tree = parser.program();
        System.out.println(tree.toStringTree(parser));
        MyListener listener = new MyListener();
        ParseTreeWalker walker = new ParseTreeWalker();
        walker.walk(listener, tree);
    }
}