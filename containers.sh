docker run --name neo-loan-postgres  \
-e POSTGRES_USER=neo \
-e POSTGRES_PASSWORD=neoneo \
-p 12900:5432 \
postgres:18-alpine
