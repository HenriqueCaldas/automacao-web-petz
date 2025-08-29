

Feature: Validação de preço do produto

  Scenario: Verificar consistência de preço de produto entre as páginas de resultado da busca, PDP e Sacola 
    Given um usuário acessa a página inicial
    When busca por um produto específico
    And acessa a página de detalhes do produto (PDP)
    And adiciona o produto ao carrinho
    Then o preço do produto deve ser consistente entre a página de resultado da busca, PDP e sacola
