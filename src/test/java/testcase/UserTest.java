package testcase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import endpoints.userEndPoints;

//import api.endpoints.userEndPoints;
//import api.payload.user;
import io.restassured.response.Response;
import payload.user;


public class UserTest {

	Faker faker;
	user userPayload;
	public static Logger logger;

	@BeforeClass
	public void generateTestData()
	{
		faker = new Faker();
		userPayload = new user();

		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());


		//obtain logger

		logger = LogManager.getLogger("RestAssuredAutomationFramework_test");
	}

	@Test(priority=1)
	public void testCreateUser()
	{
		Response response = userEndPoints.createUser(userPayload);

		//log response
		response.then().log().all();


		//validation
		Assert.assertEquals(response.getStatusCode(),200);

		//log
		logger.info("Create User executed.");
	}


	@Test(priority=2)
	public void testGetUserData()
	{
		Response response = userEndPoints.GetUser(this.userPayload.getUsername());

		System.out.println("Read User Data.");
		//log response
		response.then().log().all();


		//validation
		Assert.assertEquals(response.getStatusCode(),200);

		//log
		logger.info("Get User Data executed.");
	}

	@Test(priority=3)
	public void testUpdateUser()
	{
		userPayload.setFirstName(faker.name().firstName());
		Response response = userEndPoints.UpdateUser(this.userPayload.getUsername(),userPayload);


		//log response
		response.then().log().all();


		//validation
		Assert.assertEquals(response.getStatusCode(),200);

		//Read User data to check if first name is updated 

		Response responsePostUpdate = userEndPoints.GetUser(this.userPayload.getUsername());

		System.out.println("After Update User Data.");

		responsePostUpdate.then().log().all();

		//log
		logger.info("Update User executed.");

	}

	@Test(priority=4)
	public void testDeleteUser()
	{

		Response response = userEndPoints.DeleteUser(this.userPayload.getUsername());

		System.out.println("Delete User Data.");

		//log response
		response.then().log().all();


		//validation
		Assert.assertEquals(response.getStatusCode(),200);

		
		//log
				logger.info("Delete User executed.");


	}
}




//////////////////////////////////////////////
//package testcase;
//
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.testng.Assert;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//
//import com.github.javafaker.Faker;
//
//import endpoints.userEndPoints;
//import io.restassured.response.Response;
//import payload.user;
//
//public class UserTest {
//
//    Faker faker;
//    user userPayload;
//
//    private static final Logger logger =
//            LogManager.getLogger(UserTest.class);
//
//    @BeforeClass
//    public void generateTestData() {
//
//        faker = new Faker();
//        userPayload = new user();
//
//        userPayload.setId(faker.idNumber().hashCode());
//        userPayload.setUsername(faker.name().username());
//        userPayload.setFirstName(faker.name().firstName());
//        userPayload.setLastName(faker.name().lastName());
//        userPayload.setEmail(faker.internet().safeEmailAddress());
//        userPayload.setPassword(faker.internet().password(5, 10));
//        userPayload.setPhone(faker.phoneNumber().cellPhone());
//
//        logger.info("Test data generated");
//    }
//
//    @Test(priority = 1)
//    public void testCreateUser() {
//
//        logger.info("Create User test started");
//
//        Response response = userEndPoints.createUser(userPayload);
//        response.then().log().all();
//
//        Assert.assertEquals(response.getStatusCode(), 200);
//
//        logger.info("Create User executed successfully");
//    }
//
//    @Test(priority = 2)
//    public void testGetUserData() {
//
//        logger.info("Get User test started");
//
//        Response response = userEndPoints.GetUser(userPayload.getUsername());
//        response.then().log().all();
//
//        Assert.assertEquals(response.getStatusCode(), 200);
//
//        logger.info("Get User Data executed successfully");
//    }
//
//    @Test(priority = 3)
//    public void testUpdateUser() {
//
//        logger.info("Update User test started");
//
//        userPayload.setFirstName(faker.name().firstName());
//        Response response = userEndPoints.UpdateUser(
//                userPayload.getUsername(), userPayload);
//
//        response.then().log().all();
//        Assert.assertEquals(response.getStatusCode(), 200);
//
//        logger.info("Update User executed successfully");
//    }
//
//    @Test(priority = 4)
//    public void testDeleteUser() {
//
//        logger.info("Delete User test started");
//
//        Response response = userEndPoints.DeleteUser(
//                userPayload.getUsername());
//
//        response.then().log().all();
//        Assert.assertEquals(response.getStatusCode(), 200);
//
//        logger.info("Delete User executed successfully");
//    }
//}
//
