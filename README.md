# SmartHome – Home Automation Management System

## Overview

SmartHome is a Java-based home automation management system designed to control and monitor smart home devices through a unified interface. The project demonstrates how object-oriented programming and software design patterns can be used to build a modular, reusable, and maintainable application.

The system supports lights, fans, air conditioners, and third-party smart bulbs. It provides device control, status monitoring, centralized configuration, and additional device functionalities through decorators.

## Features

- **Smart Device Management:** Turn lights, fans, air conditioners, and smart bulbs on or off.
- **Device Status Monitoring:** Check the current status of supported devices.
- **Centralized Configuration:** Manage the home name using a shared configuration manager.
- **Device Creation:** Create supported smart devices through a factory.
- **Third-Party Integration:** Integrate a third-party smart bulb using an adapter.
- **Energy Monitoring:** Add energy-monitoring messages to device operations through a decorator.
- **Notifications:** Display notifications when decorated devices are turned on or off.
- **Unified Home Control:** Manage multiple devices through a single facade.

## Technologies Used

- **Programming Language:** Java
- **Development Environment:** Visual Studio Code
- **Core Concepts:** Object-Oriented Programming (OOP)
- **Design Patterns:** Singleton, Factory, Adapter, Decorator, and Facade

## Design Patterns Implemented

### 1. Singleton Pattern

**Class:** `ConfigurationManager`

Ensures that only one configuration manager instance is created and shared throughout the application. It stores the home name and provides access through the `getInstance()` method.

### 2. Factory Pattern

**Class:** `DeviceFactory`

Centralizes the creation of supported smart devices. The factory creates `Light`, `Fan`, or `AC` objects based on the requested device type.

### 3. Adapter Pattern

**Classes:** `SmartBulbAdapter`, `ThirdPartyBulb`

Integrates the third-party bulb with the application's `SmartDevice` interface. The adapter translates standard device operations into the third-party bulb's methods.

### 4. Decorator Pattern

**Classes:** `SmartDeviceDecorator`, `EnergyMonitoringDecorator`, `NotificationDecorator`

Adds additional behavior to smart devices without modifying their original classes.

- `SmartDeviceDecorator` provides the base decorator implementation.
- `EnergyMonitoringDecorator` adds energy-monitoring messages.
- `NotificationDecorator` adds device operation notifications.

Multiple decorators can be combined to apply more than one additional behavior to a device.

### 5. Facade Pattern

**Class:** `SmartHomeFacade`

Provides a simplified interface for managing the home automation system. It coordinates device initialization, home configuration, startup, shutdown, and device-status reporting.

## Project Structure

```text
SmartHome/
├── src/
│   ├── config/
│   │   └── ConfigurationManager.java
│   ├── decorator/
│   │   ├── SmartDeviceDecorator.java
│   │   ├── EnergyMonitoringDecorator.java
│   │   └── NotificationDecorator.java
│   ├── devices/
│   │   ├── SmartDevice.java
│   │   ├── Light.java
│   │   ├── Fan.java
│   │   ├── AC.java
│   │   └── SmartBulbAdapter.java
│   ├── factory/
│   │   └── DeviceFactory.java
│   ├── facade/
│   │   └── SmartHomeFacade.java
│   ├── thirdparty/
│   │   └── ThirdPartyBulb.java
│   └── Main.java
├── .gitignore
└── README.md
```

## Core Components

| Component                   | Responsibility                                                      |
| --------------------------- | ------------------------------------------------------------------- |
| `SmartDevice`               | Defines the common device operations.                               |
| `Light`                     | Controls the light and reports its status.                          |
| `Fan`                       | Controls the fan and reports its status.                            |
| `AC`                        | Controls the air conditioner and reports its status.                |
| `ConfigurationManager`      | Maintains shared home configuration.                                |
| `DeviceFactory`             | Creates supported smart device objects.                             |
| `SmartBulbAdapter`          | Connects the third-party bulb to the device interface.              |
| `SmartDeviceDecorator`      | Provides the foundation for additional device behavior.             |
| `EnergyMonitoringDecorator` | Adds energy-monitoring messages.                                    |
| `NotificationDecorator`     | Adds operation notifications.                                       |
| `SmartHomeFacade`           | Coordinates home configuration and device operations.               |
| `Main`                      | Demonstrates the implemented design patterns and device operations. |

## Object-Oriented Programming Principles

The project applies several fundamental OOP principles:

- **Encapsulation:** Device classes maintain their internal power states using private fields.
- **Abstraction:** The `SmartDevice` interface defines common operations without specifying how every device implements them.
- **Polymorphism:** Different devices can be controlled through the same `SmartDevice` interface.
- **Inheritance:** Concrete decorators inherit shared behavior from `SmartDeviceDecorator`.

## Expected Benefits

- Improves code organization through separate packages and classes.
- Reduces unnecessary coupling between device creation and device usage.
- Supports the integration of third-party devices.
- Allows additional behaviors to be combined without changing existing device implementations.
- Simplifies home-level operations through a unified interface.
- Demonstrates practical applications of commonly used software design patterns.

## Conclusion

SmartHome demonstrates how multiple software design patterns can work together in a Java application. By combining Singleton, Factory, Adapter, Decorator, and Facade patterns, the project provides a structured approach to device management, configuration, third-party integration, and centralized control.
