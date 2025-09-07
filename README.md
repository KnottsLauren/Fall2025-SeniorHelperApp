"# Fall25CourseProject" 

1. Command: Login with missing fields -> expect 400 Bad Request
-----------------------------------------------------------------
curl -i -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d "{}"
-----------------------------------------------------------------
Result:
HTTP/1.1 400
Content-Type: application/json
Transfer-Encoding: chunked
Date: Sat, 06 Sep 2025 19:57:07 GMT
Connection: close
-----------------------------------------------------------------


2. Command: Login with non-existent username -> expect 404 Not Found
-----------------------------------------------------------------
curl -i -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d "{\"username\":\"nope\",\"password\":\"x\"}"
-----------------------------------------------------------------
Result:
HTTP/1.1 404
Content-Type: application/json
Transfer-Encoding: chunked
Date: Sat, 06 Sep 2025 19:57:49 GMT

{"path":"/api/auth/login","message":"User not found","status":404,"timestamp":"2025-09-06T19:57:49.973526800Z"}
C:\Users\ricky>
-----------------------------------------------------------------


3. Command: Login with wrong password -> expect 401 Unauthorized
-----------------------------------------------------------------
curl -i -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d "{\"username\":\"caregiver1\",\"password\":\"WRONG\"}"
-----------------------------------------------------------------
Result:
HTTP/1.1 401
Content-Type: application/json
Transfer-Encoding: chunked
Date: Sat, 06 Sep 2025 19:59:04 GMT

{"path":"/api/auth/login","message":"Invalid credentials","status":401,"timestamp":"2025-09-06T19:59:04.732902700Z"}
C:\Users\ricky>
-----------------------------------------------------------------


4. Command: Login with correct username/password (Happy path) -> expect 200 OK with token (copy token from the response for next command)
-----------------------------------------------------------------
curl -i -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d "{\"username\":\"caregiver1\",\"password\":\"password123\"}"
-----------------------------------------------------------------
Result:
HTTP/1.1 200
Content-Type: application/json
Transfer-Encoding: chunked
Date: Sat, 06 Sep 2025 19:59:26 GMT

{"token":"e35a71f1-cdbd-465d-8853-db0a84442b05","expiresAt":"2025-09-06T20:59:26.578061100Z","user":{"id":"u-1001","displayName":"Care Giver","roles":["CAREGIVER"]}}
-----------------------------------------------------------------


5. Command: Call /me(check user) with real token (replace <TOKEN> with actual token) -> expect 200 OK with user info
-----------------------------------------------------------------
curl -i http://localhost:8080/api/auth/me -H "X-AUTH-TOKEN: <TOKEN>"
-----------------------------------------------------------------
Result:
HTTP/1.1 200
Content-Type: application/json
Transfer-Encoding: chunked
Date: Sat, 06 Sep 2025 20:03:26 GMT

{"id":"u-1001","displayName":"Care Giver","roles":["CAREGIVER"]}
-----------------------------------------------------------------


6. Command: Call /logout with real token (replace <TOKEN> with actual token) -> expect 204 No Content
-----------------------------------------------------------------
curl -i -X POST http://localhost:8080/api/auth/logout -H "X-AUTH-TOKEN: <TOKEN>"
-----------------------------------------------------------------
Result: 
HTTP/1.1 204
Date: Sat, 06 Sep 2025 20:09:36 GMT
-----------------------------------------------------------------
=======
Phase 2 - SeniorHelper Appointments API Testing
------------------------------------------------

Command: Create a valid appointment

curl -s -X POST http://localhost:8080/api/appointments ^
  -H "Content-Type: application/json" ^
  -d "{\"title\":\"Dentist cleaning\",\"notes\":\"Bring ID\",\"start\":\"2025-09-10T09:00:00\",\"end\":\"2025-09-10T09:30:00\",\"location\":\"Aspen Dental\"}"

Result:
{"id":2004,"title":"Dentist cleaning","notes":"Bring ID","start":"2025-09-10T09:00:00","end":"2025-09-10T09:30:00","location":"Aspen Dental"}



Command: Create an appointment with bad data (expect 400)

curl -s -X POST http://localhost:8080/api/appointments ^
  -H "Content-Type: application/json" ^
  -d "{\"title\":\"\",\"start\":\"2000-01-01T09:00:00\",\"end\":\"2000-01-01T09:30:00\"}"

Result:
{"path":"/api/appointments","message":"end: must be a date in the present or in the future","status":400,"timestamp":"2025-09-05T16:11:08.878731100Z"}

