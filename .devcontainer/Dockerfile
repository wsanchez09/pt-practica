FROM maven:3.9.9-eclipse-temurin-17 AS base

USER root
RUN groupmod --new-name wsanchez ubuntu \
    && usermod --login wsanchez --home /home/wsanchez --move-home --groups wsanchez ubuntu \
    && mkdir -p /workspace /home/wsanchez/.m2 \
    && chown -R wsanchez:wsanchez /workspace /home/wsanchez

ENV MAVEN_CONFIG=/home/wsanchez/.m2
WORKDIR /workspace
USER wsanchez

FROM base AS devcontainer

FROM base AS server
