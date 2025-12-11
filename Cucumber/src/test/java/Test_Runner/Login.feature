@tag1
Feature: Login Feature
Scenario: To Verify the Login Successful
Given Launch The Login Page 
When  User give their name
When  User enter their password 
When  User click the login button
Then  The login page will redirect and verify it
