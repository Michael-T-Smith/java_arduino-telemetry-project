# Arduino + Java Telemetry Demonstration

## Overview

This project demonstrates hardware/software integration using an Arduino microcontroller and a Java telemetry receiver application.

The Arduino collects analog sensor data, determines system state, and transmits telemetry messages over serial communication. A Java application receives and processes the telemetry stream.

## Demonstrated Concepts

- Java application development
- Serial communication
- Embedded sensor acquisition
- Hardware/software integration
- Telemetry processing
- Event-driven state handling

## System Architecture

Potentiometer / bread board
      |
      v
Arduino ADC
      |
      v
Threshold Logic
      |
      v
Serial Communication
      |
      v
Java Telemetry Receiver
      |
      v
Status Processing

## Hardware

- Arduino Mega 2560
- Potentiometer
- Green / Red LED
- Breadboard / jumper wires

## Software

- Java JDK 25
- Maven
- JSerialComm
- Arduino CLI

## Running the Project

### Arduino

Upload:

arduino/HIL_Project/HIL_Project.ino

### Java

Compile:

mvn compile

Run:

mvn exec:java

## Telemetry Format

Example:

STATE=OK,STATUS=742

STATE=ALERT,STATUS=300

## Engineering Notes

This project was to explore the boundary between embedded systems and higher-level software applications (Java specifically).

The Arduino provides hardware level interaction while Java provides software level interaction, the goal was to communicate between two different ecosystems, akin to how Air-And-Space industry does.

## Demo

### Hardware Setup
![Hardware Setup](docs/telemetry_demo.gif)

### Java Telemetry Receiver
![Java Output](docs/telemetry_screenshot_1.jpg)

