Feature: Enter detaiils and subit form
Scenario Outline:Verify user is able to submit form

Given user is on the angular practise page
When user enters the "<testCase>"details
And click on submit button
Then the form get submitted successfully displayed.

Examples:
|testCase|
|TC_01|
|TC_02|