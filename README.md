## Project Details
1. **Project Name**: Bookstore Management System
2. **Description**: A web application to manage bookstore inventory, sales, and customer information.
3. **Technologies Used**:
   - Java
   - Spring Boot
   - MongoDB
   - Maven
   - Junit & Mockito for testing
   - Docker for containerization

## How to download mongodb image in docker
1. Open your terminal and run the following command to pull the MongoDB image from Docker Hub:
   ```
   docker pull mongo
   ```
## Start MongoDB with Username & Password
1. Run the following command to start a MongoDB container with a specified username and password:
   ```
   docker run -d -p 27017:27017 --name mongodb -e MONGO_INITDB_ROOT_USERNAME=admin -e MONGO_INITDB_ROOT_PASSWORD=admin123 mongo
   or
   docker run -d --name mongodb -p 27017:27017 mongo
   ```
   Replace `admin` and `password` with your desired username and password.
2. This command will start a MongoDB container named `mongodb` and map port 27017 of the container to port 27017 on your host machine.
3. You can verify that the container is running by executing:
4. ```
   docker ps
   ```
5. To connect to the MongoDB instance, you can use a MongoDB client or the MongoDB shell with the following connection string:
   ```
   mongodb://admin:password@localhost:27017
   ```
   Make sure to replace `admin` and `password` with the credentials you set in the command above.
6. To stop the MongoDB container, run:
   ```
   docker stop mongodb
   ```
7. To remove the MongoDB container, run:
   ```
   docker rm mongodb
   ```
   
## Bookstore Management System Api
1. **Add a Book**: `POST /api/books`
2. **Get All Books**: `GET /api/books`
3. **Get Book by ID**: `GET /api/books/{id}`
4. **Update Book**: `PUT /api/books/{id}`
5. **Delete Book**: `DELETE /api/books/{id}`
6. **Search Books**: `GET /api/books/search?query={query}`
7. **Add a Customer**: `POST /api/customers`
8. **Get All Customers**: `GET /api/customers`
9. **Get Customer by ID**: `GET /api/customers/{id}`
10. **Update Customer**: `PUT /api/customers/{id}`
11. **Delete Customer**: `DELETE /api/customers/{id}`
12. **Create an Order**: `POST /api/orders`
13. **Get All Orders**: `GET /api/orders`
14. **Get Order by ID**: `GET /api/orders/{id}`
15. **Update Order**: `PUT /api/orders/{id}`
16. **Delete Order**: `DELETE /api/orders/{id}`
17. **Get Orders by Customer ID**: `GET /api/orders/customer/{customerId}`
18. **Get Orders by Book ID**: `GET /api/orders/book/{bookId}`
19. **Get Total Sales**: `GET /api/sales/total`
20. **Get Sales by Date Range**: `GET /api/sales?startDate={startDate}&endDate={endDate}`

## Swagger UI 
1. To access the Swagger UI for the Bookstore Management System API, start the application and navigate to the following URL in your web browser:
   ```
   http://localhost:8080/swagger-ui.html 
   or 
   http://localhost:8080/swagger-ui/index.html
   ```
2. This will open the Swagger UI interface, where you can explore and test the various API endpoints available in the Bookstore Management System. You can click on each endpoint to see the details, including the required parameters, request body, and response format. You can also execute API calls directly from the Swagger UI to see the results in real-time.

## Test mongodb credentials manually
    ```
      docker exec -it mongodb mongosh -u admin -p admin123 --authenticationDatabase admin
    
    ```
