package com.michaelsmith.telemetry;
import java.io.IOException;
public class Main{
    public static void main(String[] args){
        System.out.println("============== Java Application: Arduino Telemetry ==============");
        TelemetryReceiver receiver = new TelemetryReceiver();
        
        try {
            System.out.println("Starting Receiver");
            receiver.start();
            System.out.println("Exiting Program.");
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
}
