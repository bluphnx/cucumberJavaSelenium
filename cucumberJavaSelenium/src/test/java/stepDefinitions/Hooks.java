package stepDefinitions;

//import org.testng.annotations.BeforeSuite;

import io.cucumber.java.*;
//import io.cucumber.java.Before;

public class Hooks {

	@Before
	public void beforeAll() {
		System.out.println("Hooks - @Before - all tests");
//		System.out.println("----------------------------------------------------------------------------------");

	}
	
	@After
	public void afterAll() {
		System.out.println("Hooks - @After - all tests");
		System.out.println("----------------------------------------------------------------------------------");

	}
	
	@Before("@MobileTest")
	public void mobileSetup() {
		System.out.println("Hooks - @Before(\"@MobileTest\") - Mobile setup");
//		System.out.println("----------------------------------------------------------------------------------");

	}
	
	@Before("@WebTest")
	public void webSetup() {
		System.out.println("Hooks - @Before(\"@WebTest\") - Web setup");
//		System.out.println("----------------------------------------------------------------------------------");

	}
	
	@Before("@APItest")
	public void apiSetup() {
		System.out.println("Hooks - @Before(\"@APItest\") - API setup");
//		System.out.println("----------------------------------------------------------------------------------");

	}
	
	@After("@MobileTest")
	public void mobileClose() {
		System.out.println("Hooks - @After(\"@MobileTest\") - Mobile setup");
//		System.out.println("----------------------------------------------------------------------------------");

	}
	
	@After("@WebTest")
	public void webClose() {
		System.out.println("Hooks - @After(\"@WebTest\") - Web setup");
//		System.out.println("----------------------------------------------------------------------------------");

	}
	
	@After("@APItest")
	public void apiClose() {
		System.out.println("Hooks - @After(\"@APItest\") - API setup");
//		System.out.println("----------------------------------------------------------------------------------");

	}
	
//	@BeforeAll
//	public void beforeSuite() {
//		System.out.println("Hooks - @BeforeAll - This will run before all tests in the suite");
//		System.out.println("----------------------------------------------------------------------------------");
//	}
//	
//	@AfterAll
//	public void afterSuite() {
//		System.out.println("Hooks - @AfterAll - This will run after all tests in the suite");
//		System.out.println("----------------------------------------------------------------------------------");
//	}
	
	
//	@Before -> Background -> Scenario -> @After 
//	@BeforeAll -> @Before -> Scenario 1 -> @After -> @Before -> Scenario 2 -> @After -> @AfterAll
//	
	
// Annotations in Cucumber and TestNG:
	
//	@Before -> This will run before each scenario belongs io.cucumber.java.*
//	@BeforeTest -> This will run before all scenarios belongs org.testng.annotations.BeforeTest
//	@After -> This will run after each scenario belongs io.cucumber.java.*
//	@AfterTest -> This will run after all scenarios belongs org.testng.annotations.AfterTest belongs org.testng.annotations.AfterTest
//	@Before("@MobileTest") -> This will run before each scenario tagged with @MobileTest belongs io.cucumber.java.*
//	@After("@MobileTest") -> This will run after each scenario tagged with @MobileTest belongs io.cucumber.java.*
//	@BeforeSuite -> This will run before the suite belongs org.testng.annotations.BeforeSuite
//	@AfterSuite -> This will run after the suite belongs org.testng.annotations.AfterSuite
//	@BeforeClass -> This will run before the first scenario of the class belongs org.testng.annotations.BeforeClass
//	@AfterClass -> This will run after the last scenario of the class belongs org.testng.annotations.AfterClass
//  @BeforeAll -> This will run before all scenarios in the suite belongs io.cucumber.java.*
//  @AfterAll -> This will run after all scenarios in the suite belongs io.cucumber.java.*
//	@BeforeSuite -> This will run before the suite belongs org.testng.annotations.BeforeSuite
//	Create a table to summarize the above information
	
	/*

	|Annotation       |Scope                               |Belongs To                          |
	|-----------------|------------------------------------|------------------------------------|
	|@Before          |Before each scenario                |io.cucumber.java.*                  |
	|@BeforeAll       |Before all scenarios in the suite   |io.cucumber.java.*                  |
	|@AfterAll        |After all scenarios in the suite    |io.cucumber.java.*                  |
	|@After           |After each scenario                 |io.cucumber.java.*                  |
	|@Before("@Tag")  |Before each scenario with @Tag      |io.cucumber.java.*                  |
	|@After("@Tag")   |After each scenario with @Tag       |io.cucumber.java.*                  |
	|@BeforeSuite     |Before the suite                    |org.testng.annotations.BeforeSuite  |
	|@AfterSuite      |After the suite                     |org.testng.annotations.AfterSuite   |
	|@BeforeClass     |Before the first scenario of class  |org.testng.annotations.BeforeClass  |
	|@AfterClass      |After the last scenario of class    |org.testng.annotations.AfterClass   |
	|@BeforeTest      |Before all scenarios                |org.testng.annotations.BeforeTest   |
	|@AfterTest       |After all scenarios                 |org.testng.annotations.AfterTest    |	

	
	
	*/
	
	
}
