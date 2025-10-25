@background
@arise

Feature: login Functionality

  Background: Navigating to login page

    Given navigate to login page

  Scenario: verify user with valid username and password

    When enter username and password
      | username | password    |
      | student  | Password123 |
    Then verify login status
      | text                   |
      | Logged In Successfully |

  Scenario: verify user with Invalid username and valid password

    When enter username and password
      | username | password    |
      | Invalid  | Password123 |
    Then verify login status
      | text                      |
      | Your username is invalid! |

  Scenario: verify user with Invalid username and valid password

    When enter username and password
      | username | password |
      | student  | Invalid  |
    Then verify login status
      | text                      |
      | Your password is invalid! |

  Scenario: verify user with Invalid username and valid password

    When enter username and password
      | username | password |
      | Invalid  | Invalid  |
    Then verify login status
      | text                      |
      | Your username is invalid! |

