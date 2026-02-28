
# 🗜️ Java File Packer & Unpacker

## 📝 Overview

A console-based Core Java application that merges multiple files from a directory into a single encrypted archive and restores them using stored metadata and decryption logic.

## 🚀 Features

* Packs multiple files into one archive
* Preserves file name and size (metadata)
* XOR-based encryption & decryption
* Byte-level file processing

## 🛠️ Tech Stack

* Java (Core Java)
* FileInputStream / FileOutputStream
* Console (CUI)

## ▶ How to Run

```
javac src/Packer.java
javac src/Unpacker.java

java -cp src Packer
java -cp src Unpacker
```
