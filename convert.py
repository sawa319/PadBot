#!/usr/bin/env python3
"""Chuyen kich ban Smart AutoClicker (8.json + Condition_*) sang dinh dang AutoTap (scenario.json + PNG)."""
import json, os, sys
from PIL import Image

src = sys.argv[1]; out = sys.argv[2]
d = json.load(open(os.path.join(src, [f for f in os.listdir(src) if f.endswith('.json')][0]), encoding='utf-8'))
os.makedirs(os.path.join(out, 'images'), exist_ok=True)
DET = {1: 'EXACT', 2: 'WHOLE_SCREEN', 3: 'IN_AREA'}
done = {}
def img_name(path):
    return path.replace('Condition_', 'c').replace('-', 'm') + '.png'
def convert_img(c):
    name = img_name(c['path'])
    if name in done: return name
    w = c['areaRight'] - c['areaLeft']; h = c['areaBottom'] - c['areaTop']
    raw = open(os.path.join(src, c['path']), 'rb').read()
    if len(raw) != w * h * 4:
        raise SystemExit(f"size mismatch {c['path']}: {len(raw)} vs {w}x{h}x4")
    Image.frombytes('RGBA', (w, h), raw).save(os.path.join(out, 'images', name))
    done[name] = (w, h); return name

events = []
for e in d['scenario']['events']:
    ev = e['event']; conds = []; idx = {}
    for c in e['conditions']:
        idx[c['id']] = len(conds)
        cd = {'name': c.get('name', 'Condition'), 'image': convert_img(c),
              'detect': DET[c['detectionType']], 'threshold': c['threshold'],
              'expect': c['shouldBeDetected'],
              'area': [c['areaLeft'], c['areaTop'], c['areaRight'], c['areaBottom']]}
        if 'detectionAreaLeft' in c:
            cd['search'] = [c['detectionAreaLeft'], c['detectionAreaTop'], c['detectionAreaRight'], c['detectionAreaBottom']]
        conds.append(cd)
    acts = []
    for a in sorted(e['actions'], key=lambda a: a['action'].get('priority', 0)):
        a = a['action']; t = a['type']
        if t == 'PAUSE': acts.append({'type': 'WAIT', 'ms': a.get('pauseDuration', 0)})
        elif t == 'CLICK':
            x = {'type': 'CLICK', 'holdMs': a.get('pressDuration', 100)}
            if a.get('clickPositionType') == 'ON_DETECTED_CONDITION':
                x['on'] = 'DETECTED'; x['cond'] = idx.get(a.get('clickOnConditionId'), -1)
            else:
                x['x'] = a.get('x', 0); x['y'] = a.get('y', 0)
            acts.append(x)
        elif t == 'SWIPE':
            acts.append({'type': 'SWIPE', 'x': a['fromX'], 'y': a['fromY'], 'x2': a['toX'], 'y2': a['toY'], 'ms': a.get('swipeDuration', 300)})
        elif t == 'INTENT':
            acts.append({'type': 'INTENT', 'component': a.get('componentName', ''), 'flags': a.get('flags', 0)})
        else:
            print('! bo qua action', t, file=sys.stderr)
        acts[-1]['name'] = a.get('name', '')
    events.append({'name': ev['name'], 'enabled': ev.get('enabledOnStart', True) is not False,
                   'op': 'AND' if ev['conditionOperator'] == 1 else 'OR',
                   'conditions': conds, 'actions': acts})
sc = {'name': d['scenario']['scenario']['name'], 'screenWidth': d['screenWidth'], 'screenHeight': d['screenHeight'],
      'loopDelayMs': 100, 'allMatches': True, 'events': events}
json.dump(sc, open(os.path.join(out, 'scenario.json'), 'w', encoding='utf-8'), ensure_ascii=False, indent=1)
print(len(events), 'events,', len(done), 'images ->', out)
