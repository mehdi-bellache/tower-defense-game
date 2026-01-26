# l2s4-projet-2026

# Equipe

- BORIS MUTAGOMA
- SERIGNE CISSE 
- Mehdi Bellache 
- Hélio DEQUEKER

# Sujet

[Le sujet 2026](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2026.pdf)

# Livrables

Les paragraphes concernant les livrables doivent être remplis avant la date de rendu du livrable. A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis et/ou les modifications apportées à la modélisation du livrable précédent.

Un lien vers une image de l'UML doit être fourni (une photo d'un diagramme UML fait à la main est suffisant).

## Livrable 1

### Liste des UML

[Paquet Boards](/UMLs/Boards%20Package.png)

![Board](/UMLs/Boards%20Package.png)

[Paquet Util](/UMLs/Util%20Package.png)

![Paquet Utils](/UMLs/Util%20Package.png)

[Cell](/UMLs/Cell.png)

![Cell](/UMLs/Cell.png)


### Atteinte des objectifs

Les objectifs du **livrable 1** étaient les suivants :

- Création des deux types de plateaux.

- Calcul d'un chemin aléatoire sur le plateau en partant d'un bord.



A date du rendu du livrable 1 (Le *21 Janvier 2026*), voici le travail réalisé par personne :

**Mehdi**

- Création des UMLs, classes et documentations de `Cell`et`Position`  

- Création des main `Livrable1a` et `Livrable1b`

**Boris**

- Création des UMLs, classes et documentations de `Cell`, `Position` et `Direction`

- Création des outils de la classe `Board` tel que `getAdjacentCells`, `getNextCellPath` ...

- Création des tests pour `Cell`

**Serigne**

- Création des sous-classes de `Board`, leur documentation ainsi que les tests du paquetage

- Génération du chemin aléatoire pour `ClassicalBoard`

**Hélio**

- Création de la classe abstraite `Board` et sa documentation

- Ajout d'une intérface graphique pour les plateaux et les cellules

- Ajout d'un main debugeur

- Modification des UMLs et des différentes classes pour correspondre à nos décisions évoluantes au fil des scéances



Nous avons décider de séparer nos classes dans 3 paquets, *(Les paquets balloons et towers ne sont pas mentionnés pour le moment)*

- Boards, contenant la classe abstraite `Board` et ses sous-classes, qui sont les différents modes de jeu.

- Cell, contenant la classe, de même nom, `Cell` rempli la grille de Board, elle permet d'implémenter le chemin. 

- Util, contenant les différentes classes "outils", comme
  
  -  `Position`, clarifiant les indices dans le tableau
  
  -  `Direction`, un enumerate simplifiant la génération du chemin



Plus précisément, nous avons fait le choix de représenter le plateau de jeu dans une grille, un tableau à deux dimensions (`Cell[][]`)

De plus, la génération du chemin se déroule pour le moment dans les modes de jeux (sous-classes de `Board`), nous pensons à l'avenir faire une interface définissant les règles générales de la génération de chemin. C'est encore en discussion sur l'interet ou non de cette idée.

### Instructions :

 `git pull`  *placez-vous ensuite dans le dossier `l2s4-projet-2026`*

##### Générer la documentation :

```bash
javadoc -sourcepath src -subpackages towerdefense -d docs
```
> [!NOTE]
> Certains warning peuvent persister, ils ne sont pas majeur pour l'affichage des méthodes principales

##### Compiler les sources :

```bash
javac -sourcepath src src/**/*.java -d classes
```

##### Executer les classes :

**Livrable 1a**
```bash
java -classpath classes/ towerdefense.Livrable1a <args0> <args1>
```
> [!WARNING]
> Au moins un argument est nécessaire (il générera une grille ayant le même nombre de lignes que de colonnes)

**Livrable 1b**
```bash
java -classpath classes/ towerdefense.Livrable1b <args0> <args1> <args2>
```
- Si **un** argument est donné
  - Une grille d'autant de lignes, de colonnes et de chemin sera générée
- Si **deux** arguments sont donnés
  - Une grille de `<args0>` lignes et colonnes sera générée   
  - `<args1>` chemin(s) seront généré
- Si **trois** arguments sont donnés
  - Une grille de `<args0>` lignes et `<args1>` colonnes sera générée   
  - `<args2>` chemin(s) seront généré

##### Compilation des tests :

``` bash
javac -classpath junit-console.jar:classes test/towerdefense/**/*.java
```

##### Execution des tests :

``` bash
java -jar junit-console.jar -classpath test:classes -scan-classpath
```

### Difficultés restant à résoudre
Plus aucune difficultés à résoudre. 
**Bravo à toute l'équipe ! :)**

## Livrable 2

### Atteinte des objectifs

### Difficultés restant à résoudre

## Livrable 3

### Atteinte des objectifs

### Difficultés restant à résoudre

## Livrable 4

### Atteinte des objectifs

### Difficultés restant à résoudre

## Livrable 5

### Atteinte des objectifs

### Difficultés restant à résoudre

## Livrable 6

### Atteinte des objectifs

### Difficultés restant à résoudre

---

# Journal de bord

Le journal de bord doit être rempli à la fin de chaque séance encadrée, et **avant** de quitter la salle. 

Pour chaque semaine on y trouvera :

- ce qui a été réalisé, les difficultés rencontrées et comment elles ont été surmontées (on attend du contenu, pas uniquement une phrase du type "tous les objectifs ont été atteints")
- la liste des objectifs à réaliser d'ici à la prochaine séance encadrée

## Semaine 1

### Ce qui a été réalisé

Réfléxion sur la mise en place du plateau et ses relations avec les différents objets (Tours, ballons)

### Difficultés rencontrées

Réussir à correctement définir les attributs pour les classes, autrement dit, est-ce que nous avons besoin de tel ou tel méthode pour cette classe

### Objectifs pour la semaine et répartition du travail par membre

**Objectif :** N'avoir plus qu'à réfléchir à l'algorithme de génération de chemin

**Répartition :**

- Hélio : Faire l'UML des plateaux et partiellement le code
- Boris : Code sur les cellules et UML
- Mehdi : Code sur les cellules et UML
- Serigne : Création du code pour les plateaux et la documentation.

## Semaine 2

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

**Objectif :**

- Finir les UMLs
- Créer l'algorithme de chemin
- Afficher le plateau 

**Répartition :**

- Hélio & Serigne :
  
  - Compléter l'algorithme de chemin avec les méthodes faites par l'autre partie de l'équipe + documentation
  - Afficher le plateau

- Boris & Mehdi : 
  
  - Calcul des voisins (Dans la classe Position)
  - Finir les UMLs

## Semaine 3

### Ce qui a été réalisé

Nous avons réglé des conflits de fichiers et nous avons réfléchi à l'UML de Balloon ainsi que le pseudo-code de la méthode update

### Difficultés rencontrées

Le conflits entre les fichiers, nous a pris beaucoup de temps. Nous avons donc mis en place de nouvelles règles entre nous afin d'éviter ce genre de désagrément à l'avenir :
- Merge plus souvent sur le main afin d'éviter le merge de branche en branche
- Plus communiquer entre nous, sur qui a fait quoi de manière précise (Via notre discussion privé)
- Se mettre d'accord avant de créer de nouveaux packages
- Faire la doc en même temps que la construction des méthodes (L'ayant construit, il est plus simple de décrire ce qu'elle fait pour les autres)

### Objectifs pour la semaine et répartition du travail par membre

**Objectif :**
- Rendre le livrable en temps et en heures
- Construire la classe Balloon

**Répartition :**
*Répartition temporaire en vue d'une autre réunion ensemble*

- Serigne
    - UML de la classe Balloon
    - Faire les méthodes "simple" de Balloon

- Boris
    - Faire la méthode update 

- Mehdi
    - Faire les tests de la classe Balloon


- Hélio
    - Refaire les UML
    - Finir d'écrire le ReadMe
       
## Semaine 4

### Objectifs pour la semaine et répartition du travail par membre

**Objectif :** Réussir la génération de ballons en gérant la difficulté et faire avancer les ballons sur le plateau

- Serigne
    - Test de Ballon et ses sous-classes

- Boris
    - Mise en place du package `Path` et de la modularité de la génération de chemin (Voir UML architecture Path)
    - Création de la classe `Path`
    - Mise à jour des ArrayList<> par l'objet Path

- Mehdi
    - Création, documentation et tests de la classe Game
    - Corréction Livrable1a / 1b


- Hélio
    - Documentation de Balloon et ses sous-classes
    - Faire les UML une fois prêt


- Tâches communes
  - Se mettre d'accord sur le pseudo-code de `generateBalloon`


### Ce qui a été réalisé

### Difficultés rencontrées

## Semaine 5

### Objectifs pour la semaine et répartition du travail par membre

### Ce qui a été réalisé

### Difficultés rencontrées

## Semaine 6

### Objectifs pour la semaine et répartition du travail par membre

### Ce qui a été réalisé

### Difficultés rencontrées

## Semaine 7

### Objectifs pour la semaine et répartition du travail par membre

### Ce qui a été réalisé

### Difficultés rencontrées

## Semaine 8

### Objectifs pour la semaine et répartition du travail par membre

### Ce qui a été réalisé

### Difficultés rencontrées

## Semaine 9

### Objectifs pour la semaine et répartition du travail par membre

### Ce qui a été réalisé

### Difficultés rencontrées

## Semaine 10

### Objectifs pour la semaine et répartition du travail par membre

### Ce qui a été réalisé

### Difficultés rencontrées

## Semaine 11

### Objectifs pour la semaine et répartition du travail par membre

### Ce qui a été réalisé

### Difficultés rencontrées

## Semaine 12

### Objectifs pour la semaine et répartition du travail par membre

### Ce qui a été réalisé

### Difficultés rencontrées
