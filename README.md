# Projet JPA – Vente de vélos

Application Spring Boot/JPA qui consulte les bases MySQL `vente` et `production`
fournies dans `vente_velos.sql`. Elle affiche les employés, les produits et le
stock total par produit.

## Prérequis

- JDK 17 ou plus récent
- Maven 3.9+
- MySQL 8.0+ ou MariaDB 10.4+

## 1. Restaurer les bases

Démarrer MySQL, ouvrir un terminal dans le dossier du projet et exécuter :

```powershell
cmd /c "mysql -u root -p < vente_velos.sql"
```

Le script crée et alimente les deux bases `production` et `vente`. Il faut un
compte MySQL autorisé à créer ces bases et à lire les deux schémas. Le dump
fourni utilise maintenant une collation compatible MySQL/MariaDB. Il supprime
puis recrée les tables du dump : ne le relance pas sur des données à conserver.

## 2. Configurer la connexion

Par défaut, l’application se connecte à `localhost:3306`, à la base `vente`,
avec l’utilisateur `root` et un mot de passe vide. Pour utiliser d’autres
paramètres, définir les variables d’environnement `DB_URL`, `DB_USERNAME` et
`DB_PASSWORD`. Exemple PowerShell :

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "votre_mot_de_passe"
```

La configuration ne demande pas à Hibernate de créer ni de modifier les tables.
Les produits et les stocks sont lus dans le schéma `production` depuis la même
instance MySQL.

## 3. Lancer l’application

```powershell
mvn spring-boot:run
```

Ouvrir ensuite `http://localhost:8080/`. Les pages disponibles sont :

- `/employes`
- `/produits`
- `/stocks`

Pour vérifier la compilation et les tests :

```powershell
mvn test
```
