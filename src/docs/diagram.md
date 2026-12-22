# Диаграмма классов — вариант 3 (Singleton, Strategy)

```mermaid
classDiagram
    class Config {
        -static Config instance
        -String divisionName
        -Config()
        +static Config getInstance()
        +getDivisionName() String
    }

    class ReportFormat {
        <<interface>>
        +format(List~Station~) String
    }
    class TextFormat {
        +format(List~Station~) String
    }
    class CsvFormat {
        +format(List~Station~) String
    }
    class HtmlFormat {
        +format(List~Station~) String
    }
    class JsonFormat {
        +format(List~Station~) String
    }
    class ReportPrinter {
        -Map~String, ReportFormat~ formats
        +ReportPrinter()
        +print(List~Station~, String) String
    }

    ReportFormat <|.. TextFormat : Реализация
    ReportFormat <|.. CsvFormat : Реализация
    ReportFormat <|.. HtmlFormat : Реализация
    ReportFormat <|.. JsonFormat : Реализация
    ReportPrinter o--> ReportFormat : Стратегия
    Config ..> Config : Singleton (getInstance)
```

**Роли:**
- `Config` — «Одиночка» (Singleton): закрытый конструктор, статический `getInstance()`.
- `ReportFormat` — «Стратегия» (Strategy): интерфейс с одним методом `format`.
- `TextFormat`, `CsvFormat`, `HtmlFormat`, `JsonFormat` — «Конкретные стратегии».
- `ReportPrinter` — «Контекст»: хранит `Map<String, ReportFormat>` и делегирует форматирование.