# Sorting Algorithm Visualizer

Interactive visualization application for sorting algorithms using JavaFX with database persistence.

## Features

✅ **Three Sorting Algorithms**
- Bubble Sort
- Selection Sort  
- Quick Sort

✅ **Real-time Visualization**
- Array bars with height representing values
- Color-coded visualization (normal/comparing/sorted)
- Adjustable animation speed

✅ **Design Patterns**
- **Strategy Pattern**: Pluggable sorting algorithms
- **Factory Pattern**: Algorithm creation
- **Decorator Pattern**: Execution time measurement
- **Singleton Pattern**: Database manager

✅ **Database Persistence**
- SQLite database for simulation history
- ORMLite ORM for data management
- Track all sorting operations with execution times

✅ **User Interface**
- Control panel with algorithm selection
- Array size configuration (10-1000 elements)
- Animation speed adjustment
- History table with statistics
- Status messages and feedback

## Technology Stack

- **Framework**: JavaFX 21.0.2
- **Database**: SQLite with ORMLite ORM
- **Build Tool**: Maven
- **Java Version**: 17+
- **Logging**: SLF4J + Logback

## Project Structure

```
src/main/java/com/sortingvisualizer/
├── SortingVisualizerApp.java          # Entry point
├── algorithm/                          # Sorting algorithms
│   ├── SortAlgorithm.java            # Interface
│   ├── BaseSort.java                 # Abstract base
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── QuickSort.java
│   └── SwapCallback.java             # Callback interface
├── factory/                            # Factory pattern
│   ├── AlgorithmType.java            # Algorithm enum
│   └── SortFactory.java              # Algorithm factory
├── decorator/                          # Decorator pattern
│   └── SortLoggerDecorator.java      # Execution time measurement
├── database/                           # Database management
│   ├── DatabaseManager.java          # Singleton database manager
│   └── DatabaseConfig.java           # Configuration
├── model/                              # Data models
│   └── SimulationHistory.java        # ORM entity
├── ui/                                 # User interface
│   ├── MainWindow.java               # Main application window
│   ├── SortingVisualizer.java        # Visualization component
│   ├── ControlPanel.java             # Control panel
│   ├── HistoryPanel.java             # History table
│   └── SortingController.java        # Orchestrator
└── util/                               # Utilities
    ├── ArrayGenerator.java           # Array generation
    ├── ColorPalette.java             # Color definitions
    └── Constants.java                # Application constants
```

## Building and Running

### Prerequisites
- Java 17 or higher
- Maven 3.8+

### Build
```bash
mvn clean package
```

### Run with JavaFX Maven Plugin
```bash
mvn javafx:run
```

### Run JAR File
```bash
java -jar target/sorting-visualizer-1.0.0-jar-with-dependencies.jar
```

## Usage

1. **Set Array Size**: Use the spinner to select number of elements (10-1000)
2. **Choose Algorithm**: Select sorting algorithm from dropdown
3. **Adjust Speed**: Drag the animation speed slider (100-900 ms)
4. **Start Sorting**: Click "Mulai" button to begin visualization
5. **Reset**: Click "Reset" to generate new random array
6. **View History**: Check the history panel for past simulations

## Color Legend

- **Blue**: Normal elements
- **Orange/Yellow**: Elements being compared
- **Green**: Sorted elements

## Database Location

The SQLite database is stored at:
```
C:\Users\[YourUsername]\SortingVisualizer\sorting_visualizer.db
```

## SOLID Principles Applied

- **S (Single Responsibility)**: Each class has one reason to change
- **O (Open/Closed)**: Open for extension via new sorting algorithms
- **L (Liskov Substitution)**: All sorters implement SortAlgorithm interface
- **I (Interface Segregation)**: Clean, focused interfaces
- **D (Dependency Inversion)**: Depends on abstractions, not concrete classes

## Performance Considerations

- Separate thread for sorting to keep UI responsive
- Efficient swap callbacks for visual updates
- Database operations on background threads
- Configurable animation delays

## Notes

- The application uses reflection for ORM database mapping
- Some JavaFX warnings about native access are normal on Java 17+
- Animation delays can be adjusted for different data set sizes

## Author

Developed as an educational project to demonstrate OOP concepts, design patterns, and JavaFX UI development.

## License

MIT License - Feel free to use and modify for educational purposes.
