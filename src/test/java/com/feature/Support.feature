Feature: Check the Support Functionality in Web


Scenario: Login to Support Page
    
Given User Navigate to Support Home Page
When User Click login button
And User Select The "63748379" Client Code
And User Select The DOP "2001" Year and "May" Month and "17" Date
And User Click The Submit button
And User Click The OTP Page


Scenario: Login to Support Page
    
When User Move To Support Home Page
And User Select The "Trading with APIs" Support Options
And User Select The " Rocket Plus API Key - Terms and Conditions" Support Options
And User Click The "Create Ticket" button
And User Select The Description "Testing" Value Send
And User Click The "submit" button in Ticket Page