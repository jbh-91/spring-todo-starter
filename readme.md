# Simple Task API (Spring Boot)

Eine RESTful Backend-Anwendung zur Verwaltung von Aufgaben.
Dieses Projekt dient als technischer "Proof of Concept" für eine klassische 3-Schichten-Architektur (Controller, Service, Repository) mit modernen Java-Technologien.

## 🎯 Zielsetzung
Demonstration von Best Practices im Bereich:
* **Dependency Injection** (Spring IoC Container)
* **REST-Konventionen** (Ressourcen-orientierte Architektur)
* **ORM / Persistenz** (JPA & Hibernate)
* **Build Management** (Maven)

## 🛠 Tech Stack
* **Java:** 25 LTS
* **Framework:** Spring Boot 4.0.x
* **Datenbank:** H2 Database (In-Memory für maximale Portabilität)
* **Build Tool:** Maven
* **Test:** JUnit 5 (Grundgerüst)

## 🏛 Architektur
Das Projekt folgt strikt dem "Separation of Concerns" Prinzip:
1.  **API Layer (`*Controller`):** Nimmt HTTP-Requests entgegen und validiert Input.
2.  **Service Layer (`*Service`):** Beinhaltet die Geschäftslogik.
3.  **Data Access Layer (`*Repository`):** Kapselt die Datenbankzugriffe (Spring Data JPA).

## 🚀 Installation & Start (How-to-run)

### Voraussetzungen
* Java 25 oder höher muss installiert sein (`java -version`).
* Git muss installiert sein.
* Maven muss **nicht** installiert sein (wir nutzen den Maven Wrapper).

### Schritte
1.  **Repository klonen:**
    ```bash
    git clone [https://github.com/jbh-91/spring-todo-starter.git](https://github.com/jbh-91/spring-todo-starter.git)
    cd spring-todo-starter
    ```

2.  **Anwendung starten:**
    * **Windows (CMD/PowerShell):**
        ```bash
        .\mvnw spring-boot:run
        ```
    * **Mac/Linux:**
        ```bash
        ./mvnw spring-boot:run
        ```
    *(Der erste Start dauert etwas länger, da Abhängigkeiten geladen werden.)*

3.  **Testen:**
    * Öffne den Browser unter: `http://localhost:8080/api/tasks`
    * **Windows (CMD/PowerShell):**
        ```bash
        Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/tasks" -ContentType "application/json" -Body '{"title": "Terminal Test", "description": "Via PowerShell", "completed": false}'  
        ```
    * **Mac/Linux:**
        ```bash
        curl -X POST http://localhost:8080/api/v1/tasks -H "Content-Type: application/json" -d '{"title": "Terminal Test", "description": "Via Curl", "completed": false}'
        ```

## 🔌 API Endpoints

| Methode | Endpoint | Beschreibung |
| :--- | :--- | :--- |
| `GET` | `/api/tasks` | Liste aller Aufgaben abrufen |
| `POST` | `/api/tasks` | Neue Aufgabe erstellen |
| `GET` | `/api/tasks/{id}` | Details einer Aufgabe holen |
| `PUT` | `/api/tasks/{id}` | Aufgabe aktualisieren (z.B. Status) |
| `DELETE`| `/api/tasks/{id}` | Aufgabe löschen |

### Beispiel Payload (JSON) für POST/PUT
```json
{
  "title": "Spring Boot lernen",
  "description": "Erstes Projekt erfolgreich deployen",
  "completed": false
}