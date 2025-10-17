ARG JAVA_VERSION
FROM adoptopenjdk:${JAVA_VERSION}-jre-hotspot
ARG ARCHIVE_NAME
RUN addgroup --system spring && useradd --no-create-home --system -g spring spring
USER spring:spring
COPY ./build/libs/${ARCHIVE_NAME}.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
