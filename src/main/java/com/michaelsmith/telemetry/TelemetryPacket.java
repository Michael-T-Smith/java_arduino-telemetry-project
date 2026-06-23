package com.michaelsmith.telemetry;


public class TelemetryPacket {
    private final String state;
    private final int sensorValue;
   

    TelemetryPacket(String state, int sensorValue) {
        this.state = state; 
        this.sensorValue = sensorValue; 
    }

    public String getState() {
        return state;
    }

    public int getSensorValue(){
        return sensorValue;
    }
    

}
