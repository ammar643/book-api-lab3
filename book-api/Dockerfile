# المرحلة 1: بناء المشروع باستخدام Maven و Java 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src

# نحتفظ بالمكتبات المنزّلة (cache) ونعيد المحاولة إذا انقطع التنزيل
RUN --mount=type=cache,target=/root/.m2 mvn -B package -DskipTests -Daether.connector.http.retryHandler.count=5

# المرحلة 2: صورة صغيرة للتشغيل فقط
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# تشغيل التطبيق بمستخدم عادي وليس root
USER 1001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]