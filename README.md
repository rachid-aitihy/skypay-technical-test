# Skypay Technical Test 1 - Banking Service

Solution proposée pour le test technique "Banking Service".

## Description
Implémentation d'un système bancaire simple gérant les dépôts, retraits et l'impression de l'historique des transactions.

## Choix Techniques
* **Langage :** Java
* **Architecture :** Utilisation de l'injection de dépendance pour la gestion des dates (`DateProvider`), facilitant les tests unitaires et le respect du scénario imposé.
* **Structure de données :** `ArrayList` pour le stockage des transactions (conformément aux exigences).

## Comment exécuter
1. Cloner le repo.
2. Ouvrir avec un IDE ou compiler via Maven.
3. Exécuter la classe `SkypayTechnicalTest` pour voir le scénario d'acceptation.