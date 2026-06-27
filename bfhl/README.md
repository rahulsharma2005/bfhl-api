# BFHL API — Chitkara Java Round

## ⚡ Before you submit — update your details

Open `src/main/java/com/chitkara/bfhl/service/BfhlServiceImpl.java` and change these 4 constants at the top:

```java
private static final String FULL_NAME   = "your_name";     // e.g. "john_doe" (lowercase, underscore)
private static final String DOB         = "ddmmyyyy";       // e.g. "17091999"
private static final String EMAIL       = "you@example.com";
private static final String ROLL_NUMBER = "ROLLNO123";      // your actual roll number
```

---

## Project Structure

```
bfhl/
├── src/
│   ├── main/java/com/chitkara/bfhl/
│   │   ├── BfhlApplication.java          # Spring Boot entry point
│   │   ├── controller/BfhlController.java # POST /bfhl endpoint
│   │   ├── dto/
│   │   │   ├── BfhlRequest.java           # Request DTO
│   │   │   └── BfhlResponse.java          # Response DTO
│   │   ├── service/
│   │   │   ├── BfhlService.java           # Interface
│   │   │   └── BfhlServiceImpl.java       # Business logic
│   │   └── exception/
│   │       └── GlobalExceptionHandler.java
│   └── test/java/com/chitkara/bfhl/
│       └── BfhlServiceImplTest.java       # JUnit 5 test cases
├── pom.xml
└── render.yaml                            # Render deploy config
```

---

## Run Locally

```bash
# 1. Build
./mvnw clean package

# 2. Run
java -jar target/bfhl-1.0.0.jar

# 3. Test
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a","1","334","4","R","$"]}'
```

Expected response:
```json
{
  "is_success": true,
  "user_id": "your_name_ddmmyyyy",
  "email": "you@example.com",
  "roll_number": "ROLLNO123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

---

## Run Tests

```bash
./mvnw test
```

---

## Deploy to Render (Free)

1. Push this repo to GitHub
2. Go to [render.com](https://render.com) → New → Web Service
3. Connect your GitHub repo
4. Render auto-detects `render.yaml`
5. Deploy → get your URL like `https://bfhl-api.onrender.com`
6. Submit: `https://bfhl-api.onrender.com/bfhl`

## Deploy to Railway

1. Push to GitHub
2. Go to [railway.app](https://railway.app) → New Project → Deploy from GitHub
3. It will detect Java/Maven automatically
4. Set start command: `java -jar target/bfhl-1.0.0.jar`
5. Get your URL and submit with `/bfhl`

---

## Logic Summary

| Input Token | Classification |
|---|---|
| All digits | Number → odd or even |
| All letters | Alphabet → UPPERCASE |
| Anything else | Special character |

**concat_string**: Extract all individual alpha chars in order → reverse → alternating UPPER/lower starting from index 0 (UPPER).

**sum**: Sum of all numeric values as string (not individual digits).

**Numbers**: Always returned as strings (original token preserved).
