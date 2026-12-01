
Feature: Navia Web Ekyc Automation

Scenario: Login with Valid Credentials in URL

Given User Launch Url

When User enter mobile number "9361710631" and Navigate to Next Page
And User Click The Continue button

And User Click Upload Signature Upload a Signature Document
#And User Verify The Last "6 Month" Statements
And User Click The "Next" button in Document Pages
And User Click The "Agree" button
And User Allow Cameras Access and proceed to esigns
And User Click Proceed to Esign
And User Click the Checkbox and enter VID/Aadhaar number "213667144017" and click send otp
And User Verify the OTP
And User Verify The Esign Pages














