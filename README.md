# ArchiSI

## TP Vehicule — Réponses aux questions

### Question 1 : `VehiculeResponseDTO` contient l'`id` et le `statut`, alors que `VehiculeRequestDTO` ne les contient pas. Pourquoi ?

Parce que `VehiculeRequestDTO` représente uniquement les données que l'utilisateur a le droit de saisir lors de la création d'un véhicule. L'`id` est généré automatiquement par la base de données (`GenerationType.IDENTITY`), et le `statut` initial est imposé côté serveur (fixé à `DISPONIBLE` dans `VehiculeMapper`), donc le client ne doit pas pouvoir les envoyer ou les falsifier dans sa requête.  
À l'inverse, `VehiculeResponseDTO` sert à renvoyer le résultat au client après la création ou la consultation : il faut donc lui retourner l'`id` généré (utile pour les appels suivants) ainsi que le `statut` du véhicule.

### Question 2 : Pourquoi la conversion `toDto` doit-elle s'exécuter dans la méthode `@Transactional` du service et pas dans le contrôleur ?

Parce que la session Hibernate / le contexte de persistance est ouvert pendant l'exécution de la méthode `@Transactional` du service. Lorsque `toDto` accède aux relations du véhicule (`vehicule.getAgence().getNom()` et `vehicule.getEquipements()`), ces associations (notamment en chargement `LAZY`) peuvent encore être chargées par Hibernate sans erreur.  
Si la conversion était faite dans le contrôleur, la transaction et la session Hibernate seraient déjà fermées, ce qui pourrait déclencher une `LazyInitializationException`. De plus, faire le mapping dans le service respecte l'architecture en couches en évitant de faire remonter des entités JPA jusqu'au contrôleur.

### Question 3 : Pourquoi place-t-on les contraintes de validation sur le DTO de requête plutôt que sur l'entité `Vehicule` ?

On place les annotations de validation sur `VehiculeRequestDTO` pour contrôler les données dès la couche contrôleur (grâce à `@Valid`) avant même d'entrer dans la logique métier ou d'interagir avec la base de données.  
De plus, le DTO de requête et l'entité n'ont pas exactement la même structure ni les mêmes besoins : par exemple, `VehiculeRequestDTO` contient `agenceId` (`Long`) au lieu de l'objet `Agence`, et ne contient ni `id` ni `statut`. Séparer la validation sur le DTO permet aussi d'avoir des règles différentes selon le cas d'utilisation (création, modification, etc.) tout en gardant l'entité `Vehicule` uniquement pour la persistance JPA.
