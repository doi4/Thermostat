#!/bin/bash
set -v
export CLASSPATH=".:/usr/share/java/antlr4.jar:/usr/share/java/antlr4-runtime.jar:$CLASSPATH"
rm *.class parser/*.class
antlr4 MyParser.g4 MyLexer.g4 -package parser -o parser
javac ParserTest.java MyListener.java parser/*.java
java ParserTest program.thermostat