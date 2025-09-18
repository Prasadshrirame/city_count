# City Counter Application

## Description
This project allows the user to enter a letter and shows the number of cities
from the OpenWeather sample API whose names start with that letter.

## Tech Stack
- Backend: Java 17, Spring Boot
- Frontend: Plain HTML + JavaScript
- Build tool: Maven

## How to Run

### Backend
1. Navigate to `backend`
2. Run:
   ```bash
   mvn spring-boot:run
   ```
3. Backend runs at `http://localhost:8080`

### Frontend
1. Open `frontend/index.html` in a browser
2. Enter a letter and click "Check"
3. Result will be displayed below

### Example
- Input: `y` → Output: `Cities starting with 'y': 1`
- Input: `z` → Output: `Cities starting with 'z': 3`
