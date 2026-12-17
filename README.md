# Mínim 2 backend · Denúncies

## Què he implementat
- **`Issue.java`** (a `edu.upc.dsa.models`): model amb els camps `date`, `title`, `message` i `sender`.
- **`IssueService.java`** (a `edu.upc.dsa.services`): nou servei REST amb `@Path("/issue")`, `@Singleton` i anotacions Swagger (`@Api`, `@ApiOperation`) amb dues rutes:
    - `POST /issue`: valida que els quatre camps no estiguin buits i afegeix la denúncia a la llista.
    - `GET /issue`: retorna el llistat de denúncies en ordre d'arribada.

## Què funciona
La llista arrenca amb 2 denúncies *dummies* en memòria (`ArrayList`) i manté totes les noves mentre el servidor està encès. Si envio una denúncia vàlida per `POST`, retorna `201` i apareix al `GET` (`200`). Si falta algun camp, retorna `400`. Les dues rutes es poden provar des de Swagger.

## Què queda pendent
Cap tasca de l'EJ4. 
