# https://docs.docker.com/go/dockerfile-user-best-practices
# https://docs.spring.io/spring-boot/docs/current/reference/html/container-images.html
# https://docs.spring.io/spring-boot/reference/packaging/container-images/dockerfiles.html#packaging.container-images.dockerfiles.cds
FROM eclipse-temurin:21.0.9_10-jre-alpine-3.23 AS extract-layers

WORKDIR /build

ARG NEW_VERSION
ARG JAR_FILE=controller/build/libs/controller-${NEW_VERSION}.jar
COPY ${JAR_FILE} application.jar

RUN java -Djarmode=tools -jar application.jar extract --layers --destination extracted

FROM eclipse-temurin:21.0.9_10-jre-alpine-3.23 AS final-build

ARG UID=10001
RUN adduser \
    --disabled-password \
    --gecos "" \
    --home "/nonexistent" \
    --shell "/sbin/nologin" \
    --no-create-home \
    --uid "${UID}" \
    appuser
USER appuser

WORKDIR /application

COPY --from=extract-layers --chown=appuser:appuser /build/extracted/dependencies/ ./
COPY --from=extract-layers --chown=appuser:appuser /build/extracted/spring-boot-loader/ ./
COPY --from=extract-layers --chown=appuser:appuser /build/extracted/snapshot-dependencies/ ./
COPY --from=extract-layers --chown=appuser:appuser /build/extracted/application/ ./

RUN java -XX:ArchiveClassesAtExit=application.jsa \
    -Dspring.context.exit=onRefresh \
    -Dspring.profiles.active=cds-training \
    -jar application.jar

ENTRYPOINT [ "java", "-XX:SharedArchiveFile=application.jsa", "-jar", "application.jar" ]
