(() => {
  'use strict';

  /* ---------------- CATALOG DATA ---------------- */
  const COLOR_OVERRIDES = [
    { id: 'violet_cyan', s: '#0f172a', e: '#3b0764', a: '#06b6d4' },
    { id: 'ember_gold', s: '#1c0a05', e: '#7f1d1d', a: '#f59e0b' },
    { id: 'emerald_dark', s: '#041c15', e: '#064e3b', a: '#34d399' },
    { id: 'royal_blue', s: '#081226', e: '#1e3a8a', a: '#38bdf8' },
    { id: 'rose_noir', s: '#180a14', e: '#881337', a: '#fb7185' },
  ];

  const LOGO_PAIRS = [
    { id: 'royal_gold', p: '#f59e0b', s: '#fde68a', t: '#fde68a', bg: '#0f172a' },
    { id: 'cyber_cyan', p: '#7c3aed', s: '#06b6d4', t: '#ffffff', bg: '#0b1120' },
    { id: 'emerald_gold', p: '#059669', s: '#fbbf24', t: '#fef08a', bg: '#022c22' },
    { id: 'crimson_fire', p: '#dc2626', s: '#fb923c', t: '#ffffff', bg: '#270707' },
    { id: 'silver_slate', p: '#e2e8f0', s: '#94a3b8', t: '#ffffff', bg: '#09090b' },
    { id: 'rose_luxe', p: '#e11d48', s: '#f9a8d4', t: '#fff1f2', bg: '#2b0714' },
    { id: 'teal_mint', p: '#0d9488', s: '#5eead4', t: '#ffffff', bg: '#042f2e' },
    { id: 'saffron_navy', p: '#ea580c', s: '#facc15', t: '#ffffff', bg: '#172554' },
  ];

  const LOGO_STYLES = [
    { id: 'storefront', label: 'Storefront Roof' },
    { id: 'shield', label: 'Royal Shield Crest' },
    { id: 'hexagon', label: 'Hexagon Tech Badge' },
    { id: 'arch', label: 'Luxury Gold Arch' },
    { id: 'ribbon', label: 'Modern Ribbon Banner' },
    { id: 'minimal', label: 'Minimal Type Stamp' },
    { id: 'flame', label: 'Flame Creator Icon' },
    { id: 'crescent', label: 'Crescent Heritage' },
  ];

  const LOGO_SYMBOLS = [
    { id: 'none', label: 'None' },
    { id: 'crown', label: 'Crown' },
    { id: 'star', label: 'Star' },
    { id: 'crescent', label: 'Moon' },
    { id: 'shop', label: 'Shop' },
    { id: 'bolt', label: 'Bolt' },
    { id: 'diamond', label: 'Gem' },
    { id: 'flame', label: 'Flame' },
    { id: 'bag', label: 'Bag' },
    { id: 'heart', label: 'Heart' },
    { id: 'shield', label: 'Shield' },
  ];

  const THUMB_TEMPLATES = [
    { id: 't_fire', name: 'Bold Fire', pro: false, b1: '#140604', b2: '#7f1d1d', b3: '#dc2626', a1: '#facc15', a2: '#fb923c', hc: '#ffffff', sc: '#fde68a', bb: '#facc15', bt: '#111827', st: '#180502', pat: 'burst', f: 'Oswald', ps: 'cutout', left: false, sh: 'BIG SECRET\nREVEALED!', sb: 'VIRAL', ss: 'Must watch 2026' },
    { id: 't_cyber', name: 'Tech Cyber', pro: false, b1: '#050b1c', b2: '#172554', b3: '#4c1d95', a1: '#22d3ee', a2: '#a855f7', hc: '#f8fafc', sc: '#a5f3fc', bb: '#06b6d4', bt: '#050b1c', st: '#0b1120', pat: 'grid', f: 'Montserrat', ps: 'slant', left: false, sh: 'TOP 5 AI\nGADGETS', sb: 'TECH PRO', ss: 'Hands-on review' },
    { id: 't_news', name: 'Breaking Red', pro: false, b1: '#240407', b2: '#991b1b', b3: '#0f172a', a1: '#ef4444', a2: '#ffffff', hc: '#ffffff', sc: '#fecaca', bb: '#dc2626', bt: '#ffffff', st: '#09090b', pat: 'stripes', f: 'Oswald', ps: 'panel', left: true, sh: 'BREAKING\nNEWS NOW', sb: 'LIVE', ss: 'Full report' },
    { id: 't_gold', name: 'Finance Gold', pro: true, b1: '#090d16', b2: '#132238', b3: '#1e293b', a1: '#f59e0b', a2: '#fde68a', hc: '#fde68a', sc: '#e2e8f0', bb: '#f59e0b', bt: '#0f172a', st: '#030712', pat: 'frame', f: 'Montserrat', ps: 'arch', left: false, sh: 'GROW MONEY\n10X FAST', sb: 'FINANCE', ss: 'Smart strategy' },
    { id: 't_split', name: 'Drama Split', pro: false, b1: '#0f172a', b2: '#1e293b', b3: '#0284c7', a1: '#38bdf8', a2: '#f43f5e', hc: '#ffffff', sc: '#bae6fd', bb: '#f43f5e', bt: '#ffffff', st: '#020617', pat: 'slash', f: 'Oswald', ps: 'slant', left: false, sh: 'VS BATTLE\nWHO WINS?', sb: 'COMPARE', ss: 'Honest verdict' },
    { id: 't_clean', name: 'Creator Clean', pro: false, light: true, b1: '#f8fafc', b2: '#e2e8f0', b3: '#cbd5e1', a1: '#7c3aed', a2: '#0f172a', hc: '#0f172a', sc: '#334155', bb: '#7c3aed', bt: '#ffffff', st: '#ffffff', pat: 'dots', f: 'Montserrat', ps: 'cutout', left: false, sh: 'MY DAILY\nSETUP TOUR', sb: 'VLOG', ss: 'Minimal desk' },
    { id: 't_game', name: 'Neon Gaming', pro: true, b1: '#0a0118', b2: '#2e1065', b3: '#701a75', a1: '#4ade80', a2: '#e879f9', hc: '#f0fdf4', sc: '#f5d0fe', bb: '#22c55e', bt: '#052e16', st: '#140529', pat: 'circuit', f: 'Oswald', ps: 'cutout', left: false, sh: '1 VS 4\nCLUTCH WIN', sb: 'GAMING', ss: 'Final circle' },
    { id: 't_pod', name: 'Podcast Dark', pro: false, b1: '#0e141b', b2: '#1e293b', b3: '#312e81', a1: '#f97316', a2: '#818cf8', hc: '#f8fafc', sc: '#fed7aa', bb: '#f97316', bt: '#ffffff', st: '#090d16', pat: 'waves', f: 'Poppins', ps: 'arch', left: true, sh: 'UNTOLD\nTRUE STORY', sb: 'PODCAST', ss: 'Episode #42' },
    { id: 't_noir', name: 'Doc Noir', pro: false, b1: '#09090b', b2: '#18181b', b3: '#3f3f46', a1: '#fbbf24', a2: '#a1a1aa', hc: '#fafafa', sc: '#d4d4d8', bb: '#e4e4e7', bt: '#09090b', st: '#000000', pat: 'dots', f: 'Oswald', ps: 'panel', left: false, sh: 'DARK\nMYSTERY', sb: 'CASE FILE', ss: 'Deep dive' },
    { id: 't_yellow', name: 'Viral Yellow', pro: false, b1: '#111827', b2: '#1f2937', b3: '#ca8a04', a1: '#facc15', a2: '#ffffff', hc: '#facc15', sc: '#ffffff', bb: '#ef4444', bt: '#ffffff', st: '#030712', pat: 'stripes', f: 'Montserrat', ps: 'cutout', left: false, sh: "DON'T DO\nTHIS ERROR", sb: 'ALERT', ss: 'Save your time' },
    { id: 't_emerald', name: 'Luxury Emerald', pro: true, b1: '#021a14', b2: '#064e3b', b3: '#0d9488', a1: '#fcd34d', a2: '#6ee7b7', hc: '#ffffff', sc: '#a7f3d0', bb: '#fcd34d', bt: '#022c22', st: '#022c22', pat: 'bokeh', f: 'Montserrat', ps: 'slant', left: false, sh: 'PRO MASTER\nCLASS', sb: 'EXCLUSIVE', ss: 'Zero to hero' },
    { id: 't_sunset', name: 'Sunset Vibe', pro: true, b1: '#1e1b4b', b2: '#be185d', b3: '#f97316', a1: '#fde047', a2: '#f472b6', hc: '#ffffff', sc: '#fef08a', bb: '#ffffff', bt: '#9d174d', st: '#3b0764', pat: 'waves', f: 'Poppins', ps: 'cutout', left: false, sh: 'EPIC TRAVEL\nFILM 4K', sb: 'NEW VLOG', ss: 'Cinematic tour' },
  ];

  const POSTER_TEMPLATES = [
    { id: 'p_sale', name: 'Mega Sale Red', pro: false, b1: '#450a0a', b2: '#991b1b', b3: '#dc2626', a1: '#facc15', a2: '#ffffff', hc: '#ffffff', sc: '#fef08a', bb: '#facc15', bt: '#7f1d1d', st: '#450a0a', pat: 'burst', f: 'Oswald', ill: 'bag', sh: 'FLAT 50% OFF', sb: 'MEGA SALE', ss: 'Weekend super discount!' },
    { id: 'p_open', name: 'Grand Opening', pro: false, b1: '#1e1b4b', b2: '#4338ca', b3: '#7c3aed', a1: '#facc15', a2: '#22d3ee', hc: '#ffffff', sc: '#e0e7ff', bb: '#facc15', bt: '#1e1b4b', st: '#1e1b4b', pat: 'burst', f: 'Oswald', ill: 'shop', sh: 'NOW OPEN!', sb: 'GRAND OPENING', ss: 'Visit for opening gifts!' },
    { id: 'p_gold', name: 'New Stock Gold', pro: true, b1: '#1c0a05', b2: '#4a151b', b3: '#78350f', a1: '#f59e0b', a2: '#fde68a', hc: '#fde68a', sc: '#ffedd5', bb: '#f59e0b', bt: '#271005', st: '#1c0a05', pat: 'frame', f: 'Montserrat', ill: 'gift', sh: 'NEW ARRIVALS', sb: 'FRESH STOCK', ss: 'Premium collection in store' },
    { id: 'p_salon', name: 'Salon Luxe', pro: false, b1: '#181028', b2: '#3b1d5e', b3: '#831843', a1: '#f9a8d4', a2: '#fde68a', hc: '#fdf2f8', sc: '#fbcfe8', bb: '#f472b6', bt: '#181028', st: '#181028', pat: 'bokeh', f: 'Poppins', ill: 'crown', sh: 'GLOW SPECIAL', sb: 'BEAUTY OFFER', ss: 'Flat 30% bridal combo' },
    { id: 'p_bakery', name: 'Bakery Warm', pro: false, light: true, b1: '#fff7ed', b2: '#ffedd5', b3: '#fed7aa', a1: '#c2410c', a2: '#78350f', hc: '#7c2d12', sc: '#9a3412', bb: '#c2410c', bt: '#ffffff', st: '#fff7ed', pat: 'frame', f: 'Poppins', ill: 'cake', sh: 'FRESH CAKES', sb: 'BUY 1 GET 1', ss: 'Baked fresh every morning' },
    { id: 'p_tech', name: 'Electronics Pro', pro: false, b1: '#040d21', b2: '#0c2a5e', b3: '#0284c7', a1: '#38bdf8', a2: '#22d3ee', hc: '#ffffff', sc: '#bae6fd', bb: '#22d3ee', bt: '#040d21', st: '#040d21', pat: 'grid', f: 'Montserrat', ill: 'phone', sh: 'SMART DEALS', sb: 'EXCHANGE OFFER', ss: 'Best price + warranty' },
    { id: 'p_fashion', name: 'Fashion Drop', pro: false, light: true, b1: '#f1f5f9', b2: '#e2e8f0', b3: '#cbd5e1', a1: '#0f172a', a2: '#e11d48', hc: '#0f172a', sc: '#475569', bb: '#e11d48', bt: '#ffffff', st: '#ffffff', pat: 'frame', f: 'Montserrat', ill: 'hanger', sh: 'NEW SEASON', sb: 'STYLE EDIT', ss: 'Trendy wear from ₹499' },
    { id: 'p_grocery', name: 'Fresh Grocery', pro: false, b1: '#052e16', b2: '#14532d', b3: '#16a34a', a1: '#fde047', a2: '#86efac', hc: '#ffffff', sc: '#dcfce7', bb: '#fde047', bt: '#14532d', st: '#052e16', pat: 'waves', f: 'Poppins', ill: 'basket', sh: 'SUPER MART', sb: 'HOME DELIVERY', ss: 'Fresh veggies daily' },
    { id: 'p_clear', name: 'Flash Sale', pro: true, b1: '#2e1065', b2: '#6d28d9', b3: '#db2777', a1: '#fde047', a2: '#38bdf8', hc: '#ffffff', sc: '#fce7f3', bb: '#fde047', bt: '#2e1065', st: '#2e1065', pat: 'stripes', f: 'Oswald', ill: 'mega', sh: 'UP TO 70% OFF', sb: '48 HRS ONLY', ss: 'Hurry before stock ends!' },
    { id: 'p_vip', name: 'VIP Showroom', pro: true, b1: '#030712', b2: '#111827', b3: '#1f2937', a1: '#f59e0b', a2: '#06b6d4', hc: '#ffffff', sc: '#fcd34d', bb: '#06b6d4', bt: '#030712', st: '#000000', pat: 'circuit', f: 'Oswald', ill: 'gem', sh: 'ROYAL EDITION', sb: 'VIP LAUNCH', ss: 'Limited luxury pieces' },
  ];

  const FESTIVAL_TEMPLATES = [
    { id: 'f_ramadan', name: 'Ramadan Kareem', pro: false, b1: '#021a14', b2: '#064e3b', b3: '#0a2e36', a1: '#f59e0b', a2: '#fde68a', hc: '#fde68a', sc: '#dcfce7', bb: '#f59e0b', bt: '#022c22', st: '#021a14', pat: 'mandala', f: 'Montserrat', motif: 'ramadan', sh: 'Ramadan Kareem', sb: 'BLESSED MONTH', ss: 'Peace, mercy & countless blessings' },
    { id: 'f_eid_fitr', name: 'Eid-ul-Fitr', pro: false, b1: '#0b1120', b2: '#134e4a', b3: '#0f766e', a1: '#fbbf24', a2: '#fef08a', hc: '#fef08a', sc: '#e6fffa', bb: '#fbbf24', bt: '#0f172a', st: '#042f2e', pat: 'bokeh', f: 'Montserrat', motif: 'eid_fitr', sh: 'Eid Mubarak', sb: 'EID-UL-FITR', ss: 'Wishing you joy & prosperity' },
    { id: 'f_eid_adha', name: 'Eid-ul-Adha', pro: true, b1: '#2b0712', b2: '#581124', b3: '#78350f', a1: '#f59e0b', a2: '#fde68a', hc: '#fde68a', sc: '#ffedd5', bb: '#f59e0b', bt: '#2b0712', st: '#2b0712', pat: 'mandala', f: 'Montserrat', motif: 'eid_adha', sh: 'Eid-ul-Adha\nMubarak', sb: 'BAKRID MUBARAK', ss: 'May your sacrifices be rewarded' },
    { id: 'f_shab', name: 'Shab-e-Barat', pro: false, b1: '#05081a', b2: '#1e1b4b', b3: '#312e81', a1: '#fde047', a2: '#a5b4fc', hc: '#fef9c3', sc: '#e0e7ff', bb: '#e0e7ff', bt: '#1e1b4b', st: '#05081a', pat: 'bokeh', f: 'Poppins', motif: 'shab', sh: 'Shab-e-Barat\nMubarak', sb: 'NIGHT OF MERCY', ss: 'Remember us in your prayers' },
    { id: 'f_jummah', name: 'Jummah Mubarak', pro: false, b1: '#032318', b2: '#065f46', b3: '#047857', a1: '#fcd34d', a2: '#ffffff', hc: '#ffffff', sc: '#d1fae5', bb: '#fcd34d', bt: '#064e3b', st: '#032318', pat: 'frame', f: 'Montserrat', motif: 'jummah', sh: 'Jummah\nMubarak', sb: 'BLESSED FRIDAY', ss: 'May Allah bless your day' },
    { id: 'f_milad', name: 'Milad-un-Nabi', pro: true, b1: '#031f14', b2: '#14532d', b3: '#365314', a1: '#fbbf24', a2: '#fef08a', hc: '#fef08a', sc: '#ecfccb', bb: '#fbbf24', bt: '#052e16', st: '#031f14', pat: 'mandala', f: 'Montserrat', motif: 'milad', sh: 'Eid Milad-un\nNabi Mubarak', sb: '12 RABI-UL-AWWAL', ss: 'Heartfelt greetings to all' },
    { id: 'f_diwali', name: 'Happy Diwali', pro: false, b1: '#1f0933', b2: '#6b143d', b3: '#b45309', a1: '#fbbf24', a2: '#fb7185', hc: '#fef08a', sc: '#ffedd5', bb: '#ea580c', bt: '#ffffff', st: '#1f0933', pat: 'mandala', f: 'Montserrat', motif: 'diwali', sh: 'Happy Diwali', sb: 'FESTIVAL OF LIGHTS', ss: 'May light & wealth fill your home' },
    { id: 'f_holi', name: 'Happy Holi', pro: false, b1: '#3b0764', b2: '#be185d', b3: '#0284c7', a1: '#fde047', a2: '#4ade80', hc: '#ffffff', sc: '#fef08a', bb: '#fde047', bt: '#4a044e', st: '#3b0764', pat: 'bokeh', f: 'Poppins', motif: 'holi', sh: 'Happy Holi!', sb: 'FESTIVAL OF COLORS', ss: 'Splash of joy & happiness' },
    { id: 'f_newyear', name: 'New Year', pro: true, b1: '#030712', b2: '#0f172a', b3: '#1e1b4b', a1: '#f59e0b', a2: '#fde68a', hc: '#fde68a', sc: '#f8fafc', bb: '#f59e0b', bt: '#030712', st: '#000000', pat: 'burst', f: 'Oswald', motif: 'newyear', sh: 'HAPPY NEW\nYEAR 2027', sb: 'CELEBRATIONS', ss: 'Cheers to new dreams!' },
    { id: 'f_ind', name: '15 Aug India', pro: false, light: true, b1: '#ffedd5', b2: '#ffffff', b3: '#dcfce7', a1: '#ea580c', a2: '#15803d', hc: '#1e3a8a', sc: '#0f172a', bb: '#1e3a8a', bt: '#ffffff', st: '#ffffff', pat: 'waves', f: 'Montserrat', motif: 'india', sh: 'Happy\nIndependence Day', sb: '15 AUGUST', ss: 'Saluting the spirit of freedom' },
    { id: 'f_rep', name: '26 Jan India', pro: false, light: true, b1: '#fff7ed', b2: '#f8fafc', b3: '#dcfce7', a1: '#1e3a8a', a2: '#ea580c', hc: '#1e3a8a', sc: '#14532d', bb: '#ea580c', bt: '#ffffff', st: '#ffffff', pat: 'frame', f: 'Oswald', motif: 'india', sh: 'HAPPY\nREPUBLIC DAY', sb: '26 JANUARY', ss: 'One Nation · Proud Heritage' },
  ];

  const CARD_TEMPLATES = [
    { id: 'c_white', name: 'Corporate White', pro: false, light: true, b1: '#ffffff', b2: '#f8fafc', b3: '#e2e8f0', a1: '#1d4ed8', a2: '#06b6d4', hc: '#0f172a', sc: '#475569', bb: '#1d4ed8', bt: '#ffffff', pat: 'slash', f: 'Montserrat' },
    { id: 'c_gold', name: 'Matte Gold', pro: true, b1: '#09090b', b2: '#18181b', b3: '#27272a', a1: '#f59e0b', a2: '#fde68a', hc: '#fde68a', sc: '#d4d4d8', bb: '#f59e0b', bt: '#09090b', pat: 'frame', f: 'Montserrat' },
    { id: 'c_glass', name: 'Gradient Glass', pro: false, b1: '#0f172a', b2: '#312e81', b3: '#0e7490', a1: '#22d3ee', a2: '#a78bfa', hc: '#ffffff', sc: '#cbd5e1', bb: '#22d3ee', bt: '#0f172a', pat: 'bokeh', f: 'Poppins' },
    { id: 'c_split', name: 'Minimal Split', pro: false, light: true, b1: '#f8fafc', b2: '#f1f5f9', b3: '#e2e8f0', a1: '#0f172a', a2: '#10b981', hc: '#0f172a', sc: '#475569', bb: '#10b981', bt: '#ffffff', pat: 'stripes', f: 'Poppins' },
    { id: 'c_tech', name: 'Tech Circuit', pro: false, b1: '#030712', b2: '#0f172a', b3: '#1e3a8a', a1: '#38bdf8', a2: '#818cf8', hc: '#f8fafc', sc: '#bae6fd', bb: '#38bdf8', bt: '#030712', pat: 'circuit', f: 'Montserrat' },
    { id: 'c_royal', name: 'Royal Crest', pro: true, b1: '#2b0712', b2: '#581124', b3: '#881337', a1: '#fcd34d', a2: '#fda4af', hc: '#fffbeb', sc: '#fecdd3', bb: '#fcd34d', bt: '#4c0519', pat: 'mandala', f: 'Montserrat' },
  ];

  const LAYERS = [
    { id: 'headline', label: 'Headline' },
    { id: 'badge', label: 'Badge' },
    { id: 'note', label: 'Note / Sub' },
    { id: 'photo', label: 'Photo / Art' },
    { id: 'brand', label: 'Logo / Footer' },
  ];

  /* ---------------- LOCAL STORAGE STATE ---------------- */
  const LS_BRAND = 'pc_brand_v2';
  const LS_UNLOCKED = 'pc_unlocked_v2';

  const defaultBrand = {
    shopName: 'Apex Digital Studio',
    tagline: 'Quality Design · Fast Delivery',
    phone: '+91 98765 43210',
    address: 'MG Road, New Delhi',
    owner: 'Aarav Sharma',
    role: 'Founder & Creative Head',
    email: '@apexdigital.in',
    logoDataUrl: '',
  };

  function loadJSON(key, fallback) {
    try { return JSON.parse(localStorage.getItem(key)) || fallback; } catch { return fallback; }
  }

  const state = {
    tab: 'thumbnail',
    brand: Object.assign({}, defaultBrand, loadJSON(LS_BRAND, {})),
    unlocked: new Set(loadJSON(LS_UNLOCKED, [])),
    logoImg: null,
    thumb: { format: '16:9', tplId: 't_fire', headline: 'BIG SECRET\nREVEALED!', badge: 'LIVE UPDATE', sub: 'Step-by-step guide · 2026', hindi: false, photo: null, bright: 0, contrast: 1.08, glow: true },
    poster: { format: '1:1', tplId: 'p_sale', headline: 'FLAT 50% OFF', badge: 'LIMITED OFFER', note: 'Special Deals on All New Arrivals. Visit Today!', hindi: false, photo: null },
    festival: { format: '1:1', tplId: 'f_ramadan', headline: 'Ramadan Kareem', badge: 'BLESSED MONTH', note: 'May this holy month bring peace & countless blessings.', hindi: false },
    card: { tplId: 'c_white', tagline: true, qr: true },
    logo: { style: 'shield', symbol: 'crown', pairId: 'royal_gold', name: 'Apex Digital', slogan: 'EST. 2026 · STUDIO', checker: true },
    adjust: {
      on: false, layer: 'headline', stroke: 1.0, shadow: 1.0, colorId: null,
      t: {}, undo: [],
    },
  };

  const $ = (id) => document.getElementById(id);
  const mainCanvas = $('mainCanvas');
  const mainCtx = mainCanvas.getContext('2d');
  let toastTimer = null;

  function showToast(msg) {
    const el = $('toast');
    el.textContent = msg;
    el.hidden = false;
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => { el.hidden = true; }, 2600);
  }

  /* ---------------- PLAY STORE COMPLIANT AD MANAGER ---------------- */
  let pendingAdCb = null;
  let exportCount = 0;
  let adTimer = null;

  window.AdManager = {
    showRewarded(onSuccess, titleText = 'PRO Template') {
      pendingAdCb = onSuccess;
      $('adModalTitle').textContent = 'Watch 1 Short Ad to Unlock This HD Design';
      $('adModalText').textContent = `Unlock "${titleText}" permanently offline with zero watermark.`;
      $('adProgressWrap').hidden = true;
      $('adProgressBar').style.width = '0%';
      $('adModalActions').hidden = false;
      $('adModal').hidden = false;
    },
    showInterstitial() {
      $('adModalTitle').textContent = 'PosterCraft Sponsor Preview';
      $('adModalText').textContent = 'Test-mode ad preview · Continuing shortly...';
      $('adProgressWrap').hidden = false;
      $('adModalActions').hidden = true;
      $('adModal').hidden = false;
      runAdProgress(2, () => { $('adModal').hidden = true; });
    },
  };

  function runAdProgress(secs, done) {
    clearInterval(adTimer);
    let step = 0;
    const total = secs * 10;
    adTimer = setInterval(() => {
      step++;
      $('adProgressBar').style.width = `${Math.min(100, (step / total) * 100)}%`;
      if (step >= total) { clearInterval(adTimer); done(); }
    }, 100);
  }

  $('watchAdBtn').addEventListener('click', () => {
    $('adModalActions').hidden = true;
    $('adProgressWrap').hidden = false;
    $('adModalTitle').textContent = 'Unlocking HD Design...';
    runAdProgress(3, () => {
      $('adModal').hidden = true;
      if (pendingAdCb) { const fn = pendingAdCb; pendingAdCb = null; fn(); }
    });
  });
  $('cancelAdBtn').addEventListener('click', () => {
    clearInterval(adTimer);
    pendingAdCb = null;
    $('adModal').hidden = true;
  });

  /* ---------------- CANVAS HELPERS ---------------- */
  function alpha(hex, a) {
    const clean = hex.replace('#', '');
    const n = parseInt(clean.length === 3 ? clean.split('').map(c => c + c).join('') : clean, 16);
    return `rgba(${(n >> 16) & 255},${(n >> 8) & 255},${n & 255},${a})`;
  }

  function fontFamily(pref, text) {
    if (/[\u0900-\u097F]/.test(text)) return '"Noto Sans Devanagari", "Poppins", sans-serif';
    return `"${pref}", "Noto Sans Devanagari", "Poppins", sans-serif`;
  }

  function initialsOf(name) {
    const w = (name || 'PC').trim().split(/\s+/).filter(Boolean);
    if (!w.length) return 'PC';
    if (/[\u0900-\u097F]/.test(name)) return w[0].slice(0, 2);
    return w.length >= 2 ? (w[0][0] + w[1][0]).toUpperCase() : w[0].slice(0, 2).toUpperCase();
  }

  function roundRect(ctx, x, y, w, h, r) {
    const rr = Math.min(r, w / 2, h / 2);
    ctx.beginPath();
    ctx.moveTo(x + rr, y);
    ctx.arcTo(x + w, y, x + w, y + h, rr);
    ctx.arcTo(x + w, y + h, x, y + h, rr);
    ctx.arcTo(x, y + h, x, y, rr);
    ctx.arcTo(x, y, x + w, y, rr);
    ctx.closePath();
  }

  function drawStar(ctx, cx, cy, r, color) {
    ctx.fillStyle = color;
    ctx.beginPath();
    for (let i = 0; i < 8; i++) {
      const rad = i % 2 === 0 ? r : r * 0.34;
      const a = (i * Math.PI) / 4 - Math.PI / 2;
      const x = cx + Math.cos(a) * rad, y = cy + Math.sin(a) * rad;
      i === 0 ? ctx.moveTo(x, y) : ctx.lineTo(x, y);
    }
    ctx.closePath(); ctx.fill();
  }

  function drawCrescent(ctx, cx, cy, r, color, glow) {
    if (glow) {
      const g = ctx.createRadialGradient(cx, cy, 0, cx, cy, r * 1.9);
      g.addColorStop(0, alpha(glow, 0.4)); g.addColorStop(1, 'transparent');
      ctx.fillStyle = g; ctx.beginPath(); ctx.arc(cx, cy, r * 1.9, 0, Math.PI * 2); ctx.fill();
    }
    ctx.save();
    const off = document.createElement('canvas');
    off.width = off.height = Math.ceil(r * 3);
    const octx = off.getContext('2d');
    const c = off.width / 2;
    octx.fillStyle = color;
    octx.beginPath(); octx.arc(c, c, r, 0, Math.PI * 2); octx.fill();
    octx.globalCompositeOperation = 'destination-out';
    octx.beginPath(); octx.arc(c + r * 0.34, c - r * 0.16, r * 0.84, 0, Math.PI * 2); octx.fill();
    ctx.drawImage(off, cx - c, cy - c);
    ctx.restore();
    drawStar(ctx, cx + r * 0.42, cy - r * 0.06, r * 0.22, '#fffbeb');
  }

  function drawLantern(ctx, cx, topY, cordLen, r, frame, glow) {
    ctx.strokeStyle = alpha(frame, 0.85); ctx.lineWidth = r * 0.08;
    ctx.beginPath(); ctx.moveTo(cx, topY); ctx.lineTo(cx, topY + cordLen); ctx.stroke();
    const by = topY + cordLen;
    const g = ctx.createRadialGradient(cx, by + r, 0, cx, by + r, r * 2.1);
    g.addColorStop(0, alpha(glow, 0.42)); g.addColorStop(1, 'transparent');
    ctx.fillStyle = g; ctx.beginPath(); ctx.arc(cx, by + r, r * 2.1, 0, Math.PI * 2); ctx.fill();
    ctx.fillStyle = frame;
    ctx.beginPath(); ctx.moveTo(cx, by - r * 0.25); ctx.lineTo(cx + r * 0.7, by + r * 0.4); ctx.lineTo(cx - r * 0.7, by + r * 0.4); ctx.closePath(); ctx.fill();
    const bg = ctx.createLinearGradient(cx, by + r * 0.4, cx, by + r * 1.7);
    bg.addColorStop(0, '#fffbeb'); bg.addColorStop(0.55, glow); bg.addColorStop(1, frame);
    ctx.fillStyle = bg; roundRect(ctx, cx - r * 0.6, by + r * 0.4, r * 1.2, r * 1.35, r * 0.2); ctx.fill();
    ctx.strokeStyle = frame; ctx.lineWidth = r * 0.08; ctx.stroke();
    ctx.beginPath(); ctx.moveTo(cx, by + r * 0.4); ctx.lineTo(cx, by + r * 1.75); ctx.stroke();
  }

  function drawMosque(ctx, w, baseY, maxH, fill, rim) {
    ctx.beginPath();
    ctx.moveTo(0, baseY);
    ctx.lineTo(w * 0.08, baseY); ctx.lineTo(w * 0.085, baseY - maxH * 0.9); ctx.lineTo(w * 0.1, baseY - maxH * 1.08);
    ctx.lineTo(w * 0.115, baseY - maxH * 0.9); ctx.lineTo(w * 0.12, baseY - maxH * 0.3);
    ctx.lineTo(w * 0.2, baseY - maxH * 0.3); ctx.bezierCurveTo(w * 0.2, baseY - maxH * 0.65, w * 0.34, baseY - maxH * 0.65, w * 0.34, baseY - maxH * 0.3);
    ctx.lineTo(w * 0.37, baseY - maxH * 0.3); ctx.bezierCurveTo(w * 0.37, baseY - maxH * 0.96, w * 0.63, baseY - maxH * 0.96, w * 0.63, baseY - maxH * 0.3);
    ctx.lineTo(w * 0.66, baseY - maxH * 0.3); ctx.bezierCurveTo(w * 0.66, baseY - maxH * 0.65, w * 0.8, baseY - maxH * 0.65, w * 0.8, baseY - maxH * 0.3);
    ctx.lineTo(w * 0.88, baseY - maxH * 0.3); ctx.lineTo(w * 0.885, baseY - maxH * 0.9); ctx.lineTo(w * 0.9, baseY - maxH * 1.08);
    ctx.lineTo(w * 0.915, baseY - maxH * 0.9); ctx.lineTo(w * 0.92, baseY); ctx.lineTo(w, baseY);
    ctx.lineTo(w, baseY + maxH * 0.18); ctx.lineTo(0, baseY + maxH * 0.18); ctx.closePath();
    ctx.fillStyle = fill; ctx.fill();
    ctx.strokeStyle = alpha(rim, 0.55); ctx.lineWidth = Math.max(1.5, maxH * 0.024); ctx.stroke();
  }

  function drawArch(ctx, w, h, color) {
    const m = Math.min(w, h) * 0.055;
    ctx.strokeStyle = alpha(color, 0.72); ctx.lineWidth = Math.min(w, h) * 0.008;
    ctx.beginPath();
    ctx.moveTo(m, h * 0.86); ctx.lineTo(m, h * 0.30);
    ctx.bezierCurveTo(m, h * 0.12, w * 0.34, h * 0.10, w * 0.5, h * 0.055);
    ctx.bezierCurveTo(w * 0.66, h * 0.10, w - m, h * 0.12, w - m, h * 0.30);
    ctx.lineTo(w - m, h * 0.86); ctx.stroke();
  }

  function drawDiya(ctx, cx, cy, s) {
    const g = ctx.createRadialGradient(cx, cy - s * 0.4, 0, cx, cy - s * 0.4, s * 1.15);
    g.addColorStop(0, 'rgba(253,224,71,0.65)'); g.addColorStop(0.5, 'rgba(234,88,12,0.28)'); g.addColorStop(1, 'transparent');
    ctx.fillStyle = g; ctx.beginPath(); ctx.arc(cx, cy - s * 0.4, s * 1.15, 0, Math.PI * 2); ctx.fill();
    ctx.fillStyle = '#f97316';
    ctx.beginPath(); ctx.moveTo(cx, cy - s * 0.82); ctx.bezierCurveTo(cx + s * 0.35, cy - s * 0.3, cx + s * 0.25, cy, cx, cy);
    ctx.bezierCurveTo(cx - s * 0.25, cy, cx - s * 0.35, cy - s * 0.3, cx, cy - s * 0.82); ctx.fill();
    ctx.fillStyle = '#fef08a';
    ctx.beginPath(); ctx.moveTo(cx, cy - s * 0.56); ctx.bezierCurveTo(cx + s * 0.16, cy - s * 0.25, cx + s * 0.12, cy - s * 0.04, cx, cy - s * 0.04);
    ctx.bezierCurveTo(cx - s * 0.12, cy - s * 0.04, cx - s * 0.16, cy - s * 0.25, cx, cy - s * 0.56); ctx.fill();
    ctx.fillStyle = '#ea580c';
    ctx.beginPath(); ctx.moveTo(cx - s * 0.65, cy); ctx.lineTo(cx + s * 0.65, cy);
    ctx.bezierCurveTo(cx + s * 0.54, cy + s * 0.46, cx - s * 0.54, cy + s * 0.46, cx - s * 0.65, cy); ctx.fill();
    ctx.strokeStyle = '#facc15'; ctx.lineWidth = s * 0.06; ctx.beginPath(); ctx.moveTo(cx - s * 0.6, cy + 2); ctx.lineTo(cx + s * 0.6, cy + 2); ctx.stroke();
  }

  function drawFestivalMotif(ctx, w, h, motif, a1, a2) {
    const minD = Math.min(w, h);
    if (['ramadan', 'eid_fitr', 'eid_adha', 'shab', 'jummah', 'milad'].includes(motif)) {
      drawArch(ctx, w, h, a1);
      [[0.12, 0.12], [0.24, 0.28], [0.36, 0.10], [0.64, 0.12], [0.78, 0.26], [0.90, 0.14]]
        .forEach(([fx, fy], i) => drawStar(ctx, w * fx, h * fy, minD * (i % 2 ? 0.011 : 0.018), alpha(a2, 0.85)));
      drawLantern(ctx, w * 0.14, 0, h * 0.24, minD * 0.055, a1, a2);
      drawLantern(ctx, w * 0.86, 0, h * 0.26, minD * 0.055, a1, a2);
      if (motif === 'shab') {
        const g = ctx.createRadialGradient(w * 0.5, h * 0.21, 0, w * 0.5, h * 0.21, minD * 0.22);
        g.addColorStop(0, '#ffffff'); g.addColorStop(0.42, '#fef08a'); g.addColorStop(1, 'transparent');
        ctx.fillStyle = g; ctx.beginPath(); ctx.arc(w * 0.5, h * 0.21, minD * 0.22, 0, Math.PI * 2); ctx.fill();
      } else {
        drawCrescent(ctx, motif === 'eid_adha' ? w * 0.72 : w * 0.5, h * 0.21, minD * 0.095, a2, a1);
      }
      drawMosque(ctx, w, h * 0.875, h * 0.18, 'rgba(3,18,14,0.78)', a1);
    } else if (motif === 'diwali') {
      drawSparkler(ctx, w * 0.2, h * 0.22, minD * 0.13, a1);
      drawSparkler(ctx, w * 0.8, h * 0.2, minD * 0.14, a2);
      drawDiya(ctx, w * 0.22, h * 0.8, minD * 0.09);
      drawDiya(ctx, w * 0.5, h * 0.81, minD * 0.11);
      drawDiya(ctx, w * 0.78, h * 0.8, minD * 0.09);
    } else if (motif === 'holi') {
      [['#f43f5e', 0.14, 0.18, 0.18], ['#22d3ee', 0.86, 0.20, 0.17], ['#facc15', 0.18, 0.76, 0.15], ['#4ade80', 0.84, 0.74, 0.16]].forEach(([c, fx, fy, fr]) => {
        ctx.fillStyle = alpha(c, 0.45);
        ctx.beginPath(); ctx.arc(w * fx, h * fy, minD * fr * 0.72, 0, Math.PI * 2); ctx.fill();
        for (let i = 0; i < 8; i++) {
          const a = (i * Math.PI) / 4;
          ctx.beginPath(); ctx.arc(w * fx + Math.cos(a) * minD * fr * 0.8, h * fy + Math.sin(a) * minD * fr * 0.8, minD * fr * 0.14, 0, Math.PI * 2); ctx.fill();
        }
      });
    } else if (motif === 'newyear') {
      drawSparkler(ctx, w * 0.2, h * 0.22, minD * 0.15, a1);
      drawSparkler(ctx, w * 0.82, h * 0.2, minD * 0.16, a2);
      drawSparkler(ctx, w * 0.5, h * 0.14, minD * 0.11, '#ffffff');
    } else if (motif === 'india') {
      ctx.fillStyle = 'rgba(255,153,51,0.9)';
      ctx.beginPath(); ctx.moveTo(0, 0); ctx.lineTo(w, 0); ctx.lineTo(w, h * 0.14); ctx.bezierCurveTo(w * 0.65, h * 0.06, w * 0.35, h * 0.22, 0, h * 0.12); ctx.closePath(); ctx.fill();
      ctx.fillStyle = 'rgba(19,136,8,0.9)';
      ctx.beginPath(); ctx.moveTo(0, h * 0.88); ctx.lineTo(w, h * 0.88); ctx.lineTo(w, h * 0.74); ctx.bezierCurveTo(w * 0.68, h * 0.84, w * 0.32, h * 0.70, 0, h * 0.80); ctx.closePath(); ctx.fill();
      const cx = w * 0.5, cy = h * 0.22, r = minD * 0.088;
      ctx.strokeStyle = '#1e3a8a'; ctx.lineWidth = r * 0.1; ctx.beginPath(); ctx.arc(cx, cy, r, 0, Math.PI * 2); ctx.stroke();
      ctx.lineWidth = r * 0.04;
      for (let i = 0; i < 24; i++) {
        const a = (i * Math.PI) / 12;
        ctx.beginPath(); ctx.moveTo(cx, cy); ctx.lineTo(cx + Math.cos(a) * r, cy + Math.sin(a) * r); ctx.stroke();
      }
    }
  }

  function drawSparkler(ctx, cx, cy, r, color) {
    ctx.strokeStyle = alpha(color, 0.75); ctx.lineWidth = Math.max(1.5, r * 0.03);
    for (let i = 0; i < 14; i++) {
      const a = (i * Math.PI) / 7;
      const o = i % 2 === 0 ? r : r * 0.66;
      ctx.beginPath(); ctx.moveTo(cx + Math.cos(a) * r * 0.2, cy + Math.sin(a) * r * 0.2); ctx.lineTo(cx + Math.cos(a) * o, cy + Math.sin(a) * o); ctx.stroke();
      ctx.fillStyle = color; ctx.beginPath(); ctx.arc(cx + Math.cos(a) * o, cy + Math.sin(a) * o, Math.max(1.5, r * 0.045), 0, Math.PI * 2); ctx.fill();
    }
  }

  function drawBgPattern(ctx, w, h, tpl) {
    const g = ctx.createLinearGradient(0, 0, w, h);
    g.addColorStop(0, tpl.b1); g.addColorStop(0.52, tpl.b2); g.addColorStop(1, tpl.b3);
    ctx.fillStyle = g; ctx.fillRect(0, 0, w, h);
    const rg = ctx.createRadialGradient(w * 0.72, h * 0.4, 0, w * 0.72, h * 0.4, Math.min(w, h) * 0.85);
    rg.addColorStop(0, alpha(tpl.a1, 0.25)); rg.addColorStop(1, 'transparent');
    ctx.fillStyle = rg; ctx.fillRect(0, 0, w, h);

    if (tpl.pat === 'burst') {
      ctx.fillStyle = alpha(tpl.a1, 0.11);
      for (let i = 0; i < 18; i += 2) {
        const a1 = (i / 18) * Math.PI * 2, a2 = ((i + 0.8) / 18) * Math.PI * 2, r = Math.max(w, h) * 1.1;
        ctx.beginPath(); ctx.moveTo(w * 0.5, h * 0.5); ctx.lineTo(w * 0.5 + Math.cos(a1) * r, h * 0.5 + Math.sin(a1) * r);
        ctx.lineTo(w * 0.5 + Math.cos(a2) * r, h * 0.5 + Math.sin(a2) * r); ctx.closePath(); ctx.fill();
      }
    } else if (tpl.pat === 'grid') {
      ctx.strokeStyle = alpha(tpl.a1, 0.13); ctx.lineWidth = Math.max(1, w * 0.002);
      const step = Math.min(w, h) * 0.08;
      for (let x = 0; x <= w; x += step) { ctx.beginPath(); ctx.moveTo(x, 0); ctx.lineTo(x, h); ctx.stroke(); }
      for (let y = 0; y <= h; y += step) { ctx.beginPath(); ctx.moveTo(0, y); ctx.lineTo(w, y); ctx.stroke(); }
    } else if (tpl.pat === 'stripes') {
      ctx.strokeStyle = alpha(tpl.a1, 0.10); ctx.lineWidth = Math.min(w, h) * 0.045;
      for (let x = -h; x < w + h; x += Math.min(w, h) * 0.13) { ctx.beginPath(); ctx.moveTo(x, 0); ctx.lineTo(x + h * 0.6, h); ctx.stroke(); }
    } else if (tpl.pat === 'bokeh') {
      [[0.18, 0.22, 0.18], [0.84, 0.25, 0.22], [0.32, 0.78, 0.16], [0.75, 0.72, 0.2]].forEach(([fx, fy, fr], i) => {
        ctx.fillStyle = alpha(i % 2 ? tpl.a2 : tpl.a1, 0.14);
        ctx.beginPath(); ctx.arc(w * fx, h * fy, Math.min(w, h) * fr, 0, Math.PI * 2); ctx.fill();
      });
    } else if (tpl.pat === 'frame') {
      const m = Math.min(w, h) * 0.045;
      ctx.strokeStyle = alpha(tpl.a1, 0.42); ctx.lineWidth = Math.max(1.5, Math.min(w, h) * 0.004);
      ctx.strokeRect(m, m, w - m * 2, h - m * 2);
    } else if (tpl.pat === 'slash') {
      ctx.fillStyle = alpha(tpl.a1, 0.16);
      ctx.beginPath(); ctx.moveTo(w * 0.56, 0); ctx.lineTo(w * 0.63, 0); ctx.lineTo(w * 0.48, h); ctx.lineTo(w * 0.41, h); ctx.closePath(); ctx.fill();
    } else if (tpl.pat === 'dots') {
      ctx.fillStyle = alpha(tpl.a1, 0.14);
      const step = Math.min(w, h) * 0.06;
      for (let y = step * 0.5; y < h; y += step) for (let x = step * 0.5; x < w; x += step) {
        ctx.beginPath(); ctx.arc(x, y, step * 0.15, 0, Math.PI * 2); ctx.fill();
      }
    } else if (tpl.pat === 'mandala') {
      ctx.strokeStyle = alpha(tpl.a1, 0.2); ctx.lineWidth = Math.max(1, Math.min(w, h) * 0.004);
      const r = Math.min(w, h) * 0.36;
      ctx.beginPath(); ctx.arc(w * 0.5, h * 0.48, r, 0, Math.PI * 2); ctx.stroke();
      for (let i = 0; i < 12; i++) {
        const a = (i * Math.PI) / 6;
        ctx.beginPath(); ctx.arc(w * 0.5 + Math.cos(a) * r * 0.85, h * 0.48 + Math.sin(a) * r * 0.85, r * 0.12, 0, Math.PI * 2); ctx.stroke();
      }
    } else if (tpl.pat === 'waves') {
      ctx.fillStyle = alpha(tpl.a1, 0.13);
      ctx.beginPath(); ctx.moveTo(0, h * 0.72); ctx.bezierCurveTo(w * 0.3, h * 0.55, w * 0.7, h * 0.88, w, h * 0.64); ctx.lineTo(w, h); ctx.lineTo(0, h); ctx.closePath(); ctx.fill();
    } else if (tpl.pat === 'circuit') {
      ctx.strokeStyle = alpha(tpl.a1, 0.2); ctx.lineWidth = Math.max(1.5, Math.min(w, h) * 0.005);
      [0.2, 0.38, 0.68, 0.82].forEach((fy, i) => {
        const mx = w * (0.24 + i * 0.18);
        ctx.beginPath(); ctx.moveTo(0, h * fy); ctx.lineTo(mx, h * fy); ctx.lineTo(mx + h * 0.08, h * (fy + 0.06)); ctx.stroke();
      });
    }
  }

  function drawCreatorSilhouette(ctx, x, y, w, h, a1, a2) {
    const cx = x + w / 2;
    const rg = ctx.createRadialGradient(cx, y + h * 0.36, 0, cx, y + h * 0.36, w * 0.62);
    rg.addColorStop(0, alpha(a1, 0.55)); rg.addColorStop(0.5, alpha(a2, 0.22)); rg.addColorStop(1, 'transparent');
    ctx.fillStyle = rg; ctx.beginPath(); ctx.arc(cx, y + h * 0.36, w * 0.62, 0, Math.PI * 2); ctx.fill();

    const grad = ctx.createLinearGradient(cx, y + h * 0.1, cx, y + h);
    grad.addColorStop(0, '#1e293b'); grad.addColorStop(1, '#070c17');
    const rim = ctx.createLinearGradient(x, y, x + w, y + h);
    rim.addColorStop(0, a1); rim.addColorStop(1, a2);
    ctx.fillStyle = grad; ctx.strokeStyle = rim; ctx.lineWidth = Math.max(2, w * 0.022);

    ctx.beginPath();
    ctx.moveTo(cx - w * 0.44, y + h);
    ctx.bezierCurveTo(cx - w * 0.42, y + h * 0.62, cx - w * 0.24, y + h * 0.52, cx - w * 0.1, y + h * 0.50);
    ctx.lineTo(cx + w * 0.1, y + h * 0.50);
    ctx.bezierCurveTo(cx + w * 0.24, y + h * 0.52, cx + w * 0.42, y + h * 0.62, cx + w * 0.44, y + h);
    ctx.closePath(); ctx.fill(); ctx.stroke();

    ctx.beginPath(); ctx.arc(cx, y + h * 0.28, w * 0.20, 0, Math.PI * 2); ctx.fill(); ctx.stroke();
  }

  function drawShopIllustration(ctx, x, y, w, h, ill, a1, a2, light) {
    const cx = x + w / 2, cy = y + h / 2, s = Math.min(w, h) * 0.34;
    const fg = ctx.createLinearGradient(cx - s, cy - s, cx + s, cy + s);
    fg.addColorStop(0, a1); fg.addColorStop(1, a2);
    const ink = light ? '#0f172a' : '#ffffff';
    ctx.fillStyle = fg; ctx.strokeStyle = ink; ctx.lineWidth = Math.max(2, s * 0.1);
    if (ill === 'shop') {
      roundRect(ctx, cx - s * 0.7, cy - s * 0.1, s * 1.4, s * 0.85, s * 0.08); ctx.stroke();
      ctx.beginPath(); ctx.moveTo(cx - s * 0.88, cy - s * 0.1); ctx.lineTo(cx - s * 0.65, cy - s * 0.65); ctx.lineTo(cx + s * 0.65, cy - s * 0.65); ctx.lineTo(cx + s * 0.88, cy - s * 0.1); ctx.closePath(); ctx.fill();
      roundRect(ctx, cx - s * 0.2, cy + s * 0.2, s * 0.4, s * 0.55, 4); ctx.fill();
    } else if (ill === 'gift') {
      roundRect(ctx, cx - s * 0.65, cy - s * 0.2, s * 1.3, s * 0.9, s * 0.1); ctx.fill();
      ctx.fillStyle = ink; roundRect(ctx, cx - s * 0.74, cy - s * 0.4, s * 1.48, s * 0.26, s * 0.06); ctx.fill();
      ctx.fillRect(cx - s * 0.1, cy - s * 0.4, s * 0.2, s * 1.1);
    } else if (ill === 'bag') {
      ctx.beginPath(); ctx.moveTo(cx - s * 0.55, cy - s * 0.25); ctx.lineTo(cx + s * 0.55, cy - s * 0.25); ctx.lineTo(cx + s * 0.7, cy + s * 0.75); ctx.lineTo(cx - s * 0.7, cy + s * 0.75); ctx.closePath(); ctx.fill();
      ctx.beginPath(); ctx.arc(cx, cy - s * 0.25, s * 0.34, Math.PI, 0); ctx.stroke();
    } else if (ill === 'crown') {
      ctx.beginPath(); ctx.moveTo(cx - s * 0.7, cy + s * 0.45); ctx.lineTo(cx - s * 0.8, cy - s * 0.25); ctx.lineTo(cx - s * 0.3, cy + s * 0.1); ctx.lineTo(cx, cy - s * 0.55); ctx.lineTo(cx + s * 0.3, cy + s * 0.1); ctx.lineTo(cx + s * 0.8, cy - s * 0.25); ctx.lineTo(cx + s * 0.7, cy + s * 0.45); ctx.closePath(); ctx.fill();
    } else if (ill === 'phone') {
      roundRect(ctx, cx - s * 0.42, cy - s * 0.75, s * 0.84, s * 1.5, s * 0.14); ctx.stroke();
      roundRect(ctx, cx - s * 0.32, cy - s * 0.55, s * 0.64, s * 1.05, s * 0.06); ctx.fill();
    } else if (ill === 'gem') {
      ctx.beginPath(); ctx.moveTo(cx - s * 0.48, cy - s * 0.4); ctx.lineTo(cx + s * 0.48, cy - s * 0.4); ctx.lineTo(cx + s * 0.78, cy); ctx.lineTo(cx, cy + s * 0.72); ctx.lineTo(cx - s * 0.78, cy); ctx.closePath(); ctx.fill(); ctx.stroke();
    } else {
      ctx.beginPath(); ctx.moveTo(cx - s * 0.6, cy - s * 0.1); ctx.lineTo(cx + s * 0.55, cy - s * 0.58); ctx.lineTo(cx + s * 0.55, cy + s * 0.42); ctx.lineTo(cx - s * 0.6, cy + s * 0.12); ctx.closePath(); ctx.fill();
    }
  }

  function drawCoverImg(ctx, img, x, y, w, h, bright = 0, contrast = 1) {
    ctx.save();
    ctx.filter = `brightness(${Math.round((1 + bright) * 100)}%) contrast(${Math.round(contrast * 100)}%)`;
    const scale = Math.max(w / img.width, h / img.height);
    const dw = img.width * scale, dh = img.height * scale;
    ctx.drawImage(img, x + (w - dw) / 2, y + (h - dh) / 2, dw, dh);
    ctx.restore();
  }

  function wrapLines(ctx, text, maxW, maxLines = 3) {
    const out = [];
    (text || '').split('\n').forEach((para) => {
      const words = para.trim().split(/\s+/).filter(Boolean);
      if (!words.length) return;
      let line = words[0];
      for (let i = 1; i < words.length; i++) {
        const cand = line + ' ' + words[i];
        if (ctx.measureText(cand).width <= maxW) line = cand;
        else { out.push(line); line = words[i]; }
      }
      out.push(line);
    });
    return out.slice(0, maxLines);
  }

  function drawBadge(ctx, text, cx, cy, fs, bg, fg, alignLeft) {
    if (!text) return null;
    ctx.font = `700 ${fs}px ${fontFamily('Montserrat', text)}`;
    const tw = ctx.measureText(text).width;
    const ph = fs * 0.85, pv = fs * 0.4;
    const x = alignLeft ? cx : cx - tw / 2 - ph;
    const y = cy - fs * 0.5 - pv;
    const bw = tw + ph * 2, bh = fs + pv * 2;
    ctx.fillStyle = bg; roundRect(ctx, x, y, bw, bh, bh * 0.35); ctx.fill();
    ctx.fillStyle = fg; ctx.textAlign = 'left'; ctx.textBaseline = 'middle';
    ctx.fillText(text.toUpperCase(), x + ph, y + bh / 2 + 1);
    return { x, y, w: bw, h: bh };
  }

  function applyColorOverride(tpl, adj) {
    if (!adj || !adj.colorId) return tpl;
    const o = COLOR_OVERRIDES.find(c => c.id === adj.colorId);
    if (!o) return tpl;
    return Object.assign({}, tpl, { b1: o.s, b2: o.s, b3: o.e, a1: o.a, bb: o.a, hc: '#ffffff', bt: '#070c17', light: false });
  }

  function tOf(adj, id) {
    return (adj && adj.t && adj.t[id]) || { ox: 0, oy: 0, sc: 1 };
  }

  function drawSelBox(ctx, r) {
    if (!r) return;
    ctx.save();
    ctx.strokeStyle = '#22d3ee'; ctx.lineWidth = 3; ctx.setLineDash([12, 8]);
    roundRect(ctx, r.x - 4, r.y - 4, r.w + 8, r.h + 8, 10); ctx.stroke();
    ctx.restore();
  }

  /* ---------------- LOGO STUDIO RENDERER ---------------- */
  function renderLogoCanvas(canvas, cfg) {
    const ctx = canvas.getContext('2d');
    const s = canvas.width, cx = s / 2, cy = s / 2;
    ctx.clearRect(0, 0, s, s);
    const pair = LOGO_PAIRS.find(p => p.id === cfg.pairId) || LOGO_PAIRS[0];
    const grad = ctx.createLinearGradient(s * 0.1, s * 0.1, s * 0.9, s * 0.9);
    grad.addColorStop(0, pair.p); grad.addColorStop(1, pair.s);
    const name = (cfg.name || 'Apex Digital').trim();
    const init = initialsOf(name);
    const fnt = fontFamily('Montserrat', name);

    const drawSym = (sx, sy, sr, col) => {
      ctx.fillStyle = col; ctx.strokeStyle = col; ctx.lineWidth = Math.max(2, sr * 0.18);
      if (cfg.symbol === 'star') drawStar(ctx, sx, sy, sr, col);
      else if (cfg.symbol === 'crescent') drawCrescent(ctx, sx, sy, sr, col, null);
      else if (cfg.symbol === 'crown') {
        ctx.beginPath(); ctx.moveTo(sx - sr, sy + sr * 0.6); ctx.lineTo(sx - sr * 1.1, sy - sr * 0.45);
        ctx.lineTo(sx - sr * 0.4, sy + sr * 0.1); ctx.lineTo(sx, sy - sr * 0.78); ctx.lineTo(sx + sr * 0.4, sy + sr * 0.1);
        ctx.lineTo(sx + sr * 1.1, sy - sr * 0.45); ctx.lineTo(sx + sr, sy + sr * 0.6); ctx.closePath(); ctx.fill();
      } else if (cfg.symbol === 'diamond') {
        ctx.beginPath(); ctx.moveTo(sx, sy - sr); ctx.lineTo(sx + sr * 0.9, sy); ctx.lineTo(sx, sy + sr); ctx.lineTo(sx - sr * 0.9, sy); ctx.closePath(); ctx.fill();
      } else if (cfg.symbol === 'bolt') {
        ctx.beginPath(); ctx.moveTo(sx + sr * 0.2, sy - sr); ctx.lineTo(sx - sr * 0.6, sy + sr * 0.1); ctx.lineTo(sx, sy + sr * 0.1);
        ctx.lineTo(sx - sr * 0.2, sy + sr); ctx.lineTo(sx + sr * 0.6, sy - sr * 0.1); ctx.lineTo(sx, sy - sr * 0.1); ctx.closePath(); ctx.fill();
      } else if (cfg.symbol === 'shop') {
        ctx.fillRect(sx - sr * 0.75, sy - sr * 0.1, sr * 1.5, sr * 0.85);
        ctx.beginPath(); ctx.moveTo(sx - sr, sy - sr * 0.1); ctx.lineTo(sx, sy - sr * 0.9); ctx.lineTo(sx + sr, sy - sr * 0.1); ctx.closePath(); ctx.fill();
      } else if (cfg.symbol === 'flame') {
        ctx.beginPath(); ctx.moveTo(sx, sy - sr); ctx.bezierCurveTo(sx + sr, sy - sr * 0.1, sx + sr * 0.8, sy + sr, sx, sy + sr);
        ctx.bezierCurveTo(sx - sr * 0.8, sy + sr, sx - sr, sy - sr * 0.1, sx, sy - sr); ctx.fill();
      } else if (cfg.symbol === 'bag') {
        roundRect(ctx, sx - sr * 0.7, sy - sr * 0.3, sr * 1.4, sr * 1.1, sr * 0.16); ctx.fill();
        ctx.beginPath(); ctx.arc(sx, sy - sr * 0.3, sr * 0.42, Math.PI, 0); ctx.stroke();
      } else if (cfg.symbol === 'heart') {
        ctx.beginPath(); ctx.moveTo(sx, sy + sr * 0.85); ctx.bezierCurveTo(sx - sr * 1.2, sy + sr * 0.1, sx - sr * 0.9, sy - sr * 0.9, sx, sy - sr * 0.25);
        ctx.bezierCurveTo(sx + sr * 0.9, sy - sr * 0.9, sx + sr * 1.2, sy + sr * 0.1, sx, sy + sr * 0.85); ctx.fill();
      } else if (cfg.symbol === 'shield') {
        ctx.beginPath(); ctx.moveTo(sx, sy - sr); ctx.lineTo(sx + sr * 0.85, sy - sr * 0.55);
        ctx.bezierCurveTo(sx + sr * 0.85, sy + sr * 0.35, sx + sr * 0.35, sy + sr * 0.75, sx, sy + sr);
        ctx.bezierCurveTo(sx - sr * 0.35, sy + sr * 0.75, sx - sr * 0.85, sy + sr * 0.35, sx - sr * 0.85, sy - sr * 0.55); ctx.closePath(); ctx.fill();
      }
    };

    const drawFooter = (fy) => {
      ctx.textAlign = 'center'; ctx.textBaseline = 'middle';
      ctx.fillStyle = pair.t; ctx.font = `800 ${s * 0.068}px ${fnt}`;
      ctx.fillText(name.slice(0, 18).toUpperCase(), cx, fy);
      if (cfg.slogan) {
        ctx.fillStyle = pair.s; ctx.font = `600 ${s * 0.036}px ${fnt}`;
        ctx.fillText(cfg.slogan.slice(0, 24).toUpperCase(), cx, fy + s * 0.058);
      }
    };

    ctx.textAlign = 'center'; ctx.textBaseline = 'middle';
    if (cfg.style === 'storefront') {
      ctx.fillStyle = grad; ctx.beginPath(); ctx.moveTo(cx - s * 0.38, cy - s * 0.08); ctx.lineTo(cx, cy - s * 0.36); ctx.lineTo(cx + s * 0.38, cy - s * 0.08);
      ctx.lineTo(cx + s * 0.28, cy - s * 0.08); ctx.lineTo(cx, cy - s * 0.28); ctx.lineTo(cx - s * 0.28, cy - s * 0.08); ctx.closePath(); ctx.fill();
      ctx.fillStyle = pair.bg; roundRect(ctx, cx - s * 0.3, cy - s * 0.06, s * 0.6, s * 0.34, s * 0.04); ctx.fill();
      ctx.strokeStyle = grad; ctx.lineWidth = s * 0.02; ctx.stroke();
      if (cfg.symbol !== 'none') drawSym(cx, cy - s * 0.17, s * 0.06, pair.s);
      ctx.fillStyle = grad; ctx.font = `800 ${s * 0.21}px ${fnt}`; ctx.fillText(init, cx, cy + s * 0.115);
      drawFooter(cy + s * 0.36);
    } else if (cfg.style === 'shield') {
      ctx.beginPath(); ctx.moveTo(cx, cy - s * 0.38); ctx.lineTo(cx + s * 0.3, cy - s * 0.28);
      ctx.bezierCurveTo(cx + s * 0.32, cy + s * 0.06, cx + s * 0.18, cy + s * 0.25, cx, cy + s * 0.34);
      ctx.bezierCurveTo(cx - s * 0.18, cy + s * 0.25, cx - s * 0.32, cy + s * 0.06, cx - s * 0.3, cy - s * 0.28); ctx.closePath();
      ctx.fillStyle = pair.bg; ctx.fill(); ctx.strokeStyle = grad; ctx.lineWidth = s * 0.028; ctx.stroke();
      if (cfg.symbol !== 'none') drawSym(cx, cy - s * 0.18, s * 0.068, pair.s);
      ctx.fillStyle = grad; ctx.font = `800 ${s * 0.23}px ${fnt}`; ctx.fillText(init, cx, cy + s * 0.06);
      drawFooter(cy + s * 0.42);
    } else if (cfg.style === 'hexagon') {
      const r = s * 0.32;
      ctx.beginPath();
      for (let i = 0; i < 6; i++) {
        const a = (i * 60 - 30) * Math.PI / 180;
        const px = cx + r * Math.cos(a), py = cy - s * 0.05 + r * Math.sin(a);
        i === 0 ? ctx.moveTo(px, py) : ctx.lineTo(px, py);
      }
      ctx.closePath(); ctx.fillStyle = pair.bg; ctx.fill(); ctx.strokeStyle = grad; ctx.lineWidth = s * 0.03; ctx.stroke();
      if (cfg.symbol !== 'none') drawSym(cx, cy - s * 0.21, s * 0.062, pair.s);
      ctx.fillStyle = grad; ctx.font = `800 ${s * 0.23}px ${fnt}`; ctx.fillText(init, cx, cy + s * 0.02);
      drawFooter(cy + s * 0.36);
    } else if (cfg.style === 'arch') {
      ctx.fillStyle = pair.bg; ctx.strokeStyle = grad; ctx.lineWidth = s * 0.024;
      ctx.beginPath(); ctx.moveTo(cx - s * 0.28, cy + s * 0.24); ctx.lineTo(cx - s * 0.28, cy - s * 0.06);
      ctx.arc(cx, cy - s * 0.06, s * 0.28, Math.PI, 0); ctx.lineTo(cx + s * 0.28, cy + s * 0.24); ctx.closePath(); ctx.fill(); ctx.stroke();
      if (cfg.symbol !== 'none') drawSym(cx, cy - s * 0.17, s * 0.066, pair.s);
      ctx.fillStyle = grad; ctx.font = `800 ${s * 0.23}px ${fnt}`; ctx.fillText(init, cx, cy + s * 0.06);
      drawFooter(cy + s * 0.34);
    } else if (cfg.style === 'ribbon') {
      ctx.fillStyle = grad; roundRect(ctx, cx - s * 0.24, cy - s * 0.35, s * 0.48, s * 0.46, s * 0.1); ctx.fill();
      if (cfg.symbol !== 'none') drawSym(cx, cy - s * 0.23, s * 0.056, pair.bg);
      ctx.fillStyle = pair.bg; ctx.font = `800 ${s * 0.2}px ${fnt}`; ctx.fillText(init, cx, cy - s * 0.02);
      ctx.fillStyle = pair.bg; roundRect(ctx, cx - s * 0.42, cy + s * 0.13, s * 0.84, s * 0.16, s * 0.03); ctx.fill();
      ctx.strokeStyle = grad; ctx.lineWidth = s * 0.012; ctx.stroke();
      ctx.fillStyle = pair.t; ctx.font = `800 ${s * 0.064}px ${fnt}`; ctx.fillText(name.slice(0, 16).toUpperCase(), cx, cy + s * 0.212);
      if (cfg.slogan) { ctx.fillStyle = pair.s; ctx.font = `600 ${s * 0.036}px ${fnt}`; ctx.fillText(cfg.slogan.slice(0, 24).toUpperCase(), cx, cy + s * 0.36); }
    } else if (cfg.style === 'minimal') {
      ctx.fillStyle = grad; ctx.fillRect(cx - s * 0.34, cy - s * 0.2, s * 0.68, s * 0.022); ctx.fillRect(cx - s * 0.34, cy + s * 0.2, s * 0.68, s * 0.022);
      if (cfg.symbol !== 'none') drawSym(cx, cy - s * 0.3, s * 0.062, pair.p);
      ctx.fillStyle = grad; ctx.font = `800 ${s * 0.28}px ${fnt}`; ctx.fillText(init, cx, cy + s * 0.01);
      drawFooter(cy + s * 0.32);
    } else if (cfg.style === 'flame') {
      ctx.fillStyle = grad; ctx.beginPath(); ctx.moveTo(cx, cy - s * 0.4);
      ctx.bezierCurveTo(cx + s * 0.36, cy - s * 0.14, cx + s * 0.34, cy + s * 0.26, cx, cy + s * 0.28);
      ctx.bezierCurveTo(cx - s * 0.34, cy + s * 0.26, cx - s * 0.36, cy - s * 0.14, cx, cy - s * 0.4); ctx.fill();
      ctx.fillStyle = pair.bg; ctx.beginPath(); ctx.moveTo(cx, cy - s * 0.22);
      ctx.bezierCurveTo(cx + s * 0.22, cy - s * 0.04, cx + s * 0.2, cy + s * 0.2, cx, cy + s * 0.22);
      ctx.bezierCurveTo(cx - s * 0.2, cy + s * 0.2, cx - s * 0.22, cy - s * 0.04, cx, cy - s * 0.22); ctx.fill();
      ctx.fillStyle = pair.s; ctx.font = `800 ${s * 0.17}px ${fnt}`; ctx.fillText(init, cx, cy + s * 0.06);
      drawFooter(cy + s * 0.37);
    } else {
      drawCrescent(ctx, cx, cy - s * 0.05, s * 0.30, pair.p, null);
      if (cfg.symbol !== 'none') drawSym(cx + s * 0.12, cy - s * 0.14, s * 0.06, pair.s);
      ctx.fillStyle = pair.t; ctx.font = `800 ${s * 0.16}px ${fnt}`; ctx.fillText(init, cx + s * 0.04, cy + s * 0.05);
      drawFooter(cy + s * 0.37);
    }
  }

  /* ---------------- MAIN POSTER RENDERER ---------------- */
  function drawBrandFooterBar(ctx, w, h, tpl) {
    const fh = h * 0.125, ft = h - fh;
    ctx.fillStyle = tpl.light ? 'rgba(15,23,42,0.94)' : 'rgba(5,9,20,0.9)';
    ctx.fillRect(0, ft, w, fh);
    const lg = ctx.createLinearGradient(0, ft, w, ft); lg.addColorStop(0, tpl.a1); lg.addColorStop(1, tpl.a2);
    ctx.fillStyle = lg; ctx.fillRect(0, ft, w, Math.max(2, Math.min(w, h) * 0.008));
    const ls = fh * 0.68, lx = w * 0.045, ly = ft + (fh - ls) / 2;
    if (state.logoImg) {
      ctx.save(); roundRect(ctx, lx, ly, ls, ls, ls * 0.16); ctx.clip();
      ctx.drawImage(state.logoImg, lx, ly, ls, ls); ctx.restore();
      ctx.strokeStyle = tpl.a1; ctx.lineWidth = Math.max(1.5, ls * 0.04); roundRect(ctx, lx, ly, ls, ls, ls * 0.16); ctx.stroke();
    }
    const tx = lx + (state.logoImg ? ls + w * 0.025 : 0);
    ctx.textAlign = 'left'; ctx.textBaseline = 'middle';
    ctx.fillStyle = '#fff'; ctx.font = `800 ${fh * 0.28}px ${fontFamily('Montserrat', state.brand.shopName)}`;
    ctx.fillText((state.brand.shopName || 'Your Shop').slice(0, 22), tx, ft + fh * 0.38);
    ctx.fillStyle = '#cbd5e1'; ctx.font = `500 ${fh * 0.19}px ${fontFamily('Poppins', state.brand.address)}`;
    ctx.fillText((state.brand.address || 'Wishing you all the best').slice(0, 30), tx, ft + fh * 0.72);
    if (state.brand.phone) {
      ctx.textAlign = 'right'; ctx.fillStyle = tpl.a1;
      ctx.font = `700 ${fh * 0.24}px ${fontFamily('Oswald', state.brand.phone)}`;
      ctx.fillText(state.brand.phone, w * 0.955, ft + fh * 0.54);
    }
    return { x: 0, y: ft, w, h: fh };
  }

  function renderDesignToCanvas(canvas, type, tplBase, overrides = {}) {
    const ctx = canvas.getContext('2d');
    const w = canvas.width, h = canvas.height;
    const adj = overrides.previewThumb ? null : state.adjust;
    const tpl = applyColorOverride(tplBase, adj);
    const guides = Boolean(!overrides.previewThumb && !overrides.hideGuides && adj && adj.on);
    const strokeMult = adj ? adj.stroke : 1;
    const shadowMult = adj ? adj.shadow : 1;

    ctx.clearRect(0, 0, w, h);

    if (type === 'logo') {
      renderLogoCanvas(canvas, state.logo);
      return;
    }

    drawBgPattern(ctx, w, h, tpl);

    if (type === 'thumbnail') {
      const cfg = overrides.cfg || state.thumb;
      const portrait = cfg.format === '9:16';
      const heroLeft = tpl.left && !portrait;
      const pT = tOf(adj, 'photo');
      let hx = portrait ? w * 0.14 : heroLeft ? w * 0.02 : w * 0.56;
      let hy = portrait ? h * 0.44 : h * 0.08;
      let hw = (portrait ? w * 0.72 : w * 0.42) * pT.sc;
      let hh = (portrait ? h * 0.48 : h * 0.91) * pT.sc;
      hx += pT.ox * w; hy += pT.oy * h;
      ctx.save();
      roundRect(ctx, hx, hy, hw, hh, Math.min(hw, hh) * (tpl.ps === 'arch' ? 0.35 : 0.1));
      if (cfg.photo) {
        ctx.save(); ctx.clip(); drawCoverImg(ctx, cfg.photo, hx, hy, hw, hh, cfg.bright, cfg.contrast); ctx.restore();
        if (cfg.glow) { ctx.shadowColor = tpl.a1; ctx.shadowBlur = hw * 0.1; }
        ctx.strokeStyle = tpl.a1; ctx.lineWidth = Math.max(2, hw * 0.02); ctx.stroke();
      } else {
        drawCreatorSilhouette(ctx, hx, hy, hw, hh, tpl.a1, tpl.a2);
      }
      ctx.restore();
      if (guides && adj.layer === 'photo') drawSelBox(ctx, { x: hx, y: hy, w: hw, h: hh });

      const ax = portrait ? w * 0.5 : heroLeft ? w * 0.47 : w * 0.055;
      const maxW = portrait ? w * 0.88 : w * 0.48;
      const bT = tOf(adj, 'badge');
      const bRect = drawBadge(ctx, cfg.badge, ax + bT.ox * w, (portrait ? h * 0.11 : h * 0.17) + bT.oy * h, (portrait ? w * 0.045 : h * 0.062) * bT.sc, tpl.bb, tpl.bt, !portrait);
      if (guides && adj.layer === 'badge') drawSelBox(ctx, bRect);

      const hT = tOf(adj, 'headline');
      const hs = (portrait ? w * 0.11 : h * 0.15) * hT.sc;
      ctx.font = `800 ${hs}px ${fontFamily(cfg.hindi ? 'Noto Sans Devanagari' : tpl.f, cfg.headline)}`;
      ctx.textAlign = portrait ? 'center' : 'left'; ctx.textBaseline = 'top';
      const lines = wrapLines(ctx, cfg.headline || 'YOUR TITLE', maxW, 3);
      let hyText = (portrait ? h * 0.18 : h * 0.27) + hT.oy * h;
      lines.forEach((ln) => {
        ctx.save();
        if (shadowMult > 0) { ctx.shadowColor = 'rgba(0,0,0,0.7)'; ctx.shadowBlur = hs * 0.16 * shadowMult; ctx.shadowOffsetY = hs * 0.05; }
        if (strokeMult > 0.05) { ctx.strokeStyle = tpl.st; ctx.lineWidth = hs * 0.1 * strokeMult; ctx.lineJoin = 'round'; ctx.strokeText(ln, ax + hT.ox * w, hyText); }
        ctx.fillStyle = tpl.hc; ctx.fillText(ln, ax + hT.ox * w, hyText);
        ctx.restore();
        hyText += hs * 1.1;
      });
      if (guides && adj.layer === 'headline') drawSelBox(ctx, { x: portrait ? w * 0.08 : ax + hT.ox * w, y: (portrait ? h * 0.18 : h * 0.27) + hT.oy * h, w: maxW, h: lines.length * hs * 1.1 });

      const nT = tOf(adj, 'note');
      if (cfg.sub) {
        const ns = (portrait ? w * 0.042 : h * 0.056) * nT.sc;
        ctx.font = `600 ${ns}px ${fontFamily(cfg.hindi ? 'Noto Sans Devanagari' : 'Poppins', cfg.sub)}`;
        ctx.fillStyle = tpl.sc; ctx.textAlign = portrait ? 'center' : 'left';
        ctx.fillText(cfg.sub, ax + nT.ox * w, (portrait ? h * 0.37 : h * 0.72) + nT.oy * h);
      }
      ctx.fillStyle = tpl.a1; ctx.fillRect(0, h - h * 0.016, w, h * 0.016);
    } else if (type === 'poster') {
      const cfg = overrides.cfg || state.poster;
      const tall = cfg.format === '9:16';
      const bT = tOf(adj, 'badge');
      drawBadge(ctx, cfg.badge, w * 0.5 + bT.ox * w, (tall ? h * 0.17 : h * 0.14) + bT.oy * h, Math.min(w, h) * 0.042 * bT.sc, tpl.bb, tpl.bt, false);
      const hT = tOf(adj, 'headline');
      const hs = Math.min(w, h) * (tall ? 0.115 : 0.105) * hT.sc;
      ctx.font = `800 ${hs}px ${fontFamily(cfg.hindi ? 'Noto Sans Devanagari' : tpl.f, cfg.headline)}`;
      ctx.textAlign = 'center'; ctx.textBaseline = 'top';
      const lines = wrapLines(ctx, cfg.headline || 'OFFER', w * 0.86, 2);
      let cy = (tall ? h * 0.22 : h * 0.20) + hT.oy * h;
      lines.forEach((ln) => {
        if (strokeMult > 0.05) { ctx.strokeStyle = tpl.st; ctx.lineWidth = hs * 0.09 * strokeMult; ctx.strokeText(ln, w * 0.5 + hT.ox * w, cy); }
        ctx.fillStyle = tpl.hc; ctx.fillText(ln, w * 0.5 + hT.ox * w, cy); cy += hs * 1.1;
      });
      const pT = tOf(adj, 'photo');
      const cw = w * (tall ? 0.72 : 0.58) * pT.sc, ch = h * (tall ? 0.30 : 0.34) * pT.sc;
      const cx = w * 0.5 - cw / 2 + pT.ox * w, cyCard = (tall ? h * 0.38 : h * 0.39) + pT.oy * h;
      ctx.fillStyle = tpl.light ? 'rgba(255,255,255,0.92)' : 'rgba(11,17,32,0.55)';
      roundRect(ctx, cx, cyCard, cw, ch, ch * 0.12); ctx.fill();
      if (cfg.photo) { ctx.save(); roundRect(ctx, cx, cyCard, cw, ch, ch * 0.12); ctx.clip(); drawCoverImg(ctx, cfg.photo, cx, cyCard, cw, ch); ctx.restore(); }
      else drawShopIllustration(ctx, cx, cyCard, cw, ch, tpl.ill, tpl.a1, tpl.a2, tpl.light);
      ctx.strokeStyle = tpl.a1; ctx.lineWidth = Math.max(2, ch * 0.02); roundRect(ctx, cx, cyCard, cw, ch, ch * 0.12); ctx.stroke();
      const nT = tOf(adj, 'note');
      if (cfg.note) {
        const ns = Math.min(w, h) * 0.036 * nT.sc;
        ctx.font = `500 ${ns}px ${fontFamily(cfg.hindi ? 'Noto Sans Devanagari' : 'Poppins', cfg.note)}`;
        ctx.fillStyle = tpl.sc; ctx.textAlign = 'center';
        wrapLines(ctx, cfg.note, w * 0.82, 2).forEach((ln, i) => ctx.fillText(ln, w * 0.5 + nT.ox * w, h * 0.76 + i * ns * 1.25 + nT.oy * h));
      }
      drawBrandFooterBar(ctx, w, h, tpl);
    } else if (type === 'festival') {
      const cfg = overrides.cfg || state.festival;
      drawFestivalMotif(ctx, w, h, tpl.motif, tpl.a1, tpl.a2);
      const bT = tOf(adj, 'badge');
      drawBadge(ctx, cfg.badge, w * 0.5 + bT.ox * w, h * 0.35 + bT.oy * h, Math.min(w, h) * 0.036 * bT.sc, tpl.bb, tpl.bt, false);
      const hT = tOf(adj, 'headline');
      const hs = Math.min(w, h) * 0.10 * hT.sc;
      ctx.font = `800 ${hs}px ${fontFamily(cfg.hindi ? 'Noto Sans Devanagari' : tpl.f, cfg.headline)}`;
      ctx.textAlign = 'center'; ctx.textBaseline = 'top';
      let cy = h * 0.42 + hT.oy * h;
      wrapLines(ctx, cfg.headline, w * 0.84, 2).forEach((ln) => {
        if (strokeMult > 0.05) { ctx.strokeStyle = tpl.st; ctx.lineWidth = hs * 0.07 * strokeMult; ctx.strokeText(ln, w * 0.5 + hT.ox * w, cy); }
        ctx.fillStyle = tpl.hc; ctx.fillText(ln, w * 0.5 + hT.ox * w, cy); cy += hs * 1.12;
      });
      const nT = tOf(adj, 'note');
      if (cfg.note) {
        const ns = Math.min(w, h) * 0.035 * nT.sc;
        ctx.font = `500 ${ns}px ${fontFamily(cfg.hindi ? 'Noto Sans Devanagari' : 'Poppins', cfg.note)}`;
        ctx.fillStyle = tpl.sc; ctx.textAlign = 'center';
        wrapLines(ctx, cfg.note, w * 0.78, 2).forEach((ln, i) => ctx.fillText(ln, w * 0.5 + nT.ox * w, h * 0.65 + i * ns * 1.3 + nT.oy * h));
      }
      drawBrandFooterBar(ctx, w, h, tpl);
    } else if (type === 'card') {
      const cfg = overrides.cfg || state.card;
      ctx.fillStyle = tpl.a1; ctx.fillRect(0, 0, w * 0.024, h);
      ctx.fillStyle = tpl.light ? alpha(tpl.a1, 0.08) : 'rgba(0,0,0,0.28)';
      ctx.beginPath(); ctx.moveTo(w * 0.64, 0); ctx.lineTo(w, 0); ctx.lineTo(w, h); ctx.lineTo(w * 0.55, h); ctx.closePath(); ctx.fill();
      ctx.textAlign = 'left'; ctx.textBaseline = 'middle';
      ctx.fillStyle = tpl.hc; ctx.font = `800 ${h * 0.11}px ${fontFamily(tpl.f, state.brand.owner)}`;
      ctx.fillText(state.brand.owner || 'Owner Name', w * 0.08, h * 0.25);
      drawBadge(ctx, state.brand.role || 'DIRECTOR', w * 0.08, h * 0.36, h * 0.038, tpl.bb, tpl.bt, true);
      ctx.fillStyle = tpl.a1; ctx.fillRect(w * 0.08, h * 0.46, w * 0.36, Math.max(2, h * 0.006));
      ctx.fillStyle = tpl.light ? '#1e293b' : '#f1f5f9'; ctx.font = `500 ${h * 0.048}px ${fontFamily('Poppins', state.brand.address)}`;
      ctx.fillText('☎  ' + (state.brand.phone || ''), w * 0.08, h * 0.58);
      ctx.fillText('✉  ' + (state.brand.email || ''), w * 0.08, h * 0.69);
      ctx.fillText('⌖  ' + (state.brand.address || ''), w * 0.08, h * 0.80);

      const lx = w * 0.8, ls = h * 0.34;
      if (state.logoImg) {
        ctx.save(); roundRect(ctx, lx - ls / 2, h * 0.18, ls, ls, ls * 0.16); ctx.clip();
        ctx.drawImage(state.logoImg, lx - ls / 2, h * 0.18, ls, ls); ctx.restore();
      }
      ctx.textAlign = 'center'; ctx.fillStyle = tpl.light ? '#0f172a' : '#fff';
      ctx.font = `800 ${h * 0.068}px ${fontFamily('Montserrat', state.brand.shopName)}`;
      ctx.fillText(state.brand.shopName || 'Brand', lx, h * 0.64);
      if (cfg.tagline) {
        ctx.fillStyle = tpl.sc; ctx.font = `500 ${h * 0.036}px ${fontFamily('Poppins', state.brand.tagline)}`;
        ctx.fillText(state.brand.tagline || '', lx, h * 0.72);
      }
      if (cfg.qr) {
        const q = h * 0.17, qx = w * 0.94 - q, qy = h * 0.92 - q;
        ctx.fillStyle = '#fff'; roundRect(ctx, qx, qy, q, q, q * 0.1); ctx.fill();
        ctx.fillStyle = '#0f172a';
        const pat = ['1110111', '1010101', '1110111', '0011010', '1110101', '1011011', '1110110'];
        const pad = q * 0.14, cell = (q - pad * 2) / 7;
        pat.forEach((row, r) => row.split('').forEach((ch, c) => { if (ch === '1') ctx.fillRect(qx + pad + c * cell, qy + pad + r * cell, cell * 0.9, cell * 0.9); }));
      }
    }
  }

  /* ---------------- UI SYNC & REAL MINIATURE PREVIEWS ---------------- */
  function activeTemplate() {
    if (state.tab === 'thumbnail') return THUMB_TEMPLATES.find(t => t.id === state.thumb.tplId) || THUMB_TEMPLATES[0];
    if (state.tab === 'poster') return POSTER_TEMPLATES.find(t => t.id === state.poster.tplId) || POSTER_TEMPLATES[0];
    if (state.tab === 'festival') return FESTIVAL_TEMPLATES.find(t => t.id === state.festival.tplId) || FESTIVAL_TEMPLATES[0];
    return CARD_TEMPLATES.find(t => t.id === state.card.tplId) || CARD_TEMPLATES[0];
  }

  function activeExportSize() {
    if (state.tab === 'thumbnail') return state.thumb.format === '9:16' ? [1080, 1920] : [1920, 1080];
    if (state.tab === 'poster') return state.poster.format === '9:16' ? [1080, 1920] : [1600, 1600];
    if (state.tab === 'festival') return state.festival.format === '9:16' ? [1080, 1920] : [1600, 1600];
    if (state.tab === 'card') return [2100, 1200];
    return [1080, 1080];
  }

  function renderMain() {
    const [ew, eh] = activeExportSize();
    const aspect = ew / eh;
    const pw = aspect >= 1 ? 960 : 540;
    mainCanvas.width = pw;
    mainCanvas.height = Math.round(pw / aspect);
    $('resBadge').textContent = state.adjust.on && state.tab !== 'logo'
      ? 'DRAG ACTIVE'
      : state.tab === 'logo' ? '1080×1080 PNG' : `${ew}×${eh} HD`;
    $('canvasWrap').classList.toggle('adjust-active', state.adjust.on && state.tab !== 'logo');
    $('canvasWrap').classList.toggle('checkerboard', state.tab === 'logo' && state.logo.checker);
    $('adjustCard').hidden = state.tab === 'logo';
    $('exportJpgBtn').hidden = state.tab === 'logo';
    $('exportPngBtn').textContent = state.tab === 'logo' ? '↓ Transparent PNG' : '↓ HD PNG';

    renderDesignToCanvas(mainCanvas, state.tab, activeTemplate());
  }

  function buildTemplatePreviews(containerId, templates, type, activeId, onPick) {
    const box = $(containerId);
    box.innerHTML = '';
    const isSq = type === 'poster' || type === 'festival';
    templates.forEach((tpl) => {
      const card = document.createElement('button');
      card.type = 'button';
      card.className = `tpl-card${isSq ? ' square' : ''}${tpl.id === activeId ? ' selected' : ''}`;
      const off = document.createElement('canvas');
      off.width = isSq ? 240 : 320;
      off.height = isSq ? 240 : 180;
      const sampleCfg = type === 'thumbnail'
        ? { format: '16:9', headline: tpl.sh, badge: tpl.sb, sub: tpl.ss, hindi: false, photo: null, bright: 0, contrast: 1, glow: true }
        : type === 'poster'
          ? { format: '1:1', headline: tpl.sh, badge: tpl.sb, note: tpl.ss, hindi: false, photo: null }
          : type === 'festival'
            ? { format: '1:1', headline: tpl.sh, badge: tpl.sb, note: tpl.ss, hindi: false }
            : { tagline: true, qr: true };
      renderDesignToCanvas(off, type, tpl, { previewThumb: true, cfg: sampleCfg });

      const preview = document.createElement('div');
      preview.className = 'tpl-preview-box';
      const img = document.createElement('img');
      img.src = off.toDataURL('image/png');
      img.alt = tpl.name;
      preview.appendChild(img);
      if (tpl.pro && !state.unlocked.has(tpl.id)) {
        const tag = document.createElement('span');
        tag.className = 'pro-tag';
        tag.textContent = 'PRO';
        preview.appendChild(tag);
      }
      const nm = document.createElement('span');
      nm.className = 'tpl-name';
      nm.textContent = tpl.name;
      card.appendChild(preview);
      card.appendChild(nm);
      card.addEventListener('click', () => {
        if (tpl.pro && !state.unlocked.has(tpl.id)) {
          window.AdManager.showRewarded(() => {
            state.unlocked.add(tpl.id);
            localStorage.setItem(LS_UNLOCKED, JSON.stringify([...state.unlocked]));
            onPick(tpl);
            refreshAllCarousels();
            showToast(`Unlocked "${tpl.name}" in HD ✓`);
          }, tpl.name);
        } else {
          onPick(tpl);
        }
      });
      box.appendChild(card);
    });
  }

  function refreshAllCarousels() {
    buildTemplatePreviews('thumbTemplates', THUMB_TEMPLATES, 'thumbnail', state.thumb.tplId, (tpl) => {
      state.thumb.tplId = tpl.id; refreshAllCarousels(); renderMain();
    });
    buildTemplatePreviews('posterTemplates', POSTER_TEMPLATES, 'poster', state.poster.tplId, (tpl) => {
      state.poster.tplId = tpl.id; refreshAllCarousels(); renderMain();
    });
    buildTemplatePreviews('festivalTemplates', FESTIVAL_TEMPLATES, 'festival', state.festival.tplId, (tpl) => {
      state.festival.tplId = tpl.id;
      state.festival.headline = tpl.sh;
      state.festival.badge = tpl.sb;
      state.festival.note = tpl.ss;
      $('festHeadline').value = tpl.sh; $('festBadge').value = tpl.sb; $('festNote').value = tpl.ss;
      refreshAllCarousels(); renderMain();
    });
    buildTemplatePreviews('cardTemplates', CARD_TEMPLATES, 'card', state.card.tplId, (tpl) => {
      state.card.tplId = tpl.id; refreshAllCarousels(); renderMain();
    });
  }

  function syncBrandUI() {
    $('headerShopName').textContent = state.brand.shopName.slice(0, 12);
    $('posterBrandStrip').textContent = `Auto-filled: ${state.brand.shopName} · ${state.brand.phone}`;
    $('festBrandStrip').textContent = `Sender: ${state.brand.shopName} · ${state.brand.phone}`;
    $('cardSummary').innerHTML = `<strong>${state.brand.owner} · ${state.brand.role}</strong>${state.brand.shopName}<br>${state.brand.phone} | ${state.brand.email}<br>${state.brand.address}`;
    if (state.brand.logoDataUrl) {
      $('headerLogoPreview').src = state.brand.logoDataUrl;
      $('drawerLogoPreview').src = state.brand.logoDataUrl;
    }
  }

  function generateAndSaveBrandLogo(customCfg) {
    const off = document.createElement('canvas'); off.width = off.height = 512;
    renderLogoCanvas(off, customCfg || { style: 'shield', symbol: 'crown', pairId: 'royal_gold', name: state.brand.shopName, slogan: state.brand.tagline.slice(0, 22) });
    const url = off.toDataURL('image/png');
    state.brand.logoDataUrl = url;
    localStorage.setItem(LS_BRAND, JSON.stringify(state.brand));
    const img = new Image();
    img.onload = () => { state.logoImg = img; syncBrandUI(); refreshAllCarousels(); renderMain(); };
    img.src = url;
  }

  /* ---------------- EVENT WIRING ---------------- */
  document.querySelectorAll('.nav-tab').forEach((btn) => {
    btn.addEventListener('click', () => {
      state.tab = btn.dataset.tab;
      document.querySelectorAll('.nav-tab').forEach(b => b.classList.toggle('active', b === btn));
      document.querySelectorAll('.studio-panel').forEach(p => p.classList.toggle('active', p.id === `panel-${state.tab}`));
      renderMain();
    });
  });

  // Format toggles
  document.querySelectorAll('[data-thumb-format]').forEach(btn => btn.addEventListener('click', () => {
    state.thumb.format = btn.dataset.thumbFormat;
    document.querySelectorAll('[data-thumb-format]').forEach(b => b.classList.toggle('active', b === btn));
    renderMain();
  }));
  document.querySelectorAll('[data-poster-format]').forEach(btn => btn.addEventListener('click', () => {
    state.poster.format = btn.dataset.posterFormat;
    document.querySelectorAll('[data-poster-format]').forEach(b => b.classList.toggle('active', b === btn));
    renderMain();
  }));
  document.querySelectorAll('[data-fest-format]').forEach(btn => btn.addEventListener('click', () => {
    state.festival.format = btn.dataset.festFormat;
    document.querySelectorAll('[data-fest-format]').forEach(b => b.classList.toggle('active', b === btn));
    renderMain();
  }));

  // Hindi toggles
  ['thumb', 'poster', 'fest'].forEach(k => {
    const map = { thumb: state.thumb, poster: state.poster, fest: state.festival };
    $(`${k}HindiBtn`).addEventListener('click', (e) => {
      map[k].hindi = !map[k].hindi;
      e.currentTarget.classList.toggle('active', map[k].hindi);
      renderMain();
    });
  });

  // Live input bindings
  const bind = (id, obj, prop) => $(id).addEventListener('input', (e) => { obj[prop] = e.target.value; renderMain(); });
  bind('thumbHeadline', state.thumb, 'headline');
  bind('thumbBadge', state.thumb, 'badge');
  bind('thumbSub', state.thumb, 'sub');
  bind('posterHeadline', state.poster, 'headline');
  bind('posterBadge', state.poster, 'badge');
  bind('posterNote', state.poster, 'note');
  bind('festHeadline', state.festival, 'headline');
  bind('festBadge', state.festival, 'badge');
  bind('festNote', state.festival, 'note');
  bind('logoBrandName', state.logo, 'name');
  bind('logoSlogan', state.logo, 'slogan');

  // Set initial field values
  $('thumbHeadline').value = state.thumb.headline; $('thumbBadge').value = state.thumb.badge; $('thumbSub').value = state.thumb.sub;
  $('posterHeadline').value = state.poster.headline; $('posterBadge').value = state.poster.badge; $('posterNote').value = state.poster.note;
  $('festHeadline').value = state.festival.headline; $('festBadge').value = state.festival.badge; $('festNote').value = state.festival.note;
  $('logoBrandName').value = state.logo.name; $('logoSlogan').value = state.logo.slogan;

  // Photo uploads
  function loadFileImage(input, cb) {
    const f = input.files && input.files[0]; if (!f) return;
    const reader = new FileReader();
    reader.onload = () => { const img = new Image(); img.onload = () => cb(img, reader.result); img.src = reader.result; };
    reader.readAsDataURL(f);
  }
  $('thumbPhotoInput').addEventListener('change', (e) => loadFileImage(e.target, (img) => {
    state.thumb.photo = img; $('thumbPhotoClear').hidden = false; $('thumbPhotoFilters').hidden = false; renderMain(); showToast('Photo added!');
  }));
  $('thumbPhotoClear').addEventListener('click', () => { state.thumb.photo = null; $('thumbPhotoClear').hidden = true; $('thumbPhotoFilters').hidden = true; renderMain(); });
  $('thumbBright').addEventListener('input', (e) => { state.thumb.bright = parseFloat(e.target.value); $('thumbBrightVal').textContent = `${Math.round(state.thumb.bright * 100)}%`; renderMain(); });
  $('thumbContrast').addEventListener('input', (e) => { state.thumb.contrast = parseFloat(e.target.value); $('thumbContrastVal').textContent = `${state.thumb.contrast.toFixed(2)}x`; renderMain(); });
  $('thumbGlow').addEventListener('change', (e) => { state.thumb.glow = e.target.checked; renderMain(); });

  $('posterPhotoInput').addEventListener('change', (e) => loadFileImage(e.target, (img) => {
    state.poster.photo = img; $('posterPhotoClear').hidden = false; renderMain(); showToast('Product photo added!');
  }));
  $('posterPhotoClear').addEventListener('click', () => { state.poster.photo = null; $('posterPhotoClear').hidden = true; renderMain(); });

  $('cardTaglineToggle').addEventListener('change', (e) => { state.card.tagline = e.target.checked; renderMain(); });
  $('cardQrToggle').addEventListener('change', (e) => { state.card.qr = e.target.checked; renderMain(); });
  $('logoCheckerToggle').addEventListener('change', (e) => { state.logo.checker = e.target.checked; renderMain(); });

  // Logo studio chip builders
  LOGO_STYLES.forEach((s) => {
    const b = document.createElement('button'); b.type = 'button';
    b.className = `pill-btn${state.logo.style === s.id ? ' active' : ''}`; b.textContent = s.label;
    b.addEventListener('click', () => { state.logo.style = s.id; $('logoStylesRow').querySelectorAll('.pill-btn').forEach(x => x.classList.remove('active')); b.classList.add('active'); renderMain(); });
    $('logoStylesRow').appendChild(b);
  });
  LOGO_SYMBOLS.forEach((s) => {
    const b = document.createElement('button'); b.type = 'button';
    b.className = `pill-btn${state.logo.symbol === s.id ? ' active' : ''}`; b.textContent = s.label;
    b.addEventListener('click', () => { state.logo.symbol = s.id; $('logoSymbolsRow').querySelectorAll('.pill-btn').forEach(x => x.classList.remove('active')); b.classList.add('active'); renderMain(); });
    $('logoSymbolsRow').appendChild(b);
  });
  LOGO_PAIRS.forEach((p) => {
    const b = document.createElement('button'); b.type = 'button';
    b.className = `swatch-dot${state.logo.pairId === p.id ? ' active' : ''}`;
    b.style.background = `linear-gradient(135deg,${p.p},${p.s})`;
    b.addEventListener('click', () => { state.logo.pairId = p.id; $('logoColorsRow').querySelectorAll('.swatch-dot').forEach(x => x.classList.remove('active')); b.classList.add('active'); renderMain(); });
    $('logoColorsRow').appendChild(b);
  });
  $('applyLogoBtn').addEventListener('click', () => {
    state.brand.shopName = state.logo.name || state.brand.shopName;
    generateAndSaveBrandLogo(state.logo);
    showToast('Brand Logo updated across all studios ✓');
  });

  // Adjust Layout Controls
  function pushUndo() { state.adjust.undo.push(JSON.stringify({ t: state.adjust.t, stroke: state.adjust.stroke, shadow: state.adjust.shadow, colorId: state.adjust.colorId })); if (state.adjust.undo.length > 20) state.adjust.undo.shift(); }
  $('adjustToggle').addEventListener('change', (e) => {
    state.adjust.on = e.target.checked;
    $('adjustControls').hidden = !state.adjust.on;
    $('adjustHint').textContent = state.adjust.on ? 'Drag directly on canvas above' : 'Toggle ON to drag, resize & style layers';
    renderMain();
  });
  LAYERS.forEach((ly) => {
    const b = document.createElement('button'); b.type = 'button';
    b.className = `pill-btn${state.adjust.layer === ly.id ? ' active' : ''}`; b.textContent = ly.label;
    b.addEventListener('click', () => {
      state.adjust.layer = ly.id;
      $('layerChips').querySelectorAll('.pill-btn').forEach(x => x.classList.remove('active')); b.classList.add('active');
      const cur = tOf(state.adjust, ly.id).sc; $('layerScale').value = cur; $('layerScaleVal').textContent = `${Math.round(cur * 100)}%`;
      renderMain();
    });
    $('layerChips').appendChild(b);
  });
  const autoDot = document.createElement('button'); autoDot.type = 'button'; autoDot.className = 'swatch-dot active'; autoDot.textContent = 'Auto'; autoDot.style.background = '#1a2540';
  autoDot.addEventListener('click', () => { pushUndo(); state.adjust.colorId = null; $('gradientOverrideRow').querySelectorAll('.swatch-dot').forEach(x => x.classList.remove('active')); autoDot.classList.add('active'); renderMain(); });
  $('gradientOverrideRow').appendChild(autoDot);
  COLOR_OVERRIDES.forEach((o) => {
    const b = document.createElement('button'); b.type = 'button'; b.className = 'swatch-dot';
    b.style.background = `linear-gradient(135deg,${o.s},${o.e},${o.a})`;
    b.addEventListener('click', () => { pushUndo(); state.adjust.colorId = o.id; $('gradientOverrideRow').querySelectorAll('.swatch-dot').forEach(x => x.classList.remove('active')); b.classList.add('active'); renderMain(); });
    $('gradientOverrideRow').appendChild(b);
  });
  $('layerScale').addEventListener('input', (e) => {
    const v = parseFloat(e.target.value); const l = state.adjust.layer;
    state.adjust.t[l] = Object.assign({ ox: 0, oy: 0, sc: 1 }, state.adjust.t[l], { sc: v });
    $('layerScaleVal').textContent = `${Math.round(v * 100)}%`; renderMain();
  });
  $('strokeSlider').addEventListener('input', (e) => { state.adjust.stroke = parseFloat(e.target.value); $('strokeVal').textContent = `${state.adjust.stroke.toFixed(1)}x`; renderMain(); });
  $('shadowSlider').addEventListener('input', (e) => { state.adjust.shadow = parseFloat(e.target.value); $('shadowVal').textContent = `${state.adjust.shadow.toFixed(1)}x`; renderMain(); });
  $('undoBtn').addEventListener('click', () => {
    const prev = state.adjust.undo.pop(); if (!prev) return;
    const p = JSON.parse(prev); state.adjust.t = p.t; state.adjust.stroke = p.stroke; state.adjust.shadow = p.shadow; state.adjust.colorId = p.colorId;
    renderMain(); showToast('Undid last change');
  });
  $('resetLayoutBtn').addEventListener('click', () => {
    pushUndo(); state.adjust.t = {}; state.adjust.stroke = 1; state.adjust.shadow = 1; state.adjust.colorId = null;
    $('layerScale').value = 1; $('layerScaleVal').textContent = '100%'; $('strokeSlider').value = 1; $('strokeVal').textContent = '1.0x'; $('shadowSlider').value = 1; $('shadowVal').textContent = '1.0x';
    renderMain(); showToast('Layout reset');
  });

  // Pointer drag on canvas when Adjust Layout is ON
  let dragging = null;
  mainCanvas.addEventListener('pointerdown', (e) => {
    if (!state.adjust.on || state.tab === 'logo') return;
    pushUndo();
    const rect = mainCanvas.getBoundingClientRect();
    dragging = { x: e.clientX, y: e.clientY, w: rect.width, h: rect.height };
    mainCanvas.setPointerCapture(e.pointerId);
  });
  mainCanvas.addEventListener('pointermove', (e) => {
    if (!dragging) return;
    const dx = (e.clientX - dragging.x) / dragging.w;
    const dy = (e.clientY - dragging.y) / dragging.h;
    dragging.x = e.clientX; dragging.y = e.clientY;
    const l = state.adjust.layer;
    const cur = tOf(state.adjust, l);
    state.adjust.t[l] = { ox: Math.max(-0.45, Math.min(0.45, cur.ox + dx)), oy: Math.max(-0.45, Math.min(0.45, cur.oy + dy)), sc: cur.sc };
    renderMain();
  });
  mainCanvas.addEventListener('pointerup', () => { dragging = null; });
  mainCanvas.addEventListener('pointercancel', () => { dragging = null; });

  // Brand Drawer
  function openDrawer() {
    $('bShopName').value = state.brand.shopName; $('bTagline').value = state.brand.tagline;
    $('bPhone').value = state.brand.phone; $('bAddress').value = state.brand.address;
    $('bOwner').value = state.brand.owner; $('bRole').value = state.brand.role; $('bEmail').value = state.brand.email;
    $('brandDrawer').hidden = false;
  }
  $('openBrandBtn').addEventListener('click', openDrawer);
  document.querySelectorAll('[data-open-brand]').forEach(b => b.addEventListener('click', openDrawer));
  $('closeBrandBtn').addEventListener('click', () => { $('brandDrawer').hidden = true; });
  $('saveBrandBtn').addEventListener('click', () => {
    Object.assign(state.brand, {
      shopName: $('bShopName').value.trim() || 'My Shop',
      tagline: $('bTagline').value.trim(),
      phone: $('bPhone').value.trim(),
      address: $('bAddress').value.trim(),
      owner: $('bOwner').value.trim(),
      role: $('bRole').value.trim(),
      email: $('bEmail').value.trim(),
    });
    localStorage.setItem(LS_BRAND, JSON.stringify(state.brand));
    syncBrandUI(); refreshAllCarousels(); renderMain();
    $('brandDrawer').hidden = true;
    showToast('Brand profile saved offline ✓');
  });
  $('quickGenLogoBtn').addEventListener('click', () => {
    state.brand.shopName = $('bShopName').value.trim() || state.brand.shopName;
    generateAndSaveBrandLogo({ style: 'shield', symbol: 'crown', pairId: 'royal_gold', name: state.brand.shopName, slogan: $('bTagline').value.slice(0, 22) });
    showToast('Smart transparent PNG logo generated ✓');
  });
  $('customLogoInput').addEventListener('change', (e) => loadFileImage(e.target, (img, dataUrl) => {
    state.logoImg = img; state.brand.logoDataUrl = dataUrl;
    localStorage.setItem(LS_BRAND, JSON.stringify(state.brand));
    syncBrandUI(); refreshAllCarousels(); renderMain(); showToast('Custom PNG logo applied ✓');
  }));

  // High-DPI 2x Zero-Watermark Export
  function exportFile(fmt) {
    const [w, h] = activeExportSize();
    const out = document.createElement('canvas'); out.width = w; out.height = h;
    renderDesignToCanvas(out, state.tab, activeTemplate(), { hideGuides: true });
    const mime = fmt === 'jpg' ? 'image/jpeg' : 'image/png';
    const dataUrl = out.toDataURL(mime, fmt === 'jpg' ? 0.92 : 1.0);
    const a = document.createElement('a');
    a.href = dataUrl;
    a.download = `PosterCraft_${state.tab}_${Date.now()}.${fmt}`;
    document.body.appendChild(a); a.click(); a.remove();
    showToast(`Saved ${w}×${h} ${fmt.toUpperCase()} (No Watermark) ✓`);
    exportCount++;
    if (exportCount % 3 === 0) window.AdManager.showInterstitial();
  }
  $('exportPngBtn').addEventListener('click', () => exportFile('png'));
  $('exportJpgBtn').addEventListener('click', () => exportFile('jpg'));

  // Register offline Service Worker (relative ./ path for GitHub Pages)
  if ('serviceWorker' in navigator) {
    window.addEventListener('load', () => {
      navigator.serviceWorker.register('./sw.js').catch(() => {});
    });
  }

  /* ---------------- BOOT ---------------- */
  if (state.brand.logoDataUrl) {
    const img = new Image();
    img.onload = () => { state.logoImg = img; syncBrandUI(); refreshAllCarousels(); renderMain(); };
    img.src = state.brand.logoDataUrl;
  } else {
    generateAndSaveBrandLogo();
  }
  syncBrandUI();
  refreshAllCarousels();
  renderMain();
})();
