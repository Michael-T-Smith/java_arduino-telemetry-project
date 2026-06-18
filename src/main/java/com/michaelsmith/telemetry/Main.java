package com.michaelsmith.telemetry;
import java.io.IOException;
public class Main{
    public static void main(String[] args){
        System.out.println("Arduino Telemetry Test!");
        TelemetryReceiver receiver = new TelemetryReceiver();
        
        try {
            System.out.println("Starting receiver.start();");
            receiver.start();
            System.out.println("Ending main.java");
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
}
