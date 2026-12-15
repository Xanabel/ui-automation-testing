# UI Automation Testing

## Описание проекта

Итоговый учебный проект по автоматизации тестирования веб-приложений и мобильных Android-приложений.

В рамках проекта реализовано 10 автоматизированных тестовых сценариев с использованием Java, Selenium WebDriver, Appium и TestNG.

Проект включает веб-автотесты для интернет-магазина Books to Scrape и мобильные автотесты для Android-приложения Wikipedia.

## Объекты тестирования

- **Web:** https://books.toscrape.com/
- **Mobile:** Wikipedia для Android (`org.wikipedia`).

## Используемые технологии

| Технология | Версия |
|---|---|
| Java JDK | 17 |
| Apache Maven | 3.9.16 |
| Selenium WebDriver | 4.28.1 |
| TestNG | 7.10.2 |
| WebDriverManager | 5.9.2 |
| Appium Java Client | 9.4.0 |
| Appium Server | 3.9.1 |
| UiAutomator2 | 8.7.3 |
| Node.js | 24.15.0 |
| Android SDK | API 37 |
| Maven Compiler Plugin | 3.13.0 |
| Maven Surefire Plugin | 3.5.2 |
| IntelliJ IDEA | 2025.2.1 |

## Архитектура проекта

В проекте используется паттерн Page Object Model (POM).

Основные особенности:

- Разделение тестов и логики взаимодействия с интерфейсом.
- Отдельные классы для веб-страниц и мобильных экранов.
- Базовые классы для инициализации и завершения работы драйверов.
- Использование явных ожиданий WebDriverWait.
- Хранение параметров в config.properties.
- Использование проверок TestNG Assert.
- Отдельные TestNG XML-файлы для запуска веб- и мобильных тестовых наборов.

## Структура проекта

```text
ui-automation-testing/
├── src/
│   └── test/
│       ├── java/
│       │   ├── pages/
│       │   │   ├── web/
│       │   │   │   ├── BookPage.java
│       │   │   │   └── CatalogPage.java
│       │   │   └── mobile/
│       │   │       ├── HomePage.java
│       │   │       ├── SearchPage.java
│       │   │       └── ArticlePage.java
│       │   ├── tests/
│       │   │   ├── web/
│       │   │   │   ├── BaseWebTest.java
│       │   │   │   └── CatalogTest.java
│       │   │   └── mobile/
│       │   │       ├── BaseMobileTest.java
│       │   │       └── WikipediaTest.java
│       │   └── utils/
│       │       └── ConfigReader.java
│       └── resources/
│           ├── config.properties
│           ├── testng-web.xml
│           └── testng-mobile.xml
├── pom.xml
├── .gitignore
└── README.md
```

## Тестовые сценарии

### Web — Books to Scrape

| ID | Тестовый сценарий | Статус |
|---|---|---|
| WEB-01 | Проверка главной страницы каталога | PASSED |
| WEB-02 | Переход в категорию Travel | PASSED |
| WEB-03 | Открытие карточки книги и проверка названия | PASSED |
| WEB-04 | Проверка цены и наличия книги | PASSED |
| WEB-05 | Проверка пагинации каталога | PASSED |
| WEB-06 | Возврат на главную страницу | PASSED |

### Mobile — Wikipedia

| ID | Тестовый сценарий | Статус |
|---|---|---|
| MOB-01 | Проверка запуска приложения Wikipedia | PASSED |
| MOB-02 | Поиск статьи Java | PASSED |
| MOB-03 | Открытие статьи и проверка заголовка | PASSED |
| MOB-04 | Очистка поискового запроса | PASSED |

### Подробное описание мобильных сценариев

- **MOB-01:** проверка того, что приложение Wikipedia запущено и его пакет соответствует ожидаемому `org.wikipedia`.
- **MOB-02:** поиск статьи Java и проверка наличия результата и правильности поискового запроса.
- **MOB-03:** открытие статьи Java (programming language), проверка заголовка и наличия кнопки поиска внутри статьи.
- **MOB-04:** очистка поискового поля и проверка отсутствия текста в нём.

## Требования к окружению

### Для запуска веб-тестов

Необходимы:

- Java JDK 17.
- Apache Maven 3.9.16.
- Google Chrome.
- Подключение к интернету.

### Для запуска мобильных тестов

Дополнительно необходимы:

- Node.js и npm.
- Appium Server.
- Драйвер UiAutomator2.
- Android Studio.
- Android SDK.
- Android SDK Platform Tools.
- Android Emulator или реальное Android-устройство.
- Установленное приложение Wikipedia.

## Подготовка мобильного окружения

### 1. Установка Appium

Установить Appium через npm:

```powershell
npm install -g appium@3.9.1
```

### 2. Установка драйвера UiAutomator2

```powershell
appium driver install uiautomator2@8.7.3
```

### 3. Проверка окружения Appium

```powershell
appium driver doctor uiautomator2
```

### 4. Настройка Android SDK

Установить Android Studio, Android SDK, Platform Tools и Android Emulator.

Настроить переменные окружения:

- JAVA_HOME
- ANDROID_HOME

Добавить папку `platform-tools` в системную переменную PATH.

Создать и запустить виртуальное устройство Android через Android Studio.

### 5. Проверка подключения эмулятора

Выполнить команду:

```powershell
adb devices
```

Эмулятор должен отображаться в списке подключённых устройств со статусом `device`.

Пример:

```text
List of devices attached
emulator-5554   device
```

### 6. Установка приложения Wikipedia

Официальные APK-файлы Wikipedia доступны по адресу:

https://releases.wikimedia.org/mobile/android/wikipedia/stable/

В проекте использовался APK:

`wikipedia-50624-r-2026-12-11.apk`

Установить скачанный APK:

```powershell
adb install --no-streaming "путь_к_файлу.apk"
```

После установки необходимо:

1. Запустить Wikipedia вручную.
2. Пройти первоначальные приветственные экраны.
3. Выбрать английский язык.
4. Закрыть необязательные всплывающие окна.

### 7. Запуск Appium Server

В отдельном окне PowerShell выполнить:

```powershell
appium --address 127.0.0.1
```

Во время выполнения мобильных тестов Appium Server и Android Emulator должны оставаться запущенными.

## Конфигурация проекта

Основные настройки хранятся в файле:

`src/test/resources/config.properties`

Содержимое файла:

```properties
# Web settings
base.url=https://books.toscrape.com/
browser=chrome
timeout=10

# Mobile settings
appium.url=http://127.0.0.1:4723/
android.deviceName=Medium Phone API 37.0
android.udid=emulator-5554
android.appPackage=org.wikipedia
mobile.timeout=30
```

При использовании другого Android-устройства необходимо изменить:

- `android.deviceName` — название устройства.
- `android.udid` — идентификатор устройства.

Идентификатор можно получить командой:

```powershell
adb devices
```

## Запуск тестов

Все команды выполняются из корневой папки проекта.

### 1. Запуск веб-тестов через Maven

```powershell
mvn "-Dsurefire.suiteXmlFiles=src/test/resources/testng-web.xml" test
```

### 2. Запуск мобильных тестов через Maven

Перед запуском необходимо включить Android Emulator и Appium Server.

```powershell
mvn "-Dsurefire.suiteXmlFiles=src/test/resources/testng-mobile.xml" test
```

### 3. Запуск всех тестов

Для запуска полного набора из 10 тестов необходимо, чтобы Android Emulator и Appium Server были запущены.

Выполнить:

```powershell
mvn clean test
```

### 4. Запуск через IntelliJ IDEA

1. Открыть проект в IntelliJ IDEA.
2. Загрузить Maven-зависимости.
3. Открыть папку `src/test/resources`.
4. Выбрать `testng-web.xml` или `testng-mobile.xml`.
5. Нажать правой кнопкой мыши.
6. Выбрать Run.

## Результаты тестирования

Тестирование выполнено на Windows 10 x64.

Версия Java: 17.0.12.

Версия Maven: 3.9.16.

Дата последнего контрольного запуска: 15.12.2026.

### Результаты выполнения тестовых наборов

| Набор тестов | Всего | Пройдено | Ошибки | Пропущено |
|---|---:|---:|---:|---:|
| Web | 6 | 6 | 0 | 0 |
| Mobile | 4 | 4 | 0 | 0 |
| Итого | 10 | 10 | 0 | 0 |

### Последний контрольный запуск

Команда:

```powershell
mvn clean test
```

Результат:

```text
Tests run: 10, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS

Total time: 01:29 min

Finished at: 2026-12-15T16:51:32+03:00
```

Все 10 автоматизированных тестов успешно пройдены.

## Отчёты о тестировании

После запуска Maven отчёты находятся в папке:

```text
target/surefire-reports/
```

В папке формируются отчёты о выполнении тестов в форматах TXT, XML и HTML.

При последующих запусках отчёты могут перезаписываться.

## Известные особенности

- Мобильные тесты рассчитаны на английский язык интерфейса Wikipedia.
- Первоначальная настройка приложения Wikipedia должна быть завершена перед запуском тестов.
- Для мобильных тестов необходимы запущенные Android Emulator и Appium Server.
- Для веб-тестов используется браузер Google Chrome.
- Для загрузки ChromeDriver используется WebDriverManager.
- Предупреждения SLF4J, Selenium CDP и Deprecated API, если появляются, не повлияли на успешность проверенных запусков.

## Заключение

В рамках проекта реализовано 10 автоматизированных UI-тестов:

- 6 веб-автотестов с использованием Selenium WebDriver.
- 4 мобильных автотеста с использованием Appium.

Использованы Java, Maven, TestNG и паттерн Page Object Model.

Реализованы отдельные классы страниц, базовые классы тестирования, конфигурационный файл и отдельные TestNG XML-наборы.

Проведён контрольный запуск всех тестов через Maven.

**Итоговый результат: 10 тестов пройдены, ошибок нет. BUILD SUCCESS.**
