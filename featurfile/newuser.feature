@tag
Feature: Example of datatable

  @tag1
  Scenario: datatable as list
    Given Application is up and running for data 
    When when user select the following boxex:
    |java|
    |python|
    |playwright|
    
       Then check all chekboxrs selected

  @tag2
  Scenario Outline: Title of your scenario outline
    Given I want to write a step with <name>
    When I check for the <value> in step
    Then I verify the <status> in step

    Examples: 
      | name  | value | status  |
      | name1 |     5 | success |
      | name2 |     7 | Fail    |
