# Translator для Android

Независимое нативное Android-приложение-переводчик на Kotlin.

Репозиторий выделен из проекта [riabokonaleksandr73/jarvis](https://github.com/riabokonaleksandr73/jarvis)
и не зависит от его кода и Python-сервера. Исходная точка для изучения функций переводчика:
ветка `feat/translator-rework`, коммит `e77d0dc6863659f219cd141213b96886e3954d4b`.

## Текущее состояние

В репозитории подготовлен **только первый этап — инфраструктура**:

- минимальное нативное приложение на Kotlin (`MainActivity` + XML-разметка);
- Android Gradle Plugin 9.5.3 (встроенная поддержка Kotlin), Gradle 9.9.4, JDK 17;
- `compileSdk = 36`, `targetSdk = 36`, `minSdk = 26`;
- GitHub Actions: сборка debug APK и lint, публикация APK как artifact;
- архитектурная документация и план этапов.

**Функции переводчика на этом этапе не реализованы.** Облачный перевод, интерфейс,
история, голос, настройки, загрузчик моделей и локальный inference runtime описаны
в документации и будут добавляться отдельными PR.

## Структура проекта

```text
.
├── .github/workflows/ci.yml        # сборка debug APK и lint в GitHub Actions
├── app/
│   ├── build.gradle.kts            # настройки Android-приложения
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── kotlin/ru/riabokonaleksandr/translator/MainActivity.kt
│       └── res/                    # разметка, строки, тема, иконка
├── docs/
│   ├── ARCHITECTURE.md             # архитектура, риски и открытые вопросы
│   └── ROADMAP.md                  # план небольших PR
├── gradle/
│   ├── libs.versions.toml          # версии плагинов
│   └── wrapper/                    # Gradle Wrapper 9.9.4
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

## Сборка без Android Studio

Нужны JDK 17 и Android SDK с установленными `platforms;android-36` и
`build-tools;36.0.0`. Android Studio не требуется.

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk

chmod +x gradlew
./gradlew :app:assembleDebug :app:lintDebug
```

Готовый APK появится в `app/build/outputs/apk/debug/app-debug.apk`.
Если `ANDROID_HOME` не задан, путь к SDK можно записать в `local.properties`
(`sdk.dir=...`); этот файл не коммитится.

## CI

Workflow `.github/workflows/ci.yml` запускается на каждый push в `main`, на pull request
в `main` и вручную. Он выполняет:

1. `./gradlew :app:assembleDebug :app:lintDebug`;
2. загрузку `app-debug.apk` как artifact `translator-debug-apk` (срок хранения 14 дней).

## Документация

- [Архитектура, риски и открытые вопросы](docs/ARCHITECTURE.md)
- [План дальнейших этапов](docs/ROADMAP.md)

## Ограничения

- Приложение — нативное (Kotlin/Android SDK). WebView, PWA и HTML-обёртки не используются.
- Python-сервер Jarvis в проект не переносится.
- Модели HY-MT1.5-1.8B и HY-MT3-7B не включаются в APK. Возможная поддержка появится
  только как отдельная загрузка по желанию пользователя.
- Облачный перевод — основной режим, который работает без локальных моделей.
- Следующие этапы не начинаются до проверки и согласования этого PR и архитектуры.
