import json, os, shutil, sys, glob
SRC = '/home/claude/minecraft-lightland/fruitsdelight/src'
DST = '/home/claude/fruitsdelight-fabric/src/main/resources'
GEN = SRC + '/generated/resources'
MAIN = SRC + '/main/resources'
DROP_RECIPE_DIRS = {'botanypots', 'compacting', 'emptying', 'filling', 'mixing'}
DROP_DATA_NS = {'diet', 'l2core', 'sereneseasons', 'neoforge'}

def rd(p):
    with open(p, encoding='utf-8') as f: return json.load(f)
def wr(p, o):
    os.makedirs(os.path.dirname(p), exist_ok=True)
    with open(p, 'w', encoding='utf-8') as f: json.dump(o, f, indent=2, ensure_ascii=False)

def ing(x):
    if isinstance(x, list): return [ing(i) for i in x]
    if isinstance(x, dict):
        if 'item' in x and isinstance(x['item'], str) and len(x) == 1: return x['item']
        if 'tag' in x and len(x) == 1: return '#' + x['tag']
    return x

def convert_recipe(r):
    t = r.get('type', '')
    r.pop('neoforge:conditions', None)
    if 'ingredients' in r and isinstance(r['ingredients'], list): r['ingredients'] = [ing(i) for i in r['ingredients']]
    if 'ingredient' in r: r['ingredient'] = ing(r['ingredient'])
    if 'key' in r: r['key'] = {k: ing(v) for k, v in r['key'].items()}
    if 'tool' in r: r['tool'] = ing(r['tool'])
    return r

def bad_recipe(r):
    t = r.get('type', '')
    if t.split(':')[0] in ('create', 'botanypots', 'cuisinedelight'): return True
    cond = json.dumps(r.get('neoforge:conditions', ''))
    if cond and 'farmersdelight' not in cond and 'mod_loaded' in cond: return True
    return False

def main():
    if os.path.exists(DST + '/assets'): shutil.rmtree(DST + '/assets')
    if os.path.exists(DST + '/data'): shutil.rmtree(DST + '/data')
    os.makedirs(DST, exist_ok=True)
    shutil.copytree(MAIN + '/assets', DST + '/assets')
    shutil.copy(MAIN + '/logo.png', DST + '/logo.png')
    shutil.copy(MAIN + '/pack.mcmeta', DST + '/pack.mcmeta')
    # generated assets override/merge
    for root, _, files in os.walk(GEN + '/assets'):
        for fn in files:
            s = os.path.join(root, fn); d = DST + '/assets' + s[len(GEN + '/assets'):]
            os.makedirs(os.path.dirname(d), exist_ok=True); shutil.copy(s, d)
    dropped_recipes = set(); kept = 0
    for root, _, files in os.walk(GEN + '/data'):
        rel = os.path.relpath(root, GEN + '/data')
        parts = rel.split(os.sep)
        ns = parts[0]
        if ns in DROP_DATA_NS: continue
        if ns == 'fruitsdelight' and len(parts) > 1 and parts[1] in ('neoforge', 'loot_modifiers', 'cuisinedelight_config'): continue
        if ns == 'fruitsdelight' and parts[1:3] == ['tags', 'fluid']: continue
        if ns == 'fruitsdelight' and len(parts) > 2 and parts[1] == 'recipe' and parts[2] in DROP_RECIPE_DIRS:
            for fn in files: dropped_recipes.add('/'.join(parts[2:]) + '/' + fn[:-5])
            continue
        for fn in files:
            s = os.path.join(root, fn); d = DST + '/data/' + rel + '/' + fn
            if not fn.endswith('.json'): continue
            o = rd(s)
            if ns == 'fruitsdelight' and len(parts) > 1 and parts[1] == 'recipe':
                if bad_recipe(o): dropped_recipes.add('/'.join(parts[2:] + [fn[:-5]])); continue
                o = convert_recipe(o); kept += 1
            else:
                o.pop('neoforge:conditions', None)
                if isinstance(o.get('values'), list) and ns != 'fruitsdelight':
                    # tags: drop optional entries of other mods stay as is (required=false is fine)
                    pass
            wr(d, o)
    # drop advancements for dropped recipes
    n = 0
    for p in glob.glob(DST + '/data/fruitsdelight/advancement/recipes/**/*.json', recursive=True):
        a = rd(p)
        rec = a.get('rewards', {}).get('recipes', [])
        if any(x.split(':')[1] in dropped_recipes for x in rec): os.remove(p); n += 1
    # item definitions (1.21.4+)
    cnt = 0
    for p in glob.glob(DST + '/assets/fruitsdelight/models/item/*.json'):
        name = os.path.basename(p)[:-5]
        m = rd(p)
        if 'loader' in m and m['loader'].startswith('neoforge:'):
            base = m.get('base'); 
            if base: wr(p, base)
        wr(DST + '/assets/fruitsdelight/items/' + name + '.json',
           {'model': {'type': 'minecraft:model', 'model': 'fruitsdelight:item/' + name}})
        cnt += 1
    print('recipes kept', kept, 'dropped', len(dropped_recipes), 'advancements dropped', n, 'item defs', cnt)

main()
