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
```

## Подписи ролей

### Singleton (Одиночка)
- **`Config`** — «Одиночка»: закрытый конструктор `private Config()` и статический метод `getInstance()`, возвращающий единственный экземпляр.
- Связь `Config ..> Config : Singleton (getInstance)` показывает, что класс сам управляет своим единственным экземпляром.

### Strategy (Стратегия)
- **`ReportFormat`** — «Стратегия»: интерфейс с одним методом `format(List<Station>)`.
- **`TextFormat`, `CsvFormat`, `HtmlFormat`, `JsonFormat`** — «Конкретные стратегии»: реализации интерфейса.
- **`ReportPrinter`** — «Контекст»: хранит `Map<String, ReportFormat>` и делегирует форматирование выбранной стратегии.
- Связь `ReportPrinter o--> ReportFormat : Стратегия` — агрегация: контекст содержит стратегии.
- Связи `ReportFormat <|.. ... : Реализация` — реализации интерфейса.