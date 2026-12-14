# ExpenseTracker

مشروع تتبع مصروفات مكوّن من تطبيقين:

| المجلد | الوصف |
|---|---|
| `app/` | تطبيق أندرويد بـ **Kotlin + Jetpack Compose** (تسجيل دخول، ميزانية، مصروفات، مساعد ذكي). |
| `flutter_app/` | تطبيق **Flutter** لعرض تقارير المصروفات (بحث، تفاصيل، حذف). |
| `docs/` | توثيق المشروع وتفاصيل تنفيذ المتطلبات. |

## الربط بين التطبيقين

التطبيقان منفصلان تمامًا، والتكامل بينهما عبر **الحافظة (Clipboard)** بصيغة JSON:

```
تطبيق الأندرويد  ──[ Copy report ]──▶  Clipboard  ──[ Paste report ]──▶  تطبيق Flutter
```

## التشغيل

### ١) تطبيق الأندرويد

```bash
./gradlew :app:assembleDebug
# أو التثبيت على جهاز متصل
./gradlew :app:installDebug
```

> مفتاح Gemini **مدمج جوه `app/build.gradle.kts`**، فمش محتاج تضيفه.
> ملف `local.properties` (غير مرفوع) بيتولّد تلقائيًا من Android Studio وفيه `sdk.dir` بس.

### ٢) تطبيق Flutter

```bash
cd flutter_app
flutter pub get
flutter run
```

## الاختبارات

```bash
./gradlew :app:testDebugUnitTest   # اختبارات الوحدة (JUnit + Mockito)
cd flutter_app && flutter analyze  # تحليل كود Dart
```

## ملاحظات

- `local.properties` وملفات الأسرار والمفاتيح **غير مرفوعة** (انظر `.gitignore`).
- مجلدات البناء `build/` و`.gradle/` و`.dart_tool/` **غير مرفوعة**.
