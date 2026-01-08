# Talaxie – Exemple d’utilisation de tSchemaComplianceCheck (Main / Reject)

Ce repository accompagne [l’article de blog](https://bmdata.fr/blog/tSchemaComplianceCheck/) consacré à l’utilisation du composant **tSchemaComplianceCheck** dans Talaxie, avec un cas concret et un pipeline robuste basé sur le pattern suivant :

**Lire large, valider strict, protéger la PROD**

L’objectif est de montrer comment :
- lire des données hétérogènes sans faire planter les jobs,
- appliquer un **contrat métier strict** dès l’entrée du pipeline,
- séparer proprement les données conformes et non conformes (Main / Reject).

---

## Prérequis

- **Talaxie 202510**  
  Téléchargement : https://deilink.fr/#/download

- Java correctement configuré et fonctionnel avec Talaxie  
- Un environnement local capable de lire des fichiers CSV

---

## Contenu du repository

### 1. Workspace Talaxie

Le repository contient un **workspace Talaxie prêt à l’emploi**, incluant :
- les jobs Talend,
- les sous-jobs de lecture,
- les composants tSchemaComplianceCheck,
- les schémas d’entrée tolérants,
- les schémas de test représentant les contrats métiers stricts.

Le workspace est conçu pour être **importé tel quel** dans Talaxie.

---

### 2. Fichiers sources

Les fichiers CSV utilisés dans l’exemple sont disponibles dans le dossier :

/FICHIERS_EXEMPLES

Ils contiennent volontairement :
- des formats incohérents,
- des types non respectés,
- des valeurs dites humaines (yes, 1, FALSE, etc.),
- des données conformes **et** non conformes.

Objectif : illustrer un cas réaliste du monde réel.

---

## Configuration à adapter (obligatoire)

Avant d’exécuter les jobs, **une configuration doit être adaptée**.

### Variable de contexte

Dans le job principal, ouvre le composant **tJava (PARAMS)** et adapte la variable de contexte suivante :

context.sCheminDossierTravail = C:/Travaux/BMData/tSchemaComplianceCheck

Cette variable doit pointer vers le dossier local contenant les fichiers CSV  
(par exemple le dossier FICHIERS_EXEMPLES sur ta machine).

Sans cette modification, les jobs ne pourront pas accéder aux fichiers sources.

---

## Exécution des jobs

Une fois :
- le workspace importé dans Talaxie,
- la variable sCheminDossierTravail correctement renseignée,

tu peux lancer les jobs directement depuis Talaxie.

Tu observeras :
- les données conformes dans le flux **Main**,
- les données hors-contrat dans le flux **Reject**,
- les messages d’erreur détaillés pour chaque ligne rejetée (errorCode, errorMessage).
