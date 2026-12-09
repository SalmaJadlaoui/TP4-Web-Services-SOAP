# TP4 – Web Services SOAP : EBank

## 1. Présentation du projet

Ce projet a été réalisé dans le cadre de l’**Activité pratique n°4 – Web Services**.

Il consiste à concevoir et à déployer un service web bancaire SOAP avec **Jakarta JAX-WS**, puis à vérifier son fonctionnement à travers un navigateur HTTP et l’outil **SoapUI**. Un client SOAP développé en Java permet également de consommer les opérations exposées par le service.

Le projet est organisé autour de deux applications Maven indépendantes :

- **`enset-bdcc-ws`** : implémentation et publication du service web bancaire.
- **`client-ws`** : génération des classes proxy à partir du WSDL et exécution d'un client SOAP Java.

## 2. Objectifs du TP

Les objectifs réalisés dans ce travail sont les suivants :

- Développer un service web permettant la conversion d'un montant en euros vers les dirhams (DH).
- Exposer une opération permettant de consulter un compte bancaire.
- Exposer une opération permettant de récupérer une liste de comptes bancaires.
- Déployer le service à l'aide du serveur `Endpoint` de JAX-WS.
- Consulter le contrat WSDL à travers un navigateur HTTP.
- Tester les opérations SOAP avec SoapUI.
- Développer un client SOAP Java pour invoquer les opérations du service.

## 3. Technologies et outils utilisés

| Technologie / Outil | Utilisation |
|---|---|
| Java 21 | Développement du service et du client |
| Maven | Gestion des projets et des dépendances |
| Jakarta JAX-WS 4.0.5 | Publication et consommation du service SOAP |
| JAX-WS Maven Plugin 4.0.5 | Génération des classes proxy à partir du WSDL |
| SOAP / XML | Échange des messages entre le client et le service |
| WSDL | Description du contrat du service web |
| SoapUI 5.7.1 | Tests fonctionnels des opérations SOAP |
| Navigateur HTTP | Consultation du document WSDL |
| IntelliJ IDEA | Développement et exécution des applications |
| Visual Studio Code | Préparation et gestion du dépôt Git |

## 4. Organisation du dépôt

Le dépôt regroupe les deux projets Maven et les captures d'écran des étapes réalisées.

```text
TP4-Web-Services-SOAP/
│
├── captures/
│   ├── 01-server-running.png
│   ├── 02-wsdl-browser.png
│   ├── 03-soapui-convert.png
│   ├── 04-soapui-get-account.png
│   ├── 05-soapui-account-list.png
│   └── 06-client-console.png
│
├── client-ws/
│   ├── pom.xml
│   └── src/
│       └── main/
│           └── java/
│               └── client/
│                   └── ClientWS.java
│
├── enset-bdcc-ws/
│   ├── pom.xml
│   └── src/
│       └── main/
│           └── java/
│               ├── server/
│               │   └── JaxWSServer.java
│               └── ws/
│                   ├── BankAccount.java
│                   └── EBankService.java
│
├── .gitignore
└── README.md
```

Les deux applications sont des projets Maven distincts. Chacune possède son propre fichier `pom.xml`.

Les classes proxy utilisées par le client sont générées par le plugin JAX-WS lors de la phase Maven `generate-sources`. Elles sont placées dans le répertoire de génération `target/generated-sources/wsimport` et ne sont donc pas ajoutées manuellement au code source du projet.

## 5. Implémentation du service web bancaire

Le service web est défini dans la classe `EBankService`, appartenant au package `ws`.

Il est déclaré avec l'annotation `@WebService` et expose trois opérations SOAP.

### 5.1. Conversion Euro vers DH

L'opération publiée sous le nom `ConvertEuroToDH` reçoit un montant en euros et retourne son équivalent en dirhams.

Le calcul implémenté dans le service utilise le coefficient fixe suivant :

```java
return mt * 11.4;
```

Exemple de vérification :

| Montant en euros | Résultat en DH |
|---:|---:|
| 43 | 490.2 |

Le coefficient `11.4` est une valeur fixe définie dans le code pour ce TP.

### 5.2. Consultation d'un compte bancaire

L'opération `getAccount` reçoit un identifiant de compte (`id`) et retourne un objet `BankAccount`.

La classe `BankAccount` contient les attributs suivants :

| Attribut | Type Java | Description |
|---|---|---|
| `accountId` | `int` | Identifiant du compte |
| `balance` | `double` | Solde du compte |
| `createdAt` | `Date` | Date de création du compte |

Le solde est généré aléatoirement et la date est créée au moment de l'appel.

### 5.3. Consultation de la liste des comptes

L'opération `accountList` retourne une liste contenant trois objets `BankAccount`, avec les identifiants `1`, `2` et `3`.

Les soldes sont générés aléatoirement lors de l'exécution du service.

**Remarque :** les comptes présentés dans ce TP sont des données générées en mémoire par le service. Aucune base de données n'est configurée dans cette réalisation.

## 6. Déploiement du service avec JAX-WS

La classe `JaxWSServer` assure la publication du service web.

Le déploiement est réalisé à l'aide de :

```java
Endpoint.publish(url, new EBankService());
```

Le service est publié sur l'adresse locale suivante :

```text
http://localhost:8142/
```

Lorsque le serveur démarre correctement, le message suivant apparaît dans la console :

```text
Web service deployed with http://localhost:8142/
```

### Capture – Démarrage du serveur

![Démarrage du serveur JAX-WS](captures/01-server-running.png)

## 7. Consultation et analyse du WSDL

Une fois le serveur démarré, le contrat WSDL est accessible à partir d'un navigateur HTTP à l'adresse :

**http://localhost:8142/?wsdl**

Le document WSDL décrit notamment le service, son interface, son binding SOAP, son point d'accès et les opérations disponibles.

Les principaux éléments identifiés sont :

| Élément WSDL | Nom |
|---|---|
| Service | `EBank` |
| PortType | `EBankService` |
| Binding | `EBankServicePortBinding` |
| Port | `EBankServicePort` |
| Namespace | `http://ws/` |
| Endpoint SOAP | `http://localhost:8142/` |

Les trois opérations exposées sont :

- `ConvertEuroToDH`
- `getAccount`
- `accountList`

Le binding utilise SOAP sur HTTP avec le style `document` et l'utilisation `literal`.

### Capture – Consultation du WSDL dans le navigateur

![WSDL affiché dans le navigateur](captures/02-wsdl-browser.png)

## 8. Tests fonctionnels avec SoapUI

Les opérations du service ont été testées avec **SoapUI 5.7.1**, à partir du WSDL publié par le serveur.

Le projet SoapUI utilise le binding `EBankServicePortBinding`.

### 8.1. Test de l'opération ConvertEuroToDH

Une requête SOAP a été envoyée avec le montant `43`.

Le résultat obtenu est :

```text
490.2
```

![Test de conversion Euro vers DH avec SoapUI](captures/03-soapui-convert.png)

### 8.2. Test de l'opération getAccount

Une requête a été envoyée avec l'identifiant `2`.

La réponse contient les informations du compte demandé, notamment son identifiant, son solde et sa date de création.

![Test de consultation d'un compte avec SoapUI](captures/04-soapui-get-account.png)

### 8.3. Test de l'opération accountList

L'opération `accountList` a été exécutée sans paramètre.

La réponse SOAP contient une liste de trois comptes, identifiés par `1`, `2` et `3`.

![Test de la liste des comptes avec SoapUI](captures/05-soapui-account-list.png)

## 9. Création et exécution du client SOAP Java

Le second projet Maven, `client-ws`, contient la classe `ClientWS`.

La génération des classes proxy est configurée dans le fichier `pom.xml` à l'aide du plugin :

```text
jaxws-maven-plugin 4.0.5
```

Le plugin utilise le WSDL publié par le serveur :

```text
http://localhost:8142/?wsdl
```

La génération est associée à la phase Maven `generate-sources`, avec le package cible `proxy`.

Le client utilise ensuite les classes générées pour obtenir le proxy du service et appeler ses opérations.

La classe `ClientWS` effectue les trois appels suivants :

1. Conversion d'un montant de `6500` euros en dirhams.
2. Consultation du compte ayant l'identifiant `1`.
3. Récupération et affichage de la liste des comptes.

Pour la conversion, le résultat attendu avec le coefficient utilisé dans le service est :

```text
6500 × 11.4 = 74100.0 DH
```

Les soldes et les dates peuvent varier d'une exécution à une autre, car ils sont générés dynamiquement par le serveur.

### Capture – Exécution du client SOAP Java

![Exécution du client SOAP Java](captures/06-client-console.png)

## 10. Procédure d'exécution

### 10.1. Démarrer le serveur

1. Ouvrir le projet `enset-bdcc-ws` dans IntelliJ IDEA.
2. Vérifier que le JDK 21 est sélectionné.
3. Exécuter la classe `server.JaxWSServer`.
4. Vérifier l'apparition du message de déploiement dans la console.

### 10.2. Vérifier le WSDL

Ouvrir un navigateur et accéder à :

```text
http://localhost:8142/?wsdl
```

Le serveur doit rester actif pendant les tests et pendant les appels du client.

### 10.3. Générer les classes proxy du client

1. Ouvrir le projet `client-ws`.
2. Vérifier que le serveur JAX-WS est toujours démarré.
3. Exécuter la phase Maven `generate-sources`.

La commande Maven correspondante, depuis le dossier `client-ws`, est :

```bash
mvn clean generate-sources
```

Cette étape permet de générer les classes Java nécessaires à la communication avec le service.

### 10.4. Exécuter le client Java

Exécuter la classe :

```text
client.ClientWS
```

Le client invoque successivement les trois opérations du service et affiche les résultats dans la console.

**Important :** le serveur doit être lancé avant la génération du client à partir du WSDL et avant l'exécution des appels SOAP.

## 11. Résultats obtenus

Les vérifications réalisées montrent le fonctionnement des trois opérations du service :

| Opération | Vérification effectuée |
|---|---|
| `ConvertEuroToDH` | Conversion de `43` euros vers `490.2` DH dans SoapUI |
| `getAccount` | Retour des informations d'un compte à partir de son identifiant |
| `accountList` | Retour d'une liste de trois comptes |
| Client SOAP Java | Appel des trois opérations depuis `ClientWS` |

Les tests ont été effectués avec SoapUI et avec le client Java.

## 12. Périmètre de la réalisation

Ce dépôt documente les cinq tâches détaillées dans la liste écrite de l'énoncé : création du service, déploiement JAX-WS, consultation du WSDL, tests avec SoapUI et création d'un client SOAP Java.

Les extensions représentées dans le schéma d'architecture de l'énoncé — client .NET, client PHP et intégration Spring Boot — ne sont pas présentées comme réalisées dans ce dépôt.

## 13. Conclusion

Ce TP a permis de mettre en pratique les principales étapes de création et de consommation d'un service web SOAP avec Java et JAX-WS.

La réalisation comprend la définition des opérations bancaires, leur publication avec un serveur JAX-WS, l'exposition et la consultation du contrat WSDL, les tests fonctionnels sous SoapUI ainsi que le développement d'un client Java utilisant les classes proxy générées à partir du WSDL.

Les deux projets Maven et les captures d'écran associées permettent de présenter les différentes étapes de cette réalisation.
