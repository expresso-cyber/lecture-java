# Java Multithreading Complete Study Guide (`src/Threads`)

A structured, beginner-friendly yet technically accurate guide covering every concept represented in the `Threads` folder (`notes.txt`, `ThreadDemoUsingExtendsThreadClass.java`, `ThreadDemoUsingRunnableInterface.java`, `ThreadDemoUsingLambda.java`, and `ThreadUsingJoin.java`).

> **Note:** Because the individual raw file contents inside the GitHub folder could not be retrieved directly, each section below uses clean, idiomatic Java examples mapped directly to the filenames in your folder.

---

<a id="top"></a>
## Table of Contents

1. [Core Foundations (`notes.txt`)](#1-core-foundations-notestxt)
2. [Extending the `Thread` Class (`ThreadDemoUsingExtendsThreadClass.java`)](#2-extending-the-thread-class-threaddemousingextendsthreadclassjava)
3. [Implementing the `Runnable` Interface (`ThreadDemoUsingRunnableInterface.java`)](#3-implementing-the-runnable-interface-threaddemousingrunnableinterfacejava)
4. [Using Lambda Expressions (`ThreadDemoUsingLambda.java`)](#4-using-lambda-expressions-threaddemousinglambdajava)
5. [Coordinating Threads with `join()` (`ThreadUsingJoin.java`)](#5-coordinating-threads-with-join-threadusingjoinjava)
6. [Comparison Table & Key Rules](#6-comparison-table--key-rules)

---

## 1. Core Foundations (`notes.txt`)

### Professional Definition
* **Process:** An independent, self-contained execution environment with its own dedicated memory space, system resources, and at least one thread of execution.
* **Thread:** The smallest unit of execution scheduled by the operating system or Java Virtual Machine (JVM) within a process. Multiple threads inside the same process share heap memory and resources while maintaining their own separate call stacks and program counters.
* **Multithreading:** A concurrent programming model in which multiple threads execute independently within a single process to maximize CPU utilization and keep applications responsive.

### In Simple Words
Think of a **process** as an entire running application (like your web browser or a Java program). Think of a **thread** as a single worker inside that application doing one job at a time. **Multithreading** simply means hiring multiple workers inside the same app so different tasks—like downloading a file, playing audio, and responding to mouse clicks—can happen at the same time without freezing the screen.

### Story Analogy: The Restaurant Kitchen
Imagine a busy restaurant (**the Process**). The building, stove, fridge, and ingredients are shared resources (**Heap Memory**).
* **Single-Threaded Kitchen:** There is only **one chef** (`main` thread). If a customer orders a complex roast that takes 45 minutes, the chef stands by the oven waiting, and nobody else gets a salad or a glass of water until the roast finishes.
* **Multithreaded Kitchen:** The restaurant hires **three chefs** (multiple threads). Chef A puts the roast in the oven, Chef B chops vegetables for salads, and Chef C plates desserts—all sharing the same kitchen tools simultaneously. Orders finish much faster because nobody is blocked waiting on unrelated tasks.

### Essential Concepts Covered in `notes.txt`

#### A. The `main` Thread
Every Java program starts with one built-in thread created automatically by the JVM called the **`main` thread**. It begins executing inside `public static void main(String[] args)`. Any new threads you create are spawned from this `main` thread (or from other child threads).

#### B. `start()` vs. `run()` (Crucial Rule!)
* **`thread.start()`:** Requests the JVM to allocate a **new call stack** and schedule a brand-new thread of execution. Once the OS/JVM schedules it, the new thread automatically calls `run()`.
* **`thread.run()`:** Calling `run()` directly does **not** create a new thread. It behaves like an ordinary method call and runs synchronously on the current (`main`) thread.

#### C. `Thread.sleep(long millis)`
Pauses the currently executing thread for a specified number of milliseconds, allowing other threads a chance to use the CPU. Because another thread might interrupt a sleeping thread, `Thread.sleep()` throws a checked exception (`InterruptedException`) that must be handled with `try-catch` or declared with `throws`.

#### D. Java Thread Lifecycle States
1. **NEW:** A `Thread` object is created (`new Thread(...)`), but `start()` has not been called yet.
2. **RUNNABLE:** `start()` has been called. The thread is either actively running on a CPU core or waiting in the scheduler queue for CPU time.
3. **BLOCKED / WAITING / TIMED_WAITING:** The thread is temporarily inactive—waiting for a lock, waiting for another thread via `join()`, or pausing via `sleep()`.
4. **TERMINATED:** The `run()` method has finished executing (or exited due to an uncaught exception). A terminated thread cannot be restarted.

[↑ Back to Table of Contents](#top)

---

## 2. Extending the `Thread` Class (`ThreadDemoUsingExtendsThreadClass.java`)

### Professional Definition
Subclassing `java.lang.Thread` is an inheritance-based approach to thread creation in which a custom class inherits directly from `Thread`, overrides the `public void run()` method to encapsulate the concurrent task logic, and invokes the inherited `start()` method to initiate execution on a separate call stack.

### In Simple Words
You create a new class and say, *"This class **is a** `Thread`."* You put the work you want done inside a `run()` method, create an object of your class in `main()`, and call `.start()` to launch it.

### Story Analogy: Hiring a Dedicated Specialist
Suppose you own a delivery company and hire a driver whose **only** identity and job is being a driver (`class Driver extends Thread`). Because Java only allows a class to extend **one** parent class (single inheritance), that driver cannot officially be classified as anything else (like `PartTimeStudent` or `Mechanic`). It is quick and straightforward to set up, but rigid if you need flexibility later.

### Code Example

```java
package Threads;

class NumberPrinterThread extends Thread {
    private final String workerName;

    public NumberPrinterThread(String workerName) {
        this.workerName = workerName;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(workerName + " -> Count: " + i);
            try {
                Thread.sleep(400); // Pause 400ms to simulate work
            } catch (InterruptedException e) {
                System.out.println(workerName + " was interrupted.");
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class ThreadDemoUsingExtendsThreadClass {
    public static void main(String[] args) {
        NumberPrinterThread t1 = new NumberPrinterThread("Thread-Alpha");
        NumberPrinterThread t2 = new NumberPrinterThread("Thread-Beta");

        // Always call start(), never run(), to launch concurrent threads
        t1.start();
        t2.start();

        System.out.println("Main thread has launched both workers!");
    }
}
```

### How It Works
1. `NumberPrinterThread` extends `Thread` and overrides `run()`.
2. `t1.start()` and `t2.start()` spawn two independent threads.
3. Output lines from `Thread-Alpha`, `Thread-Beta`, and `Main` interleave unpredictably because the OS thread scheduler decides which thread runs at each millisecond.

[↑ Back to Table of Contents](#top)

---

## 3. Implementing the `Runnable` Interface (`ThreadDemoUsingRunnableInterface.java`)

### Professional Definition
Implementing `java.lang.Runnable` is a composition-based concurrency pattern that decouples the unit of work (`Runnable.run()`) from the execution mechanism (`Thread`). An instance of the `Runnable` implementation is passed as a target argument to a `Thread` constructor, preserving the class's ability to extend another superclass.

### In Simple Words
Instead of making your class *be* a thread, you make your class **define a job** (`implements Runnable`). Then you hand that job description to a `Thread` worker to execute. This is the preferred object-oriented design in Java because your class is still free to `extend` another class.

### Story Analogy: A Printed Recipe Card
Think of `Runnable` as a **recipe card** written on paper, and `Thread` as the **chef**.
* The recipe card doesn't cook by itself—it just lists the instructions (`run()`).
* You can hand that recipe card to **one chef** (`new Thread(recipe)`) or hand copies of the same recipe to **five chefs** at once.
* Meanwhile, the recipe book can still belong to another category (e.g., `class PastryRecipe extends Dessert implements Runnable`).

### Code Example

```java
package Threads;

class DownloadTask implements Runnable {
    private final String fileName;

    public DownloadTask(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void run() {
        for (int progress = 20; progress <= 100; progress += 20) {
            System.out.println("Downloading " + fileName + ": " + progress + "%");
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("Download interrupted: " + fileName);
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Completed: " + fileName);
    }
}

public class ThreadDemoUsingRunnableInterface {
    public static void main(String[] args) {
        // 1. Create the task objects (the "jobs")
        Runnable task1 = new DownloadTask("video_lecture.mp4");
        Runnable task2 = new DownloadTask("notes_archive.zip");

        // 2. Wrap each task inside a Thread object (the "workers")
        Thread worker1 = new Thread(task1);
        Thread worker2 = new Thread(task2);

        // 3. Start the threads
        worker1.start();
        worker2.start();
    }
}
```

### Why Developers Prefer `Runnable` Over `extends Thread`
1. **No Single-Inheritance Lock-In:** Your task class can still extend another parent class.
2. **Clean Separation of Concerns:** Task logic (`Runnable`) stays separate from thread management (`Thread`).
3. **Reusability:** The same `Runnable` task instance can be shared across multiple `Thread` objects or submitted to modern `ExecutorService` thread pools.

[↑ Back to Table of Contents](#top)

---

## 4. Using Lambda Expressions (`ThreadDemoUsingLambda.java`)

### Professional Definition
Because `java.lang.Runnable` is a `@FunctionalInterface` containing a single abstract method (`void run()`), Java 8+ allows its implementation to be expressed concisely as a **lambda expression** (`() -> { ... }`), eliminating the boilerplate of declaring a separate named or anonymous inner class.

### In Simple Words
When you have a quick, one-time background task, creating a whole new `.java` class just to implement `Runnable` feels like overkill. A **lambda expression** lets you write the task instructions directly inside `new Thread(() -> { ... })` in just a few clean lines.

### Story Analogy: A Sticky-Note Instruction
Instead of printing a formal laminated manual (`class DownloadTask implements Runnable`) for a tiny task, you jot a quick note on a sticky note—*"Check email every 5 seconds"*—and hand it straight to a worker (`new Thread(() -> ...)`). Same worker, same rules, zero paperwork.

### Code Example

```java
package Threads;

public class ThreadDemoUsingLambda {
    public static void main(String[] args) {
        // Passing a Runnable lambda directly into the Thread constructor
        Thread emailChecker = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("[Email Thread] Checking inbox... attempt " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread backupWorker = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("[Backup Thread] Saving snapshot... step " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        emailChecker.start();
        backupWorker.start();
    }
}
```

### How It Works
* `() -> { ... }` matches the exact signature of `Runnable.run()`: takes **zero parameters** `()` and returns **`void`**.
* Under the hood, the JVM still creates a `Runnable` implementation and passes it to `Thread`, just like in `ThreadDemoUsingRunnableInterface.java`, with far less boilerplate code.

[↑ Back to Table of Contents](#top)

---

## 5. Coordinating Threads with `join()` (`ThreadUsingJoin.java`)

### Professional Definition
`Thread.join()` is a synchronization mechanism that causes the **calling thread** to enter a `WAITING` (or `TIMED_WAITING`, when called as `join(long millis)`) state until the target thread on which `join()` was invoked completes execution and reaches the `TERMINATED` state.

### In Simple Words
Normally, the `main` thread launches child threads and immediately keeps running without waiting for them. Calling `workerThread.join()` tells the `main` thread: **"Pause right here and wait until `workerThread` completely finishes its job before moving to the next line."**

### Story Analogy: The Relay Race & Group Road Trip
Imagine three friends packing bags for a road trip while you sit in the driver's seat (`main` thread):
* **Without `join()`:** You shout *"Start packing!"* (`t1.start()`, `t2.start()`), immediately put the car in drive, and speed away while your friends are still grabbing their suitcases!
* **With `join()`:** You call `friend1.join()` and `friend2.join()`. You wait patiently in the driveway until **both** friends finish packing and get into the car, and **only then** do you drive off (`System.out.println("All bags loaded—starting trip!")`).

### Code Example

```java
package Threads;

public class ThreadUsingJoin {
    public static void main(String[] args) {
        Thread dataLoader = new Thread(() -> {
            System.out.println("Step 1: Loading user profile from database...");
            try {
                Thread.sleep(1500); // Simulate 1.5s database fetch
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Step 2: User profile loaded!");
        });

        Thread permissionsLoader = new Thread(() -> {
            System.out.println("Step 1: Verifying security permissions...");
            try {
                Thread.sleep(1000); // Simulate 1.0s permission check
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Step 2: Permissions verified!");
        });

        // Start both background tasks concurrently
        dataLoader.start();
        permissionsLoader.start();

        try {
            // Main thread waits here until BOTH threads finish
            dataLoader.join();
            permissionsLoader.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted while waiting.");
            Thread.currentThread().interrupt();
        }

        // Guaranteed to run ONLY AFTER both dataLoader and permissionsLoader finish
        System.out.println("Step 3: Dashboard ready! Rendering screen for user.");
    }
}
```

### Common Mistake to Avoid with `join()`
* **Wrong Order (Sequential Execution):**
  ```java
  t1.start();
  t1.join(); // Main waits for t1 to finish BEFORE t2 even starts!
  t2.start();
  t2.join();
  ```
* **Right Order (Concurrent Execution + Synchronization):**
  ```java
  t1.start(); // Start t1
  t2.start(); // Start t2 immediately so both run in parallel
  t1.join();  // Now wait for t1
  t2.join();  // Now wait for t2
  ```

[↑ Back to Table of Contents](#top)

---

## 6. Comparison Table & Key Rules

### Comparing the Three Thread Creation Approaches

| Feature | `extends Thread` | `implements Runnable` | Lambda Expression (`() -> {}`) |
| :--- | :--- | :--- | :--- |
| **Repo File** | `ThreadDemoUsingExtendsThreadClass.java` | `ThreadDemoUsingRunnableInterface.java` | `ThreadDemoUsingLambda.java` |
| **Mechanism** | Class inheritance | Interface composition | Functional interface shorthand (Java 8+) |
| **Can extend another class?** | **No** (Java supports single inheritance only) | **Yes** | **Yes** |
| **Code Verbosity** | Moderate | Moderate | **Lowest** (ideal for short tasks) |
| **Reusability** | Tightly coupled to one `Thread` | High (reusable across threads & thread pools) | Best for inline, single-use tasks |
| **Best Use Case** | Simple demos or customizing `Thread` behavior | Production classes with complex state/logic | Quick, lightweight background tasks |

### Golden Rules Checklist
* **Call `start()`, never `run()`:** Calling `run()` directly runs everything on the current thread instead of creating a new thread.
* **Threads cannot be restarted:** Calling `start()` twice on the same `Thread` instance throws `IllegalThreadStateException`.
* **Execution order is non-deterministic:** Unless coordinated with `join()` or synchronization tools, the OS scheduler controls which thread runs first.
* **Handle `InterruptedException`:** Methods like `Thread.sleep()` and `thread.join()` require handling or declaring `InterruptedException`.

[↑ Back to Table of Contents](#top)
