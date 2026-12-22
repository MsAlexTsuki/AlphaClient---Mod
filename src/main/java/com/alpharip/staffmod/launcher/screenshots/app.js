(() => {
  const input = document.getElementById('fileInput');
  const importButton = document.getElementById('importButton');
  const emptyImport = document.getElementById('emptyImport');
  const search = document.getElementById('searchInput');
  const sort = document.getElementById('sortSelect');
  const gallery = document.getElementById('gallery');
  const empty = document.getElementById('emptyState');
  const count = document.getElementById('count');
  const dropZone = document.getElementById('dropZone');
  const preview = document.getElementById('preview');
  const previewImage = document.getElementById('previewImage');
  const previewName = document.getElementById('previewName');
  const previewDate = document.getElementById('previewDate');
  const openOriginal = document.getElementById('openOriginal');
  let shots = [];
  let activeShot = null;

  function importFiles(files) {
    [...files].filter(file => file.type.startsWith('image/')).forEach(file => {
      shots.push({ id: crypto.randomUUID ? crypto.randomUUID() : String(Date.now()) + Math.random(), file, url: URL.createObjectURL(file), name: file.name, date: new Date(file.lastModified || Date.now()) });
    });
    render();
  }
  function render() {
    const query = search.value.trim().toLowerCase();
    let visible = shots.filter(shot => shot.name.toLowerCase().includes(query));
    if (sort.value === 'newest') visible.sort((a,b) => b.date-a.date);
    if (sort.value === 'oldest') visible.sort((a,b) => a.date-b.date);
    if (sort.value === 'name') visible.sort((a,b) => a.name.localeCompare(b.name));
    gallery.innerHTML = '';
    visible.forEach(shot => {
      const card = document.createElement('article'); card.className = 'shot'; card.tabIndex = 0;
      const image = document.createElement('img'); image.className = 'thumb'; image.src = shot.url; image.alt = shot.name;
      const info = document.createElement('div'); info.className = 'shot-info';
      const name = document.createElement('div'); name.className = 'shot-name'; name.textContent = shot.name;
      const date = document.createElement('div'); date.className = 'shot-date'; date.textContent = shot.date.toLocaleString();
      info.append(name,date); card.append(image,info);
      card.addEventListener('click', () => showPreview(shot));
      card.addEventListener('keydown', event => { if (event.key === 'Enter' || event.key === ' ') showPreview(shot); });
      gallery.append(card);
    });
    count.textContent = shots.length;
    empty.classList.toggle('hidden', shots.length > 0);
    if (shots.length && visible.length === 0) { gallery.innerHTML = '<div class="hint">No screenshots match your search.</div>'; }
  }
  function showPreview(shot) {
    activeShot = shot; previewImage.src = shot.url; previewName.textContent = shot.name; previewDate.textContent = shot.date.toLocaleString(); preview.classList.remove('hidden');
  }
  function closePreview() { preview.classList.add('hidden'); previewImage.removeAttribute('src'); activeShot = null; }
  importButton.addEventListener('click', () => input.click());
  emptyImport.addEventListener('click', () => input.click());
  input.addEventListener('change', () => { importFiles(input.files); input.value = ''; });
  search.addEventListener('input', render); sort.addEventListener('change', render);
  document.getElementById('closePreview').addEventListener('click', closePreview);
  preview.addEventListener('click', event => { if (event.target === preview) closePreview(); });
  document.addEventListener('keydown', event => { if (event.key === 'Escape') closePreview(); });
  openOriginal.addEventListener('click', () => { if (activeShot) window.open(activeShot.url, '_blank', 'noopener'); });
  ['dragenter','dragover'].forEach(type => dropZone.addEventListener(type, event => { event.preventDefault(); dropZone.classList.add('dragging'); }));
  ['dragleave','drop'].forEach(type => dropZone.addEventListener(type, event => { event.preventDefault(); dropZone.classList.remove('dragging'); }));
  dropZone.addEventListener('drop', event => importFiles(event.dataTransfer.files));
  render();
})();