# JobTrack Pro

A modern job application tracking system built with Spring Boot 3 and React 18. This application helps you organize and track your job applications throughout your job search process.

## 🚀 Features

- **Job Application Management**: Create, update, and delete job applications
- **Status Tracking**: Track application status (Preparing, Applied, Interviewing, Offer Received, Rejected)
- **Search & Filter**: Search applications by company name, job title, or other criteria
- **Date Range Filtering**: View applications within specific date ranges
- **Responsive UI**: Modern React interface with Material-UI components
- **Data Persistence**: H2 database for reliable data storage
- **RESTful API**: Clean API design with proper HTTP status codes

## 🛠 Technology Stack

### Backend
- **Spring Boot 3.3.3** - Main framework
- **Java 21** - Programming language
- **Spring Data JPA** - Data persistence
- **H2 Database** - In-memory database for development
- **Spring Security** - Security framework (disabled for local use)
- **Maven** - Dependency management

### Frontend
- **React 18** - UI framework
- **TypeScript** - Type-safe JavaScript
- **Material-UI (MUI)** - Component library
- **Vite** - Build tool and development server
- **Axios** - HTTP client

## 🏃‍♂️ Quick Start

### Prerequisites
- **Java 21** or higher
- **Node.js 18** or higher
- **npm** or **yarn**

### Backend Setup
```bash
cd backend
mvn spring-boot:run
```
The API will be available at: http://localhost:8080

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
The application will be available at: http://localhost:5173

## 📊 Database Access

The H2 database console is available for development purposes:
- **URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:jobtrack`
- **Username**: `sa`
- **Password**: (leave empty)

## 🔧 API Endpoints

### Job Applications
- `GET /api/jobs` - Get paginated list of job applications
- `GET /api/jobs/range` - Get applications within date range
- `POST /api/jobs` - Create new job application
- `PUT /api/jobs/{id}` - Update existing job application
- `DELETE /api/jobs/{id}` - Delete job application

### Statistics
- `GET /api/stats/by-status` - Get application count by status
- `GET /api/stats/recent` - Get recent application statistics

## 📁 Project Structure

```
jobtrack-pro/
├── backend/                    # Spring Boot application
│   ├── src/main/java/
│   │   └── com/example/jobtrack/
│   │       ├── config/         # Configuration classes
│   │       ├── data/           # Data layer (entities, repositories)
│   │       ├── service/        # Business logic layer
│   │       ├── web/            # Web layer (controllers, DTOs)
│   │       └── util/           # Utility classes
│   └── src/main/resources/
│       └── application.yml     # Application configuration
├── frontend/                   # React application
│   ├── src/
│   │   ├── pages/              # Page components
│   │   ├── components/         # Reusable components
│   │   ├── hooks/              # Custom React hooks
│   │   └── types/              # TypeScript type definitions
│   └── package.json
└── README.md
```

## 🎯 Usage

1. **Start the application** using the steps above
2. **Open your browser** and navigate to http://localhost:5173
3. **Add job applications** by clicking the "Add Job" button
4. **Track your applications** using the different views:
   - **List View**: Detailed table with all application information
   - **Kanban Board**: Visual board organized by application status
   - **Analytics**: Charts and statistics about your applications

## 🔒 Security Note

This application is configured for personal local use without authentication. For production deployment, enable Spring Security and configure proper authentication mechanisms.

## 🤝 Contributing

This is a personal project for job application tracking. Feel free to fork and customize for your own needs.

## 📄 License

This project is for personal use and learning purposes.
