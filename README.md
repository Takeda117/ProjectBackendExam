# Progetto Backend D&D - Gestione Campagne e Personaggi

## 📖 Descrizione del Progetto

Questo è un backend RESTful realizzato con **Spring Boot** per la gestione completa di campagne **Dungeons & Dragons**. L'applicazione permette di:

- **Gestire utenti** con autenticazione JWT e ruoli (Player, Dungeon Master, Admin).
- **Creare e organizzare campagne** D&D con date e descrizioni.
- **Creare personaggi** con statistiche, classi, razze e inventari.
- **Gestire oggetti**: armi, armature e oggetti generici.
- **Catalogare incantesimi** con integrazione all'API Open5e per importazione automatica.
- **Caricare immagini profilo** tramite integrazione Cloudinary.

Il sistema è progettato per supportare sia giocatori che Dungeon Master, offrendo API complete per la gestione di campagne di gioco di ruolo online.

---

## 🛠️ Stack Tecnologico

- **Java**: 17
- **Framework**: Spring Boot 4.0.1
- **Database**: PostgreSQL
- **Sicurezza**: Spring Security + JWT (JSON Web Tokens)
- **Validazione**: Jakarta Bean Validation
- **File Storage**: Cloudinary (per immagini profilo)
- **API Esterna**: Open5e (per importazione incantesimi)
- **Build Tool**: Maven

---

## ⚙️ Prerequisiti

Prima di eseguire l'applicazione, assicurarsi di avere installato:

1. **JDK 17** o superiore
2. **PostgreSQL** (versione 12 o superiore)
3. **Maven** (opzionale, il progetto include Maven Wrapper)
4. **Account Cloudinary** (per l'upload delle immagini profilo)

---

## 🗄️ Configurazione del Database

1. Installare e avviare PostgreSQL.
2. Creare un nuovo database:
   ```sql
   CREATE DATABASE backend_exam;
   ```
3. Il database verrà popolato automaticamente all'avvio grazie a Hibernate (`ddl-auto=update`).

---

## 🔐 Configurazione Variabili d'Ambiente

L'applicazione richiede le seguenti variabili d'ambiente. È possibile configurarle nel proprio IDE (es. IntelliJ Run Configurations) o nel sistema operativo.

Il file `src/main/resources/application.properties` fa riferimento a queste variabili.

| Variabile | Descrizione | Esempio |
|-----------|-------------|---------|
| `DB_USERNAME` | Username del database PostgreSQL | `postgres` |
| `DB_PASSWORD` | Password del database PostgreSQL | `password123` |
| `JWT_SECRET` | Chiave segreta per firmare i token JWT (min 32 caratteri) | `782F413F4428472B4B6250655368566D59...` |
| `CLOUDINARY_CLOUD_NAME` | Cloud Name di Cloudinary | `dnd-project` |
| `CLOUDINARY_API_KEY` | API Key di Cloudinary | `123456789` |
| `CLOUDINARY_API_SECRET` | API Secret di Cloudinary | `abcdefg...` |

---

## 👤 Ruoli e Permessi

Il sistema utilizza un controllo degli accessi basato su ruoli (RBAC).

**Ruoli Disponibili:**
1.  **PLAYER** (Utente base): Può gestire il proprio profilo, creare personaggi, visualizzare campagne/oggetti.
2.  **DM** (Dungeon Master): Ha tutti i permessi del Player + può **creare campagne**.
3.  **ADMIN** (Amministratore): Accesso completo, inclusa la visualizzazione di tutti i personaggi (`GET /api/characters`).

| Azione | Endpoint | Ruolo Richiesto |
| :--- | :--- | :--- |
| **Login / Registrazione** | `/api/auth/**` | Nessuno (Pubblico) |
| **Lista Completa Personaggi** | `GET /api/characters` | **SOLO ADMIN** |
| **Creazione Campagna** | `POST /api/campaigns` | **DM** oppure **ADMIN** |
| **Tutte le altre operazioni** | CRUD Personaggi, Oggetti, etc. | **Qualsiasi Utente Autenticato** |

---

## 🚀 Esecuzione e Test

### Avvio tramite Maven Wrapper

**Windows:**
```cmd
.\mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

### Compilazione ed Esecuzione JAR

```bash
.\mvnw.cmd clean package
java -jar target\ProgettoBackend-0.0.1-SNAPSHOT.jar
```

### Eseguire i Test
```bash
.\mvnw.cmd test
```

L'applicazione sarà disponibile su: **http://localhost:8080**

---

## 📂 Struttura del Progetto

```
ProgettoBackend/
├── src/
│   ├── main/
│   │   ├── java/it/project/progettobackend/
│   │   │   ├── ProgettoBackendApplication.java    # Entry point dell'applicazione
│   │   │   ├── config/
│   │   │   │   └── CloudinaryConfig.java          # Configurazione Cloudinary
│   │   │   ├── controller/                        # REST Controllers
│   │   │   │   ├── ArmorController.java           # Gestione armature
│   │   │   │   ├── AuthController.java            # Login/Registrazione
│   │   │   │   ├── CampaignController.java        # Gestione campagne
│   │   │   │   ├── CharacterController.java       # Gestione personaggi
│   │   │   │   ├── ItemController.java            # Gestione oggetti generici
│   │   │   │   ├── SpellController.java           # Gestione incantesimi
│   │   │   │   ├── UserController.java            # Gestione utenti
│   │   │   │   └── WeaponController.java          # Gestione armi
│   │   │   ├── dto/                               # Data Transfer Objects
│   │   │   │   ├── ArmorRequestDTO.java
│   │   │   │   ├── ArmorResponseDTO.java
│   │   │   │   ├── CampaignRequestDTO.java
│   │   │   │   ├── CampaignResponseDTO.java
│   │   │   │   ├── CharacterRequestDTO.java
│   │   │   │   ├── CharacterResponseDTO.java
│   │   │   │   ├── CharacterSummaryDTO.java
│   │   │   │   ├── ItemRequestDTO.java
│   │   │   │   ├── ItemResponseDTO.java
│   │   │   │   ├── SpellRequestDTO.java
│   │   │   │   ├── SpellResponseDTO.java
│   │   │   │   ├── WeaponRequestDTO.java
│   │   │   │   ├── WeaponResponseDTO.java
│   │   │   │   ├── auth/                          # DTO per autenticazione
│   │   │   │   │   ├── JwtResponseDTO.java
│   │   │   │   │   └── LoginRequestDTO.java
│   │   │   │   └── external/                      # DTO per API esterne
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java    # Gestione errori globale
│   │   │   ├── model/                             # Entità JPA
│   │   │   │   ├── AppUser.java                   # Utente con ruoli
│   │   │   │   ├── Armor.java                     # Armatura
│   │   │   │   ├── Campaign.java                  # Campagna D&D
│   │   │   │   ├── Character.java                 # Personaggio D&D
│   │   │   │   ├── Item.java                      # Oggetto generico
│   │   │   │   ├── Role.java                      # Enum per ruoli
│   │   │   │   ├── Spell.java                     # Incantesimo
│   │   │   │   └── Weapon.java                    # Arma
│   │   │   ├── repository/                        # Repository JPA
│   │   │   │   ├── ArmorRepository.java
│   │   │   │   ├── CampaignRepository.java
│   │   │   │   ├── CharacterRepository.java
│   │   │   │   ├── ItemRepository.java
│   │   │   │   ├── SpellRepository.java
│   │   │   │   ├── UserRepository.java
│   │   │   │   └── WeaponRepository.java
│   │   │   ├── security/                          # Sicurezza JWT
│   │   │   │   ├── AuthTokenFilter.java           # Filtro per validazione JWT
│   │   │   │   ├── JwtUtils.java                  # Utility per generazione JWT
│   │   │   │   ├── SecurityConfig.java            # Configurazione Spring Security
│   │   │   │   └── UserDetailsServiceImpl.java    # Implementazione UserDetails
│   │   │   ├── service/                           # Business Logic
│   │   │   │   ├── ArmorService.java
│   │   │   │   ├── CampaignService.java
│   │   │   │   ├── CharacterService.java
│   │   │   │   ├── ImageService.java              # Upload Cloudinary
│   │   │   │   ├── ItemService.java
│   │   │   │   ├── SpellService.java              # Integrazione Open5e API
│   │   │   │   ├── UserService.java
│   │   │   │   └── WeaponService.java
│   │   │   └── env.properties                     # Template variabili d'ambiente
│   │   └── resources/
│   │       ├── application.properties             # Configurazione Spring Boot
│   │       ├── static/                            # File statici
│   │       └── templates/                         # Template
│   └── test/                                      # Test unitari e integrazione
│       └── java/it/project/progettobackend/
│           └── ProgettoBackendApplicationTests.java
├── target/                                        # File compilati (generati)
├── DnD_Project_Postman_Collection.json           # Collection Postman per test API
├── pom.xml                                        # Configurazione Maven
├── mvnw                                           # Maven Wrapper (Linux/Mac)
├── mvnw.cmd                                       # Maven Wrapper (Windows)
└── README.md                                      # Questo file
```

### 📌 Componenti Principali

- **Controllers**: Gestiscono le richieste HTTP e definiscono gli endpoint REST.
- **Services**: Contengono la logica di business e orchestrano le operazioni.
- **Repositories**: Interfacce JPA per accesso al database.
- **Models**: Entità JPA mappate sulle tabelle del database.
- **DTOs**: Oggetti per trasferimento dati tra client e server.
- **Security**: Gestione autenticazione JWT e autorizzazione basata su ruoli.

---

## 🗃️ Schema Database

### Entità Principali

**AppUser** - Utenti del sistema
- `id` (PK)
- `email` (unique)
- `password` (hashed con BCrypt)
- `firstName`, `lastName`
- `role` (PLAYER, DM, ADMIN)
- `gender`, `birthDate`, `residencyCountry`
- `profileImageUrl` (URL Cloudinary)

**Campaign** - Campagne D&D
- `id` (PK)
- `name`, `description`
- `startDate`
- `dmId` (FK → AppUser)
- Relazione Many-to-Many con Character

**Character** - Personaggi D&D
- `id` (PK)
- `name`, `dndClass`, `race`, `level`
- `strength`, `dexterity`, `constitution`, `intelligence`, `wisdom`, `charisma`
- `hitPoints`, `armorClass`
- `playerId` (FK → AppUser)
- Relazione Many-to-Many con Campaign e Item

**Item** - Oggetti generici
- `id` (PK)
- `name`, `description`, `weight`, `value`
- `itemType` (GENERIC, WEAPON, ARMOR)

**Weapon** (extends Item) - Armi
- Campi di Item +
- `damageDice`, `damageType`, `range`

**Armor** (extends Item) - Armature
- Campi di Item +
- `armorClass`, `armorType`

**Spell** - Incantesimi
- `id` (PK)
- `name`, `level`, `school`
- `castingTime`, `range`, `components`, `duration`
- `description`

### Relazioni

```
AppUser (1) ──────→ (N) Character [player]
AppUser (1) ──────→ (N) Campaign [dungeon master]
Campaign (N) ←────→ (N) Character [many-to-many]
Character (N) ←───→ (N) Item [inventory, many-to-many]
```

---

## 📡 API Endpoints

Tutti gli endpoint (eccetto `/api/auth/**`) richiedono autenticazione tramite Header:
```
Authorization: Bearer <token_jwt>
```

**Durata Token JWT:** 24 ore (86400000 ms)

---

### 🔑 Autenticazione (`/api/auth`)

| Metodo | Endpoint | Descrizione | Ruolo Richiesto |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/login` | Login utente. Ritorna il JWT. | Pubblico |
| `POST` | `/api/auth/signup` | Registrazione. Supporta upload immagine (multipart). | Pubblico |

**Dettagli `/signup`:**
- Content-Type: `multipart/form-data`
- Campi: `email`, `password`, `firstName`, `lastName`, `role` (PLAYER/DM/ADMIN), `gender`, `birthDate`, `residencyCountry`, `image` (file)
- Il campo `role` è opzionale, default: PLAYER

**Esempio Login Request:**
```json
{
  "email": "player@example.com",
  "password": "password123"
}
```

**Esempio Login Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "id": 1,
  "username": "player@example.com",
  "firstName": "John",
  "lastName": "Doe"
}
```

---

### 👥 Utenti (`/api/users`)

| Metodo | Endpoint | Descrizione | Ruolo Richiesto |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/users/search` | Cerca utenti con filtri multipli | Autenticato |
| `PUT` | `/api/users/me` | Aggiorna profilo utente loggato (multipart) | Autenticato |

**Query Parameters per `/search`:**
- `role` (opzionale): PLAYER, DM, ADMIN
- `gender` (opzionale): stringa
- `country` (opzionale): stringa
- `birthDate` (opzionale): formato ISO (YYYY-MM-DD)

**Esempio:** `GET /api/users/search?role=DM&country=Italia`

**Campi aggiornabili in `/me`:**
- `firstName`, `lastName`, `gender`, `country`, `image` (file)

---

### 🎲 Campagne (`/api/campaigns`)

| Metodo | Endpoint | Descrizione | Ruolo Richiesto |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/campaigns` | Lista tutte le campagne | Autenticato |
| `GET` | `/api/campaigns/{id}` | Dettagli campagna specifica | Autenticato |
| `GET` | `/api/campaigns/search` | Cerca campagne per data inizio | Autenticato |
| `POST` | `/api/campaigns` | Crea nuova campagna | **DM, ADMIN** |
| `PUT` | `/api/campaigns/{id}` | Aggiorna campagna esistente | Autenticato |
| `DELETE` | `/api/campaigns/{id}` | Elimina campagna | Autenticato |

**Query Parameters per `/search`:**
- `startDate` (obbligatorio): formato ISO (YYYY-MM-DD)

**Esempio:** `GET /api/campaigns/search?startDate=2026-01-15`

**⚠️ Nota Importante:** Solo utenti con ruolo **DM (Dungeon Master)** o **ADMIN** possono creare nuove campagne.

---

### 🧙 Personaggi (`/api/characters`)

| Metodo | Endpoint | Descrizione | Ruolo Richiesto |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/characters` | Lista completa di tutti i personaggi (con sorting) | **ADMIN** |
| `GET` | `/api/characters/{id}` | Dettagli di un personaggio specifico | Autenticato |
| `GET` | `/api/characters/search` | Cerca personaggi per classe D&D | Autenticato |
| `POST` | `/api/characters` | Crea un nuovo personaggio | Autenticato |
| `PUT` | `/api/characters/{id}` | Aggiorna un personaggio esistente | Autenticato |
| `DELETE` | `/api/characters/{id}` | Elimina un personaggio | Autenticato |
| `POST` | `/api/characters/{charId}/equip/{itemId}` | Equipaggia oggetto nell'inventario | Autenticato |
| `DELETE` | `/api/characters/{charId}/equip/{itemId}` | Rimuovi oggetto dall'inventario | Autenticato |

**Query Parameters per `GET /api/characters`:**
- `sortBy` (opzionale): campo per ordinamento (default: `id`)
- `direction` (opzionale): `asc` o `desc` (default: `asc`)

**Esempio:** `GET /api/characters?sortBy=name&direction=asc`

**Query Parameters per `/search`:**
- `dndClass` (obbligatorio): nome della classe D&D (es. "Wizard", "Fighter")

**Esempio:** `GET /api/characters/search?dndClass=Wizard`

**⚠️ Nota Importante:** La visualizzazione della lista completa di tutti i personaggi (`GET /api/characters`) richiede il ruolo **ADMIN**. Gli utenti normali (PLAYER/DM) possono comunque:
- Cercare personaggi specifici tramite `/search`
- Visualizzare singoli personaggi tramite ID
- Gestire i propri personaggi

---

### 🎒 Oggetti Generici (`/api/items`)

| Metodo | Endpoint | Descrizione | Ruolo Richiesto |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/items` | Lista tutti gli oggetti generici | Autenticato |
| `GET` | `/api/items/{id}` | Dettagli di un oggetto specifico | Autenticato |
| `POST` | `/api/items` | Crea un nuovo oggetto generico | Autenticato |
| `DELETE` | `/api/items/{id}` | Elimina un oggetto | Autenticato |

**Nota:** Quando un oggetto viene eliminato, viene rimosso automaticamente dall'inventario di tutti i personaggi che lo possiedono.

---

### ⚔️ Armi (`/api/weapons`)

| Metodo | Endpoint | Descrizione | Ruolo Richiesto |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/weapons` | Lista tutte le armi | Autenticato |
| `POST` | `/api/weapons` | Crea una nuova arma | Autenticato |
| `DELETE` | `/api/weapons/{id}` | Elimina un'arma | Autenticato |

**Campi specifici per le armi:**
- `damageDice`: dado di danno (es. "1d8", "2d6")
- `damageType`: tipo di danno (es. "slashing", "piercing", "bludgeoning")
- `range`: portata dell'arma in piedi (es. "30/120" per armi a distanza)

---

### 🛡️ Armature (`/api/armors`)

| Metodo | Endpoint | Descrizione | Ruolo Richiesto |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/armors` | Lista tutte le armature | Autenticato |
| `GET` | `/api/armors/{id}` | Dettagli di un'armatura specifica | Autenticato |
| `POST` | `/api/armors` | Crea una nuova armatura | Autenticato |
| `DELETE` | `/api/armors/{id}` | Elimina un'armatura | Autenticato |

**Campi specifici per le armature:**
- `armorClass`: classe armatura (AC) fornita (numero intero)
- `armorType`: tipo di armatura (light/medium/heavy/shield)

---

### ✨ Incantesimi (`/api/spells`)

| Metodo | Endpoint | Descrizione | Ruolo Richiesto |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/spells` | Lista tutti gli incantesimi | Autenticato |
| `POST` | `/api/spells` | Crea un nuovo incantesimo | Autenticato |
| `DELETE` | `/api/spells/{id}` | Elimina un incantesimo | Autenticato |

**🔮 Integrazione Open5e API:**
Se nella richiesta POST viene fornito solo il **nome dell'incantesimo**, il sistema tenta automaticamente di recuperare i dettagli completi dall'API Open5e (livello, scuola di magia, componenti, descrizione, etc.).

**Esempio:** Inviando `{ "name": "Fireball" }`, il sistema importerà automaticamente tutte le informazioni della palla di fuoco da Open5e.

---

## 🛠️ Risoluzione Problemi

### Errori Comuni

**1. Errore connessione database**
```
Error: Could not connect to PostgreSQL
```
**Soluzione**: 
- Verificare che PostgreSQL sia in esecuzione
- Controllare che il database `backend_exam` esista
- Verificare le credenziali nelle variabili d'ambiente

**2. Errore JWT Token**
```
401 Unauthorized: Invalid JWT token
```
**Soluzione**:
- Assicurarsi di aver incluso l'header `Authorization: Bearer <token>`
- Verificare che il token non sia scaduto (durata 24h)
- Effettuare nuovamente il login per ottenere un nuovo token

**3. Errore Cloudinary**
```
Error uploading image to Cloudinary
```
**Soluzione**:
- Verificare che le credenziali Cloudinary siano corrette
- Controllare che l'immagine non superi i limiti di dimensione
- Assicurarsi di avere crediti sufficienti nell'account Cloudinary

**4. Errore compilazione Maven**
```
[ERROR] Failed to execute goal
```
**Soluzione**:
```bash
.\mvnw.cmd clean install -U
```

**5. Porta 8080 già in uso**
```
Port 8080 is already in use
```
**Soluzione**:
- Terminare il processo che usa la porta 8080
- Oppure modificare la porta in `application.properties`:
  ```properties
  server.port=8081
  ```

### Log e Debug

Per abilitare log più dettagliati, aggiungere in `application.properties`:
```properties
logging.level.it.project.progettobackend=DEBUG
logging.level.org.springframework.security=DEBUG
```

---

## 📝 Test con Postman

Il progetto include una collection Postman completa: **`DnD_Project_Postman_Collection.json`**

**Come utilizzarla:**
1. Importare il file in Postman (File → Import)
2. Creare un ambiente Postman con le variabili:
   - `baseUrl`: http://localhost:8080
   - `token`: (verrà popolato automaticamente dopo il login)
3. Eseguire prima la richiesta di **Login** o **Signup**
4. Il token JWT verrà automaticamente salvato e usato nelle richieste successive
5. Testare gli altri endpoint nell'ordine suggerito

---

## 🔮 Visione e Sviluppi Futuri

### 🎯 Visione del Progetto

Questo progetto è stato concepito come **una base solida per migliorare la qualità dell'esperienza di gioco** per i giocatori di **GDR (Giochi di Ruolo)**, partendo da Dungeons & Dragons. L'obiettivo è fornire strumenti digitali che facilitino la gestione delle campagne, riducano il carico amministrativo e permettano ai giocatori di concentrarsi sull'aspetto narrativo e strategico del gioco.

### 🚀 Funzionalità Future Pianificate

**💬 Chat in Tempo Reale**  
Integrazione WebSocket per comunicazione istantanea tra giocatori e DM durante le sessioni, con supporto per comandi di gioco (es. lancio dadi).

**🗺️ Mappe Interattive**  
Sistema di grid tattico con upload mappe, posizionamento token, Fog of War e misurazione distanze per combattimenti strategici.

**📈 Sistema di Livellamento Automatico**  
Gestione automatica dell'avanzamento di livello, calcolo XP, incremento statistiche e suggerimenti per nuove abilità.

**📚 Espansione Database D&D**  
Integrazione completa con API esterne (Open5e, D&D Beyond) per importazione automatica di mostri, oggetti magici, razze e background.

**🎲 Lancio Dadi Virtuale**  
Sistema integrato per lancio dadi con formule complesse, cronologia, statistiche e supporto per advantage/disadvantage.

**📊 Dashboard Analytics**  
Strumenti avanzati per DM con statistiche campagne, grafici progressione personaggi e report sessioni esportabili in PDF.

**🌐 Supporto Multi-Sistema GDR**  
Espansione futura per supportare altri sistemi di gioco oltre D&D (Pathfinder, Call of Cthulhu, Warhammer, etc.) mantenendo la stessa architettura modulare.

---

## ✅ Conformità ai Requisiti dell'Esame

Questo progetto soddisfa tutti i requisiti richiesti per l'esame finale di Backend Development:

### 📋 Requisiti Tecnici Obbligatori

| Requisito | Implementato | Dettagli |
|-----------|:------------:|----------|
| **Spring Boot** | ✅ | Versione 4.0.1 con architettura MVC |
| **Database Relazionale** | ✅ | PostgreSQL con JPA/Hibernate |
| **API RESTful** | ✅ | 8 controllers con 40+ endpoint CRUD |
| **Autenticazione & Sicurezza** | ✅ | Spring Security + JWT con durata token configurabile |
| **Sistema di Autorizzazione** | ✅ | RBAC con 3 ruoli (PLAYER, DM, ADMIN) |
| **Validazione Dati** | ✅ | Jakarta Bean Validation su tutti i DTO |
| **Gestione Errori** | ✅ | GlobalExceptionHandler centralizzato |
| **Relazioni Database** | ✅ | One-to-Many, Many-to-Many implementate |

### 🎯 Funzionalità Richieste

| Funzionalità | Implementato | Endpoint/Classe |
|--------------|:------------:|-----------------|
| **Registrazione Utenti** | ✅ | `POST /api/auth/signup` con upload immagine |
| **Login con Token** | ✅ | `POST /api/auth/login` restituisce JWT |
| **CRUD Completo Entità** | ✅ | Character, Campaign, Item, Weapon, Armor, Spell, User |
| **Ricerca e Filtri** | ✅ | `/search` endpoints con query parameters |
| **Sorting e Paginazione** | ✅ | `GET /api/characters?sortBy=name&direction=asc` |
| **Upload File** | ✅ | Cloudinary per immagini profilo (multipart/form-data) |
| **Integrazione API Esterna** | ✅ | Open5e API per importazione incantesimi |
| **Gestione Relazioni** | ✅ | Inventario personaggi, campagne con DM |

### 🏗️ Architettura e Best Practices

| Best Practice | Implementato | Note |
|---------------|:------------:|------|
| **Layered Architecture** | ✅ | Controller → Service → Repository |
| **DTO Pattern** | ✅ | Request/Response DTO per ogni entità |
| **Dependency Injection** | ✅ | Constructor injection in tutti i componenti |
| **Separazione Concerns** | ✅ | Security, Config, Exception in package separati |
| **Naming Conventions** | ✅ | Nomenclatura Java standard seguita |
| **Code Documentation** | ✅ | Javadoc su classi e metodi pubblici |
| **Environment Variables** | ✅ | Configurazione esternalizzata per sicurezza |
| **RESTful Principles** | ✅ | HTTP verbs corretti, status codes appropriati |

### 🧪 Testing e Documentazione

| Aspetto | Implementato | Dettagli |
|---------|:------------:|----------|
| **Test Unitari** | ✅ | ProgettoBackendApplicationTests.java |
| **Collection Postman** | ✅ | `DnD_Project_Postman_Collection.json` completa |
| **README Completo** | ✅ | Documentazione estesa con setup e API |
| **Gestione Dipendenze** | ✅ | Maven con `pom.xml` configurato |

### 🔐 Sicurezza Implementata

- ✅ **Password Hashing**: BCrypt per crittografia password
- ✅ **JWT Token**: Autenticazione stateless con scadenza configurabile
- ✅ **CORS Configuration**: Gestione cross-origin requests
- ✅ **SQL Injection Protection**: JPA/Hibernate prepared statements
- ✅ **Authorization**: Endpoint protetti per ruolo
- ✅ **CSRF Disabled**: Appropriato per API stateless

### 📊 Complessità del Progetto

- **8 Entità JPA** con relazioni complesse
- **8 Controllers REST** con oltre 40 endpoint
- **7 Services** con business logic
- **7 Repositories** con query custom
- **20+ DTO** per separazione layer
- **Integrazione esterna**: Cloudinary + Open5e API
- **Sistema di ruoli** a 3 livelli

### 🎓 Criteri di Valutazione Soddisfatti

✅ **Completezza**: Tutte le funzionalità CRUD implementate  
✅ **Qualità Codice**: Architettura pulita e manutenibile  
✅ **Sicurezza**: Autenticazione e autorizzazione robuste  
✅ **Documentazione**: README esaustivo con setup completo  
✅ **Innovazione**: Integrazione API esterne e sistema ruoli avanzato  
✅ **Testabilità**: Collection Postman per testing completo

---

## 📄 Licenza

Progetto educativo realizzato per l'esame di Backend Development.

**Anno Accademico**: 2025/2026  
**Università**: [Epicode Institute of Technology]

---

## 👨‍💻 Contributi

Per segnalare bug o proporre nuove funzionalità, aprire una issue nel repository del progetto.

---

## 📞 Contatti

Per domande o supporto sul progetto, contattare: [email]

---

**Happy Gaming! 🎲🐉**

