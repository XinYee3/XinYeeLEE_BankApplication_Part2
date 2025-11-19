Command: mvn clean
Phases Executed: Clean Lifecycle
Changes in target/: target/ folder is deleted

Command: mvn test
Phases Executed: Default Lifecycle up to the test phase
Changes in target/: classes/ contains the compiled .class files from src/main/java
				  : test-classes/ contains the compiled .class files from src/test/java
				  : surefire-reports/ contains the test results
				  : maven-status/ contains tracking information for the compiler plugin
				  
Command: mvn package
Phases Executed: All phases from the test command followed by package (log shows the execution of the jar goal)
Changes in target/: contains all files from the test command
				  : bank-application-0.0.1-SNAPSHOT.jar (compiled application packaged as a JAR file)
				  : maven-archiver/ containing build metadata used to generate the JAR
				  
Command: mvn verify -> Runs unit tests, packages the code and runs integration tests, and performs checks on the final package
Output: Validated artifacts ready for deployment
Lifecycle: Stops after the verify phase