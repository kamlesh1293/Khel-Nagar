# Puts the fonts inside index.html so the app looks right offline. Safe to run again.
import base64, io, re, tarfile, json, urllib.request
F = [('Andika', 'andika', 'latin', (400, 700), ''),
     ('Baloo 2', 'baloo-2', 'latin', (600, 800), 'U+0-2FF,U+2000-206F,U+20B9'),
     ('Baloo 2', 'baloo-2', 'devanagari', (600, 800), 'U+900-97F,U+200C-200D,U+20B9,U+25CC'),
     ('Baloo Bhai 2', 'baloo-bhai-2', 'gujarati', (600, 800), 'U+964-965,U+A80-AFF,U+200C-200D,U+25CC')]
P = 'app/src/main/assets/index.html'
s = open(P, encoding='utf-8').read()
if 'googleapis' in s:
    get = lambda u: urllib.request.urlopen(u, timeout=60).read()
    tars, css = {}, ''
    for fam, pkg, sub, weights, rng in F:
        if pkg not in tars:
            url = json.loads(get('https://registry.npmjs.org/@fontsource/%s/latest' % pkg))['dist']['tarball']
            tars[pkg] = tarfile.open(fileobj=io.BytesIO(get(url)))
        for w in weights:
            data = tars[pkg].extractfile('package/files/%s-%s-%d-normal.woff2' % (pkg, sub, w)).read()
            css += "@font-face{font-family:'%s';font-weight:%d;src:url(data:font/woff2;base64,%s) format('woff2');%s}\n" % (fam, w, base64.b64encode(data).decode(), 'unicode-range:' + rng if rng else '')
    s = re.sub(r'<link [^>]*(googleapis|gstatic)[^>]*>\n', '', s).replace('<style>', '<style>\n' + css, 1)
    open(P, 'w', encoding='utf-8').write(s)
    print('fonts added')
