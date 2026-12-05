# JVM Basics

## JDK, JRE and JVM

**JVM (Java Virtual Machine)** is the program that runs Java bytecode. It loads `.class` files, checks them, and executes them on the real machine. Every operating system has its own JVM.

**JRE (Java Runtime Environment)** is the JVM plus the standard Java class libraries (such as `java.lang` and `java.util`). It is what you need to *run* Java programs.

**JDK (Java Development Kit)** is the JRE plus the developer tools, such as `javac` (the compiler), `jar` and `javadoc`. It is what you need to *write and compile* Java programs.

```
JDK       JRE           JVM
tools   libraries   runs bytecode
```

## What is Bytecode?

Bytecode is the output of the Java compiler (`javac`). It is stored in `.class` files. It is not machine code for any specific CPU, and it is not readable source code. It is a compact set of instructions in a platform-neutral format, designed to be understood by the JVM.

## Write Once, Run Anywhere

```
HelloWorld.java --javac--> HelloWorld.class (bytecode) --JVM--> runs on Windows / macOS / Linux
```

A Java program is compiled once into bytecode. That same `.class` file can run on any computer that has a JVM, because each JVM translates the bytecode into the native instructions of its own machine.

The programmer does not rewrite or recompile the code for each operating system. The bytecode is platform-independent, while the JVM is platform-specific, and this is what makes "write once, run anywhere" work.