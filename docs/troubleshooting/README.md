# Troubleshooting

## PostgreSQL Connection Fails

Check that PostgreSQL is running:

```bash
docker compose ps
```

Verify the local datasource settings in `application-local.yml`.

## Port Already In Use

The application uses port `8080` by default. Change `server.port` or stop the process using that port.

## Tests Use PostgreSQL Instead Of H2

Tests should run with the `test` profile through `@ActiveProfiles("test")`. Check `src/test/resources/application-test.yml` if the context fails to load.

## Lombok Is Not Working In The IDE

Enable annotation processing in the IDE and make sure the Lombok plugin is installed when required.
