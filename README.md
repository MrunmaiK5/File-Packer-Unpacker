# 🗜️ Java Systems: File Packer & Unpacker

### 📝 Overview
A Core Java system utility for secure file aggregation and restoration. It handles byte-level processing to merge multiple files into a single encrypted archive while maintaining metadata integrity.

### 🚀 Technical Features
* **System Aggregation:** Consolidates directory files into a unified archive.
* **Data Integrity:** Preserves file names and sizes via internal metadata tracking.
* **Security Integration:** Implements XOR-based encryption/decryption.
* **Stream Processing:** Uses `FileInputStream` and `FileOutputStream` for efficient byte-level I/O management.

### 🛠️ Tech Stack
* **Language:** Java (JDK 8+)
* **Core API:** `java.io` (Advanced Stream Handling)
* **Interface:** Console (CUI)

### ▶️ How to Run
```bash
# Compile
javac src/*.java

# Run System
java -cp src Packer
java -cp src Unpacker
