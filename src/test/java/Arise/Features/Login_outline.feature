@Login_outline
@arise

Feature: login Functionality

  Scenario Outline: verify login by entering credentials
    Given navigate to login page

    When enter username and password
      | username   | password   |
      | <username> | <password> |

    Then verify login status
      | text   |
      | <text> |
    Examples:
      | username | password    | text                      |
      | student  | Password123 | Logged In Successfully    |
      | Invalid  | Password123 | Your username is invalid! |
      | student  | Invalid     | Your password is invalid! |
      | Invalid  | Invalid     | Your username is invalid! |

