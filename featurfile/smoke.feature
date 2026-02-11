
Feature: all social medisal are woring on page and redirect to the link
@smoke
  Scenario: verify all social media button
    Given Application is up and running for test
    When see the social media connection 
    Then number of social media icon should be 5

 