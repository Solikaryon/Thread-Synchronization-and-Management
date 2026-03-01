# Thread Synchronization and Management

## Author
Luis Fernando Monjaraz Briseño

## Description
This practice demonstrates advanced thread synchronization techniques in Java through two main implementations:

### thread_join_synchronization.java
Demonstrates the use of `Thread.join()` to synchronize thread execution:
- Creates multiple threads representing different applications (Chrome, Word, Antivirus, Notepad, Explorer)
- Uses `join()` to ensure sequential execution
- Simulates process completion with proper synchronization

### process_thread_execution.java
Demonstrates thread scheduling and control methods:
- Implements multiple simulated system processes
- Uses `Thread.yield()` to voluntarily relinquish CPU time
- Uses `Thread.sleep()` to pause thread execution
- Shows different process priorities
- Tracks process state through multiple execution cycles

## Key Concepts
- **join()**: Wait for a thread to complete before continuing
- **yield()**: Hint to the scheduler to switch to another thread
- **sleep()**: Force a thread to pause for a specified duration
- **Synchronization**: Coordination between multiple threads
- **Priority Management**: Setting thread priorities

## Features
- Clear visualization of thread execution order
- Demonstration of different synchronization primitives
- Process lifecycle management
- Real-time console output for monitoring threads

## How to Compile and Run
```bash
javac thread_join_synchronization.java
java thread_join_synchronization

javac process_thread_execution.java
java process_thread_execution
```

## Requirements
- Java 8 or higher
- JVM (Java Virtual Machine)

## License
Educational project
