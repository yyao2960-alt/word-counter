# 📝 Word Counter — Compteur de Mots

## Description

Programme Java qui lit un fichier texte et compte le nombre total de mots qu'il contient.  
Le programme lit le fichier **ligne par ligne**, sépare chaque ligne par des espaces, puis additionne tous les mots pour afficher le total.

Exercice réalisé dans le cadre du cours **UE Projet Informatique 2**.

---

## 🚀 Fonctionnalités

- Lecture d'un fichier texte via un `Scanner` (File Scanner)
- Lecture ligne par ligne dans une `String`
- Séparation de chaque ligne avec l'espace comme délimiteur (`split("\\s+")`)
- Comptage des mots par ligne via la longueur du tableau
- Cumul et affichage du nombre total de mots
- Gestion des erreurs (fichier introuvable, lignes vides)

---

## 📁 Structure du projet

```
word-counter/
│
├── src/
│   └── WordCounter.java     # Code source principal
│
├── test1.txt                # Fichier de test court (5 lignes)
├── test2.txt                # Fichier de test long (10 lignes)
└── README.md                # Documentation du projet
```

---

## ⚙️ Compilation et exécution

### Prérequis
- Java JDK 8 ou supérieur installé
- Terminal / Invite de commandes

### Étapes

**1. Cloner le dépôt**
```bash
git clone https://github.com/VOTRE_USERNAME/word-counter.git
cd word-counter
```

**2. Compiler le programme**
```bash
javac src/WordCounter.java -d out/
```

**3. Exécuter le programme**
```bash
java -cp out WordCounter
```

**4. Entrer le chemin du fichier quand demandé**
```
=== Programme de Comptage de Mots ===
Entrez le chemin du fichier à analyser : test1.txt
```

---

## 🧪 Exemples de tests

### Test avec `test1.txt`
```
--- Analyse en cours... ---
Ligne : "Bonjour tout le monde" → 4 mot(s)
Ligne : "Ceci est un fichier de test" → 6 mot(s)
Ligne : "Java est un langage orienté objet" → 6 mot(s)
Ligne : "Le comptage de mots est utile en traitement du texte" → 10 mot(s)
Ligne : "Fin du fichier" → 3 mot(s)
-----------------------------------
Nombre total de mots : 29
```

### Test avec `test2.txt`
```
Nombre total de mots : 95
```

---

## 🔍 Explication du code

| Étape | Description |
|-------|-------------|
| `new File(filePath)` | Ouvre le fichier cible |
| `new Scanner(file)` | Crée le lecteur de fichier |
| `fileScanner.nextLine()` | Lit chaque ligne dans une String |
| `line.trim().split("\\s+")` | Sépare la ligne par les espaces |
| `words.length` | Compte le nombre de mots dans la ligne |
| `totalWords += wordsInLine` | Additionne les mots de toutes les lignes |

---

## 👤 Auteur

- **Nom :** Votre Nom
- **Cours :** UE Projet Informatique 2
- **Année :** 2025–2026
