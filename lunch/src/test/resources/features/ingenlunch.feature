Feature: Hämta lunch men ingen finns

  Scenario: Inga städer finns, en stad ska läggas till och kunda sökas ut och visas
    Given Inga städer finns sparade
    When jag listar alla städer
    Then ska listan vara tom
    When jag lägger till "Gävle" och sparar
    When jag listar alla städer
    Then ska en lista med 1 stad och den staden heter "Gävle"

  Scenario: Hämta lunch i Gävle, men ingen lunch hittas
    Given inga restauranger finns registrerade för "gavle"
    When anrop görs för att hämta luncher som finns i Gävle datum 2024-04-21
    Then ska en tom lista på dagens luncher visas

    #Göra ett anrop mot vår endpoint


