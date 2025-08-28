Красивое мультиплатформенное приложение (Desktop, Android, iOS, Web) на Compose Multiplatform с общим UI. Показывает активности из bored-api, поиск и экран деталей.

## Возможности
- Главный экран со списком активностей из фильтра API
- Поиск по типу активности (например, `education`) через `/filter?type=...`
- Добавление случайной активности через `/random`
- Экран деталей по ключу через `/activity/{key}`
- Изображения по теме активности: Met Museum Collection API (CC0)
- Избранное: отметка лайком, экран «Избранное», хранение в Room (Android)
- Нижняя панель навигации (главная/избранное)
- Анимированный градиентный фон; на Android меняет направление при встряхивании устройства
- Оффлайн‑оверлей поверх экранов с кнопкой «Повторить запрос»

API источники:
- Случайная активность: [`https://bored-api.appbrewery.com/random`](https://bored-api.appbrewery.com/random)
- Детали: [`https://bored-api.appbrewery.com/activity/3943506`](https://bored-api.appbrewery.com/activity/3943506)
- Фильтр по типу: [`https://bored-api.appbrewery.com/filter?type=education`](https://bored-api.appbrewery.com/filter?type=education)

## Архитектура
- Clean Architecture слои:
  - Data: `data/` — модели, `BoredApi`, `MetMuseumClient`, `ActivityRepository`
  - Domain: `domain/` — use cases (`GetActivitiesUseCase`, `GetActivityDetailUseCase`, `AddRandomActivityUseCase`)
  - Presentation: `presentation/` — MVI ViewModel'ы (`HomeViewModel`, `DetailViewModel`)
- DI: `di/Di.kt` — модуль Koin, инициализация в `App()`
- Навигация: `ui/Nav.kt` (простая state‑навигация)
- UI экраны: `ui/screens/HomeScreen.kt`, `ui/screens/DetailScreen.kt`
- Компоненты: `ui/components/ActivityImage.kt`

## Сборка и запуск
- Android: запустите `MainActivity`
- Desktop: запустите `composeApp/src/jvmMain/kotlin/dev/lkey/gallery/main.kt`
- iOS: откройте `iosApp/iosApp.xcodeproj`, используйте `MainViewController`
- Web (WASM): задача Gradle `:composeApp:wasmJsBrowserDevelopmentRun`

Зависимости: Ktor client, kotlinx-serialization, Compose Material3, Koin, Coil 3, Room (Android).

### Добавленные технологии
- Koin (DI): модуль и инициализация Koin, внедрение репозитория и use case'ов во ViewModel'и
- MVI: `onEvent` в `HomeViewModel` и `DetailViewModel`, экраны отправляют события и подписываются на `state`
- Met Museum Collection API (без ключа): поиск и загрузка CC0‑изображений произведений искусства, отображение через `ActivityImage`
- Coil 3: загрузка изображений на всех платформах
- BackHandler: multiplatform expect/actual, используется на `DetailScreen`
- Scaffold + innerPadding: добавлен во все экраны
 - Favorites: Room (Android), in‑memory на iOS/WASM/JVM; Bottom bar навигация
 - Offline overlay: единая заглушка и кнопка «Повторить запрос»
 - Animated gradient: переливающийся фон; Android — реагирует на встряхивания

## Заметки по UI
- Используется Material3 и простой стэк‑навигации на состоянии
- Данные подгружаются на `LaunchedEffect`, ошибки отображаются текстом

## Права и платформы
- Android: добавлено `INTERNET` в `AndroidManifest.xml`

## Настройки
- Базовый URL API: `BuildConfig.baseUrl` в `composeApp/src/commonMain/kotlin/dev/lkey/gallery/Platform.kt`