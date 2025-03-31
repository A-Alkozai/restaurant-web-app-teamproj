# CS2810 Team Project - Team 14

## Prerequisites
The following things need to be installed on your machine to run this project:
- NodeJS
- Java
- Maven

## How to run this project
To run this project please follow the instructions below to run both the frontend and the backend. Both the frontend and the backend have to be running for the project to work. Once both the frontend and the backend are running, open your web browser and go to http://localhost:5173 or follow the URL that is gets given to you in the terminal running the frontend by holding ctrl and clicking on the URL.

## Instructions to run Frontend
1. `cd frontend`

2. `npm install`

3. `npm run dev`

## Instructions to run Backend
1. `cd backend`

2. `mvn spring-boot:run`

## Notes
### Swagger-ui
Please note that the swagger-ui endpoint testing suite located at http://localhost:2800/swagger-ui.html does not work. This is because certain API calls require authentication which the testing suite does not take into consideration therefore many enpoints return status 403.

### Attribution
Please read ATTRIBUTION.txt located in frontend/public/images/ as it contains important information regarding the source of the images used in this project and contains the necessary information to conform to RHUL's policies.