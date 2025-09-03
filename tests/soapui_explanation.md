# SOAP UI Testing for CatalogService (Task 6)

## Overview
SOAP UI is used to test the CatalogService SOAP endpoint by importing the WSDL and creating test suites with requests, assertions, and mock services.

## Test Cases
1. **GetBookById_Valid**: Test retrieving a book by valid ID (e.g., ID=1).
   - Request: `<getBookByIdRequest><bookId>1</bookId></getBookByIdRequest>`
   - Assertions: XPath Match for book title, HTTP Status 200, Response Time < 200ms.

2. **GetBookById_Invalid**: Test with invalid ID (e.g., ID=999).
   - Request: `<getBookByIdRequest><bookId>999</bookId></getBookByIdRequest>`
   - Assertions: Contains "null" or empty response, HTTP Status 200 (since method returns null).

3. **GetAllBooks**: Test retrieving all books.
   - Request: Empty for getAllBooks.
   - Assertions: XPath Count for books > 0, Schema Compliance with WSDL.

## Assertions Used
- **XPath Match**: Validates specific XML elements (e.g., //book/title).
- **HTTP Status**: Ensures 200 OK.
- **Response SLA**: Checks response time against SLA (sub-200ms).
- **Schema Compliance**: Validates against WSDL schema.

## Explanation for Viva
SOAP UI enables automated testing of SOAP services, simulating client interactions. Test cases cover positive/negative scenarios, ensuring reliability. Assertions verify functional correctness and performance, aligning with SOA governance for SLAs.