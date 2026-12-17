FROM eclipse-temurin:21-jdk-noble AS build
WORKDIR /app
COPY ./ ./
RUN chmod u+x ./gradlew
RUN ./gradlew bootJar -x test

FROM eclipse-temurin:21-jre-noble
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080 5005
ENTRYPOINT ["java", "-jar", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005", "app.jar"]