# 🧠 GitHub API Client

Aplicación de escritorio desarrollada en **JavaFX** que permite consultar información de usuarios de GitHub mediante la **GitHub REST API v3**.

---

## 🚀 Características principales

✅ Búsqueda de usuario por nombre de usuario (username).  
✅ Consulta directa a los endpoints:
- `GET https://api.github.com/users/{username}`
- `GET https://api.github.com/users/{username}/repos?per_page=100&sort=updated`

✅ Muestra información detallada del perfil:
- Avatar, nombre, biografía, seguidores y seguidos.  
- Ubicación, blog y fecha de creación.

✅ Muestra repositorios públicos:
- Nombre, descripción, lenguaje, estrellas, forks y última actualización.  

✅ Gráfico circular con la **distribución de lenguajes** de los repositorios.  
✅ Manejo de errores para:
  - Usuario no encontrado (404)
  - Límite de peticiones (403)
  - Errores de red o JSON inválido

---

## 🧩 Arquitectura del proyecto

| Capa | Descripción |
|------|--------------|
| **UI (Interfaz gráfica)** | Contiene el `MainController`, `App` y el archivo `main.fxml`. |
| **Service** | Lógica de conexión HTTP y parseo JSON (`GitHubApi.java`). |
| **Domain** | Clases de modelo: `User.java`, `Repo.java`. |
| **Test** | Pruebas unitarias con mocks JSON (`GitHubApiTest.java`). |

---

## 🧪 Pruebas Unitarias

El proyecto incluye pruebas básicas para validar el parseo de JSON usando **JUnit 5** y **Jackson**:

- `testParseUserJson()`  
- `testParseRepoListJson()`

Todas las pruebas se ejecutan correctamente ✅ (`BUILD SUCCESS`).

---

## ⚙️ Tecnologías utilizadas

- Java 21  
- JavaFX  
- Maven  
- JUnit 5  
- Jackson (JSON)  
- GitHub REST API

---

## 🖥️ Ejecución del proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/ashlydelgado85/API-git-hub.git
