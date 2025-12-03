FROM eclipse-temurin:21-jdk
MAINTAINER dimash
COPY build/libs/endterm-0.0.1-SNAPSHOT.jar endterm.jar
ENTRYPOINT ["java", "-jar", "endterm.jar"]