package mi;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f28224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f28225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f28226c;

    public p(b0 b0Var, x xVar) {
        this.f28224a = new LinkedHashMap();
        this.f28225b = b0Var;
        this.f28226c = xVar;
    }

    @Override // mi.y
    public final Set c() {
        return (Set) this.f28224a.entrySet().stream().flatMap(new hb.j(5)).collect(Collectors.toSet());
    }

    @Override // mi.y
    public final Object d(List list) {
        o oVar;
        if (list.isEmpty()) {
            return this;
        }
        int size = list.size();
        int i4 = 0;
        p pVar = this;
        while (true) {
            LinkedHashMap linkedHashMap = pVar.f28224a;
            int i10 = size - 1;
            if (i4 >= i10) {
                oVar = (o) linkedHashMap.get(list.get(i10));
                break;
            }
            o oVar2 = (o) linkedHashMap.get(list.get(i4));
            if (oVar2 != null) {
                Object obj = oVar2.f28222a;
                if (obj instanceof p) {
                    pVar = (p) obj;
                    i4++;
                }
            }
            oVar = null;
            break;
        }
        if (oVar != null) {
            return oVar.f28222a;
        }
        return null;
    }

    public final p h(List list, x xVar) {
        if (list.isEmpty()) {
            return this;
        }
        int size = list.size() - 1;
        p pVar = (p) j(list.subList(0, size), xVar, true, true).f16406b;
        String str = (String) list.get(size);
        LinkedHashMap linkedHashMap = pVar.f28224a;
        o oVar = (o) linkedHashMap.get(str);
        if (oVar == null) {
            p pVar2 = new p(this.f28225b, xVar);
            linkedHashMap.put(str, new o(pVar2, xVar));
            return pVar2;
        }
        Object obj = oVar.f28222a;
        if (obj instanceof p) {
            p pVar3 = (p) obj;
            if (pVar3.f28226c == null) {
                pVar3.f28226c = xVar;
                linkedHashMap.put(str, new o(pVar3, xVar));
                return pVar3;
            }
        }
        throw new w(t.a(list) + " previously defined at " + oVar.f28223b, xVar);
    }

    public final p i(List list, x xVar) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("empty path");
        }
        int size = list.size() - 1;
        o oVar = (o) ((p) j(list.subList(0, size), xVar, true, true).f16406b).f28224a.computeIfAbsent((String) list.get(size), new n(this, xVar, 0));
        Object obj = oVar.f28222a;
        x xVar2 = oVar.f28223b;
        if (!(obj instanceof u)) {
            throw new w(t.a(list) + " is not an array (previously defined at " + xVar2 + ")", xVar);
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (mVar.f28218b) {
                p pVar = new p(this.f28225b);
                mVar.b(pVar, xVar);
                return pVar;
            }
        }
        throw new w(t.a(list) + " previously defined as a literal array at " + xVar2, xVar);
    }

    public final com.google.android.gms.internal.p000firebaseauthapi.f j(List list, x xVar, boolean z2, boolean z8) {
        p pVar;
        int size = list.size();
        if (size == 0) {
            return new com.google.android.gms.internal.p000firebaseauthapi.f(20, this, Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        p pVar2 = this;
        for (int i4 = 0; i4 < size; i4++) {
            o oVar = (o) pVar2.f28224a.computeIfAbsent((String) list.get(i4), new n(this, xVar, 1));
            Object obj = oVar.f28222a;
            x xVar2 = oVar.f28223b;
            if (!(obj instanceof p)) {
                if (obj instanceof y) {
                    throw new w(t.a(list.subList(0, i4 + 1)) + " is not a table (previously defined at " + xVar2 + ")", xVar);
                }
                if (z2 && (obj instanceof m)) {
                    m mVar = (m) obj;
                    if (mVar.f28218b) {
                        pVar = (p) mVar.get(mVar.f28217a.size() - 1);
                        arrayList.add(new AbstractMap.SimpleEntry(pVar, xVar2));
                    }
                }
                throw new w(t.a(list.subList(0, i4 + 1)) + " is not a table (previously defined at " + xVar2 + ")", xVar);
            }
            pVar = (p) obj;
            if (!z8 && pVar.f28226c != null) {
                throw new w(t.a(list.subList(0, i4 + 1)) + " already defined at " + pVar.f28226c, xVar);
            }
            arrayList.add(new AbstractMap.SimpleEntry(pVar, xVar2));
            pVar2 = pVar;
        }
        return new com.google.android.gms.internal.p000firebaseauthapi.f(20, pVar2, arrayList);
    }

    public final List k(List list, Object obj, x xVar) {
        int size = list.size();
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).longValue());
        }
        int i4 = size - 1;
        com.google.android.gms.internal.p000firebaseauthapi.f fVarJ = j(list.subList(0, i4), xVar, false, false);
        o oVar = (o) ((p) fVarJ.f16406b).f28224a.putIfAbsent((String) list.get(i4), new o(obj, xVar));
        if (oVar == null) {
            return (List) fVarJ.f16407c;
        }
        StringBuilder sbR = f0.r(t.a(list), " previously defined at ");
        sbR.append(oVar.f28223b);
        throw new w(sbR.toString(), xVar);
    }

    @Override // mi.y
    public final Set keySet() {
        return this.f28224a.keySet();
    }

    public p(b0 b0Var) {
        this.f28224a = new LinkedHashMap();
        this.f28225b = b0Var;
        this.f28226c = null;
    }
}
