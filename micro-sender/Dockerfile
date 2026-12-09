FROM gradle:8.10.2-jdk21 AS build
WORKDIR /app
COPY . .
RUN gradle :micro-sender:bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
ENV JAVA_TOOL_OPTIONS="-Xmx256m"
COPY --from=build /app/micro-sender/build/libs/app.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
