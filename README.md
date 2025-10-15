# 🧾 Log Analyzer

## 🧩 Description

A simple **Java console application** that reads a log file (`app.log`) and displays a **summary of log messages**.  
It counts how many lines contain the words **`ERROR`**, **`WARNING`**, and **`INFO`**.  
This project demonstrates the use of **FileReader**, **BufferedReader**, **Exception Handling**, and **file I/O** in Java.

---

## 💡 Concepts Used

- `FileReader` and `BufferedReader` for reading files line by line
- `FileWriter` and `BufferedWriter` for writing summaries
- `File.separator` for cross-platform file paths
- `FileNotFoundException` and `IOException` for error handling
- `try-with-resources` for automatic resource management
- String manipulation and keyword filtering

---

## ⚙️ Features

✅ Reads and processes any log file (`app.log`)  
✅ Counts the number of **ERROR**, **WARNING**, and **INFO** lines accurately  
✅ Ignores auto-appended timestamped INFO lines if present  
✅ Displays results clearly in the console  
✅ Appends a **summary** to `log_summary.txt` in a neat table format  
✅ Handles missing or corrupt files gracefully  
✅ Compatible across Windows, macOS, and Linux

---


## 🧑‍💻 Developed By

**Name:** Sajid Hussain  
**Project:** 🧾 Log Analyzer  
**Language:** ☕ Java  
**Date:** 15 October 2025