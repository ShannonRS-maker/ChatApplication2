# QuickChat Messaging Application (PROG5121 POE)

## Continuous Integration Status
[![Java CI with Maven (TestJava Execution)](https://github.com/ShannonRS-maker/ChatApplication2/actions/workflows/TestJava.yml/badge.svg)](https://github.com/ShannonRS-maker/ChatApplication2/actions)

## Student Information
* Student Name:** Shannon September
* Student Number:** ST10485361
* Module Code:** PROG5121
* Assignment Name:** Portfolio of Evidence (POE) - Part 3 (Final Submission)

---

## Project Overview
ChatApplication2 is a robust Java console-based application designed to manage secure user registration, multi-factor login authentication, message creation, and session storage. It incorporates strict credential verification rules, recipient pattern formatting, character count limits, automated unique ID assignment, dynamic hashing, local structured JSON storage, parallel array tracking, and data-processing analytics.

---

## Features Implemented

### Part 1: User Registration & Multi-Factor Login
* Secure Username Rules:** Ensures usernames contain an underscore (`_`) and are no longer than 5 characters.
* Complex Password Validation:** Enforces minimum 8-character length, at least one uppercase letter, one lowercase letter, one number, and one special symbol.
* Login Authentication:** Restricts console operations; users cannot enter the core messaging hub without entering matched credentials.

### Part 2: QuickChat Messaging Hub
* Message Quota Initialization:** Prompts the user to define their message limit upon session entry.
* Continuous Menu Loop:** Keeps the application running via a continuous `while` loop until the exit sentinel option `3` is selected.
* Recipient Cellphone Verification:** Validates that recipient numbers include international codes (`+` or `00`) and handles dynamic layout limitations.
* Character Length Limit Counter:** Enforces a 250-character ceiling, providing dynamic feedback on character excesses.
* Dynamic Hashing:** Compiles a secure capitalised Hash matching the pattern `[MessageID_Prefix]:[SequenceNo]:[FirstWordLastWord]`.
* JSON File Storage:** Serialises and stores unsent draft messages locally into a standard `messages.json` file.
* Detail Display Window:** Leverages standard Java Swing Graphical User Interfaces (`JOptionPane`) to print sent message reports.

### Part 3: Advanced Storage, Searches & Telemetry
* **Dynamic Database Loading:** Instantly loads previous messages from the `messages.json` local database at startup before menus load.
* **Parallel List Tracking:** Stores dynamic runtime attributes (ID, Hash, Recipient, Message, and Flag) in index-aligned parallel lists to prevent index mismatches.
* **Longest Message Search:** Scans stored messages to identify and display the longest drafted message.
* **ID Search Utility:** Retrieves corresponding recipient phone numbers and message content based on a searched Message ID.
* **Recipient Search Utility:** Compiles and displays all messages associated with a targeted recipient.
* **Secure Deletion:** Locates messages using their unique Hash and removes them synchronously across all parallel structures.
* **Message Analytics Dashboard:** Analyzes parallel lists on demand to calculate active message counts and average character lengths.

---

## File Architecture & Class Mapping

```text
├── .github/
│   └── workflows/
│       └── TestJava.yml        <-- GitHub Actions Automation script
├── src/
│   ├── login/
│   │   └── LoginAuthenticator.java
│   ├── registration/
│   │   └── UserRegistration.java
│   │   └── Message.java        <-- Message processing and formatting blueprint
│   │   └── ChatManager.java    <-- Core controller loop
│   └── chatapplication/
│       └── ChatApplication.java <-- Entry point driver launcher
└── test/
    └── test/
        └── MessageTest.java     <-- Comprehensive JUnit Suite

