# Blood Sampling System

This is a blood sampling management system based on Spring Boot, designed to provide functions such as blood sampling appointments, device monitoring, sample tracking, payment orders, data analysis, and more.

## Features

- **Sampling Appointment Management**: Users can schedule blood sampling appointments and view appointment records.
- **Device Monitoring**: Upload device status and consumables information in real-time to monitor device operation.
- **Sample Tracking**: Record sample collection, processing, and storage status, and provide sample detail queries.
- **Payment Orders**: Integrated with WeChat Pay, supporting order creation and handling payment callbacks.
- **Test Item Management**: Manage test item information, supporting create, read, update, and delete operations.
- **Test Result Management**: Upload test results and update sample status.
- **User Management**: Support user login and information updates.
- **Operation Logs**: Record user operation logs for audit and tracking purposes.
- **Data Analysis**: Provide functions such as device usage statistics, test item distribution, and sampling efficiency analysis.
- **Message Push**: Push notifications for test results, device failure warnings, and appointment success through the WeChat Mini Program.

## Module Structure

- **Controller**: Handles HTTP requests and provides RESTful API interfaces.
- **Service**: Business logic layer that processes specific business operations.
- **Mapper**: Data access layer that interacts with the database.
- **Entity**: Entity classes corresponding to database table structures.
- **DTO**: Data Transfer Objects used to encapsulate business data.
- **Util**: Utility classes that provide common methods.
- **Config**: Configuration classes, including WeChat configuration, payment configuration, etc.

## Technology Stack

- Spring Boot
- MyBatis Plus
- MySQL
- Redis
- WeChat Mini Program
- WeChat Pay
- AOP (for operation log recording)

## Installation and Deployment

1. Clone the repository:
   ```bash
   git clone https://gitee.com/vyuufree/blood-sampling-system.git
   ```

2. Import the database schema (please import according to the actual database script).

3. Modify the database connection information, WeChat configuration, payment configuration, etc., in the configuration file `application.yml` or `application.properties`.

4. Build the project:
   ```bash
   mvn clean package
   ```

5. Run the project:
   ```bash
   java -jar blood-sampling-system.jar
   ```

## Usage Instructions

- **Schedule Sampling**: Submit appointment information via the `/bloodReservation/save` interface.
- **Upload Device Status**: Upload device status via the `/device/status/upload` interface.
- **Sample Collection**: Record sample collection information via the `/sample/collect` interface.
- **Create Order**: Create a payment order via the `/order/create` interface.
- **Manage Test Items**: Manage test items via the `/testItem/save` and `/testItem/update` interfaces.
- **Upload Test Results**: Upload test results via the `/test-result/upload` interface.
- **User Login**: Perform user login via the `/userLogin/login` interface.
- **Data Analysis**: Retrieve operational statistics and sample analysis data via the `/analysis/operation` and `/analysis/sample` interfaces.

## Contribution Guide

Code contributions are welcome! Please follow these steps:

1. Fork the repository.
2. Create a new branch.
3. Submit code changes.
4. Submit a Pull Request.

## License

This project is licensed under the MIT License. For details, please refer to the [LICENSE](LICENSE) file.