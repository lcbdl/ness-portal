ARG JAVA_VERSION=11
FROM adoptopenjdk:${JAVA_VERSION}-jre-hotspot
ARG ARCHIVE_NAME
RUN addgroup --system spring && useradd --no-create-home --system -g spring spring
USER spring:spring
COPY ./build/libs/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
