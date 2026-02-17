# StitchCraft Studio - Developer Guide

## Development Setup

### Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **SQLite 3**
- **Git**
- **IDE**: IntelliJ IDEA (recommended), Eclipse, or VS Code with Java extensions

### Initial Setup

1. **Clone/Navigate to Project**
   ```bash
   cd /Users/cheeroo/Documents/personal/AI/Claude/Spring/stitchcraft-studio
   ```

2. **Initialize Database**
   ```bash
   ./database/init_database.sh
   ```

3. **Build Project**
   ```bash
   mvn clean install
   ```

4. **Run Application**
   ```bash
   mvn spring-boot:run
   ```

5. **Run Tests**
   ```bash
   mvn test
   ```

## Project Structure

```
src/main/java/com/stitchcraft/studio/
├── StitchCraftStudioApplication.java  # Main application class
├── agent/                              # Runtime agent system
│   ├── AgentOrchestrator.java         # Central orchestrator
│   ├── AgentTask.java                 # Task definition
│   └── AgentResult.java               # Result wrapper
├── config/                            # Configuration classes
│   ├── SecurityConfig.java            # Security setup
│   └── DatabaseConfig.java            # Database config
├── controller/                        # REST & Thymeleaf controllers
│   ├── DashboardController.java
│   ├── InventoryController.java
│   ├── OrderController.java
│   ├── DesignController.java
│   └── AgentController.java
├── model/                             # JPA entities
│   ├── Fabric.java
│   ├── Thread.java
│   ├── Supply.java
│   ├── Customer.java
│   ├── Design.java
│   ├── Order.java
│   ├── Project.java
│   ├── ProjectMaterial.java
│   ├── InventoryTransaction.java
│   ├── AgentLog.java
│   └── AgentHandoff.java
├── repository/                        # Spring Data JPA repositories
│   ├── FabricRepository.java
│   └── ... (one per entity)
├── service/                          # Business logic layer
│   ├── InventoryService.java
│   ├── OrderService.java
│   ├── DesignService.java
│   ├── CustomerService.java
│   └── ProjectService.java
└── exception/                        # Custom exceptions
    ├── ResourceNotFoundException.java
    └── AgentExecutionException.java
```

## Architecture

### Layered Architecture

```
┌─────────────────────────────────────┐
│   Presentation Layer (Controllers)  │
│   - REST APIs                        │
│   - Thymeleaf Views                  │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Service Layer (Business Logic)    │
│   - InventoryService                 │
│   - OrderService                     │
│   - AgentOrchestrator                │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Repository Layer (Data Access)    │
│   - Spring Data JPA                  │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Database Layer (SQLite)            │
└─────────────────────────────────────┘
```

## Adding New Features

### Adding a New Entity

1. **Create Entity Class**
   ```java
   @Entity
   @Table(name = "new_entity")
   @Data
   public class NewEntity {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       private Long id;

       private String name;
       // ... other fields
   }
   ```

2. **Create Repository**
   ```java
   public interface NewEntityRepository extends JpaRepository<NewEntity, Long> {
       List<NewEntity> findByName(String name);
   }
   ```

3. **Create Service**
   ```java
   @Service
   @RequiredArgsConstructor
   public class NewEntityService {
       private final NewEntityRepository repository;

       public List<NewEntity> getAll() {
           return repository.findAll();
       }
   }
   ```

4. **Create Controller**
   ```java
   @Controller
   @RequestMapping("/new-entities")
   public class NewEntityController {
       private final NewEntityService service;

       @GetMapping
       public String list(Model model) {
           model.addAttribute("entities", service.getAll());
           return "new-entity/list";
       }
   }
   ```

5. **Create View**
   ```html
   <!-- src/main/resources/templates/new-entity/list.html -->
   <div th:each="entity : ${entities}">
       <span th:text="${entity.name}"></span>
   </div>
   ```

### Adding a New Agent Operation

1. **Define Operation in AgentOrchestrator**
   ```java
   private AgentResult executeInventoryAgent(AgentTask task) {
       switch (task.getOperation().toLowerCase()) {
           case "new_operation":
               // Implement logic
               Map<String, Object> result = new HashMap<>();
               result.put("data", "value");
               return AgentResult.success("Operation complete", result);
       }
   }
   ```

2. **Create API Endpoint**
   ```java
   @PostMapping("/api/agents/inventory/new-operation")
   public ResponseEntity<AgentResult> newOperation() {
       AgentTask task = AgentTask.builder()
           .agentType("inventory")
           .operation("new_operation")
           .build();
       return ResponseEntity.ok(agentOrchestrator.executeTask(task));
   }
   ```

3. **Add UI Button**
   ```html
   <button onclick="callNewOperation()">New Operation</button>
   ```

4. **Add JavaScript Handler**
   ```javascript
   function callNewOperation() {
       API.post('/api/agents/inventory/new-operation', {})
           .then(result => showNotification('Success', 'success'))
           .catch(error => showNotification('Error', 'danger'));
   }
   ```

## Testing

### Unit Tests

```java
@ExtendWith(MockitoExtension.class)
class ServiceTest {
    @Mock
    private Repository repository;

    @InjectMocks
    private Service service;

    @Test
    void testMethod() {
        // Arrange
        when(repository.findAll()).thenReturn(Arrays.asList(...));

        // Act
        List<Entity> result = service.getAll();

        // Assert
        assertEquals(2, result.size());
    }
}
```

### Integration Tests

```java
@SpringBootTest
@AutoConfigureMockMvc
class ControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testEndpoint() throws Exception {
        mockMvc.perform(get("/api/endpoint"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.data").exists());
    }
}
```

## Database Migrations

For schema changes:

1. Create migration file: `database/migrations/V2__add_new_column.sql`
2. Run migration script
3. Update entity classes
4. Update seed data if needed

## Security

### Authentication

Configured in `SecurityConfig.java`:
- Uses Spring Security
- In-memory user store (for demo)
- Form-based authentication

### Authorization

Add role-based access control:

```java
@PreAuthorize("hasRole('ADMIN')")
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.ok().build();
}
```

## Configuration

### Application Properties

Key configurations in `application.properties`:

```properties
# Database
spring.datasource.url=jdbc:sqlite:database/stitchcraft.db

# JPA
spring.jpa.hibernate.ddl-auto=update

# Logging
logging.level.com.stitchcraft.studio=DEBUG
```

### Environment-Specific Config

Create profile-specific files:
- `application-dev.properties`
- `application-prod.properties`

Run with profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## Debugging

### Enable Debug Logging

```properties
logging.level.com.stitchcraft.studio=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

### Common Issues

**Database locked**: Close other connections to SQLite
**Port 8080 in use**: Change port in `application.properties`
**Build failures**: Run `mvn clean install -U`

## Performance Optimization

### Database Queries

Use JPA efficiently:
```java
@Query("SELECT f FROM Fabric f LEFT JOIN FETCH f.projects WHERE f.id = :id")
Fabric findByIdWithProjects(@Param("id") Long id);
```

### Caching

Add caching to frequently accessed data:
```java
@Cacheable("fabrics")
public List<Fabric> getAllFabrics() {
    return fabricRepository.findAll();
}
```

### Async Processing

Use `@Async` for long-running operations:
```java
@Async
public CompletableFuture<AgentResult> executeAsync(AgentTask task) {
    // Long operation
    return CompletableFuture.completedFuture(result);
}
```

## Deployment

### Build for Production

```bash
mvn clean package -DskipTests
```

### Run JAR

```bash
java -jar target/stitchcraft-studio-1.0.0-SNAPSHOT.jar
```

### Docker Deployment (Future)

Create `Dockerfile`:
```dockerfile
FROM openjdk:21-jdk-slim
COPY target/stitchcraft-studio-1.0.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## Code Style

### Naming Conventions

- **Classes**: PascalCase (e.g., `InventoryService`)
- **Methods**: camelCase (e.g., `getAllFabrics`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_QUANTITY`)
- **Variables**: camelCase (e.g., `fabricList`)

### Annotations

Use Lombok to reduce boilerplate:
```java
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
```

### Documentation

Add JavaDoc for public methods:
```java
/**
 * Retrieves all fabrics with low stock levels
 *
 * @param threshold the quantity threshold
 * @return list of low stock fabrics
 */
public List<Fabric> getLowStockFabrics(BigDecimal threshold) {
    // ...
}
```

## Contributing

1. Create feature branch
2. Make changes
3. Write tests
4. Run `mvn clean install`
5. Commit with descriptive message
6. Create pull request

## Resources

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Thymeleaf Documentation](https://www.thymeleaf.org/documentation.html)
- [SQLite Documentation](https://www.sqlite.org/docs.html)
