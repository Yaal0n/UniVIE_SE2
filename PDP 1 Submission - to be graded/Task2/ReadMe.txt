Encapsulation: 
By bundling data and methods within classes like Task, TaskManager, and User, and controlling access through public methods, the design maintains a clean separation of concerns and protects the internal state of objects.

Abstraction: 
The design abstracts tasks, projects and users into classes, hiding complex implementations and exposing only necessary functionalities, which simplifies the usage and understanding of the design.

Modularity: 
The division into distinct classes for different functionalities (tasks, task management, user handling) enhances modularity, allowing each part of the system to be developed, tested, and maintained independently.

Cohesion and Loose Coupling: 
High cohesion within classes and loose coupling between them ensure that each class has a well-defined purpose without being overly dependent on others, promoting flexibility and ease of maintenance 
(e.g. User is only coupled with TaskManager which handles projects, different design could incorporate coupling between user-taskManager & user-project which would lead to higher coupling and therefore worse maintainability).

Enum: 
I used enums as categories, to enhance correctness and avoid invalid categories.
