package com.RESTASSURED.Rest_Assured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class RestAssured_Class {
	

	public static int Get()
	{
		RestAssured.baseURI = "https://api.github.com";
		String endpoint = "/user";
		String token = "replace your token";
		
		Response response = RestAssured.given()
				            .relaxedHTTPSValidation()
				            .header("Authorization","Bearer " + token)
				            .when()
				            .get(endpoint)
				            .then()
				            .extract()
				            .response();
		
	           //  System.out.println(response.print()+"Hi     ");
		  // System.out.println("Time : "+response.getTime());
             return response.getStatusCode();
	}
	
	public static int  Post()
	{
		RestAssured.baseURI = "https://api.github.com";
		String endpoint = "/user/repos";
		String token = "Token";
		String reponame = "{\"name\":\"testrepos2\",\"id\":\"657\"}";
		
		Response response = RestAssured.given()
				            .contentType(ContentType.JSON)
				            .relaxedHTTPSValidation()
				            .header("Authorization","Bearer " + token)
				            .body(reponame)
				            .when()
				            .post(endpoint)
				            .then()
				            .extract()
				            .response();
		
		
		return response.getStatusCode();
		
				
	}
	
	public static int Delete()
	{
		RestAssured.baseURI = "https://api.github.com";
		String endpoint = "/repos/rathinave/testrepos";
		String token = "Token";
		Response response = RestAssured.given()
	            .relaxedHTTPSValidation()
	            .header("Authorization","Bearer " + token)
	            .when()
	            .delete(endpoint)
	            .then()
	            .extract()
	            .response();
		
		return response.getStatusCode();
	}

}
