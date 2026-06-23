const int GREEN_LED = 3;
const int RED_LED = 2;
const int KNOB_PIN = A0;
const int BAUD_RATE = 9600;
const int THRESHOLD = 500;
const int INTERVAL_RATE = 2000;

String STATE;

void setup() {
  pinMode(GREEN_LED, OUTPUT);
  pinMode(RED_LED, OUTPUT);
  

  Serial.begin(BAUD_RATE);
}

void loop(){
  int sensor = analogRead(KNOB_PIN);
   char buffer[23];
  if(sensor <= THRESHOLD) {
    digitalWrite(GREEN_LED, LOW);
    digitalWrite(RED_LED,HIGH);
    STATE = "ALERT";
  } else {
    digitalWrite(RED_LED, LOW);
    digitalWrite(GREEN_LED, HIGH);
    STATE = "OK";
  };

  snprintf(buffer, sizeof(buffer), "STATE=%s,STATUS=%d", STATE.c_str(), sensor);  
  Serial.println(buffer);
  delay(INTERVAL_RATE);
}
