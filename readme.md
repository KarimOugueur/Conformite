# Conformité — Vérification de documents d'identité

Application Java de **vérification de conformité** de documents d'identité (titres de séjour, cartes d'identité, permis de conduire). Elle permet d'analyser des images de pièces d'identité selon deux modes : **analyse des guilloches** (authenticité de la photo) et **analyse par masque** (alignement et décalage du texte).

---

## Fonctionnalités

### 1. Analyse des guilloches
- Vérification de l'authenticité de la **photo d'identité** sur le document.
- Détection du visage (cascade de Haar / OpenCV) et analyse des **guilloches** (motifs de sécurité) autour de la photo.
- Contrôle que la zone visage n'est pas en couleurs (photo couleur = document suspect).
- **Documents supportés** : carte d'identité française, permis de conduire français, titre de séjour français.

### 2. Analyse par masque
- Vérification de l'**alignement** du texte (détection d'inclinaison via Tess4j).
- Vérification du **décalage** des champs texte (position du premier pixel de texte).
- **Documents supportés** : titre de séjour (scanné avec téléphone ou imprimante), carte d'identité néerlandaise.

---

## Prérequis

- **Java 9** ou supérieur
- **Maven 3.x**
- Fichier **`lbpcascade_frontalface.xml`** (cascade de Haar pour la détection de visage) : à placer dans le répertoire `uploads/` à la racine du projet. Ce fichier est fourni dans les données OpenCV ([opencv/data/lbpcascades/](https://github.com/opencv/opencv/tree/master/data/lbpcascades)).

---

## Structure du projet

```
conformite/
├── Mask/                          # Définitions des masques (coordonnées des champs)
│   ├── TitreSejour_scannerAvecTelephone.json
│   ├── titreSejour_PourLesImpremantes.json
│   └── Carte_ID_Neerlandaise.json
├── src/
│   ├── main/java/
│   │   ├── Interface/             # Fenêtre et menu (Window, WindowManager, AppJava)
│   │   ├── com/passport/application/appjava/  # Analyse, Mask, Tool, Buffobj
│   │   ├── com/guilloches/application/       # Détection guilloches (Detection, France*)
│   │   └── com/utilities/         # ScanManager, Scan
│   └── test/java/                 # Tests unitaires
├── uploads/                       # Créé à l'exécution ; doit contenir lbpcascade_frontalface.xml
├── pom.xml
└── README.md
```

---

## Installation et exécution

### Cloner le dépôt

```bash
git clone https://github.com/<votre-utilisateur>/conformite.git
cd conformite
```

### Créer le répertoire uploads et ajouter la cascade

```bash
mkdir -p uploads
# Télécharger lbpcascade_frontalface.xml depuis OpenCV et le placer dans uploads/
```

### Compiler le projet

```bash
mvn clean compile
```

### Lancer l'application (interface graphique)

```bash
mvn exec:java -Dexec.mainClass="Interface.AppJava"
```

Ou après packaging :

```bash
mvn clean package
java -jar target/conformite-1.0.0-jar-with-dependencies.jar
```

*(À l'exécution, le répertoire courant doit être la racine du projet pour que les chemins `./uploads/` et `Mask/` soient corrects.)*

### Lancer les tests

```bash
mvn test
```

---

## Utilisation

1. Lancer l'application : une fenêtre s'ouvre avec un menu.
2. **Fichier → Ouvrir** : sélectionner une image de document d'identité (JPG, PNG, etc.).
3. **Édition** :
   - **Analyse avec masque** : choisir le type de document (titre de séjour, carte néerlandaise, etc.) puis le sous-type si besoin. L'application vérifie alignement et décalage du texte et affiche les zones en vert (conforme) ou rouge (non conforme).
   - **Analyse des guilloches** : choisir le type de document (carte d'identité, permis, titre de séjour). L'application détecte le visage et les guilloches et affiche le résultat (cadre vert = conforme, rouge = non conforme).

---

## Technologies

- **Java 9**, **Maven**
- **OpenCV** : traitement d'images, détection de visage, masques
- **Tess4j** : calcul d'inclinaison (deskew) pour l'analyse par masque
- **Swing** : interface graphique
- **JUnit**, **AssertJ Swing** : tests

---

## Licence

Projet à usage académique (M1 IL). Voir les auteurs dans les sources.
