@Login
@arise

Feature: login Functionality

@Abhijeet
  Scenario: verify user with valid username and password
    Given navigate to login page
    When enter username and password
      | username | password    |
      | student  | Password123 |
    Then verify login status
      | text                   |
      | Logged In Successfully |

  Scenario: verify user with Invalid username and valid password
    Given navigate to login page
    When enter username and password
      | username | password    |
      | Invalid  | Password123 |
    Then verify login status
      | text                      |
      | Your username is invalid! |

  Scenario: verify user with Invalid username and valid password
    Given navigate to login page
    When enter username and password
      | username | password |
      | student  | Invalid  |
    Then verify login status
      | text                      |
      | Your password is invalid! |

  Scenario: verify user with Invalid username and valid password
    Given navigate to login page
    When enter username and password
      | username | password |
      | Invalid  | Invalid  |
    Then verify login status
      | text                      |
      | Your username is invalid! |

