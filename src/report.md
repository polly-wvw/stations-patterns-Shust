# Лабораторная работа №5. Шаблоны проектирования на готовом коде

**Вариант:** 3
**Студент:** Шуст
**Группа:** СИ-41

## 1. Найденные шаблоны проектирования

### 1.1 Singleton — `Config`
```java
private static Config instance;
private Config() {}
public static Config getInstance() {
    if (instance == null) instance = new Config();
    return instance;
}
```
**Признак:** закрытый конструктор и статический `getInstance()`.
**Зачем:** единые настройки (название отделения) для всей программы.

### 1.2 Factory — `StationFactory`
```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER: return new Station(name, type, 4);
        case FREIGHT:   return new Station(name, type, 8);
        case SORTING:   return new Station(name, type, 20);
        default: throw new IllegalArgumentException("Неизвестный тип: " + type);
    }
}
```
**Признак:** статический `create(...)`, выбирающий объект по `StationType`.
**Зачем:** скрывает детали создания станции (число путей зависит от типа).

### 1.3 Observer — `StationRegistry` / `StationListener`
```java
private final List<StationListener> listeners = new ArrayList<>();
public void subscribe(StationListener listener) { listeners.add(listener); }
for (StationListener listener : listeners) listener.stationAdded(station);
```
**Признак:** список подписчиков, `subscribe()`, цикл оповещения.
**Зачем:** подписчики узнают о новых станциях без жёсткой связи с реестром.

### 1.4 Strategy — `TariffStrategy`
```java
public interface TariffStrategy {
    double cost(int wagons);
}
```
**Признак:** интерфейс с одним методом и несколько реализаций (`StandardTariff`, `DiscountTariff`).
**Зачем:** подмена способа расчёта стоимости без изменения вызывающего кода.

## 2. Диаграмма классов (Singleton, Strategy)

Файл: `docs/diagram.md` (Mermaid).
- Singleton: `Config` — «Одиночка».
- Strategy: `ReportFormat` — «Стратегия», `TextFormat`/`CsvFormat`/`HtmlFormat`/`JsonFormat` — «Конкретные стратегии», `ReportPrinter` — «Контекст».

## 3. Улучшение кода

### 3.1 Замена цепочки `if` в `ReportPrinter` на Strategy
Введён интерфейс `ReportFormat` с методом `format(List<Station>)`. Ветки `if` вынесены в классы `TextFormat`, `CsvFormat`, `HtmlFormat`. В `ReportPrinter` создана таблица `Map<String, ReportFormat> formats`, заполняемая в конструкторе. Метод `print` вместо цепочки `if` делает:
```java
return formats.get(format).format(stations);
```
(с проверкой на `null` и выбросом `IllegalArgumentException`).

### 3.2 Добавление формата JSON
Создан класс `JsonFormat`, формирующий массив объектов с полями `name`, `type`, `tracks`. Зарегистрирован в `ReportPrinter` под ключом `"json"`.

## 4. Расширение программы
Добавлен формат `json`. Написан тест `jsonFormat`, проверяющий вывод для станции «Речица».

## 5. Вывод
Замена цепочки `if` на Strategy сделала `ReportPrinter` открытым для расширения: новый формат добавляется отдельным классом и одной строкой регистрации в `Map`, без правки существующего кода. Это снижает риск сломать уже работающие форматы и упрощает тестирование — каждый формат можно проверить изолированно. Таблица `Map` заменила ветвление, которое при каждом новом формате приходилось бы править. В целом код стал короче, понятнее и соответствует принципу открытости/закрытости.

## 6. Контрольные вопросы
(подготовьте ответы при защите)