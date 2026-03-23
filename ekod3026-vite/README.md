# BatoKod 3026 – Frontend Vite

## Architecture

```
ekod3026-vite/
├── index.html              # Point d'entrée HTML
├── assets/
│   ├── css/style.css       # Styles
│   └── js/
│       ├── script.js       # Logique principale du jeu
│       └── map_memory.json # Persistance locale de la carte (généré automatiquement)
├── server.js               # Serveur Express – persistance de la carte (port 3001)
├── vite.config.js          # Config Vite + proxy
└── package.json
```

## Proxy Vite

| Chemin      | Cible                                          | Rôle                        |
|-------------|------------------------------------------------|-----------------------------|
| `/api/*`    | `http://ec2-...amazonaws.com:8443`             | Backend Spring Boot (AWS)   |
| `/map`      | `http://localhost:3001`                        | Serveur local carte         |

## Installation

```bash
npm install
```

## Lancement en développement

Deux processus à lancer :

```bash
# Terminal 1 – serveur de persistance de la carte
npm run dev:server

# Terminal 2 – frontend Vite avec proxy
npm run dev:front
```

Ou tout en une commande (Unix/macOS) :

```bash
npm run dev
```

Accès : **http://localhost:5173**

## Build de production

```bash
npm run build
npm run preview  # Tester le build en local
```

> ⚠️ En production, configurer un reverse proxy (nginx, Caddy…) pour rediriger :
> - `/api` → backend Spring Boot
> - `/map` → serveur Express local (ou adapter server.js en service systemd)

## Token d'authentification

Le token JWT est défini en haut de `assets/js/script.js` dans la variable `TOKEN`.  
Pour le changer, modifier cette variable directement dans le fichier.

## Modifications par rapport à l'original

1. `BASE_URL` → `/api` (proxy Vite, plus d'URL AWS en dur dans le code)
2. `SERVER` → `""` (chemin relatif, le proxy Vite redirige `/map` vers Express)
3. `serveur.js` → `server.js` (réécriture Express avec ES modules)
4. `<script defer>` → `<script type="module">` (standard Vite)
