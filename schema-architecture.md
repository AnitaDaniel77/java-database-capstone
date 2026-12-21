# Smart Clinic Management System: Architecture Design

## Section 1: Architecture Summary

The Smart Clinic app is a Spring Boot application built on a three-tier model. The presentation tier serves two kinds of users: Thymeleaf pages for the Admin and Doctor dashboards, rendered on the server as HTML, and REST APIs for modules such as appointments, patient dashboards and patient records, which return JSON so mobile apps or other front ends can use them too. The application tier holds the controllers and a shared service layer where the business rules live, so the same logic runs whether a request comes from a web page or an API call. The data tier uses two databases: MySQL, through Spring Data JPA, for structured data with strict relationships (patients, doctors, appointments and admins), and MongoDB, through Spring Data MongoDB, for flexible prescription documents. Controllers never talk to a database directly. Every request goes controller, then service, then repository. Because each tier is separate, it can be built, tested and scaled on its own, and the app packages neatly into Docker containers for CI/CD pipelines such as GitHub Actions.

## Section 2: Numbered Flow

1. **User interface:** a user opens a Thymeleaf dashboard (Admin or Doctor) in the browser, or a REST client such as the appointments module sends an HTTP request.
2. **Controller layer:** Spring routes the request by URL path and HTTP method. Thymeleaf controllers handle page requests, and REST controllers handle API requests.
3. **Service layer:** the controller hands the work to a service, which applies business rules and validation, for example checking that a doctor is available before booking an appointment.
4. **Repository layer:** the service calls a repository: a JPA repository for MySQL data, or a MongoDB repository for prescriptions.
5. **Database access:** the repository runs the query. MySQL returns rows from the relational tables, and MongoDB returns documents from its collections.
6. **Model binding:** the results are mapped into Java objects: `@Entity` classes for MySQL rows and `@Document` classes for MongoDB records.
7. **Response:** in MVC flows, the controller puts the models into a Thymeleaf template, which renders dynamic HTML. In REST flows, the models (or DTOs built from them) are turned into JSON and sent back in the HTTP response.