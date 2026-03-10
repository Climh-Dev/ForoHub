# ForoHub - Challenge Back End (Java + Spring Boot) 

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

Este proyecto es una API REST para un foro, desarrollada como parte del Challenge de la formación Java Back End de Alura Latam. Permite realizar operaciones CRUD de tópicos, gestión de usuarios y seguridad mediante tokens JWT.

---

## 🛠️ Funcionalidades
- **Autenticación:** Login de usuarios con generación de tokens JWT.
- **Gestión de Tópicos:** Crear, listar, detallar, actualizar y eliminar tópicos.
- **Seguridad:** Rutas protegidas que requieren un token válido en el encabezado.
- **Borrado Lógico:** Los tópicos eliminados cambian su estado a `CERRADO` y dejan de ser visibles en las consultas.

---

##  Demostración (Capturas de Insomnia)

### 1. Autenticación (Login)
Al realizar el login, la API devuelve el token JWT con el tipo `Bearer`.
![Captura de pantalla 2026-03-10 093333](https://github.com/user-attachments/assets/656304cc-1b27-4f0c-a413-dc364f89afe6)


### 2. Listado de Tópicos
Consulta de todos los tópicos activos (no cerrados).
![Captura de pantalla 2026-03-10 093505](https://github.com/user-attachments/assets/4ccc49a1-eb65-4711-998b-38db56fdd7c3)


### 3. Detalle de un Tópico
Búsqueda de un tópico específico por su ID.
![Captura de pantalla 2026-03-10 093554](https://github.com/user-attachments/assets/95cab9fd-45ec-4256-a725-e877a465679c)


---

## ⚙️ Cómo ejecutar el proyecto
1. Clona el repositorio: `git clone https://github.com/tu-usuario/ForoHub.git`
2. Configura las variables de entorno en tu IDE o en `application.properties`.
3. Crea la base de datos en MySQL.
4. Ejecuta la aplicación desde IntelliJ IDEA.
