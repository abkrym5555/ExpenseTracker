# المطلوب في الجدول — إزاي اتنفّذ

آخر تحديث: بعد تنفيذ البندين + تطبيق تقارير Flutter.

---

## ١) Agentic Support — من Lab 07 (LLMs)

**الفكرة:** الموديل (Gemini) بيتحكم في التطبيق فعليًا، مش بس بيرد كلام.

| الخطوة في Lab 07 | التنفيذ |
|---|---|
| Step 1 — Which LLM? | Google Gemini |
| Step 2 — Which Model? | `gemini-3.5-flash-lite` (نفس الموديل اللي في سلايد ١٨) |
| Step 3 — API Key | من Google AI Studio، بيتقرأ من `local.properties` → `BuildConfig.GEMINI_API_KEY` (مش في الكود) |
| Step 5 — API Integration | `OkHttp` + `<uses-permission android:name="android.permission.INTERNET"/>` |
| Step 6 — System Prompt | `MainViewModel.systemPrompt()` — بيوصف للموديل التلات أوامر + حالة الحساب الحالية |
| Step 7 — User Prompt | خانة `AI Assistant` في الشاشة الرئيسية |
| Step 8 — Model Response | `AiClient.getResponse()` |
| Step 9 — App Actions | `MainViewModel.perform()` |
| Step 10 — Conversation History | `SessionPrefs.aiHistory()` / `addAiMessage()` — محفوظة في SharedPreferences |

**الأوامر المسموحة للموديل:**

| الأمر | بيعمل إيه في التطبيق |
|---|---|
| `ADD\|title\|amount` | `insertExpense` |
| `SET_BUDGET\|amount` | `saveBudget` |
| `DELETE_LAST` | `deleteExpense` على آخر مصروف |

**شكل الرد:** `I've recorded 250 for groceries. ||ADD|groceries|250.0`
التطبيق بيشيل الأمر ويوري للمستخدم الجملة بس، وينفّذ الأمر.

**أمثلة تجربها في الشاشة الرئيسية:**

```
I spent 80 on groceries
set my budget to 2000
delete the last expense
how much do I have left?
```

**الملفات:**

| الملف | الدور |
|---|---|
| `data/AiClient.kt` | OkHttp + JSON + استخراج الأمر |
| `domain/AiCommand.kt` | التلات أوامر |
| `ui/main/MainViewModel.kt` | `askAi()` · `perform()` · `systemPrompt()` |
| `ui/main/MainScreen.kt` | كارت `AI Assistant` |
| `data/SessionPrefs.kt` | سجل المحادثة |
| `app/build.gradle.kts` | okhttp + `buildConfigField` |
| `local.properties` | `gemini.api.key` |

---

## ٢) Flutter — تطبيق «تقارير» (Lab 08 + 09)

**الفكرة:** تطبيق Flutter مستقل بيقرأ تقرير المصروفات اللي تطبيق الأندرويد بينسخه على الحافظة، ويعرضه كتقارير.

**دورة البيانات:**

```
الأندرويد: زر Copy report  →  ReportJson.build()  →  Clipboard
                                                          │
Flutter:  زر Paste report  ←  Clipboard.getData()  ←───────┘
          →  Report.fromJson()  →  إجمالي + بحث + تفاصيل + حذف
```

**شكل الـ JSON:**

```json
{"username":"nour","budget":2000.0,"totalSpent":305.0,
 "remaining":1695.0,"expenses":[{"title":"Coffee","amount":15.0}]}
```

**ملفات المشروع:**

| الملف | الدور |
|---|---|
| `lib/main.dart` | `main()` + `runApp()` + `MaterialApp` + `ThemeData` |
| `lib/models/expense.dart` | `Expense` + `Report.fromJson()` |
| `lib/screens/home_page.dart` | الشاشة الرئيسية: Paste · ملخص · بحث · قائمة · حذف |
| `lib/screens/detail_screen.dart` | تفاصيل مصروف + `Navigator.pop` |

| Lab 08 | فين |
|---|---|
| `main()` + `runApp()` | `main.dart` |
| `MaterialApp` + `ThemeData` + `useMaterial3` | `main.dart` |
| `Scaffold` + `AppBar` | الشاشتين |
| `StatelessWidget` | `MyApp` · `DetailScreen` |
| `StatefulWidget` + `setState()` | `HomePage` |
| `TextEditingController` | حقل البحث |
| `TextField` + `decoration` | البحث |
| `Column` · `Row` · `Expanded` · `SizedBox` · `Padding` | `home_page.dart` |
| `ElevatedButton` + `onPressed` | Paste · Go Back |

| Lab 09 | فين |
|---|---|
| `ListView.builder` | قائمة المصروفات |
| `Card` + `ListTile` + `onTap` | كل صف |
| `fluttertoast` | `_showToast()` |
| `Navigator.push` / `pop` | التفاصيل |
| فصل الملفات + constructor | `models/` + `screens/` |

**التشغيل:**

```bash
cd flutter_app
export PATH="$HOME/flutter/bin:$PATH"
flutter pub get
flutter run
```

**التحليل:**

```bash
flutter analyze     # نضيف
```

**الاستخدام:**

1. افتح تطبيق الأندرويد → دوس `Copy report` (جنب كلمة Transactions).
2. افتح تطبيق Flutter → دوس `Paste report`.
3. هيظهر الملخص + القائمة. تقدر تبحث بالاسم، تدوس على صف تشوف التفاصيل، أو 🗑 تحذف.

---

## ٣) Stretch: JUnit + Mockito — من Lab 06

**٢٧ اختبار ناجح + ١ اختبار شبكة اختياري (بيتخطّى تلقائيًا):**

```bash
./gradlew :app:testDebugUnitTest
```

| ملف الاختبار | بيغطي |
|---|---|
| `MoneyFormatTest` (٥) | `assertEquals` · `assertNotEquals` على `money()` |
| `MainUiStateTest` (٥) | منطق الميزانية: تعدّي · نص الميزانية · مفيش ميزانية · تجميع · `@BeforeClass`/`@AfterClass` |
| `BudgetServiceTest` (٦) | `@Mock` · `@InjectMocks` · `MockitoAnnotations.openMocks` · `when().thenReturn()` · `verify()` · `verifyNoInteractions()` |
| `AiCommandParseTest` (٧) | تحليل رد Gemini الحقيقي (Lab 07) |
| `ReportJsonTest` (٣) | شكل تقرير JSON المشترك مع تطبيق Flutter |
| `ExampleUnitTest` (١) | اختبار القالب الافتراضي |
| `AiClientLiveTest` (١، skipped) | اتصال حقيقي بالـ API لو `GEMINI_API_KEY` متحدد |

**الـ Dependency Injection** اللي اتضافت (وهي اللي خلّت الـ Mockito ممكن):

```kotlin
interface SessionStore { fun budgetFor(username: String): Double; fun saveBudget(value: Double) }
class SessionPrefs(...) : SessionStore            // التنفيذ الحقيقي

class BudgetService(private val store: SessionStore)   // ← بتتحقن من الـ constructor
```

---

## الملفات الجديدة كلها

```
app/src/main/java/com/example/expensetracker/
├── data/AiClient.kt
├── domain/AiCommand.kt
├── domain/SessionStore.kt
├── domain/BudgetService.kt
└── domain/ReportJson.kt

app/src/test/java/com/example/expensetracker/
├── AiClientLiveTest.kt
├── AiCommandParseTest.kt
├── BudgetServiceTest.kt
├── MainUiStateTest.kt
├── MoneyFormatTest.kt
└── ReportJsonTest.kt

flutter_app/                ← تطبيق التقارير (Lab 08 + 09)
├── lib/main.dart
├── lib/models/expense.dart
├── lib/screens/home_page.dart
├── lib/screens/detail_screen.dart
```
