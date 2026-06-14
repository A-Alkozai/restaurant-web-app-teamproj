# CS2810 Team Project - Team 14

## Info
This was a collaborative university project

Built as part of 1st Year Computer Science (CS2810)

## Prerequisites
The following things need to be installed on your machine to run this project:
- NodeJS
- Java
- Maven

## Features
- Customer menu browsing and ordering system
- Staff/admin dashboard for order management
- Role-based access control (Customer / Staff)
- Order status tracking with visual indicators
- Reviews and feedback system
- Table and order management logic
- Persistent backend database integration

## My Contribution

During the project, I primarily worked on the staff/admin interface and order management workflow, contributing across both frontend development and backend integration.

- Developed and maintained the Staff Page UI, including modular sections for different administrative functions
- Implemented order management features including order listing, editing, cancellation, and status updates
- Built UI logic for order status colour-coding and workflow state representation (e.g. `AWAITING_CONFIRMATIO,` `COMPLETED`, etc.)
- Integrated frontend components with backend APIs to support real-time order updates
- Added and improved UI features such as notifications, role selectors, and review display components
- Assisted with backend adjustments including order status updates, endpoint modifications, and database seeding
- Resolved merge conflicts and contributed to branch integration and release stability across the team repository

## How to Run

### Clone the repository

1. `git clone https://github.com/A-Alkozai/restaurant-webapp-teamproj`

2. `cd TeamProject14`

### Install frontend dependencies

1. `cd frontend`

2. `npm install`

3. `npm run dev`

### Start backend

1. `cd backend`

2. `mvn spring-boot:run`

*Both the frontend and the backend have to be running for the project to work.*

### Navigate to Web Link

`http://localhost:5173`

## Default Credentials

Email: `staff@oaxaca.com`

Password: `AdminPass1!`

For customer features, register a new account via the Sign Up page.

## Attribution

This project uses image assets provided under university guidelines.

See `ATTRIBUTION.txt` in `frontend/public/images/` for full details.
