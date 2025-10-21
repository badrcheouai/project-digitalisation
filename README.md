# Digitalisation des services - Monorepo
## Arborescence
```
backend/    # Spring Boot API
frontend/   # Next.js front-end
architecture.md # Document de reference
```

## Lancement backend (profil H2 par defaut)
1. `cd backend`
2. `mvn spring-boot:run`

API disponible sur http://localhost:8090/api

### Utiliser MySQL (XAMPP)
1. Creer une base `digitisation` sur votre MySQL (port 3307 dans XAMPP par defaut).
2. Lancer le backend avec le profil `mysql` :
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=mysql
   ```
   Ajustez `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` ou `SPRING_DATASOURCE_PASSWORD` si necessaire.

## Lancement frontend
1. `cd frontend`
2. `npm install`
3. Copier `.env.local.example` en `.env.local` et modifier l'URL si besoin
4. `npm run dev`

Front accessible sur http://localhost:3005 (consomme l'API sur 8090).
