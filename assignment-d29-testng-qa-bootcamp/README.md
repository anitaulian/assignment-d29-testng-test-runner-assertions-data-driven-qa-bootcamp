Dear Mentor,

Berikut hasil Assignment Day 29 - TestNG Test Runner, Assertions, Data-Driven Testing.

### **1. Test Grouping & testng.xml**
* Cek code disini : src>test>java>tests>ProductFeatureTest & src>test>java>resources>suites>testng.xml
* Run Terminal (Windows) : ./gradlew clean test -Psuite="testng.xml"
* Run Terminal (macOS/Linux) : ./gradlew clean test -Psuite=testng.xml
* Cek Hasil Test (Reports) disini : build>reports>tests>test>index.html 

### **2. Hard & Soft Assertions**
* Cek code disini : src>test>java>tests>HomePageValidationTest & src>test>java>resources>suites>hardsoft.xml
* Run Terminal (Windows) : ./gradlew clean test -Psuite="hardsoft.xml"
* Run Terminal (macOS/Linux) : ./gradlew clean test -Psuite=hardsoft.xml
* Cek Hasil Test (Reports) disini : build>reports>tests>test>index.html

### **3. Data-Driven Testing**
* Cek code disini : src/test/java/tests/LoginTest.java & src/test/resources/suites/datadriven.xml
* Run Terminal (Windows) : ./gradlew clean test -Psuite="datadriven.xml"
* Run Terminal (macOS/Linux) : ./gradlew clean test -Psuite=datadriven.xml
* Cek Hasil Test (Reports) disini : build>reports>tests>test>index.html 




