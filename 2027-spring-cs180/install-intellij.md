# Installing IntelliJ and Java

In this course we write Java programs in IntelliJ IDEA (IntelliJ for short). IntelliJ is an **IDE**, an integrated development environment: one application for writing, running, and fixing code. This page helps you set it up in five steps, on Windows or a Mac:

1. [Get the free student license](#1-get-the-free-student-license)
2. [Download and install IntelliJ](#2-download-and-install-intellij)
3. [Turn on your license](#3-turn-on-your-license)
4. [Create a project and download Java](#4-create-a-project-and-download-java)
5. [Run a test program](#5-run-a-test-program)

Before you start, check that your computer has Windows 10 or 11, or macOS 26 or 27, with 8 GB of memory and 10 GB of free disk space. JetBrains, the company that makes IntelliJ, [lists these as the minimum](https://www.jetbrains.com/help/idea/installation-guide.html#requirements).

## 1. Get the Free Student License

IntelliJ has a paid version called Ultimate, which is free for students.

1. Go to [jetbrains.com/academy/student-pack](https://www.jetbrains.com/academy/student-pack/) and click **Apply for Student Pack**.
2. Select **I'm a student**.
3. For **Email address**, enter your Bentley email.
4. For **Personal email**, enter a different email and click **Verify**. JetBrains sends a code to that address. Type it into the **Code** box and click **Verify** again.
5. Check **I have read and accept the JetBrains Account Agreement**, then click **Apply for Free Product**.
6. Check your personal email and follow the steps in the message from JetBrains to finish your application.

## 2. Download and Install IntelliJ

1. Log in to the [JetBrains website](https://account.jetbrains.com/) with the Bentley email account you made in step 1.
2. Find the Educational Pack license and click **IntelliJ IDEA Ultimate**.
3. Select your operating system. On a Mac, you also have to pick the version that matches your chip. To see which one you have, open the Apple menu and click **About This Mac**:
   - If the chip is an Apple M1, M2, or any other M, pick **Apple Silicon**.
   - If it says Intel, pick **Intel**.
4. Click **Download**.

Now install the file you downloaded.

### Windows

1. Run the `.exe` file.
2. Accept the license agreement, and leave the installation folder as it is.
3. On the options screen, check the boxes to create a desktop shortcut and to add IntelliJ to the `PATH`.
4. Click **Install** and wait for it to finish.
5. Open IntelliJ from the desktop shortcut or the Start menu.

### Mac

1. Open the `.dmg` file.
2. Drag the IntelliJ IDEA icon into the Applications folder.
3. Open IntelliJ from the Applications folder or Spotlight (`command+space`).

If IntelliJ offers to import settings, skip that screen.

## 3. Turn On Your License

The first time it opens, IntelliJ starts a 30-day free trial. Log in so that it uses your student license instead:

1. Open the **Manage Subscriptions** window. If you have a project open, it is under **Help > Manage Subscriptions**. If you cannot find it yet, finish step 4 and come back.
2. Click **Log in** and use the same JetBrains account.
3. Select your license from the list and click **Activate**. If the list is empty, click **Refresh license list**.

## 4. Create a Project and Download Java

A **project** is the folder where IntelliJ keeps your code. You also need the **JDK** (Java Development Kit), the tools that turn Java code into a running program. IntelliJ can download it for you while it makes the project.

1. Click **New Project**, and choose **Java** if IntelliJ asks what kind.
2. Fill in the settings:

   | Setting               | What to choose                           |
   | --------------------- | ---------------------------------------- |
   | Name                  | `CS180`                                  |
   | Create Git repository | **Unchecked**                            |
   | Build system          | IntelliJ                                 |
   | JDK                   | **Download JDK**, then see the next step |
   | Add sample code       | **Unchecked**                            |

3. In the **Download JDK** window, set the version to **27** and the vendor to **Oracle OpenJDK**, then click **Download**. The full version number may be longer, such as 27.0.1; anything that starts with 27 is correct.
4. Click **Create**.

You should see the `CS180` project on the left, with a folder inside it called `src`. That folder is where your Java files go. The JDK may take a few minutes to download, and a progress bar at the bottom of the window shows how far along it is.

## 5. Run a Test Program

1. Right click the `src` folder (`control+click` on a Mac) and click **New > Java Class**.
2. Type `Test` and press Enter. IntelliJ creates a file called `Test.java` and opens it.
3. Replace everything in the file with this code:

   ```java
   public class Test {
       static void main(String[] args) {
           System.out.println("Hello World!");
       }
   }
   ```

4. At the top of the window, check that the menu beside the green arrow says **Current File**.
5. Click the green arrow.

A panel opens at the bottom of the window. If it shows `Hello World!`, then everything is installed and you are ready for class. Nice job!

## Troubleshooting

- **The JetBrains email never arrives.** Check your spam folder, and check that you typed the address correctly.
- **The Mac says IntelliJ cannot be opened, or is not supported on this Mac.** You probably have the version for the other chip. Go back to step 2 and download the other one.
- **"Project JDK is not defined," or the code is covered in red.** The JDK is missing or still downloading. Wait for the progress bar to finish. If that does not help, go to **File > Project Structure > Project** and pick 27 in the **SDK** menu.
- **There is no "Java Class" in the New menu.** You probably clicked on a different folder. Right click `src`.
- **An error mentions the class name.** The name after `public class` has to match the file name, including the capital letter: `Test` goes in `Test.java`.

If you are still stuck, email me, go to the [CIS Sandbox](https://cissandbox.bentley.edu/sandbox/), or ask an AI.
