#
# Build stage
#
FROM gradle:9-jdk25 AS build
COPY --chown=gradle:gradle . /home/gradle/src
WORKDIR /home/gradle/src
RUN gradle build --no-daemon

LABEL org.name="MartialGhassi"
#
# Package stage: JRE statt JDK, App laeuft ohne Root-Rechte
#
FROM eclipse-temurin:25-jre
RUN useradd --system --no-create-home --uid 1001 appuser
COPY --from=build /home/gradle/src/build/libs/digishop-0.0.1-SNAPSHOT.jar /app.jar
USER appuser
ENTRYPOINT ["java","-jar","/app.jar"]
