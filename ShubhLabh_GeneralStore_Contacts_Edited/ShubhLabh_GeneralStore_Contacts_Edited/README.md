# SHUBH LABH General Store ERP — Spring Boot + Maven + MySQL

This project converts the uploaded SHUBH LABH General Store ERP v2.0 browser app into a Spring Boot application backed by MySQL. The existing dashboard and modules are retained; the browser's localStorage persistence is replaced with a central MySQL-backed API.

## Included modules from the supplied HTML
Dashboard and 7-day sales graph; POS billing with GST estimate and printable receipt; products and stock; barcode/SKU text labels; customers and Khata; suppliers; purchases; GST and expenses; expiry alerts; home delivery; cash/UPI/card summary and manual reconciliation; employees; WhatsApp order register; stores; reports; CSV export; JSON backup/restore; settings.

## Requirements
- JDK 17+
- Maven 3.9+ (or Eclipse with Maven integration)
- MySQL 8+

## 1. Create database and application user in MySQL Workbench
Connect as an administrator and run this SQL (change the password to your own strong password):
```sql
CREATE DATABASE IF NOT EXISTS shubh_labh_erp;
CREATE USER IF NOT EXISTS 'shubhlabh'@'localhost' IDENTIFIED BY 'change_this_app_password';
ALTER USER 'shubhlabh'@'localhost' IDENTIFIED BY 'change_this_app_password';
GRANT ALL PRIVILEGES ON shubh_labh_erp.* TO 'shubhlabh'@'localhost';
FLUSH PRIVILEGES;
```
If MySQL and Spring Boot run on different machines/containers, create a suitable host-scoped database user and configure the network/firewall securely. Do not expose MySQL port publicly.

## 2. Configure database
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shubh_labh_erp?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=shubhlabh
spring.datasource.password=YOUR_PASSWORD
```
Alternatively set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` environment variables.

## 3. Run in Eclipse
1. File → Import → Maven → Existing Maven Projects.
2. Select the extracted project folder containing `pom.xml`.
3. Wait for dependencies to download.
4. Open `ShubhLabhErpApplication.java` → Run As → Java Application.
5. Open `http://localhost:8080`.

## 4. Run from terminal
```bash
mvn spring-boot:run
```

## How data is stored
The existing UI sends its complete application state as JSON to `/api/state`. Spring Boot stores this JSON in the MySQL `app_state` table. The UI still provides JSON backup/restore and CSV exports. This is a first migration step that preserves the supplied UI's business workflows and makes data central to the server.

## Important limitations
- This starter stores the ERP state as one JSON document in MySQL, rather than normalized tables for each business entity. It is suitable as a migration prototype; for multi-user concurrent billing, stock locking, audit trails and robust reporting, split modules into normalized tables and add transactions.
- There is no login, user/role permission system, CSRF protection or audit log. Do not expose this app publicly or use it for real customer financial data until authentication, authorization, backups and security hardening are implemented.
- The source UI's GST calculations are management estimates, not a certified GST return or complete statutory invoicing solution.
- WhatsApp order register is manual and does not send WhatsApp messages. Barcode labels print SKU text, not encoded barcode graphics.
- Test database credentials and app behavior in your own environment before live shop use.


## Contacts Directory update
- Added a Contacts Directory module alongside the existing Employees module.
- Stores name, phone, email, contact type, company, address and notes in the existing MySQL-backed application-state JSON.
- Includes search, CSV export, click-to-call, WhatsApp link and delete actions.
- Existing employee records and employee screens are retained.
