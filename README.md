# Java Path Escaping Demo (JavaBasics_Task_123_V0.1)

## 📖 Description
A simple educational project illustrating how to handle backslashes in Java strings. Backslashes are special characters used for escaping, so to print a literal backslash, it must be escaped with another backslash.

## 📋 Requirements Compliance
- **Task**: Print the path `C:\Program Files\Java` to the console.
- **Mechanism**: Use escape sequence `\\` to represent a single backslash.
- **Structure**: Minimalist approach as per task complexity.
## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
In Java, the backslash `\` is an escape character. To include a literal backslash in a string literal, you must write `\\`. Failure to do so with certain characters results in a compilation error (e.g., `\P` is not a valid escape sequence).

## 📋 Expected result
```text
javaPath - C:\Program Files\Java
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {
        String javaPath = "C:\\Program Files\\Java";
        System.out.println(javaPath);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
