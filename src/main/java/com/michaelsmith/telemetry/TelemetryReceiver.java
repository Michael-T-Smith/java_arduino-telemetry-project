package com.michaelsmith.telemetry;

import com.fazecast.jSerialComm.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;

public class TelemetryReceiver {
    private final int baudRate;
    private final String portName;

    private final SerialPort serialPort;

    public TelemetryReceiver(String portName, int baudRate) {
        this.baudRate = baudRate;
        this.portName = portName;

        serialPort = SerialPort.getCommPort(portName);
        serialPort.setBaudRate(baudRate);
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
                while(serialPort.isOpen()){
                    String line = reader.readLine();
                    if (line != null) {
                        normalizeData(line); 
                    }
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

    private ArrayList<String> normalizeData(String str){
       ArrayList<String> data = new ArrayList();
       Pattern regex = Pattern.compile("=(.*?)(?=,|$)");
       Matcher matcher = regex.matcher(str);

       while(matcher.find()) {
        String value = matcher.group(1).trim();
        data.add(value);
       }

       if(data.size() < 2){
           data.add("");
       }
       System.out.println(data.toString());
        
        return data;    
    }


}
