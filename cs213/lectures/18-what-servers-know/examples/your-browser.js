// Every value here comes from the browser, with no permission prompt.
const dark = window.matchMedia("(prefers-color-scheme: dark)").matches;

const facts = [
  { label: "Browser", value: navigator.userAgent },
  { label: "Languages", value: navigator.languages.join(", ") },
  { label: "Time zone", value: Intl.DateTimeFormat().resolvedOptions().timeZone },
  { label: "Screen", value: `${screen.width} × ${screen.height}` },
  { label: "Window", value: `${window.innerWidth} × ${window.innerHeight}` },
  { label: "Pixel ratio", value: window.devicePixelRatio },
  { label: "CPU cores", value: navigator.hardwareConcurrency },
  { label: "Touch points", value: navigator.maxTouchPoints },
  { label: "Dark mode", value: dark ? "on" : "off" },
  { label: "Came from", value: document.referrer || "nowhere (typed or bookmarked)" },
];

const table = document.getElementById("facts");
for (const fact of facts) {
  const row = document.createElement("tr");
  const label = document.createElement("th");
  label.textContent = fact.label;
  const value = document.createElement("td");
  value.textContent = fact.value;
  row.append(label, value);
  table.append(row);
}
