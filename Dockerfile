FROM python:3.14.3-slim
WORKDIR /app
COPY pyproject.toml ./
COPY src ./src
COPY schemas ./schemas
COPY profiles ./profiles
COPY openapi ./openapi
RUN pip install --no-cache-dir . && useradd --system --uid 10001 kor && mkdir /data && chown kor /data
ENV KOR_CONTRACTS=/app KOR_DATABASE=/data/kor.sqlite3
USER 10001
EXPOSE 8080
CMD ["kor","serve","--host","0.0.0.0"]
