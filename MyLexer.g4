lexer grammar MyLexer;

START: 'start';
SET_CURRENT_TEMPERATURE: 'set current temperature';
SET_DESIRED_TEMEPERATURE: 'set desired temperature';
SET_CURRENT_HUMIDITY: 'set current humidity';
SET_DESIRED_HUMIDITY: 'set desired humidity';
GET_CURRENT_TEMPERATURE: 'get current temperature';
GET_DESIRED_HUMIDITY: 'get desired humidity';
STATUS: 'status';
NUM: [0-9]+;
STOP: 'stop';
WS: [ \t\n\r\f]+ -> skip;