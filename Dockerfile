# Берёт УЖЕ собранный артефакт (mvn clean package -DskipTests) и запускает его.
# Для JSP нужен WAR. Если у тебя packaging=jar — замени *.war на *.jar.
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/*.war app.war
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.war"]
