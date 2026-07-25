let editor;
let activeFile = "html";
let consoleLines = []; // in-memory log

const FILES = {
  html: {
    mode: "htmlmixed",
    content: `<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Neon Emoji Playground</title>
</head>
<body>
  <main class="hero">
    <h1>Hello Emoji 😄🔥🚀</h1>
    <p>Full-screen editor, output opens in a new tab.</p>
  </main>
</body>
</html>`
  },
  css: {
    mode: "css",
    content: `* { box-sizing: border-box; }
body {
  margin: 0;
  font-family: system-ui, sans-serif;
  background: #020617;
  color: #e5e7eb;
}
.hero {
  min-height: 100vh;
  display: grid;
  place-items: center;
  text-align: center;
  padding: 2rem;
}
h1 {
  font-size: 3rem;
  background: linear-gradient(120deg,#38bdf8,#a855f7,#f97316);
  -webkit-background-clip: text;
  color: transparent;
}`
  },
  js: {
    mode: "javascript",
    content: `console.log("Emoji test 😄🔥");
console.log("Run opens output in new tab.");`
  }
};

document.addEventListener("DOMContentLoaded", () => {
  initEditor();
  initTabs();
  initTopControls();
  initRunAndConsoleWindow();
  updateMeta();
  updateCursor();
});

function initEditor() {
  editor = CodeMirror(document.getElementById("editor"), {
    value: FILES[activeFile].content,
    mode: FILES[activeFile].mode,
    theme: "dracula",
    lineNumbers: true,
    lineWrapping: true,
    autoCloseBrackets: true,
    matchBrackets: true,
    tabSize: 2,
    indentUnit: 2
  });

  editor.on("change", () => {
    FILES[activeFile].content = editor.getValue();
    updateMeta();
    const autorun = document.getElementById("autorun");
    if (autorun && autorun.checked) {
      runProject();
    }
  });

  editor.on("cursorActivity", updateCursor);
}

function initTabs() {
  document.querySelectorAll(".tab-vertical").forEach((btn) => {
    btn.addEventListener("click", () => {
      document
        .querySelector(".tab-vertical.active")
        .classList.remove("active");
      btn.classList.add("active");

      activeFile = btn.dataset.file;
      editor.setOption("mode", FILES[activeFile].mode);
      editor.setValue(FILES[activeFile].content);

      const nameLabel = document.getElementById("filename-label");
      const modeLabel = document.getElementById("mode-label");
      if (nameLabel) nameLabel.textContent = getFilename();
      if (modeLabel) modeLabel.textContent = getModeLabel();
      updateCursor();
    });
  });
}

function initTopControls() {
  const cmThemeSelect = document.getElementById("cm-theme-select");
  const fontSize = document.getElementById("font-size");
  const themeToggle = document.getElementById("theme-toggle");
  const crazyToggle = document.getElementById("crazy-toggle");
  const lintBtn = document.getElementById("lint");
  const formatBtn = document.getElementById("format");

  if (cmThemeSelect) {
    cmThemeSelect.addEventListener("change", () => {
      editor.setOption("theme", cmThemeSelect.value);
    });
  }

  if (fontSize) {
    fontSize.addEventListener("change", () => {
      document.documentElement.style.setProperty(
        "--editor-font-size",
        `${fontSize.value}px`
      );
      editor.refresh();
    });
  }

  if (themeToggle) {
    themeToggle.addEventListener("click", () => {
      const body = document.body;
      if (body.classList.contains("theme-light")) {
        body.classList.remove("theme-light");
        body.classList.add("theme-neon");
      } else {
        body.classList.remove("theme-neon");
        body.classList.add("theme-light");
      }
    });
  }

  if (crazyToggle) {
    crazyToggle.addEventListener("click", () => {
      document.body.classList.toggle("theme-crazy");
    });
  }

  if (lintBtn) {
    lintBtn.addEventListener("click", runLint);
  }

  if (formatBtn) {
    formatBtn.addEventListener("click", runBeautify);
  }
}

function initRunAndConsoleWindow() {
  const runBtn = document.getElementById("run");
  const consoleBtn = document.getElementById("open-console");

  if (runBtn) {
    runBtn.addEventListener("click", runProject);
  }
  if (consoleBtn) {
    consoleBtn.addEventListener("click", openConsoleWindow);
  }
}

/* run: open output in new tab */

function runProject() {
  const html = buildHTML();
  const blob = new Blob([html], { type: "text/html;charset=utf-8" });
  const url = URL.createObjectURL(blob);
  const win = window.open(url, "_blank", "noopener,noreferrer");
  if (!win) {
    logLine("WARN", "Popup blocked. Allow popups for full output.");
  } else {
    logLine("INFO", "Opened output in a new tab.");
  }
}

/* console in separate window */

function openConsoleWindow() {
  const html = buildConsoleDocument();
  const blob = new Blob([html], { type: "text/html;charset=utf-8" });
  const url = URL.createObjectURL(blob);
  const win = window.open(url, "_blank", "noopener,noreferrer");
  if (!win) {
    logLine("WARN", "Popup blocked. Allow popups for console.");
  }
}

/* in-memory log + console viewer */

function logLine(level, message) {
  const ts = new Date().toLocaleTimeString();
  consoleLines.push({ level, ts, message });
}

function buildConsoleDocument() {
  const rows = consoleLines
    .map(
      (entry) =>
        `<tr class="${entry.level.toLowerCase()}"><td>${entry.ts}</td><td>${entry.level}</td><td>${escapeHtml(
          entry.message
        )}</td></tr>`
    )
    .join("");

  return `<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Neon Console</title>
<meta name="viewport" content="width=device-width,initial-scale=1">
<style>
  * { box-sizing: border-box; }
  body {
    margin: 0;
    font-family: system-ui, sans-serif;
    background: #020617;
    color: #e5e7eb;
  }
  header {
    padding: 10px 14px;
    border-bottom: 1px solid #111827;
    background: linear-gradient(90deg,#0f172a,#020617);
    display:flex;
    justify-content: space-between;
    align-items:center;
  }
  header h1 {
    font-size: 14px;
    margin: 0;
  }
  .badge { font-size: 11px; color: #9ca3af; }
  table {
    width: 100%;
    border-collapse: collapse;
    font-size: 12px;
  }
  th, td {
    padding: 6px 8px;
    border-bottom: 1px solid #111827;
  }
  th {
    background: #020617;
    position: sticky;
    top: 0;
    z-index: 1;
  }
  tr.info td { color: #e5e7eb; }
  tr.warn td { color: #fde68a; }
  tr.error td { color: #fecaca; }
  tbody {
    display:block;
    height: calc(100vh - 46px);
    overflow:auto;
  }
  thead, tbody tr { display: table; width: 100%; table-layout: fixed; }
</style>
</head>
<body>
  <header>
    <h1>Neon Console</h1>
    <span class="badge">${consoleLines.length} entries</span>
  </header>
  <table>
    <thead>
      <tr><th>Time</th><th>Level</th><th>Message</th></tr>
    </thead>
    <tbody>
      ${rows || '<tr class="info"><td colspan="3">No logs yet.</td></tr>'}
    </tbody>
  </table>
</body>
</html>`;
}

/* Beautify: simple indentation + trailing space cleanup */

function runBeautify() {
  const raw = editor.getValue();
  const cleanedTrailing = raw
    .split("\n")
    .map((l) => l.replace(/\s+$/g, ""))
    .join("\n");

  const lines = cleanedTrailing.split("\n");
  const indentSize = 2;
  let indent = 0;
  const openRegex = /{\s*$/;
  const closeRegex = /^\s*}/;

  const formatted = lines
    .map((line) => {
      const trimmed = line.trim();
      if (!trimmed) return "";

      if (closeRegex.test(trimmed) && indent > 0) {
        indent -= 1;
      }

      const prefix = " ".repeat(indent * indentSize);
      if (openRegex.test(trimmed)) {
        indent += 1;
      }
      return prefix + trimmed;
    })
    .join("\n");

  editor.setValue(formatted);
  FILES[activeFile].content = formatted;
  logLine("INFO", "Beautify: basic indentation and trailing spaces cleaned.");
}

/* Lint: basic checks per file type */

function runLint() {
  if (activeFile === "js") {
    const js = editor.getValue();
    if (!js.trim()) {
      logLine("WARN", "Lint (JS): file is empty.");
      return;
    }
    try {
      new Function(js);
      logLine("INFO", "Lint (JS): no syntax errors.");
    } catch (err) {
      logLine("ERROR", `Lint (JS): ${err.message}`);
    }
    return;
  }

  if (activeFile === "html") {
    const html = editor.getValue();
    if (!html.trim()) {
      logLine("WARN", "Lint (HTML): file is empty.");
      return;
    }
    if (!html.toLowerCase().includes("<!doctype")) {
      logLine("WARN", "Lint (HTML): missing <!DOCTYPE html>?");
    } else {
      logLine("INFO", "Lint (HTML): basic checks passed.");
    }
    return;
  }

  if (activeFile === "css") {
    const css = editor.getValue();
    if (!css.trim()) {
      logLine("WARN", "Lint (CSS): file is empty.");
      return;
    }
    if (!css.includes("{") || !css.includes("}")) {
      logLine("WARN", "Lint (CSS): braces might be unbalanced.");
    } else {
      logLine("INFO", "Lint (CSS): basic checks passed.");
    }
  }
}

/* build document */

function buildHTML() {
  return `<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1.0">
<style>${FILES.css.content}</style>
</head>
<body>
${FILES.html.content}
<script>${FILES.js.content}<\/script>
</body>
</html>`;
}

/* small helpers */

function escapeHtml(str) {
  return String(str)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;");
}

/* meta info */

function updateMeta() {
  const sizeLabel = document.getElementById("file-size");
  if (!sizeLabel) return;
  const total =
    FILES.html.content.length +
    FILES.css.content.length +
    FILES.js.content.length;
  sizeLabel.textContent = `${total} chars`;
}

function updateCursor() {
  const pos = editor.getCursor();
  const label = document.getElementById("cursor-pos");
  const mode = document.getElementById("mode-label");
  if (label) label.textContent = `Ln ${pos.line + 1}, Col ${pos.ch + 1}`;
  if (mode) mode.textContent = getModeLabel();
}

function getFilename() {
  switch (activeFile) {
    case "html":
      return "index.html";
    case "css":
      return "styles.css";
    case "js":
      return "script.js";
    default:
      return "untitled.txt";
  }
}

function getModeLabel() {
  switch (activeFile) {
    case "html":
      return "HTML";
    case "css":
      return "CSS";
    case "js":
      return "JavaScript";
    default:
      return "Text";
  }
}
