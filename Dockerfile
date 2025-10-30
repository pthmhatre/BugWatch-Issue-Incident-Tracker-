FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/bugwatch-*.jar app.jar
ENV JAVA_OPTS="-XX:+UseG1GC -Xms256m -Xmx512m"
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar --spring.profiles.active=docker"]
