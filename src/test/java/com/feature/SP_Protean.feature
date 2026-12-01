Feature: Navia Web Ekyc Automation

Scenario: Login with Valid Credentials in URL

Given User Launch Url

#When User enter mobile number "9003613136" and Navigate to Next Page
#And User Click The Continue button

Scenario: Login with Valid Credentials in Aadhaar and Bank

When User enter mobile number "9003613136" and Navigate to Next Page
And User Navigate for Solidperformer and Check the "Mobile" to Verify "9003613136" Number
And User click Aadhaar Enter Aadhaar number "357064941844" and click next
And User Verify Aadhaar Otp 
And User Verify Security pin "900361"
And User enter Pan Card no "KSKPS0654E" and click Next
And User Navigate for Solidperformer and Check the "Digilocker" to Verify "9003613136" Number
And User click Bank Details Manually 
And User enter Bank Account Number "50100648749496" and IFSC Code "HDFC0004220" and click Verify & Proceed
And User Click The Verify and Proceed button
And User Select The "Proceed Anyway" button
And User Navigate for Solidperformer and Check the "Bank" to Verify "9003613136" Number
And User Click The Account Aggregator "Proceed" button
And User Click The Protean OTP
And User Click The Contiune button in Bank Page
And User Click The "naviaautomationntp@yopmail.com" Mail Id
And User Select Marital Status "Unmarried" and Spouse Name is not visible
And User Again Select Marital Status "Unmarried"
And User enter Mother name "Vasanthi"
And User enter Father name/Husband name "Murugavel"
And User Select Eductional Qualification "Graduate"
And User Select Occupation "Private Sector"
And User Select Annual Income "5L-10L"
And User Select Experienced in Stock Market "0-1 Year"
And User Select Source of Income "Salaried"
And User Select Nationality "Indian"
And User Select The Next button
And User Navigate for Solidperformer and Check the "Personal Details" to Verify "9003613136" Number
And User Verify The Last three Month Statement
And User Again Click pan upload or capture button upload a Document
And User Click Upload Signature Upload a Signature Document
And User Verify The Last Six Month Statement
And User Click The "Save" button in Document Page
And User Add The "Nominee 1" in Document Page
And User Add The "Nominee 2" in Document Page
And User Add The "Nominee 3" in Document Page
And User Click The "Agree" button to Option
And User Navigate for Solidperformer and Check the "Document Upload" to Verify "9003613136" Number
And User Allow Cameras Access and proceed to esign
And User Click Proceed to Esign
And User Navigate for Solidperformer and Check the "IPV" to Verify "9003613136" Number
And User Click the Checkbox and enter VID/Aadhaar number "357064941844" and click send otp
And User Verify the OTP
And User Verify The Esign Pages
And User Navigate for Solidperformer and Check the "Esign" to Verify "9003613136" Number



