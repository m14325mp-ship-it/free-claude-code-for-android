# Cloud deployment for Free Claude Code (FCC).
# The persistent disk is mounted at /var/data by render.yaml.
FROM python:3.14.10-slim

ENV HOME=/var/data \
    UV_LINK_MODE=copy \
    PYTHONUNBUFFERED=1 \
    FCC_OPEN_BROWSER=false

WORKDIR /app
RUN apt-get update && apt-get install -y --no-install-recommends ca-certificates curl git && rm -rf /var/lib/apt/lists/* \
    && pip install --no-cache-dir uv

COPY pyproject.toml uv.lock README.md LICENSE ./
COPY src ./src
RUN uv sync --frozen --no-dev

EXPOSE 8082
CMD ["uv", "run", "--no-sync", "fcc-server"]
