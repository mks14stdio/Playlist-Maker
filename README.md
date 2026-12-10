# Playlist Maker

Android-приложение для поиска музыки, сохранения избранных треков и создания собственных плейлистов.

## Скриншоты

| Поиск треков | Карточка трека | Плейлист |
| :---: | :---: | :---: |
| <img src="docs/search.png" width="240" alt="Экран поиска" /> | <img src="docs/song.png" width="240" alt="Экран трека" /> | <img src="docs/new_playlist.png" width="240" alt="Экран плейлиста" /> |

## Возможности

- Поиск треков через iTunes API (Retrofit + Gson)
- История поисковых запросов
- Добавление треков в «Избранное»
- Создание плейлистов, добавление треков в плейлист, а также удаление
- Экран с подробной информацией о треке
- Светлая и тёмная темы с сохранением выбора пользователя

## Требования

- Android Studio 2026.2.3 или новее
- JDK 25 (входит в комплект Android Studio 2026.2.3)
- Android SDK Platform 37 и соответствующие Build-Tools
- Устройство или эмулятор с Android 10 (API 29) и выше

## Сборка и запуск

1. Клонируйте репозиторий и откройте корневую папку проекта в Android Studio.
2. Дождитесь окончания Gradle Sync. Файл `local.properties` с путём к Android SDK создаётся автоматически; при необходимости укажите `sdk.dir` вручную.
3. Подключите устройство или запустите эмулятор.
4. Нажмите **Run 'app'** (Shift+F10) либо соберите и установите приложение из терминала.

Windows (PowerShell / cmd):

```powershell
gradlew.bat assembleDebug
gradlew.bat installDebug
```

Linux / macOS:

```bash
./gradlew assembleDebug
./gradlew installDebug
```


## Структура проекта

```
app/src/main/java/ru/mks14/playlistmaker/
├── data/          # Retrofit-сервис, Room, DataStore, репозитории, DI-модули
├── domain/        # модели (Track, Playlist) и интерфейсы репозиториев
├── presentation/  # экраны и ViewModel: поиск, избранное, плейлисты, настройки
└── ui/            # MainActivity, навигация, тема и переиспользуемые компоненты
```

- Application ID / namespace: `ru.mks14.playlistmaker`
- Точка входа: `ui.MainActivity`
- DI настроен в `PlayListApplication` через Koin
