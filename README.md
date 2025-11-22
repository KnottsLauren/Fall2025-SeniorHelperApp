# SeniorHelper Application
> For Florida State College at Jacksonville, CEN3024C course.

### Project Overview
SeniorHelper is a full-stack web application designed to support older adults and their caregivers. It combines daily task and appointment management with educational modules that teach seniors how to recognize and avoid online scams and digital threats. This project makes accessibility and social good easier, helping seniors stay independent while caregivers assist them when needed.

### Problem Statement & Solution
**Problem Statement**: Senior citizens need a simple way to organize their appointments and day-
   to-day tasks, as well as an educational resource to both identify and avoid online scams and
   other forms of digital threats. Caregivers, who often help manage the tasks of the seniors they
   assist, may find difficulty in effectively communicating and coordinating schedules with their
   clients and loved ones.

**Solution** (MVP):   A user-friendly ‘Senior Helper’ application that provides seniors with a
   simplified task/appointment scheduler, accessible educational resources concerning online
   threats, and an option to invite a caregiver for further support in maintaining their daily
   schedule. This allows the senior to maintain independence while allowing the caregiver to assist
   with scheduling as necessary.

### Target Audience
- **Primary Users**: Adults aged 65 and older who own a smartphone device and want an
  intuitive tool to help them stay organized, connected, and safe online.
- **Secondary Users**: Caregivers, family members, and other trusted parties who help manage a
  senior’s daily schedule.

### Core Features & Functionality
- **User Onboarding Process**: A straightforward signup process, focusing on simplicity and
  accessibility, that can be completed by the senior or with the help of a trusted
  secondary user.
- **Senior Management**: Provides caregivers with a centralized platform to securely
  manage a senior’s profile, daily schedule, and other relevant information.
- **Task & Appointment Management**: A simple calendar/checklist interface to create,
  read, update, delete, and track personal tasks and appointments. Offers the ability to
  input task/appointment details such as the date, location, start and end time, and notes.
- **Educational Modules**: Bite-sized lessons, and quizzes that track user progress and teach
  users how to recognize and avoid online scams as well as other common digital threats.

_Future Considerations_
- **Accessibility Features**: Large fonts, high-contrast mode, and simplified navigation.  
- **Stretch Goal**: AI Scam Checker – Seniors paste suspicious text, and the system returns a risk level (Low, Medium, High) with plain-language explanations.


### SeniorHelper Application Contributors

| Contributor Name           | Project Role      | Functional & Component Sub-Team             |
|----------------------------|-------------------|---------------------------------------------|
| Ricky Serrano              | Backend Developer | Educational Modules & Login/Logout Features |
| Britton Sutherland         | Database          | Appointment & Senior Management Features    |
| Dewey Mccrary              | Database          | Appointment Feature                         |
| Lauren Knotts              | Scribe            | Appointment & Educational Modules Features  |
| Baudelaire Messago Ngumouo | Security SME      | Login/Logout & Senior Management Features   |
| Tamia Jenkins              | Test              | Login/Logout Features                       |

### Technology Stack
- Backend: Java + Spring Boot
- Database: PostgreSQL
- Frontend: React (planned for later phase)
- Build Tool: Maven
- Testing: JUnit + cURL API tests

### API Usage
cURL examples for various APIs; remaining tests can be found in SeniorHelper > src > test > curl.

**Appointments API**
-	Create Appointment
```
curl -s -X POST http://localhost:8080/api/appointments \
    -H "Content-Type: application/json" \
    -d '{"title":"Dentist cleaning","notes":"Bring ID","start":"2025-09-10T09:00:00","end":"2025-09-10T09:30:00","location":"Aspen Dental"}'
```
- Invalid Appointment → Expect 400
```
curl -s -X POST http://localhost:8080/api/appointments \
    -H "Content-Type: application/json" \
    -d '{"title":"","start":"2000-01-01T09:00:00","end":"2000-01-01T09:30:00"}'
```
**Authentication API**
-	Login (correct credentials) → Expect 200 OK
```
curl -i -X POST http://localhost:8080/api/auth/login \
    -H "Content-Type: application/json" \
    -d '{"username":"caregiver1","password":"password123"}'
```
-	Logout (with token) → Expect 204 No Content
```
curl -i -X POST http://localhost:8080/api/auth/logout 
    -H "X-AUTH-TOKEN: <TOKEN>"
```

**Educational Modules API**
- Create Module
```
curl -i -X POST http://localhost:8080/api/modules \
    -H "Content-Type: application/json" \
    -d @SeniorHelper/src/test/curl/moduleData.json
```
- Retrieve All Modules
```
curl -i -X GET http://localhost:8080/api/modules
```
