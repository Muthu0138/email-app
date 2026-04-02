# Email Administration Application

A Java-based console application designed for IT Support Administrators to automate the account creation process for new hires. This tool handles email generation, department assignment, and security credentialing.

## ⚙️ Key Features

* **Email Generation:** Automatically creates emails using the `firstname.lastname@department.company.com` syntax.
* **Department Selection:** Interactive prompts to assign employees to Sales, Development, or Accounting.
* **Security:** Generates a secure, random string for initial passwords.
* **Account Management:** * Change password functionality.
    * Set and update mailbox capacity.
    * Define an alternate recovery email address.
* **Data Retrieval:** "Get" methods to display employee name, generated email, and mailbox capacity.

---

## 🚀 Getting Started

### Prerequisites
* Java Development Kit (JDK) 8 or higher.
* An IDE (IntelliJ IDEA, Eclipse, or VS Code) or a terminal.

### Installation & Execution
1.  **Clone the repository:**
    ```bash
    git clone https://github.com/muthu0138/email-app.git
    ```
2.  **Navigate to the project directory:**
    ```bash
    cd email-app
    ```
3.  **Compile the application:**
    ```bash
    javac email.java
    ```
4.  **Run the application:**
    ```bash
    java email
    ```

---
