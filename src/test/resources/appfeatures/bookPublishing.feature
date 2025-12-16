Feature: Book Publishing on BriBooks

  Scenario Outline: Publish a new book

    Given User launches the BriBooks application
    And User navigates to BriBooks login page
    When User logs in with username "<username>" and password "<password>"
    Then User should land on the dashboard

    When User clicks on "Write a New Book"
    And User handles any alert or popup if displayed
    Then User should see the book creation page

    When User selects genre category as "Climate Change"
    And User selects theme as "Ocean"
    Then User should be navigated to the writing screen

    When User writes "Climate change is impacting ocean life..." on the first page
    And User adds 27 more pages with relevant content
    And User clicks on "Save Changes"
    And User clicks on "Finish Writing"

    When User enters book title as "The Ocean's Cry"
    And User enters author name as "Prasad QA"
    And User clicks on "Next"

    When User writes about the author as "Environmentalist writing to raise awareness"
    And User uploads author image from path "path/to/author-image.jpg"
    And User saves author details

    Then User previews the book
    And User publishes the book
    Then A confirmation message should appear for successful publishing

  Examples:
    | username  | password       |
    | pras5657  | 687777e716a7c  |
