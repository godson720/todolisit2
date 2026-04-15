# Todolist App

Une application Android moderne pour la gestion de tâches, développée dans le cadre d'un TP académique.

## 📝 Présentation du projet
Cette application permet aux utilisateurs de créer, visualiser et gérer une liste de tâches quotidiennes. Elle met l'accent sur une architecture robuste et une interface utilisateur fluide.

### Fonctionnalités principales :
- **Ajout de tâches** : Saisie du titre, de la description et des dates de début/fin.
- **Liste des tâches** : Vue d'ensemble de toutes les activités avec tri par date.
- **Détails de la tâche** : Consultation complète des informations d'une tâche via un écran dédié (TP).
- **Gestion d'état** : Possibilité de marquer une tâche comme terminée ou en cours.

## 🛠 Technologies utilisées
Le projet suit les recommandations modernes de développement Android :
- **Jetpack Compose** : Pour une interface utilisateur déclarative et réactive.
- **Room Database** : Pour la persistance des données locale en SQLite.
- **Navigation Compose** : Pour la gestion de la navigation entre les écrans.
- **ViewModel & Repository** : Pour une séparation claire des responsabilités (Architecture MVVM).
- **Kotlin Coroutines & Flow** : Pour des opérations asynchrones non bloquantes et des mises à jour en temps réel.
- **KSP (Kotlin Symbol Processing)** : Pour la génération de code performante avec Room.

## 📸 Aperçu (Écran Détail)
Voici une capture d'écran de l'interface de détail d'une tâche :

![Détail de la tâche](app/src/main/res/drawable/Screenshot_20260415_151740_Todolist.jpg)

## 🏗 Structure du Code
- `model/` : Définit l'entité `Task`.
- `data/` : Contient la base de données Room, le DAO et le Repository.
- `viewmodel/` : Gère la logique métier et l'état de l'interface.
- `ui/` : Contient les écrans Compose et les composants réutilisables.
