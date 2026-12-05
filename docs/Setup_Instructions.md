# Setup Instructions

## JDK Version Used
- **Java version:** 17.0.17
- **Installed at:** `/Library/Java/JavaVirtualMachines/jdk-17.jdk`
- **command used for checking:**  `java -version` and `javac -version` in terminal.

## Hello World Program

File: `src/com/airtribe/learntrack/ui/HelloWorld.java`

```java
package com.airtribe.learntrack.ui;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World");
    }
}
```
![img_1.png](img_1.png)

### Running it from the terminal
From the project root:

```
javac -d out src/com/airtribe/learntrack/ui/HelloWorld.java
java -cp out com.airtribe.learntrack.ui.HelloWorld
```

- `javac` compiles the `.java` source into bytecode (`.class`).
- `-d out` puts the compiled files in the `out` folder.
- `-cp out` tells the JVM where to find the compiled classes.
- Expected output: `Hello, World`

![img_2.png](img_2.png)

## How It Works
The JVM loads `HelloWorld.class` and looks for `public static void main(String[] args)`.
- `public` lets the JVM call it from outside my code.
- `static` lets it run without creating an object.
- `void` means it returns nothing.
- `String[] args` holds command-line arguments.

Inside, `System.out.println` calls the `println` method of the `PrintStream` stored in the static field `System.out`, which prints the text and a new line.