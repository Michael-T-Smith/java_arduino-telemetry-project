package com.michaelsmith.telemetry;

import java.util.ArrayList;


public class TelemetryPacket {
    ArrayList<TelemetryPacket> event_list = new ArrayList();
    String status;
    int actuator_value;
    Time

    TelemetryPacket(String status, int actuator_value) {
        this.status = status; 
        this.actuator_value = actuator_value;
        this.event_list.add(this);
    
    }
    

}
