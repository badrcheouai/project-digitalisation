# API Contracts – Plateforme de digitalisation

## Students

- `POST /api/students`
  - Body: `registrationNumber`, `firstName`, `lastName`, `email`, `program`
  - Response: `StudentDto`
- `GET /api/students`
- `GET /api/students/{id}`

## Administrative requests

- `POST /api/administrative-requests`
  - Body: `studentId`, `type`, `comment?`
- `GET /api/administrative-requests?status=SUBMITTED`
- `GET /api/administrative-requests/student/{studentId}`
- `PUT /api/administrative-requests/{id}/status?status=APPROVED`

Types `type`: `SCHOOL_CERTIFICATE | SCHOLARSHIP_ATTESTATION | STUDENT_CARD_RENEWAL | TRANSCRIPT | OTHER`  
Status `status`: `DRAFT | SUBMITTED | IN_PROGRESS | APPROVED | REJECTED | COMPLETED`

## Payments

- `POST /api/payments`
  - Body: `studentId`, `amount`, `currency`
- `POST /api/payments/{externalRef}/confirm?success=true`
- `GET /api/payments`

## IT Tickets

- `POST /api/it-tickets`
  - Body: `requesterId`, `subject`, `description`, `priority`
- `PUT /api/it-tickets/{id}/status?status=IN_PROGRESS`
- `GET /api/it-tickets?status=OPEN`

Priority `priority`: `LOW | MEDIUM | HIGH | CRITICAL`  
Status `status`: `OPEN | IN_PROGRESS | RESOLVED | CLOSED`

---

Ces contrats sont consommés par le front-end Next.js via la variable `NEXT_PUBLIC_API_URL` (par défaut `http://localhost:8080/api`).
