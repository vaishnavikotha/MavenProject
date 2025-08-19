package utilities;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import static io.restassured.RestAssured.given;



import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APIUtils {
    private static Properties prop;
    public static String accessToken;

    public static void loadConfig() throws IOException {
        prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties");
        prop.load(fis);
        RestAssured.baseURI = prop.getProperty("baseURI");
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }

    /**
     * Generate access token using the two-step flow shown in the Postman collection:
     * 1) POST /auth/login with form params username & password => returns auth_code
     * 2) POST /auth/token with body "auth_code=..." and content-type application/x-www-form-urlencoded => returns access_token
     */
    public static void generateAccessToken() {
        // Step 1: Get Authorization Code (form data)
        Response authCodeResp = given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("username", getProperty("username"))
                .formParam("password", getProperty("password"))
                .post(getProperty("authLoginPath"));

        System.out.println("Auth login status: " + authCodeResp.statusCode());
        System.out.println("Auth login response: " + authCodeResp.asString());

        authCodeResp.then().statusCode(200); // will throw if not 200

        String authCode = authCodeResp.jsonPath().getString("auth_code");
        System.out.println("Auth code: " + authCode);

        // Step 2: Exchange for Access Token (raw form body as Postman used)
        String body = "auth_code=" + authCode;
        Response tokenResp = given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/x-www-form-urlencoded")
                .body(body)
                .post(getProperty("authTokenPath"));

        System.out.println("Token status: " + tokenResp.statusCode());
        System.out.println("Token response: " + tokenResp.asString());

        tokenResp.then().statusCode(200);

        accessToken = tokenResp.jsonPath().getString("access_token");
        System.out.println("Access Token stored: " + accessToken);
    }
}
