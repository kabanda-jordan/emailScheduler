# emaildemo

Beginner-friendly Spring Boot project that sends a simple email every 10 seconds through Gmail SMTP.

The project uses Java 17, Maven, Spring Boot 4.0.6, Spring Web, Spring Mail, DevTools, and Spring scheduling.

## Terminal commands

Create the project folder manually:

```powershell
mkdir emaildemo
cd emaildemo
mkdir src\main\java\com\example\emaildemo
mkdir src\main\resources
mkdir src\test\java\com\example\emaildemo
```

Build the project:

```powershell
mvn clean package
```

Run the project:

```powershell
mvn spring-boot:run
```

Stop the project safely:

```text
Press Ctrl+C in the terminal where the app is running.
```

## Configure Gmail SMTP

Open `src/main/resources/application.properties` and replace:

```properties
spring.mail.username=YOUR_GMAIL
spring.mail.password=YOUR_APP_PASSWORD
app.teacher.email=teacher@example.com
```

Use values like:

```properties
spring.mail.username=youraddress@gmail.com
spring.mail.password=abcd efgh ijkl mnop
app.teacher.email=teacher.school@example.com
```

Use a Gmail App Password, not your normal Gmail password.

## Create a Gmail App Password

1. Sign in to your Google Account.
2. Enable 2-Step Verification if it is not already enabled.
3. Open Google Account > Security > App passwords.
4. Create an app password for Mail.
5. Copy the generated 16-character password.
6. Paste it into `spring.mail.password`.

If App passwords is not visible, the account may not have 2-Step Verification enabled, may be managed by an organization, or may use a security setting that blocks app passwords.

## How the scheduler works

`EmaildemoApplication` enables scheduling with `@EnableScheduling`.

`SchedulerService` contains:

```java
@Scheduled(fixedRate = 10000)
```

That means Spring runs the email task every 10 seconds while the application is running.

`EmailService` builds a `SimpleMailMessage` and sends it with `JavaMailSender`.

## Test the email sender

1. Add your Gmail address, Gmail App Password, and teacher email in `application.properties`.
2. Run `mvn spring-boot:run`.
3. Watch the console logs.
4. Check the teacher email inbox and spam folder.
5. Stop the app with `Ctrl+C` when you are finished testing.

The demo skips sending while credentials are still placeholders, so the app can start safely before real credentials are added.

## Run in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Select File > Open.
3. Choose the `emaildemo` folder.
4. Wait for Maven indexing to finish.
5. Confirm the Project SDK is Java 17 or newer.
6. Open `src/main/java/com/example/emaildemo/EmaildemoApplication.java`.
7. Click the green Run button next to the `main` method.

## Common errors and fixes

`Authentication failed`

Use a Gmail App Password. Your normal Gmail password will not work.

`Username and Password not accepted`

Check that `spring.mail.username` is the full Gmail address and that the app password has no extra spaces.

`Could not connect to SMTP host`

Check your internet connection, firewall, antivirus, VPN, or network policy. Gmail SMTP uses host `smtp.gmail.com` and port `587`.

`App passwords option is missing`

Enable 2-Step Verification. If the account is managed by a school or company, the administrator may block app passwords.

`Emails go to spam`

Use a clear subject, avoid sending too many test emails, and check the recipient spam folder.

## Production-safety notes

Do not hard-code real passwords in source code.

For production, provide secrets through environment variables, a secret manager, or deployment configuration. Keep the scheduler interval reasonable so you do not spam recipients or trigger Gmail limits.

## Final project structure

```text
emaildemo/
|-- pom.xml
|-- README.md
|-- mvnw
|-- mvnw.cmd
|-- .mvn/
|   `-- wrapper/
|       `-- maven-wrapper.properties
|-- src/
|   |-- main/
|   |   |-- java/
|   |   |   `-- com/
|   |   |       `-- example/
|   |   |           `-- emaildemo/
|   |   |               |-- EmaildemoApplication.java
|   |   |               |-- EmailService.java
|   |   |               `-- SchedulerService.java
|   |   `-- resources/
|   |       `-- application.properties
|   `-- test/
|       `-- java/
|           `-- com/
|               `-- example/
|                   `-- emaildemo/
|                       `-- EmaildemoApplicationTests.java
```
