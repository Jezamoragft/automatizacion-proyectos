Feature: API Posts - JSONPlaceholder

  Background:
    * url baseUrl
    * def postData = read('classpath:data/post.json')

  Scenario: Crear un post (POST) y guardar ID
    Given path 'posts'
    And request postData
    When method post
    Then status 201
    And match response.title == '#string'
    And match response.body ==  '#string'
    And match response.userId == '#number'
    * def postId = response.id
    * print 'Nuevo ID generado:', postId

  Scenario: Actualizar un post existente (PUT)
    * def postId = 1
    Given path 'posts', postId
    And request { id: '#(postId)', title: 'Titulo actualizado', body: 'Texto actualizado', userId: 1 }
    When method put
    Then status 200
    And match response == { id: '#number', title: '#string', body: '#string', userId: '#number' }

  Scenario: Eliminar un post (DELETE)
    * def postId = 101
    Given path 'posts', postId
    When method delete
    Then status 200

  Scenario: Validar eliminación (GET → 404)
    * def postId = 101
    Given path 'posts', postId
    When method get
    Then status 404
