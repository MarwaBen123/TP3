# README – TP3 : Donjon 2D
Objectif du TP

L’objectif de ce TP est d’aller plus loin dans le moteur de jeu développé précédemment en ajoutant :

=>le chargement d’un niveau depuis un fichier texte,

=>un affichage graphique basé sur un tileset,

=>l’utilisation du polymorphisme pour le rendu,

=>une première animation simple (torches),

=>une gestion des collisions entre le héros et les murs.
1. Chargement d’un niveau depuis un fichier texte:
Un nouveau constructeur de la classe Dungeon a été ajouté afin de permettre la création d’un donjon à partir d’un fichier texte (level1.txt).
<img width="348" height="407" alt="image" src="https://github.com/user-attachments/assets/5809f76b-fee5-465c-932c-eae85c82f0c6" />
Le fichier contient :W pour les murs,des espaces pour le sol,T pour les torches animées.
Le fichier est lu en deux étapes :une première lecture pour déterminer la hauteur et la largeur du niveau,une seconde lecture pour remplir la carte.

2. Séparation logique : collisions / affichage
Deux listes sont utilisées dans la classe Dungeon :
thingsList : utilisée pour la gestion des collisions,renderList : utilisée uniquement pour l’affichage graphique.Cela permet de dissocier clairement la logique du jeu (collisions) du rendu graphique.

3. Gestion du rendu graphique (polymorphisme)
Chaque élément affichable hérite de la classe Things, qui possède une méthode :
public void draw(Graphics g)
Dans la classe GameRenderle rendu est effectué avec :
for (Things t : dungeon.getRenderList()) {
    t.draw(g);
}

4. Animation des torches
Une classe AnimatedThings a été introduite pour gérer les objets animés.
Les torches héritent de cette classe et utilisent un tableau d’images qui contient deux frames.
Un compteur permet d’alterner les images afin de créer une animation simple.
L’animation est rafraîchie grâce à un Timer Swing qui appelle régulièrement repaint().

5.Choix manuel des tuiles (sol, mur, torche)
Les tuiles utilisées pour le sol, les murs et les torches ont été choisies manuellement à partir du tileset.
Un outil de test (TilePicker) a permis de cliquer directement sur l’image du tileset afin d’obtenir les coordonnées (row, col) de chaque tuile.
Ces coordonnées ont ensuite été utilisées dans Dungeon.respawnListOfThings() pour associer :
une tuile spécifique au sol,une tuile spécifique aux murs,deux tuiles distinctes pour l’animation des torches.
Ce choix permet d’obtenir un rendu visuel cohérent et personnalisé.

6. Gestion des collisions
Les murs sont instanciés en tant que SolidThings, ce qui leur associe une HitBox.
Le héros hérite de DynamicThings et ne peut se déplacer que si aucune collision n’est détectée avec un mur.
Une correction a été apportée afin de garantir :la cohérence entre les coordonnées graphiques et les hitbox,une taille du héros adaptée à celle des tuiles, évitant qu’il traverse les murs.

7. Résultat final
Le programme permet :d’afficher un donjon chargé depuis un fichier texte,de déplacer un héros dans ce donjon,de gérer correctement les collisions avec les murs,d’afficher des torches animées,et d’obtenir un rendu graphique propre basé sur un tileset.
Capture jeux:

<img width="965" height="557" alt="image" src="https://github.com/user-attachments/assets/ccd1c0f7-cfed-464e-881f-52016da074ee" />

