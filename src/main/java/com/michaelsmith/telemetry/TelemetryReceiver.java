package com.michaelsmith.telemetry;

import com.fazecast.jSerialComm.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;


public class TelemetryReceiver {
    private int BAUD_RATE = 9600;
    private String PORT = "/dev/ttyACM0";

    private final SerialPort serialPort;

    public TelemetryReceiver() {
        serialPort = SerialPort.getCommPort(PORT);
        serialPort.setBaudRate(BAUD_RATE);
        serialPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 5000,0);
    }

    public void start() throws IOException {
        if(!serialPort.openPort()){
            throw new IOException("Telemetry Receiver.start(): Failed to open serial port.");
        }

        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(serialPort.getInputStream()));
           if (reader.ready()){
            while (true) {
                String line = reader.readLine();
                if (line != null) {
                    System.out.println("Arduino Message: " + line);
                }
            } 
           } else {
                System.out.println("reader not ready..");
            }

                    
        } catch (IOException e) {
            e.printStackTrace();
            serialPort.closePort();

        }
    }


}
