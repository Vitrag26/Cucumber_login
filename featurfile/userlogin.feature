Feature: user should be able to acess the application usinf valid credential
  I want to use this template for my feature file
@userlogin
  Scenario: end user should be able to access using valid credential
    Given Application Up and running
    When user enter username as "admin@email.com" and password as "admin@123x"
        When user click on submit button
    
    Then user able to see dasbboard


