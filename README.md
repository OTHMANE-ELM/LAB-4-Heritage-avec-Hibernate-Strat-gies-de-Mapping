# LAB-4-Heritage-avec-Hibernate-Strat-gies-de-Mapping


## 📌 Description

Ce laboratoire a pour objectif de :

- Créer un projet **Maven** avec Hibernate et H2 (base en mémoire)
- Implémenter **les trois stratégies d’héritage JPA/Hibernate** :
  - `SINGLE_TABLE`
  - `JOINED`
  - `TABLE_PER_CLASS`
- Comprendre les avantages et inconvénients de chaque stratégie
- Tester des opérations **CRUD** sur des hiérarchies de classes
- Observer le comportement polymorphique des entités

---

## 🧱 Entités et héritage

### 1️⃣ SINGLE_TABLE
- Tous les objets de la hiérarchie sont dans une **seule table**
- Avantages : simple, rapide en lecture
- Inconvénients : beaucoup de colonnes null pour les sous-classes

### 2️⃣ JOINED
- Chaque sous-classe a sa **table séparée**
- Les relations sont jointes par **clé étrangère**
- Avantages : normalisé, peu de colonnes null
- Inconvénients : requêtes plus lentes (jointures)

### 3️⃣ TABLE_PER_CLASS
- Chaque sous-classe a **sa propre table complète**
- Avantages : indépendance des sous-classes
- Inconvénients : requêtes polymorphiques coûteuses
---

## 📊 Diagramme de classe

Le diagramme de classe montre la hiérarchie et les relations :


<img width="697" height="508" alt="1" src="https://github.com/user-attachments/assets/7d905da6-488b-4261-bab0-fd0657e7212b" />
<img width="668" height="471" alt="2" src="https://github.com/user-attachments/assets/458e69b2-fd85-48f3-a29c-522fa11b8ada" />
<img width="747" height="530" alt="3" src="https://github.com/user-attachments/assets/7da8be52-a73e-4625-baa6-0fe695d5b489" />
    

- Exemple : `Vehicule → Voiture / Moto` pour SINGLE_TABLE  
- Exemple : `Employe → Developpeur / Manager` pour JOINED  
- Exemple : `Produit → Livre / Electronique` pour TABLE_PER_CLASS

---

## ⚙️ Fonctionnalités testées

- Création d’objets pour chaque stratégie
- Sauvegarde en base (H2)
- Lecture polymorphique (recherche par classe parente et classe fille)
- Modification et suppression d’objets
- Vérification des différences de structure et comportement entre les stratégies

---

## 🛠 Technologies utilisées

- Java
- Maven
- Hibernate
- H2 (base en mémoire)
- JPA

---

## 🎥 Vidéo d'exécution

Vous pouvez voir la démonstration du projet ici :

👉 [Voir la vidéo d'exécution]

https://github.com/user-attachments/assets/1413c300-0e12-41ac-a8c0-99dd5bbeda16





