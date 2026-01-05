# HTML2JSON Backend A Spring Boot backend service for converting HTML content to JSON, Text, and Markdown formats using rule-based parsing with Jsoup. Designed with future AI integration in mind. ## 🚀 Features - **Rule-Based HTML Parsing**: Convert HTML tables, headings, paragraphs, and lists to structured formats - **Multiple Output Formats**: JSON, Plain Text, and Markdown - **CORS Enabled**: Ready for frontend integration - **AI-Ready Architecture**: Placeholder endpoints and service structure for future AI integration - **Robust Error Handling**: Clear error messages and validation ## 📋 Prerequisites - Java 17 or higher - Maven 3.6+ or Gradle 7+ - Your favorite IDE (IntelliJ IDEA, Eclipse, VS Code) ## 🛠️ Installation & Setup ### 1. Clone or Create Project
bash
# Create project directory
mkdir html2json-backend
cd html2json-backend
### 2. Build Project
bash
# Using Maven
mvn clean install

# Using Gradle
gradle build
### 3. Run Application
bash
# Using Maven
mvn spring-boot:run

# Using Gradle
gradle bootRun

# Or run the JAR
java -jar target/html2json-backend-1.0.0.jar
The application will start on http://localhost:8080 ## 📡 API Endpoints ### 1. Convert HTML to Format **Endpoint**: POST /api/convert **Request Body**:
json
{
  "html": "<table><tr><th>Name</th><th>Age</th></tr><tr><td>John</td><td>30</td></tr></table>",
  "format": "json"
}
**Response (JSON format)**:
json
{
  "success": true,
  "format": "json",
  "data": [
    {
      "type": "table",
      "tag": "table",
      "content": {
        "headers": ["Name", "Age"],
        "rows": [
          {"Name": "John", "Age": "30"}
        ],
        "rowCount": 1,
        "columnCount": 2
      }
    }
  ],
  "message": "Conversion successful"
}
**Supported Formats**: json, text, markdown ### 2. AI Parse (Future Implementation) **Endpoint**: POST /api/ai-parse **Request Body**:
json
{
  "html": "<div>Complex HTML content...</div>",
  "instruction": "Extract all product prices and names"
}
**Current Response** (Placeholder):
json
{
  "success": false,
  "format": "json",
  "message": "AI parsing not implemented yet. This endpoint is reserved for future AI integration.",
  "data": {
    "status": "coming_soon",
    "receivedHtml": "<div>Complex HTML content...</div>",
    "receivedInstruction": "Extract all product prices and names"
  }
}
### 3. Health Check **Endpoint**: GET /api/health **Response**:
json
{
  "status": "UP",
  "service": "HTML2JSON Backend",
  "features": {
    "ruleBased": true,
    "aiParsing": false
  }
}
## 🏗️ Project Structure
src/main/java/com/html2json/
├── Application.java                    # Main Spring Boot application
├── config/
│   └── WebConfig.java                  # CORS configuration
├── controller/
│   └── HtmlConverterController.java    # REST API endpoints
├── service/
│   ├── ParserService.java              # Jsoup-based HTML parser
│   └── ConverterService.java           # Format conversion coordinator
└── model/
    ├── ParsedElement.java              # Parsed HTML element model
    └── dto/
        ├── ConvertRequest.java         # Convert API request
        ├── ConvertResponse.java        # Convert API response
        ├── AIParseRequest.java         # AI parse request
        └── ErrorResponse.java          # Error response
## 🎯 Supported HTML Elements Currently, the parser handles: - **Tables**: Full table parsing with headers and rows - **Headings**: H1-H6 elements - **Paragraphs**: P elements - **Lists**: UL (unordered) and OL (ordered) lists - **Containers**: DIV, SECTION, ARTICLE elements with nested content ## 🔮 Future AI Integration The codebase is structured for easy AI service integration: ### Integration Points Marked with TODO Comments: 1. **ConverterService.java** - convertWithAI() method placeholder - Ready for AIService injection 2. **HtmlConverterController.java** - /api/ai-parse endpoint with detailed implementation comments - Service injection point prepared 3. **application.properties** - Configuration template for AI API keys - Model selection settings ### Recommended AI Integration Steps: 1. Create AIService.java in service package 2. Add AI provider SDK dependency (OpenAI, Anthropic Claude, etc.) 3. Implement parse(String html, String instruction) method 4. Inject AIService into ConverterService 5. Update /api/ai-parse endpoint to use AIService 6. Add AI configuration to application.properties ## 🧪 Testing ### Using cURL **Test Convert Endpoint**:
bash
curl -X POST http://localhost:8080/api/convert \
  -H "Content-Type: application/json" \
  -d '{
    "html": "<h1>Hello World</h1><p>This is a test.</p>",
    "format": "json"
  }'
**Test AI Parse Endpoint**:
bash
curl -X POST http://localhost:8080/api/ai-parse \
  -H "Content-Type: application/json" \
  -d '{
    "html": "<table>...</table>",
    "instruction": "Extract all data"
  }'
### Using Postman 1. Import the endpoints into Postman 2. Set method to POST 3. Add JSON body 4. Send request ## 🔧 Configuration ### CORS Settings By default, CORS is enabled for: - http://localhost:3000 (React default) - http://localhost:5173 (Vite default) To add more origins, edit WebConfig.java:
java
.allowedOrigins("http://localhost:3000", "http://localhost:5173", "https://yourapp.com")
### Port Configuration Change server port in application.properties:
properties
server.port=9090
## 📦 Dependencies - **Spring Boot 3.2.0**: Web framework - **Jsoup 1.17.2**: HTML parsing - **Lombok**: Reduce boilerplate code - **Spring Validation**: Request validation ## 🐛 Error Handling The API returns standardized error responses:
json
{
  "success": false,
  "message": "Validation failed",
  "error": "{html=HTML content is required}",
  "timestamp": "2025-10-02T10:30:00"
}
Common error scenarios: - Empty HTML content - Invalid format parameter - Malformed HTML (handled gracefully) ## 📝 Example Use Cases ### Parse HTML Table
json
{
  "html": "<table><thead><tr><th>Product</th><th>Price</th></tr></thead><tbody><tr><td>Laptop</td><td>$999</td></tr></tbody></table>",
  "format": "json"
}
### Convert to Markdown
json
{
  "html": "<h1>Title</h1><p>Content here</p><ul><li>Item 1</li><li>Item 2</li></ul>",
  "format": "markdown"
}
### Extract Plain Text
json
{
  "html": "<div><h2>Section</h2><p>Some text</p></div>",
  "format": "text"
}
## 🚀 Deployment ### Build for Production
bash
mvn clean package -DskipTests
### Run Production JAR
bash
java -jar target/html2json-backend-1.0.0.jar
### Docker Deployment (Optional) Create Dockerfile:
dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/html2json-backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
Build and run:
bash
docker build -t html2json-backend .
docker run -p 8080:8080 html2json-backend
## 🤝 Contributing When adding new features: 1. Follow existing code structure 2. Add appropriate TODO comments for AI integration points 3. Update this README with new endpoints 4. Ensure CORS is properly configured ## 📄 License This project is open source and available under the MIT License. ## 🆘 Support For issues or questions: - Check the health endpoint: GET /api/health - Review logs in console output - Verify CORS settings for frontend integration --- **Ready for AI Enhancement**: This backend is designed to easily integrate AI services like OpenAI GPT, Anthropic Claude, or custom models for advanced HTML parsing capabilities. This is the readme.md of the project what is the shit is happening here