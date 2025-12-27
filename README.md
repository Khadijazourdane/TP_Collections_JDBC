TP_Collections_JDBC
===================

Quick instructions to compile and run the examples.

Prerequisites:
- JDK 8+ installed and `javac`/`java` on PATH
- JDBC driver JAR for your DB (e.g. MySQL Connector/J) on the classpath
- Configure DB connection in `src/tp/dao/ConnexionBD.java` (URL, USER, PASS)


Using Maven (recommended):

1. Install Maven (see instructions above).
2. From the project root run (set DB env vars first):

```powershell
$env:TP_DB_URL = "jdbc:mysql://localhost:3306/tp_collections_jdbc"
$env:TP_DB_USER = "root"
$env:TP_DB_PASS = "your_password"
mvn compile
# Run the console app (default main is tp.app.AppEtudiants)
mvn exec:java
# Or run a specific main class
mvn -Dexec.mainClass=tp.app.TestDao exec:java
```

Maven will download the MySQL driver automatically (defined in `pom.xml`).

Manual compile/run (without Maven):

```
javac -cp ".;C:\path\to\mysql-connector-java.jar" -d out src\tp\model\*.java src\tp\dao\*.java src\tp\app\*.java
java -cp "out;C:\path\to\mysql-connector-java.jar" tp.app.TestDao
```

Adjust classpath separator `;` on Windows and `:` on Unix-like systems.
