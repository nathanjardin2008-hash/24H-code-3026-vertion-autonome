// ─────────────────────────────────────────────────────────────────────────────
// server.js  –  Serveur Express pour la persistance de la carte
// Remplace l'ancien serveur.js Node natif
// Lancer avec : node server.js  (ou via "npm run dev:server")
// ─────────────────────────────────────────────────────────────────────────────
import express from "express";
import cors from "cors";
import { readFileSync, writeFileSync, existsSync, unlinkSync } from "fs";
import { fileURLToPath } from "url";
import { dirname, join } from "path";

const __dirname = dirname(fileURLToPath(import.meta.url));
const PORT = 3001;
const MAP_FILE = join(__dirname, "assets/js/map_memory.json");

const app = express();

app.use(
  cors({
    origin: ["http://localhost:5173", "http://localhost:4173"],
    methods: ["GET", "POST", "PATCH", "DELETE", "OPTIONS"],
  })
);
app.use(express.json({ limit: "50mb" }));

// ── Helpers ────────────────────────────────────────────────────────────────
function readMap() {
  if (!existsSync(MAP_FILE)) return { cells: [], position: null };
  try {
    return JSON.parse(readFileSync(MAP_FILE, "utf8"));
  } catch {
    return { cells: [], position: null };
  }
}

function writeMap(data) {
  writeFileSync(MAP_FILE, JSON.stringify(data, null, 2), "utf8");
}

// ── Routes /map ───────────────────────────────────────────────────────────

// GET — charger toute la carte
app.get("/map", (_req, res) => {
  res.json(readMap());
});

// PATCH — fusionner uniquement les nouvelles cellules
app.patch("/map", (req, res) => {
  const { cells: newCells, position } = req.body;
  if (!Array.isArray(newCells)) {
    return res.status(400).json({ error: "cells doit être un tableau" });
  }
  const saved = readMap();
  const index = {};
  (saved.cells || []).forEach((c) => {
    index[`${c.x},${c.y}`] = c;
  });
  newCells.forEach((c) => {
    index[`${c.x},${c.y}`] = c;
  });
  const merged = {
    cells: Object.values(index),
    position: position ?? saved.position,
  };
  writeMap(merged);
  res.json({ patched: newCells.length, total: merged.cells.length });
});

// POST — sauvegarde complète (utilisé par clearMapMemory + reset)
app.post("/map", (req, res) => {
  const { cells, position } = req.body;
  if (!Array.isArray(cells)) {
    return res.status(400).json({ error: "cells doit être un tableau" });
  }
  writeMap({ cells, position });
  res.json({ saved: cells.length });
});

// DELETE — effacer la carte
app.delete("/map", (_req, res) => {
  if (existsSync(MAP_FILE)) unlinkSync(MAP_FILE);
  res.json({ cleared: true });
});

// ── Démarrage ──────────────────────────────────────────────────────────────
app.listen(PORT, () => {
  console.log(`✅  Serveur carte démarré → http://localhost:${PORT}`);
  console.log(`🗺️  Map persistée dans : ${MAP_FILE}`);
});
