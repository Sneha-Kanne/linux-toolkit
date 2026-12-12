# Neighbrly - Community Issue Reporting and Tracking Platform

## 1. Project Idea

Neighbrly is a web-based community issue reporting and tracking platform designed to help people report everyday problems in their neighbourhoods and residential communities.

Users can report issues such as damaged roads, overflowing garbage bins, water leakage, drainage problems and broken streetlights. They can view reported issues and track their progress, while administrators can manage reports and update their status.

The main goal of Neighbrly is to make community problem reporting more organised, accessible and transparent.

## 2. Problem Statement

People regularly encounter problems in their neighbourhoods, including poor road conditions, water leakage, improper waste disposal and damaged public facilities.

However, reporting these problems and following up on them can be difficult. Information is often shared through informal conversations, phone calls or messaging groups, making it difficult to organise complaints and monitor their progress.

There is a need for a centralised platform where community members can report local issues, view existing reports and track whether problems have been acknowledged or resolved.

Neighbrly aims to address this problem by providing a simple digital platform that connects community members and administrators through an organised issue reporting and tracking system.

## 3. Target Users

- Residents of neighbourhoods and residential communities.
- Students and staff reporting issues within college campuses.
- Community administrators.
- Maintenance and support teams.

## 4. Planned Features and Functionalities

### Community Member Features

1. **Report an Issue:** Submit a new issue with a title and description.
2. **Issue Categories:** Categorise reports into roads, water, sanitation, electricity and other issues.
3. **Location Details:** Specify the location where the issue occurred.
4. **View Reported Issues:** Browse issues submitted by community members.
5. **Track Issue Status:** View whether an issue is Reported, In Progress or Resolved.
6. **Search and Filter:** Find issues based on their category or current status.

### Administrator Features

1. **Admin Dashboard:** View all submitted community reports.
2. **Manage Issues:** Review and organise reported issues.
3. **Update Status:** Change issue status to In Progress or Resolved.
4. **Dashboard Statistics:** View the total number of reports, pending issues, ongoing issues and resolved issues.

## 5. Technology Stack and Tools

| Component | Technology | Purpose |
|---|---|---|
| Frontend | HTML5 | Structure of the website |
| Styling | CSS3 | Responsive user interface |
| Frontend Logic | JavaScript | Form handling and API communication |
| Backend | Java 17 | Application programming |
| Backend Framework | Spring Boot | REST API development |
| Database | PostgreSQL | Persistent issue storage |
| Database Integration | Spring Data JPA | Database operations |
| Build Tool | Maven | Dependency and project management |
| API Testing | Postman | Testing REST API endpoints |
| Unit Testing | JUnit | Testing application functionality |
| Version Control | Git and GitHub | Source code management |
| Deployment Tools | Docker and Render | Application packaging and hosting |

## 6. Step-by-Step Development Roadmap

### Step 1: Project Setup
- Create the project structure.
- Set up the Spring Boot application.
- Configure the required dependencies.
- Prepare the frontend files.

### Step 2: Database Design
- Design the issue report entity.
- Define fields such as issue ID, title, description, category, location, status and creation date.
- Configure PostgreSQL.
- Connect the application using Spring Data JPA.

### Step 3: Backend Development
- Implement an API to submit new issue reports.
- Implement APIs to retrieve all reports and individual reports.
- Implement APIs to update issue status.
- Add category and status filtering.

### Step 4: Frontend Development
- Create the Neighbrly home page.
- Build the issue reporting form.
- Display submitted reports as organised cards or a list.
- Add search and filtering functionality.
- Create the administrator dashboard.

### Step 5: Frontend and Backend Integration
- Connect the user interface to the Spring Boot REST APIs.
- Display data retrieved from PostgreSQL.
- Enable issue submission and status updates through the interface.

### Step 6: Testing and Refinement
- Test issue submission and retrieval.
- Verify database operations.
- Test status updates.
- Check search and filtering.
- Test the application for basic usability and responsiveness.

### Step 7: Deployment and Documentation
- Prepare the application for deployment.
- Configure the required deployment environment.
- Deploy the working application.
- Document the project, features, technology stack and setup instructions.

## 7. How AI Was Used in Project Planning

ChatGPT was used as an AI-powered project-planning assistant.

- It helped brainstorm and compare different software project ideas.
- It helped identify the problem of unorganised community issue reporting.
- It helped define the project's purpose and target users.
- It suggested features for both community members and administrators.
- It helped identify suitable technologies and development tools.
- It helped organise the development process into manageable steps.
- Its suggestions were reviewed and refined to keep the project scope realistic and technically achievable.

Instead of accepting every suggestion directly, the project was refined to prioritise essential functionalities such as issue submission, report viewing, status tracking and administrator management.

## 8. Expected Outcome

The expected outcome is a functional web application that allows community members to report local issues and track their progress through a centralised platform.

Neighbrly aims to encourage community participation, improve the organisation of local reports and provide better visibility into the status of reported problems.