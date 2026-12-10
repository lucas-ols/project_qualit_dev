# 🎄 Projet R3.04 – Simulation du village du Père Noël

![Java](https://img.shields.io/badge/Java-21-orange)
![Maven](https://img.shields.io/badge/Build-Maven-blue)
![Statut](https://img.shields.io/badge/Statut-en%20développement-yellow)

Simulation d'un jeu s'apparentant à un **« loup-garou » de Noël**, dans lequel vous incarnez le Père Noël et devez gérer un village peuplé de créatures, d'elfes et de visiteurs.

L'objectif pédagogique est d'apprendre la **qualité de développement** (conventions, tests, intégration continue, architecture orientée objet) en construisant un jeu de A à Z.

**Auteurs :** Lucas Ols, Lilian Chevremont et William Seiller.

---

## Sommaire

1. [Aperçu du jeu](#aperçu-du-jeu)
2. [Prérequis](#prérequis)
3. [Installation et lancement](#installation-et-lancement)
4. [Architecture du projet](#architecture-du-projet)
5. [Plan du jeu](#plan-du-jeu)
6. [Conventions de code](#conventions-de-code)
7. [Workflow Git](#workflow-git)
8. [Équipe](#équipe)

---

## Aperçu du jeu

Une partie se déroule en cycles qui se répètent jusqu'à ce qu'une condition de victoire ou de défaite soit atteinte :

1. **Mise en place automatique** des personnages et des bâtiments.
2. **Interactions et effets automatiques** entre les personnages et les lieux.
3. **Tour du Père Noël** (le joueur) : vous prenez vos décisions.
4. **Vérification** des conditions gagnante et perdante.

---

## Prérequis

| Outil | Version |
|-------|---------|
| JDK   | 21 ou supérieur |
| Maven | 3.9 ou supérieur |
| Git   | récent |

Vérification :

```bash
java -version
mvn -version
```

---

## Installation et lancement

```bash
# 1. Cloner le dépôt
git clone <url-du-depot>
cd project_quality_dev

# 2. Compiler
mvn clean compile

# 3. Lancer les tests
mvn test

# 4. Lancer le jeu (adapter le nom de la classe principale)
mvn exec:java -Dexec.mainClass="ChristmasVillage.Main"
```

> 💡 Pour repartir d'une base propre en cas de problème de compilation, supprimez les dossiers `bin/` et `target/` puis relancez `mvn clean compile`.

---

## Architecture du projet

```
project_quality_dev/
├── .github/
│   └── workflows/                  # Intégration continue
├── .settings/                      # Configuration Eclipse/Java
├── .vscode/                        # Configuration VS Code
├── Documents/                      # Documentation du projet
├── src/
│   ├── main/
│   │   └── java/
│   │       └── ChristmasVillage/
│   │           ├── Buildings/      # Bâtiments du village
│   │           │   ├── AireDeJeux.java
│   │           │   ├── Batiment.java
│   │           │   ├── BoutiqueDeJouets.java
│   │           │   ├── BureauxDePoste.java
│   │           │   ├── Chalet.java
│   │           │   ├── Confiseries.java
│   │           │   ├── EcoleDeMagie.java
│   │           │   ├── Enclos.java
│   │           │   ├── MaisonDuPereNoel.java
│   │           │   ├── Reserve.java
│   │           │   ├── TourHorloge.java
│   │           │   └── WorkShop.java
│   │           ├── Behavior/       # Comportements
│   │           │   └── RencontreFunebre.java
│   │           ├── Character/      # Personnages et créatures
│   │           │   ├── BonshommesDeNeige.java
│   │           │   ├── Creature.java
│   │           │   ├── ElfesPostiers.java
│   │           │   ├── EnfantsVisiteurs.java
│   │           │   ├── EspritsDuNord.java
│   │           │   ├── FeesDeNoel.java
│   │           │   ├── Humanoide.java
│   │           │   ├── Lutins.java
│   │           │   ├── Lycanthropes.java
│   │           │   ├── Personnage.java
│   │           │   └── Rennes.java
│   │           ├── Enum/           # Énumérations
│   │           │   ├── Farces.java
│   │           │   ├── Nourriture.java
│   │           │   ├── Proprete.java
│   │           │   └── Sexe.java
│   │           └── Interface/      # Contrats partagés
│   │               ├── Comporter.java
│   │               ├── Divertir.java
│   │               ├── MagieNoel.java
│   │               └── Worker.java
│   ├── test/
│   │   └── java/                   # Tests unitaires (ex. AireDeJeuxTest)
│   └── module-info.java
├── target/                         # Généré par Maven (ignoré par Git)
├── .gitignore
└── pom.xml
```

> Les dossiers `bin/` et `target/` sont générés à la compilation : ils ne doivent pas être versionnés (ajoutez-les au `.gitignore`).

### Les personnages

`Personnage` est la classe de base. Elle se décline en `Humanoide` et `Creature`, dont héritent notamment :

- `Lutins`, `ElfesPostiers`, `FeesDeNoel`
- `BonshommesDeNeige`, `Rennes`
- `Lycanthropes`, `EspritsDuNord`
- `EnfantsVisiteurs`

### Les bâtiments

`Batiment` est la classe de base de tous les lieux du village : `MaisonDuPereNoel`, `Chalet`, `WorkShop`, `BoutiqueDeJouets`, `BureauxDePoste`, `Confiseries`, `EcoleDeMagie`, `AireDeJeux`, `Enclos`, `Reserve` et `TourHorloge`.

---

## Plan du jeu

[![Architecture diagram of lucas-ols/project_qualit_dev](https://gitdiagram.com/lucas-ols/project_qualit_dev/diagram.png)](https://gitdiagram.com/lucas-ols/project_qualit_dev?utm_source=readme&utm_medium=picture)

---

## Conventions de code

| Élément | Convention | Exemple |
|---------|------------|---------|
| Classes | `PascalCase` | `ElfesPostiers` |
| Méthodes | `camelCase` | `getEnergy()` |
| Variables | `snake_case` | `gift_count` |
| Langue du nommage (classes, méthodes, attributs) | Anglais | `Buildings`, `Character` |
| Langue des textes affichés au joueur | Français | `"Le Père Noël arrive !"` |

Règles complémentaires :

- Pas de caractères accentués dans les noms de packages, classes ou fichiers (problèmes d'encodage).
- Une classe = une responsabilité ; privilégier les interfaces pour les comportements partagés.
- Tout nouveau comportement doit être couvert par un test unitaire.

---

## Workflow Git

- La branche `main` reste stable.
- Chaque fonctionnalité ou correction se fait sur une branche dédiée (`feature/...`, `fix/...`).
- Les changements passent par une *pull request* relue par au moins un autre membre.
- Messages de commit clairs et à l'impératif (`Add WorkShop building`).

```bash
git checkout -b feature/ma-fonctionnalite
git add .
git commit -m "Add ma fonctionnalité"
git push origin feature/ma-fonctionnalite
```

---

## Équipe

| Nom | Rôle |
|-----|------|
| Lucas Ols | Développeur |
| Lilian Chevremont | Développeur |
| William Seiller | Développeur |

---

*Projet réalisé dans le cadre du module R3.04 – Qualité de développement.*
