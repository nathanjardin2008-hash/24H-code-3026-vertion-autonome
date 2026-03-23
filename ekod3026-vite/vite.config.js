import { defineConfig } from "vite";
import { resolve } from "path";

export default defineConfig({
  // Le frontend tourne sur http://localhost:5173
  server: {
    port: 5173,
    proxy: {
      // Toutes les requêtes vers /api/* → backend AWS Spring Boot
      "/api": {
        target:
          "http://ec2-15-237-116-133.eu-west-3.compute.amazonaws.com:8443",
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/api/, ""),
        // Passe l'en-tête d'auth automatiquement via le proxy
        // (l'en-tête codinggame-id est envoyé par script.js directement)
      },

      // Requêtes vers /map → serveur local Express (port 3001)
      "/map": {
        target: "http://localhost:3001",
        changeOrigin: false,
      },
    },
  },
  build: {
    outDir: "dist",
    assetsDir: "assets",
    rollupOptions: {
      input: {
        main: resolve(__dirname, "index.html"),
        login: resolve(__dirname, "login.html"),
      },
    },
  },
});
