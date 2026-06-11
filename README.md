# QuickChat Messaging Application (PROG5121 POE)

 Continuous Integration Status
[![Java CI with Maven (TestJava Execution)](https://github.com/ShannonRS-maker]/ChatApplication2/actions/workflows/TestJava.yml/badge.svg)](https://github.com/ShannonRS-maker/ChatApplication2/actions)


Student Information
* Student Name:Shannon September
* Student Number:ST10485361
* Module Code:PROG5121
* Assignment Name:Portfolio of Evidence (POE) - Part 2

---

Project Overview
ChatApplication2 is a Java console-based application designed to manage secure user registration, multi-factor login authentication, and message captures. It incorporates strict credential verification rules, recipient pattern formatting, character count limits, automated unique ID assignment, dynamic hashing, and local structured JSON database storage.

---

Features Implemented

 Part 1: User Registration & Multi-Factor Login
* Secure Username Rules:** Ensures usernames contain an underscore (`_`) and are no longer than 5 characters.
* Complex Password Validation:** Enforces minimum 8-character length, at least one uppercase letter, one lowercase letter, one number, and one special symbol.
* Login Authentication:** Restricts console operations; users cannot enter the core messaging hub without entering matched credentials.

Part 2: QuickChat Messaging Hub
* Message Quota Initialization:** Prompts the user to define their message limit upon session entry.
* Continuous Menu Loop:** Keeps the application running via a continuous `while` loop until the exit sentinel option `3` is selected.
* Recipient Cellphone Verification:** Validates that recipient numbers include international codes (`+` or `00`) and handle dynamic layout limitations.
* Character Length Limit Counter:** Enforces a 250-character ceiling, providing dynamic feedback on character excesses.
* Dynamic Hashing:** Compiles a secure capitalised Hash matching the pattern `[MessageID_Prefix]:[SequenceNo]:[FirstWordLastWord]`.
* JSON File Storage:** Serialises and stores unsent draft messages locally into a standard `messages.json` file.
* Detail Display Window:** Leverages standard Java Swing Graphical User Interfaces (`JOptionPane`) to print sent message reports.

---

File Architecture & Class Mapping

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
