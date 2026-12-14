# UI Automation Testing

## Описание проекта

Итоговый учебный проект по автоматизации тестирования
веб-приложений и мобильных Android-приложений.

В рамках проекта реализовано 10 автоматизированных
тестовых сценариев с использованием Java, Selenium,
Appium и TestNG.

## Объекты тестирования

- Web: https://books.toscrape.com/
- Mobile: Wikipedia для Android (org.wikipedia).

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
| Maven Surefire Plugin | 3.5.2 |
| IntelliJ IDEA | 2025.2.1 |

## Архитектура проекта

В проекте используется паттерн Page Object Model (POM).

Основные особенности:

- Разделение тестов и логики взаимодействия с интерфейсом.
- Отдельные классы для веб-страниц и мобильных экранов.
- Базовые классы для инициализации и завершения
  работы драйверов.
- Использование явных ожиданий WebDriverWait.
- Хранение параметров в config.properties.
- Использование проверок TestNG Assert.
- Отдельные TestNG XML-файлы для запуска тестовых наборов.

## Структура проекта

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

## Тестовые сценарии

### Web — Books to Scrape

| ID | Тестовый сценарий | Статус |
|---|---|---|
| WEB-01 | Проверка главной страницы каталога | PASSED |
| WEB-02 | Переход в категорию Travel | PASSED |
| WEB-03 | Открытие книги и проверка названия | PASSED |
| WEB-04 | Проверка цены и наличия книги | PASSED |
| WEB-05 | Проверка пагинации каталога | PASSED |
| WEB-06 | Возврат на главную страницу | PASSED |

### Mobile — Wikipedia

| ID | Тестовый сценарий | Статус |
|---|---|---|
| MOB-01 | Проверка запуска Wikipedia | PASSED |
| MOB-02 | Поиск статьи Java | PASSED |
| MOB-03 | Открытие статьи и проверка заголовка | PASSED |
| MOB-04 | Очистка поискового запроса | PASSED |

## Требования к окружению

Для запуска веб-тестов:

- Java JDK 17.
- Apache Maven.
- Google Chrome.
- Подключение к интернету.

Для запуска мобильных тестов дополнительно необходимы:

- Node.js и npm.
- Appium Server.
- Драйвер UiAutomator2.
- Android Studio и Android SDK.
- Запущенный Android Emulator.
- Установленное приложение Wikipedia.

## Подготовка мобильного окружения

### 1. Установить Appium

    npm install -g appium@3.9.1

### 2. Установить драйвер UiAutomator2

    appium driver install uiautomator2@8.7.3

### 3. Проверить окружение

    appium driver doctor uiautomator2

### 4. Настроить Android SDK

Установить Android Studio, Android SDK,
Platform Tools и Android Emulator.

Настроить переменные окружения JAVA_HOME,
ANDROID_HOME и добавить platform-tools
в переменную PATH.

Создать и запустить виртуальное устройство Android.

### 5. Проверить подключение эмулятора

    adb devices

### 6. Установить Wikipedia

Официальные APK-файлы Wikipedia доступны по адресу:

https://releases.wikimedia.org/mobile/android/wikipedia/stable/

В проекте использовался APK:
wikipedia-50624-r-2026-12-11.apk.

Установить скачанный APK:

    adb install --no-streaming "путь_к_файлу.apk"

Запустить Wikipedia вручную, пройти приветственные
экраны, выбрать английский язык и закрыть
необязательные всплывающие окна.

### 7. Запустить Appium Server

    appium --address 127.0.0.1

Во время выполнения мобильных тестов сервер Appium
и эмулятор должны оставаться запущенными.

## Конфигурация

Файл настроек:

    src/test/resources/config.properties

Содержимое:

    base.url=https://books.toscrape.com/
    browser=chrome
    timeout=10

    appium.url=http://127.0.0.1:4723/
    android.deviceName=Medium Phone API 37.0
    android.udid=emulator-5554
    android.appPackage=org.wikipedia
    mobile.timeout=30

При использовании другого Android-устройства
необходимо изменить android.deviceName и android.udid.

Идентификатор устройства можно получить командой:

    adb devices

## Запуск тестов

Все команды выполняются из корневой папки проекта.

### Запуск веб-тестов через Maven

    mvn "-Dsurefire.suiteXmlFiles=src/test/resources/testng-web.xml" test

### Запуск мобильных тестов через Maven

    mvn "-Dsurefire.suiteXmlFiles=src/test/resources/testng-mobile.xml" test

### Запуск всех тестов

При работающем Appium Server и Android Emulator:

    mvn test

### Запуск через IntelliJ IDEA

1. Открыть проект в IntelliJ IDEA.
2. Загрузить Maven-зависимости.
3. Открыть src/test/resources.
4. Нажать правой кнопкой мыши на testng-web.xml
   или testng-mobile.xml.
5. Выбрать Run.

## Результаты тестирования

Тестирование выполнено на Windows 10 x64.

Дата проверки: 15.12.2026.

| Набор тестов | Всего | Пройдено | Ошибки | Пропущено |
|---|---:|---:|---:|---:|
| Web | 6 | 6 | 0 | 0 |
| Mobile | 4 | 4 | 0 | 0 |
| Итого | 10 | 10 | 0 | 0 |

Результат запуска веб-тестов через Maven:

    Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

Результат запуска мобильных тестов через Maven:

    Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

Оба тестовых набора успешно выполнены через
IntelliJ IDEA, TestNG XML и Maven.

## Отчёты о тестировании

После запуска Maven отчёты находятся в папке:

    target/surefire-reports/

При последующих запусках отчёты могут перезаписываться.

## Известные особенности

- Мобильные тесты рассчитаны на английский
  язык интерфейса Wikipedia.
- Первоначальная настройка Wikipedia должна
  быть завершена перед запуском тестов.
- Предупреждения SLF4J, Selenium CDP и Deprecated API
  не повлияли на успешность проверенных запусков.

## Заключение

В рамках проекта реализовано шесть веб-автотестов
и четыре мобильных автотеста.

Использованы паттерн Page Object Model,
конфигурационный файл, явные ожидания,
отдельные тестовые наборы и Maven.

Все 10 автоматизированных тестов успешно пройдены.
