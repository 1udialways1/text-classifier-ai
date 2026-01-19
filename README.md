# AI-Assisted Text Classification API

This project is a **Spring Boot backend REST API** that classifies user-provided text into predefined categories using AI-assisted logic and deterministic fallback rules.

The API analyzes the input text and classifies it into one of the following categories:
- Complaint
- Query
- Feedback
- Other

Along with the category, the API also returns a **confidence score** indicating the certainty of the classification.

---

## Tech Stack
- Java 17
- Spring Boot
- Maven
- REST API
- Postman (for testing)

---

## Project Structure

src/main/java/com/example/demo
├── controller
│ └── ClassificationController.java
├── service
│ └── AiClassificationService.java
├── model
│ ├── ClassificationRequest.java
│ └── ClassificationResponse.java
└── ClassifierApplication.java

---

## API Endpoint

### Classify Text

**Endpoint**
POST /api/classify

**Request Body (JSON)**
```json
{
  "text": "I am very unhappy with the customer support service"
}
Response (JSON)
{
  "category": "Complaint",
  "confidence": 0.85
}
Classification Logic

The service analyzes keywords in the input text.

Based on detected intent, it assigns a category:

Complaint → negative or dissatisfaction keywords

Query → question-based keywords

Feedback → positive or appreciation keywords

Other → default fallback

A confidence score is assigned based on the strength of the detected intent.

Confidence values range between 0.6 and 0.95.
Error Handling

Handles missing or invalid request bodies

Returns fallback classification if AI or logic fails

Ensures API stability with predictable responses

How to Run the Project

Clone the repository

Open the project in VS Code or any IDE

Run the application:
bash
mvn spring-boot:run
Server will start at:

http://localhost:8080

How to Test (Postman)

Method: POST

URL:

http://localhost:8080/api/classify


Headers:

Content-Type: application/json


Body:

{
  "text": "How can I reset my password?"
}

Notes

Sensitive configuration such as API keys are managed using environment variables.

The project follows clean separation of concerns (Controller → Service → Model).

---

### Verdict
✅ Content: correct  
✅ Formatting: fixed  
✅ Ready to commit and submit  

If you want, next I can help you **finish the GitHub secret issue cleanly** or **draft the submission email**.


