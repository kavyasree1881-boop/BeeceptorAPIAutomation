Feature: Beeceptor API Automation

  Scenario: Validate GET API response
    Given I send GET request to Beeceptor API
    Then I validate path ip and headers in GET response

  Scenario: Validate POST API response
    Given I send POST request with order payload
    Then I validate customer payment and product information