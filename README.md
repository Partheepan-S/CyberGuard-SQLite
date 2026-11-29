# CyberGuard – Security Alert Management System

## Project Overview
CyberGuard is an Android-based Security Alert Management System developed to manage cybersecurity alerts efficiently.

This application allows users to create, view, update, and delete security alerts using SQLite database storage.

## Technologies Used
- Java
- XML
- SQLite Database
- RecyclerView
- Android Studio

## Main Features
- Add new security alerts
- View all security alerts
- Update existing security alerts
- Delete selected security alerts
- Automatic Alert ID generation
- SQLite database storage
- Data persistence

## CRUD Operations

| Operation | Description |
|---|---|
| Create | Add new security alerts |
| Read | View stored security alerts |
| Update | Modify existing alerts |
| Delete | Remove selected alerts |

## Database Structure

The application uses an SQLite database named `MiniSOC.db`.

The `SecurityAlerts` table contains:

- Alert ID
- Alert Name
- Source IP
- Alert Type
- Severity

## Application Screens
1. Dashboard
2. Add Security Alert
3. Manage Security Alerts
4. Update Security Alert

## Previous Version
An earlier implementation used ArrayList for temporary data storage. This version uses SQLite to provide persistent data storage.

## Developer
Developed as an Android application project using Java and SQLite.
