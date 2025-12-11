@tag1
Feature: Login Feature
Scenario: To Verify the Login Successful
Given Launch The Login Page 
When  User enter the name "<username>"
When  User enter the password "<password>"
When  User click the login button
Then  The login page will redirect to home page

Examples:
    | username      | password     |
    | standard_user | secret_sauce |

    

