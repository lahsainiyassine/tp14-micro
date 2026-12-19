# TP 14 : Client SOAP Android Kotlin avec KSOAP (`SOAPCompteApp`)

Application Android en **Kotlin** consommant le service web SOAP **BanqueWS** (TP 13) via **ksoap2-android**, **Material Components**, **RecyclerView** et **Kotlin Coroutines**.

## Structure du projet

```text
SOAPCompteApp/
├── build.gradle
├── settings.gradle
├── docs/screenshots/
└── app/
    ├── build.gradle                                      # Material 1.4.0 + ksoap2-android 3.6.4
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml                       # Permission INTERNET + usesCleartextTraffic
        │   ├── java/ma/projet/soapclient/
        │   │   ├── MainActivity.kt                       # Activité principale (Coroutines + Dialogs)
        │   │   ├── adapter/CompteAdapter.kt              # RecyclerView Adapter
        │   │   ├── beans/Compte.kt                       # Data class Compte & Enum TypeCompte
        │   │   └── ws/Service.kt                         # Client SOAP ksoap2 (http://10.0.2.2:8082/services/ws)
        │   └── res/layout/
        │       ├── activity_main.xml                     # RecyclerView + bouton Ajouter
        │       ├── item.xml                              # Carte d'un compte (Chip, Modifier, Supprimer)
        │       └── popup.xml                             # Formulaire Nouveau compte
        └── test/java/ma/projet/soapclient/CompteTest.kt  # Test unitaire modèle Compte
```

## Exécution

### 1. Démarrer le backend SOAP (TP 13 sur le port `8082`)
```cmd
cd C:\Users\pc\.gemini\antigravity\scratch\demo
.\mvnw.cmd spring-boot:run
```

### 2. Compiler et tester `SOAPCompteApp`
```cmd
cd C:\Users\pc\.gemini\antigravity\scratch\SOAPCompteApp
.\gradlew.bat assembleDebug testDebugUnitTest --no-daemon
```

### 3. Lancer sur l'émulateur Android
```cmd
android emulator start SmartBudget_Phone
android install --apks=app\build\outputs\apk\debug\app-debug.apk --device=emulator-5554
adb -s emulator-5554 shell am start -n ma.projet.soapclient/.MainActivity
```

---

## Captures d'écran d'exécution (Émulateur Android + Backend TP 13)

### 1. Liste des comptes (`getComptes`)
![Liste des comptes](docs/screenshots/01-liste-comptes.png)

### 2. Ajout d'un nouveau compte (`createCompte` : `4500`, `COURANT`)
![Nouveau compte](docs/screenshots/02-nouveau-compte.png)

### 3. Liste actualisée après création (`Compte Numéro 3`)
![Liste après ajout](docs/screenshots/03-liste-apres-ajout.png)

### 4. Confirmation de suppression (`deleteCompte`)
![Supprimer un compte](docs/screenshots/04-supprimer-compte.png)

### 5. Liste après suppression du compte `2`
![Liste après suppression](docs/screenshots/05-apres-suppression.png)

## Capture d'écran d'exécution

Commande exécutée : `.\gradlew.bat testDebugUnitTest`

![Capture d'exécution - tp14-micro](screenshots/execution.png)
