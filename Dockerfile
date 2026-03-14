# https://docs.docker.com/go/dockerfile-user-best-practices
# https://docs.spring.io/spring-boot/reference/packaging/container-images/dockerfiles.html
FROM eclipse-temurin:21-jre-alpine AS setup

WORKDIR /build

ARG NEW_VERSION
ARG JAR_FILE=controller/build/libs/controller-${NEW_VERSION}.jar
COPY ${JAR_FILE} application.jar

FROM setup AS extract-layers

RUN java -Djarmode=tools -jar application.jar extract --layers --destination extracted

FROM extract-layers AS cds-training

WORKDIR /application

COPY --from=extract-layers --chown=appuser:appuser /build/application.jar ./
COPY --from=extract-layers --chown=appuser:appuser /build/extracted/application/ ./
COPY --from=extract-layers --chown=appuser:appuser /build/extracted/dependencies/ ./
COPY --from=extract-layers --chown=appuser:appuser /build/extracted/spring-boot-loader/ ./
COPY --from=extract-layers --chown=appuser:appuser /build/extracted/snapshot-dependencies/ ./

RUN java -XX:ArchiveClassesAtExit=application.jsa \
    -Dspring.context.exit=onRefresh \
    -Dspring.profiles.active=cds-training \
    -jar application.jar

FROM eclipse-temurin:21-jre-alpine AS final-build

ARG UID=10001
RUN adduser \
    --disabled-password \
    --gecos "" \
    --home "/nonexistent" \
    --no-create-home \
    --shell "/sbin/nologin" \
    --uid "${UID}" \
    appuser
USER appuser

WORKDIR /application

COPY --from=cds-training --chown=appuser:appuser /application/ ./

ENTRYPOINT [ "java", "-XX:SharedArchiveFile=application.jsa", "-jar", "application.jar" ]
