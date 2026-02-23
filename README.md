# ⚔️ DevQuest Arena

DevQuest Arena is a premium, gamified platform for tracking and mastering Data Structures and Algorithms (DSA). Earn XP, level up, and conquer the leaderboard in a futuristic arena designed for code warriors.

## 🚀 Features

- **Dual-Role System**:
  - **Admins**: Create challenges with custom XP, difficulty, and valid answers.
  - **Users**: Browse challenges, submit answers for verification, and climb the ranks.
- **Real-time Gamification**:
  - **XP Farming**: Repeatedly solve challenges to accumulate XP.
  - **Linear Leveling**: Achieve a new level for every 100 XP gained.
  - **Arena Ranks**: A global leaderboard showcasing the top users in real-time.
- **Premium UI/UX**:
  - Futuristic dark-themed Single Page Application (SPA).
  - Glassmorphism effects and smooth animations.
  - Persistent login sessions using browser storage.

## 🛠️ Tech Stack

- **Backend**: Spring Boot 3.x, Spring Data JPA, H2 Database (In-Memory).
- **Frontend**: Vanilla HTML5, CSS3 (Glassmorphism), JavaScript (ES6+).
- **API**: RESTful architecture with OpenAPI/Swagger integration.

## 🚦 Getting Started (Local Setup)

### Prerequisites
- **Java 17** or higher installed.
- **Maven** (or use your IDE's Maven integration).

### Steps to Run
1.  **Clone the project** and open it in your favorite IDE (IntelliJ, VS Code, or Eclipse).
2.  **Run the application**:
    - Locate `com.dsatracker.DsaTrackerApplication.java` and click **Run**.
    - Alternatively, using the terminal in the root directory:
      ```powershell
      mvn spring-boot:run
      ```
3.  **Access the Arena**:
    - Open your browser and go to: `http://localhost:8080/`

### 🔑 Credentials Guide
- The Arena uses an auto-registration system.
- To access **Admin** features, switch to the "Sign Up" tab, choose a username, and select **Join as Admin**.
- Regular users follow the same process but select **Join as User**.

## 📊 Database Console
You can view the raw in-memory data via the H2 Console:
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:dsadb`
- **User/Password**: `sa` / (no password)
