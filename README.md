# GexArch Sample Project

## Общая информация

**GexArch Sample** — демонстрационный проект, реализующий **hexagonal (ports & adapters) архитектуру** на Java 21 с использованием Spring Boot, JPA и Kafka (опционально).
Проект сделан в виде **многомодульного Maven-проекта**, чтобы показать правильное разделение слоев и масштабируемую структуру.

---

## Архитектура проекта

Проект построен по **hexagonal архитектуре**, где каждый слой имеет свои обязанности:

```
                +----------------+
                |    REST API    |  <- adapter-rest
                +----------------+
                        |
                        v
                +----------------+
                |  Application   |  <- сервисы, бизнес-логика orchestration
                +----------------+
                        |
                        v
                +----------------+
                |     Core       |  <- доменные сущности + бизнес-правила
                +----------------+
                        |
                        v
                +----------------+
                |  Persistence   |  <- adapter-persistance, JPA
                +----------------+
```

### Слои

1. **Core (core)**

    * Доменные сущности (`Bank`, `Transaction`, и др.)
    * Порты (интерфейсы репозиториев/сервисов)
    * Не зависит от Spring или других библиотек инфраструктуры

2. **Application (application)**

    * Слой сервисов, связывающий **core порты** с инфраструктурой
    * Содержит сервисы (`BankServiceImpl`) с бизнес-логикой
    * Здесь можно использовать `@Service` и внедрение зависимостей через Spring

3. **Adapters (adapter-rest, adapter-persistance)**

    * **adapter-rest**: REST контроллеры, точки входа, DTO, конвертация данных
    * **adapter-persistance**: JPA репозитории, реализация портов из core

4. **Bootstrap (bootstrap)**

    * Точка входа приложения (`Application.java`) с `@SpringBootApplication`
    * Собирает **fat-jar** для запуска приложения

5. **BOM (bom)**

    * Содержит версии зависимостей для всего проекта
    * Используется через `<dependencyManagement>` во всех модулях
    * Позволяет не указывать версии для Spring, Lombok, H2 и т.д. в каждом модуле

---

## Multi-module структура

```
gex_arch_sample/
│
├─ core/                 # Доменные сущности, порты, бизнес-правила
├─ application/          # Сервисы, использование портов
├─ adapter-persistance/  # JPA реализации репозиториев
├─ adapter-rest/         # REST контроллеры
├─ bootstrap/            # Точка входа приложения, сборка fat-jar
├─ bom/                  # BOM с версиями зависимостей
├─ pom.xml               # Parent POM, объединяет все модули
└─ README.md
```

---

## Технологии

* Java 21
* Spring Boot 3.3.2
* Spring Data JPA
* H2 Database (для демо)
* Maven Multi-Module
* Lombok
* (Kafka, если планируется асинхронная обработка)

---

## Сборка и запуск

1. Сборка всех модулей:

```bash
mvn clean install
```

2. Запуск приложения:

```bash
java -jar bootstrap/target/bootstrap-1.0-SNAPSHOT.jar
```

3. Пример запроса к REST API:

```bash
curl -X POST "http://localhost:8080/banks?bik=321321&name=Test Bank"
```

---

## Принципы проектирования

* **Hexagonal architecture**: изоляция доменной логики от инфраструктуры
* **Ports & Adapters**: core не зависит от Spring, JPA, REST
* **Multi-module Maven project**: удобство масштабирования и сборки
* **BOM**: централизованное управление версиями зависимостей
* **Fat-jar через bootstrap**: единая точка запуска приложения

---

## Как расширять

* Добавлять новые сущности в `core`
* Реализовывать новые сервисы в `application`
* Подключать новые адаптеры (Kafka, gRPC) в отдельные модули
* Расширять REST API через `adapter-rest`
* Не трогать core при добавлении инфраструктурных зависимостей
