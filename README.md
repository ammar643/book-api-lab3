# Book Management API

## 1. نبذة عن المشروع

تطبيق REST API لإدارة الكتب باستخدام Java وSpring Boot، يتيح عرض الكتب وإضافتها وحذفها بصيغة JSON.

يعتمد المشروع على مبدأ الطبقات (Layered Architecture) وحقن الاعتمادية (Dependency Injection).

## 2. التقنيات المستخدمة

- Java
- Spring Boot
- Maven
- REST API
- JSON
- Git وGitHub
- GitHub Actions
- Docker و Docker Compose

## 3. بنية المشروع

```text
com.example.book_api
├── controller
│   └── BookController.java
├── service
│   ├── BookService.java
│   └── BookServiceImpl.java
├── repository
│   ├── BookRepository.java
│   └── InMemoryBookRepository.java
├── model
│   └── Book.java
├── exception
│   ├── BookNotFoundException.java
│   └── InvalidBookException.java
└── BookApiApplication.java
```

يتكون المشروع من ثلاث طبقات:
- **Controller:** استقبال طلبات HTTP وتمريرها إلى Service.
- **Service:** تنفيذ منطق العمل والتحقق من البيانات.
- **Repository:** تخزين الكتب واسترجاعها من الذاكرة.

## 4. بيانات الكتاب

يحتوي الكتاب على الحقول التالية:

`id`, `title`, `author`, `isbn`, `publishedYear`.

## 5. واجهات API

| الطريقة | المسار | الوظيفة |
|---|---|---|
| GET | `/api/books` | عرض جميع الكتب |
| POST | `/api/books` | إضافة كتاب |
| DELETE | `/api/books/{id}` | حذف كتاب حسب رقمه |

مثال لإضافة كتاب:

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "publishedYear": 2008
}
```

## 6. معالجة الأخطاء

- **400 Bad Request:** عند إدخال عنوان أو مؤلف فارغ.
- **404 Not Found:** عند محاولة حذف كتاب غير موجود.

## 7. طريقة التشغيل باستخدام Docker

**المتطلبات:** Git و Docker Desktop فقط (لا حاجة لتثبيت Java أو Maven).

```bash
git clone https://github.com/ammar643/book-api-lab3.git
cd book-api-lab3
docker compose up --build
```

يعمل التطبيق على: <http://localhost:8080/api/books>

لإيقافه اضغط `Ctrl + C` ثم نفّذ:

```bash
docker compose down
```

## 8. تجربة الـ API (PowerShell)

```powershell
# إضافة كتاب (201)
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/books -ContentType "application/json" -Body '{"title":"Clean Code","author":"Robert C. Martin","isbn":"9780132350884","publishedYear":2008}'

# عرض الكتب (200)
Invoke-RestMethod http://localhost:8080/api/books

# حذف كتاب (204)، وإذا لم يكن موجوداً (404)
Invoke-RestMethod -Method Delete -Uri http://localhost:8080/api/books/1
```

## 9. التكامل المستمر (CI)

الملف `.github/workflows/maven.yml` ينفّذ `mvn -B package` عند كل Push إلى الفرع `main`.

## 10. الصور

![نجاح الـ Pipeline](book-api/screenshots/github-actions-success.png)

![التطبيق يعمل عبر Docker](book-api/screenshots/docker-running.png)

## 11. تخزين البيانات

تُخزَّن الكتب في `ArrayList` داخل الذاكرة، لذلك تُحذف عند إيقاف التطبيق.
