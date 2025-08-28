Красивое мультиплатформенное приложение (Desktop, Android, iOS, Web) на Compose Multiplatform с общим UI. Показывает активности из bored-api, поиск и экран деталей.

## Возможности
- Главный экран со списком активностей из фильтра API
- Поиск по типу активности (например, `education`) через `/filter?type=...`
- Добавление случайной активности через `/random`
- Экран деталей по ключу через `/activity/{key}`

API источники:
- Случайная активность: [`https://bored-api.appbrewery.com/random`](https://bored-api.appbrewery.com/random)
- Детали: [`https://bored-api.appbrewery.com/activity/3943506`](https://bored-api.appbrewery.com/activity/3943506)
- Фильтр по типу: [`https://bored-api.appbrewery.com/filter?type=education`](https://bored-api.appbrewery.com/filter?type=education)

## Архитектура
- Общие модели и репозиторий в `composeApp/src/commonMain/kotlin/dev/lkey/gallery/data/`
  - `ActivityItem` — модель ответа API
  - `BoredApi` — HTTP клиент на Ktor
  - `ActivityRepository` — бизнес‑логика загрузки
- Навигация без сторонних библиотек: `GalleryNavHost` в `ui/Nav.kt`
- Экраны:
  - `HomeScreen` — список, строка поиска, кнопка «Добавить случайную»
  - `DetailScreen` — подробности активности

## Сборка и запуск
- Android: запустите `MainActivity`
- Desktop: запустите `composeApp/src/jvmMain/kotlin/dev/lkey/gallery/main.kt`
- iOS: откройте `iosApp/iosApp.xcodeproj`, используйте `MainViewController`
- Web (WASM): задача Gradle `:composeApp:wasmJsBrowserDevelopmentRun`

Зависимости: Ktor client, kotlinx-serialization, Compose Material3.

## Заметки по UI
- Используется Material3 и простой стэк‑навигации на состоянии
- Данные подгружаются на `LaunchedEffect`, ошибки отображаются текстом

## Права и платформы
- Android: добавлено `INTERNET` в `AndroidManifest.xml`

## Настройки
- Базовый URL API: `BuildConfig.baseUrl` в `composeApp/src/commonMain/kotlin/dev/lkey/gallery/Platform.kt`