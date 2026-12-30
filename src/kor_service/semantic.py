from .common import Problem

def neighborhood(package,focus,budget=30):
    nodes=package.get('nodes',[]);edges=package.get('edges',[])
    if not 1<=budget<=100 or len(nodes)>1000 or len(edges)>5000: raise Problem(422,'semantic_budget','Navigation budget exceeded')
    by_id={n['id']:n for n in nodes}
    if len(by_id)!=len(nodes) or focus not in by_id: raise Problem(422,'semantic_identity','Duplicate nodes or unknown focus')
    adjacency={key:set() for key in by_id}
    for e in edges:
        a,b=e['source'],e['target']
        if a not in by_id or b not in by_id: raise Problem(422,'semantic_edge','Unknown edge endpoint')
        adjacency[a].add(b);adjacency[b].add(a)
    visited={focus};ordered=[focus];depth={focus:0}
    for key in ordered:
        for nxt in sorted(adjacency[key]):
            if nxt not in visited and len(ordered)<budget:
                ordered.append(nxt);visited.add(nxt);depth[nxt]=depth[key]+1
    return {'focus':focus,'nodes':[{**by_id[i],'distance':depth[i]} for i in ordered],'edges':[e for e in edges if e['source'] in visited and e['target'] in visited],'truncated':len(visited)<len(by_id),'authority':'context_projection_only'}
