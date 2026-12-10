FROM gradle:8.10.2-jdk21 AS build
WORKDIR /app
COPY . .
RUN gradle :micro-visualizer:bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
ENV JAVA_TOOL_OPTIONS="-Xmx256m"
COPY --from=build /app/micro-visualizer/build/libs/app.jar app.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "app.jar"]
