
Feature: Navia Web Ekyc Automation

Scenario: Login with Valid Credentials in URL

Given User Launch Url

When User enter mobile number "9003613136" and Navigate to Next Page
And User Click The Continue button

And User Select The One Money OTP
And User Select "Indian" One Money Account
And User Click The "naviaautomationntp@yopmail.com" Mail Id
And User Select Marital Status "Unmarried" and Spouse Name is not visible
And User Again Select Marital Status "Unmarried"
And User enter Mother name "Vasnthi"
And User enter Father name/Husband name "Murugavel"
And User Select Eductional Qualification "Graduate"
And User Select Occupation "Private Sector"
And User Select Annual Income "5L-10L"
And User Select Experienced in Stock Market "0-1 Year"
And User Select Source of Income "Salaried"
And User Select Nationality "Indian"
And User Select The Next button
And User Navigate for Solidperformer and Check the "Personal Details" to Verify "9003613136" Number
And User Again Click pan upload or capture button upload a Document
And User Click Upload Signature Upload a Signature Document
