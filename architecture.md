## Etude de cas - Digitalisation des services d'une ecole d'ingenieurs

Ce document decrit la cible fonctionnelle et technique d'une plateforme unique
destinee a digitaliser trois services cles : `Service etudiant`, `Service
doctoral` et `Service informatique`. L'objectif est de fournir un cadre complet
permettant de satisfaire toutes les exigences exprimees sur le support d'origine
(inscription en ligne, e-guichet, chatbot, e-paiement, etc.) et de guider la
mise en oeuvre du projet.

---

### 1. Vision et objectifs

- **Experience unifiee** : un portail web et mobile unique pour toutes les
  demarches et le suivi des informations.
- **Automatisation** : orchestrer workflows, notifications et generation de
  documents afin de reduire les delais et erreurs.
- **Disponibilite 24/7** : acces permanent aux services, chatbot et base de
  connaissances toujours disponibles.
- **Traabilite** : suivi des demandes, indicateurs SLA, audits et rapports
  pour la direction.
- **Interopabilite** : integration au SSO, aux systemes academiques, a la
  passerelle de paiement et aux outils de messagerie.

---

### 2. Perimetre fonctionnel

- **Portail etudiant** : tableau de bord personnalise, notes, emplois du temps,
  demandes administratives, certificats, paiements en ligne.
- **E-guichet administratif** : formulaires dynamiques, depot de pieces,
  suivi des dossiers, notifications multicanales, generation PDF signee.
- **Gestion doctorale** : depot et suivi des theses, workflow encadrant/jury,
  planification des soutenances, generation de proces-verbaux.
- **Service informatique (ITSM)** : portail self-service, catalogue de
  services, base de connaissances, supervision du parc, indicateurs SLA.
- **Socle transverse** : authentification (SSO), orchestrateur de processus,
  moteur de notifications, module de chatbot, stockage documentaire et
  observabilite.

---

### 3. Diagnostic et cible par service

**Service etudiant**

- *Avant* : inscription papier, files d'attente pour certificats et cartes,
  informations dispersees, paiements physiques uniquement.
- *Cible* :
  - Portail web/mobile pour notes, emplois du temps, examens.
  - E-guichet pour certificats, attestations, carte et autres demandes.
  - Notifications e-mail/SMS/push selon l'avancement du dossier.
  - Chatbot disponible 24h/24 base sur une FAQ avec escalation vers agent.
  - Paiement securise en ligne avec generation automatique du recu.
  - Tableau de bord reunissant taches, documents et alertes.

**Service doctoral**

- *Avant* : depot physique des manuscrits, validations par e-mails, faible
  visibilité sur l'avancement, archivage heterogene.
- *Cible* :
  - Espace doctorant pour depots volumineux, versions et pieces justificatives.
  - Workflow parametable (encadrant, ecole doctorale, jury, direction) avec
    relances automatiques.
  - Planification des soutenances (salle, visioconference, convocations).
  - Generation automatique des proces-verbaux et diffusion dans le dossier.
  - Tableau de bord pour le service doctoral (pipeline, alertes, statistiques).

**Service informatique**

- *Avant* : tickets par telephone/e-mail, pas de base de connaissances commune,
  inventaire manuel du parc et des licences.
- *Cible* :
  - Portail self-service et catalogue de services.
  - Moteur d'affectation automatique, priorisation et SLA selon type.
  - Base de connaissances collaborative et chatbot de premier niveau.
  - Gestion des actifs (CMDB), liens avec tickets et contrats.
  - Tableaux de bord temps reel (backlog, SLA, satisfaction).

---

### 4. Personas et volumetrie cible

| Persona                   | Population | Canaux principaux    | Besoins clefs                                         |
|---------------------------|------------|----------------------|------------------------------------------------------|
| Etudiant cycle ingenieur  | 4 500      | Web, mobile, chatbot | Demarches rapides, justificatifs de scolarite, paiements |
| Doctorant                 | 380        | Web, email, workflow | Depot et suivi de these, convocations, archivage     |
| Personnel administratif   | 160        | Web back-office      | Traitement dossiers, supervision, editions           |
| Support informatique      | 45         | ITSM, monitoring     | Gestion incidents, priorisation, reporting           |
| Direction                 | 12         | Tableau de bord      | Vision globale, conformite, pilotage                 |

---

### 5. Exigences fonctionnelles

| ID  | Exigence                                                                 | Service            | Priorite |
|-----|--------------------------------------------------------------------------|--------------------|----------|
| F01 | Inscription administrative en ligne avec paiement securise               | Etudiant           | Haute    |
| F02 | Generation automatique de certificats (PDF signe)                        | Etudiant           | Haute    |
| F03 | Suivi temps reel des demandes avec notifications                         | Etudiant           | Haute    |
| F04 | Chatbot 24/7 connecte a la base de connaissances                         | Tous               | Haute    |
| F05 | Workflow parametable pour depot et validation des theses                 | Doctoral           | Haute    |
| F06 | Gestion des soutenances (planification, convocations, proces-verbaux)    | Doctoral           | Haute    |
| F07 | Portail ITSM avec catalogue, tickets, base de connaissances              | Informatique       | Haute    |
| F08 | CMDB reliee aux tickets et rapports de disponibilite                     | Informatique       | Moyenne  |
| F09 | Tableaux de bord direction (SLA, volumetrie, satisfaction)               | Transverse         | Moyenne  |
| F10 | Integration SSO, annuaire, systeme de paiement, messagerie d'ecole       | Transverse         | Haute    |

---

### 6. Architecture cible

#### 6.1 Vue contexte

```mermaid
graph LR
  subgraph Utilisateurs
    Etu[Etudiant / Doctorant]
    Pers[Personnel administratif]
    IT[Support IT]
    Dir[Direction]
  end

  subgraph SI_Ecole[SI de l'ecole]
    Portal[Portail unifie web & mobile]
    Workflow[Orchestrateur BPM]
    Scolarite[Scolarite]
    Doctorat[Gestion doctorale]
    ITSM[Service desk & CMDB]
    Paiement[Passerelle e-paiement]
    Notif[Moteur notifications]
    Chatbot[Chatbot & FAQ]
    Stockage[GED & archivage]
  end

  SSO[SSO / Annuaire] --- Portal
  Banque[(Banque / PSP)] --- Paiement
  Messagerie[(SMTP / SMS / Push)] --- Notif

  Etu --> Portal
  Pers --> Portal
  IT --> Portal
  Dir --> Portal

  Portal --> Workflow
  Portal --> Scolarite
  Portal --> Doctorat
  Portal --> ITSM
  Portal --> Paiement
  Portal --> Notif
  Portal --> Chatbot
  Workflow --> Stockage
```

#### 6.2 Vue composants

```mermaid
flowchart TB
  UI[Front-end web & mobile]
  BFF[BFF / API Gateway]
  Auth[Adaptateur SSO]
  WF[Workflow engine]
  StudSvc[Service etudiant]
  DocSvc[Service doctoral]
  ITSvc[Service ITSM]
  AcadSvc[Notes & emplois du temps]
  PayAdapter[Connecteur paiement]
  MsgSvc[Notifications]
  BotSvc[Chatbot]
  Files[Stockage documents]
  DB[(Base relationnelle)]
  Cache[(Redis)]
  Search[(Moteur recherche)]

  UI --> BFF
  BFF --> Auth
  BFF --> StudSvc
  BFF --> DocSvc
  BFF --> ITSvc
  BFF --> AcadSvc
  BFF --> PayAdapter
  BFF --> MsgSvc
  BFF --> BotSvc
  StudSvc --> WF
  DocSvc --> WF
  StudSvc --> DB
  DocSvc --> DB
  ITSvc --> DB
  AcadSvc --> DB
  MsgSvc --> DB
  StudSvc --> Files
  DocSvc --> Files
  BFF --> Cache
  BFF --> Search
```

---

### 7. Modules fonctionnels

- **Portail et BFF**
  - Tableau de bord personnalise, notifications temps reel (WebSocket).
  - BFF agregeant les donnees et controlant les droits selon les roles.
- **Service etudiant**
  - Dossiers d'inscription, gestion des demandes et certificats.
  - Generation de documents PDF signes, integration emploi du temps et notes.
- **Service doctoral**
  - Depot de versions, gestion des avis, planification des soutenances.
  - Archivage numerique et diffusion vers les acteurs.
- **Service informatique**
  - Catalogue de services, SLA, escalade automatique.
  - CMDB synchronisee, reporting et base de connaissances.
- **Services transverses**
  - Notifications, chatbot, orchestrateur BPM, stockage GED.

---

### 8. Modele de donnees simplifie

```mermaid
erDiagram
  UTILISATEUR ||--o{ DEMANDE : initie
  UTILISATEUR ||--o{ TICKET_IT : soumet
  DEMANDE ||--o{ PIECE_JOINTE : contient
  DEMANDE }o--|| TYPE_DEMANDE : est_de_type
  DEMANDE ||--o{ EVENEMENT_DEMANDE : historise
  DEMANDE }o--|| INSCRIPTION : rattache
  INSCRIPTION }o--|| ANNEE_UNIV : concerne
  ETUDIANT ||--o{ DEMANDE : soumet
  ETUDIANT ||--o{ PAIEMENT : regle
  DOCTORANT ||--|| ETUDIANT : est
  DOSSIER_THESE ||--o{ THESE_VERSION : contient
  THESE_VERSION }o--|| STATUT_THESE : possede
  TICKET_IT }o--|| TYPE_TICKET : est_de_type
  TICKET_IT ||--o{ COMMENTAIRE_TICKET : journalise
  ASSET ||--o{ TICKET_IT : impacte
  NOTIFICATION }o--|| UTILISATEUR : destine
```

---

### 9. Interfaces et API majeures

| Ressource                 | Methode | URI                               | Description                            |
|--------------------------|---------|------------------------------------|----------------------------------------|
| Demandes administratives | GET     | `/api/demandes?statut=`            | Liste filtrees + recherche             |
|                          | POST    | `/api/demandes`                    | Creation brouillon                     |
|                          | POST    | `/api/demandes/{id}/soumettre`     | Soumission et lancement workflow       |
|                          | PATCH   | `/api/demandes/{id}`               | Mise a jour par l'administrateur       |
| Certificats              | GET     | `/api/certificats/{id}/pdf`        | Telechargement PDF signe               |
| Paiements                | POST    | `/api/paiements/init`              | Initialisation transaction PSP         |
|                          | POST    | `/api/paiements/webhook`           | Notification retour PSP                |
| Theses                   | POST    | `/api/theses`                      | Depot manuscrit ou nouvelle version    |
|                          | GET     | `/api/theses/{id}`                 | Consultation dossier doctoral          |
| Soutenances              | POST    | `/api/theses/{id}/soutenance`      | Planification et convocations          |
| Tickets IT               | GET     | `/api/tickets`                     | Recherche multi-criteres               |
|                          | POST    | `/api/tickets`                     | Ouverture d'un ticket                  |
|                          | POST    | `/api/tickets/{id}/commentaires`   | Ajout commentaire / resolution         |
| Chatbot                  | POST    | `/api/chatbot/query`               | Dialogue et eventuelle escalation      |
| Notifications            | POST    | `/api/notifications`               | Envoi ou planification de messages     |

---

### 10. Scenarios principaux

#### 10.1 Demande de certificat

```mermaid
sequenceDiagram
  participant U as Etudiant
  participant UI as Portail
  participant B as BFF/API
  participant S as Service Etudiant
  participant W as Workflow
  participant N as Notifications
  participant G as GED

  U->>UI: Choisir certificat
  UI->>B: POST /demandes (type=certificat)
  B->>S: creerBrouillon()
  S-->>B: demandeId
  UI->>B: POST /demandes/{id}/soumettre
  B->>W: demarrerProcessus(demandeId)
  W->>S: verifierEligibilite()
  S-->>W: OK
  W->>S: genererPdf(demandeId)
  S-->>W: urlPdf
  W->>G: archiver(urlPdf)
  W->>N: notifier(etudiant, lien)
  N-->>U: Email/SMS avec lien
```

#### 10.2 Inscription et paiement

```mermaid
sequenceDiagram
  participant U as Etudiant
  participant UI as Portail
  participant B as BFF
  participant SC as Scolarite
  participant P as PSP

  U->>UI: Remplir formulaire
  UI->>B: POST /inscriptions
  B->>SC: creerDossier()
  SC-->>B: facture
  B-->>UI: afficherFacture
  U->>UI: Choisir paiement
  UI->>B: POST /paiements/init
  B->>P: initTransaction(facture)
  P-->>UI: redirection PSP
  U->>P: saisirCarte()
  P-->>B: webhook success
  B->>SC: validerInscription()
  B->>UI: statut=valide
```

#### 10.3 Depot et validation de these

```mermaid
sequenceDiagram
  participant Doc as Doctorant
  participant UI as Portail
  participant B as BFF
  participant D as Service Doctoral
  participant WF as Workflow
  participant Enc as Encadrant

  Doc->>UI: Depot manuscrit
  UI->>B: POST /theses
  B->>D: enregistrerThese()
  D-->>B: theseId (statut=EN_EVALUATION)
  B->>WF: startWorkflow(theseId)
  WF->>Enc: notifierAvis()
  Enc-->>WF: avis favorable
  WF->>D: planifierSoutenance()
  D-->>Doc: convocation + documents
```

---

### 11. Vue deploiement

```mermaid
graph TB
  subgraph Cloud
    LB[Load balancer]
    subgraph Cluster[Kubernetes]
      FE[Front-end SPA/SSR]
      API[BFF/API]
      STU[Service etudiant]
      DOC[Service doctoral]
      ITS[Service ITSM]
      WF[Workflow]
      BOT[Chatbot runtime]
      MSG[Notification worker]
    end
    DB[(Base SQL HA)]
    CACHE[(Redis cluster)]
    SEARCH[(OpenSearch)]
    FILES[(Stockage objet S3/MinIO)]
    SSO[(IdP / Keycloak / Azure AD)]
    OBS[(Stack observabilite)]
  end

  Utilisateurs --> LB --> FE --> API
  API --> STU
  API --> DOC
  API --> ITS
  API --> WF
  API --> BOT
  API --> MSG
  STU --> DB
  DOC --> DB
  ITS --> DB
  API --> CACHE
  API --> SEARCH
  STU --> FILES
  DOC --> FILES
  API --> SSO
  API --> OBS
```

---

### 12. Exigences non fonctionnelles

- **Securite** : SSO (OIDC), MFA pour le personnel, roles finement definis,
  chiffrement TLS, journaux d'audit signes, conformite RGPD.
- **Disponibilite** : 99,5 % en production, PRA < 4 h, sauvegardes quotidiennes
  avec tests de restauration trimestriels.
- **Performance** : TTFB < 500 ms sur actions courantes, 1 000 utilisateurs
  concurrents supportes, traitements lourds en asynchrone.
- **Scalabilite** : services stateless, autoscaling horizontal, file de messages
  (Kafka ou RabbitMQ) pour les travaux longs.
- **Observabilite** : traces distribuees (OpenTelemetry), alertes Prometheus,
  logs centralises (ELK).
- **Accessibilite** : WCAG 2.1 AA, navigation clavier, contenus FR/EN.

---

### 13. Securite, conformite et gouvernance

- Cartographie des donnees personnelles et realisation d'une analyse d'impact
  (DPIA).
- Gestion des habilitations via roles (`Etudiant`, `Doctorant`, `Admin
  scolarite`, `Admin doctorat`, `Support IT`, `Direction`).
- Politique de retention : demandes administratives 10 ans, tickets IT 5 ans,
  theses selon obligations legales.
- Signature electronique qualifiee pour les documents officiels (eIDAS).
- Revue de securite trimestrielle et test d'intrusion annuel.

---

### 14. Integrations externes

- **Annuaire / SSO** : synchronisation quotidienne des profils et des roles.
- **Systeme academique** : import des notes, emplois du temps, statuts d'inscription.
- **Bibliotheque des theses (HAL, TEL)** : export automatique apres soutenance.
- **Passerelle de paiement** : redirections et webhooks, gestion remboursement.
- **Outils IT** : supervision (Zabbix/PRTG), inventaire (GLPI/SCCM) via API.

---

### 15. Roadmap indicative

| Trimestre | Livrables clefs                                                           |
|-----------|---------------------------------------------------------------------------|
| T1        | Cadrage, parcours UX, choix technos, mise a niveau SSO, socle CI/CD       |
| T2        | MVP portail etudiant (notes, certificats), e-guichet, notifications       |
| T3        | E-paiement, chatbot niveau 1, workflow these (depot + avis encadrant)     |
| T4        | ITSM (catalogue + tickets), CMDB, reporting direction, chatbot IT         |
| T5        | Automatisation soutenances, signature qualifiee, integration monitoring IT|
| T6        | Optimisations, analytics avances, extension mobile hors-ligne             |

---

### 16. Backlog initial

- Configurer les types de demandes, les SLA et les regles de validation.
- Developper la generation de certificats PDF signes.
- Integrer le PSP (sandbox) et automatiser la reconciliation comptable.
- Mettre en place l'orchestrateur BPM (Camunda/Temporal) et definir les processus.
- Synchroniser le SSO avec la base locale des utilisateurs et roles.
- Construire le chatbot (FAQ, intents, scenarios d'escalade).
- Deployer la solution ITSM (catalogue, import tickets existants, CMDB).
- Etablir les pipelines CI/CD et automatiser les tests (unitaires, API, e2e).
- Mettre en place l'observabilite (dashboards Grafana, alerting SLA).

---

### 17. Qualite, tests et monitoring

- Tests unitaires (>80 % sur les services critiques).
- Tests d'integration API (Postman/Newman) dans la CI.
- Tests e2e (Cypress/Playwright) pour inscription, demande certificat, ticket IT.
- Tests de charge (k6/Gatling) sur les pics de rentree et de soutenance.
- Deploiements progressifs (canary, feature flags).
- Suivi de la satisfaction (NPS trimestriel, sondages post-resolution).

---

### 18. Adoption et conduite du changement

- Communication multicanale (email, affiches, reseaux internes).
- Formations pour les equipes administratives et le support IT.
- Tutoriels video et guides interactifs integres au portail.
- Renfort support pendant la rentree et les periodes de soutenances.
- Gouvernance produit : comite mensuel DSI / scolarite / doctorat / IT.

---

### 19. Risques et mesures

- **Adoption faible** : impliquer etudiants et doctorants pilote, beta-tests,
  boucle de feedback rapide.
- **Integration PSP** : prevoir scenario de secours (paiement differe),
  automatiser les tests sandbox.
- **Volumes documentaires** : stockage objet scalable, quotas, purge versions.
- **Donnees personnelles** : chiffrement au repos, protocole de notification
  d'incident, formation RGPD.
- **Disponibilite** : PRA teste, redondance multi-zone, exercices chaos.

---

### 20. Indicateurs de succes

- 90 % des demarches etudiantes realisees en ligne des la 1re annee.
- Duree de delivrance d'un certificat < 1 h (reduction de 60 %).
- 80 % des doctorants consultent l'etat de leur these tous les mois.
- 95 % des tickets IT pris en charge dans le SLA.
- Satisfaction utilisateur >= 4/5 sur le portail et le support.

---

Ce document sert de reference fonctionnelle et technique tout au long du projet.
Chaque section peut etre completee avec les regles specifiques a l'etablissement
et les contraintes locales.
