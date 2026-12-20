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

## 7. طريقة تشغيل المشروع

**المتطلبات:** Java JDK وMaven.

1. تحميل المشروع من GitHub:

```bash
git clone https://github.com/ammar643/book-api-lab3.git
```

2. الدخول إلى مجلد المشروع:

```bash
cd book-api
```

3. بناء المشروع على Windows:

```bash
mvnw.cmd clean package
```

4. تشغيل التطبيق:

```bash
mvnw.cmd spring-boot:run
```

يعمل التطبيق على:

`http://localhost:8080`

## 8. تخزين البيانات

يتم تخزين الكتب مؤقتاً باستخدام `ArrayList` في الذاكرة، لذلك تُحذف البيانات عند إيقاف التطبيق أو إعادة تشغيله.
