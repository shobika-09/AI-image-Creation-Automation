Feature: AI Image Generation

Scenario: Generate image from text
  Given user opens AI image generator page
  When user enters prompt "Sunset on the beach"
  And user clicks generate button
  Then user should see generated image
  And user downloads the image
