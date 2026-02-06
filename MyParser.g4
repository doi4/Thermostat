parser grammar MyParser;
options { tokenVocab=MyLexer; }

program:
    command*
    ;
command:
    start | statement | stop
    ;
start:
    START
    ;
statement:
    setStatement | getStatement | status
    ;
setStatement:
    setCurrentTemperature 
    | setDesiredTemperature
    | setCurrentHumidity 
    | setDesiredHumidity
    ;
getStatement:
    getCurrentTemperature | getDesiredHumidity
    ;
setCurrentTemperature:
    SET_CURRENT_TEMPERATURE NUM
    ;
setDesiredTemperature:
    SET_DESIRED_TEMEPERATURE NUM
    ;
setCurrentHumidity:
    SET_CURRENT_HUMIDITY NUM
    ;
setDesiredHumidity:
    SET_DESIRED_HUMIDITY NUM
    ;
getCurrentTemperature:
    GET_CURRENT_TEMPERATURE
    ;
getDesiredHumidity:
    GET_DESIRED_HUMIDITY 
    ;
status:
    STATUS
    ;
stop:
    STOP
    ; 
