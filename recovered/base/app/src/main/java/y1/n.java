package y1;

import cf.pc;
import f6.w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import q1.v0;
import s1.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0.n f36426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.node.a f36428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f36429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f36431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36432g;

    public n(x0.n nVar, boolean z2, androidx.compose.ui.node.a aVar, j jVar) {
        this.f36426a = nVar;
        this.f36427b = z2;
        this.f36428c = aVar;
        this.f36429d = jVar;
        this.f36432g = aVar.f1212b;
    }

    public final n a(g gVar, kg.c cVar) {
        j jVar = new j();
        jVar.f36423b = false;
        jVar.f36424c = false;
        cVar.invoke(jVar);
        n nVar = new n(new m(cVar), false, new androidx.compose.ui.node.a(this.f36432g + (gVar != null ? 1000000000 : 2000000000), true), jVar);
        nVar.f36430e = true;
        nVar.f36431f = this;
        return nVar;
    }

    public final void b(androidx.compose.ui.node.a aVar, ArrayList arrayList) {
        n0.f fVarT = aVar.t();
        int i4 = fVarT.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarT.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i10];
                if (aVar2.C()) {
                    if (aVar2.S.e(8)) {
                        arrayList.add(pc.b(aVar2, this.f36427b));
                    } else {
                        b(aVar2, arrayList);
                    }
                }
                i10++;
            } while (i10 < i4);
        }
    }

    public final w0 c() {
        if (this.f36430e) {
            n nVarI = i();
            if (nVarI != null) {
                return nVarI.c();
            }
            return null;
        }
        s1.m mVarI = pc.i(this.f36428c);
        if (mVarI == null) {
            mVarI = this.f36426a;
        }
        return s1.f.z(mVarI, 8);
    }

    public final void d(ArrayList arrayList) {
        List listM = m(false);
        int size = listM.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = (n) listM.get(i4);
            if (nVar.j()) {
                arrayList.add(nVar);
            } else if (!nVar.f36429d.f36424c) {
                nVar.d(arrayList);
            }
        }
    }

    public final c1.d e() {
        w0 w0VarC = c();
        if (w0VarC != null) {
            if (!w0VarC.E0().I) {
                w0VarC = null;
            }
            if (w0VarC != null) {
                return v0.f(w0VarC).y(w0VarC, true);
            }
        }
        return c1.d.f2941e;
    }

    public final c1.d f() {
        w0 w0VarC = c();
        if (w0VarC != null) {
            if (!w0VarC.E0().I) {
                w0VarC = null;
            }
            if (w0VarC != null) {
                return v0.e(w0VarC);
            }
        }
        return c1.d.f2941e;
    }

    public final List g(boolean z2, boolean z8) {
        if (!z2 && this.f36429d.f36424c) {
            return wf.t.f35060a;
        }
        if (!j()) {
            return m(z8);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final j h() {
        boolean zJ = j();
        j jVar = this.f36429d;
        if (!zJ) {
            return jVar;
        }
        j jVar2 = new j();
        jVar2.f36423b = jVar.f36423b;
        jVar2.f36424c = jVar.f36424c;
        jVar2.f36422a.putAll(jVar.f36422a);
        l(jVar2);
        return jVar2;
    }

    public final n i() {
        androidx.compose.ui.node.a aVarR;
        n nVar = this.f36431f;
        if (nVar != null) {
            return nVar;
        }
        androidx.compose.ui.node.a aVar = this.f36428c;
        boolean z2 = this.f36427b;
        if (!z2) {
            aVarR = null;
            break;
        }
        aVarR = aVar.r();
        while (true) {
            if (aVarR == null) {
                aVarR = null;
                break;
            }
            j jVarN = aVarR.n();
            if (jVarN != null && jVarN.f36423b) {
                break;
            }
            aVarR = aVarR.r();
        }
        if (aVarR == null) {
            for (androidx.compose.ui.node.a aVarR2 = aVar.r(); aVarR2 != null; aVarR2 = aVarR2.r()) {
                if (aVarR2.S.e(8)) {
                    aVarR = aVarR2;
                }
            }
            aVarR = null;
        }
        if (aVarR == null) {
            return null;
        }
        return pc.b(aVarR, z2);
    }

    public final boolean j() {
        return this.f36427b && this.f36429d.f36423b;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b A[RETURN] */
    public final boolean k() {
        if (!this.f36430e && g(false, true).isEmpty()) {
            androidx.compose.ui.node.a aVarR = this.f36428c.r();
            while (aVarR != null) {
                j jVarN = aVarR.n();
                if (jVarN == null || !jVarN.f36423b) {
                    aVarR = aVarR.r();
                } else if (aVarR == null) {
                    return true;
                }
            }
            aVarR = null;
            if (aVarR == null) {
                return true;
            }
        }
        return false;
    }

    public final void l(j jVar) {
        if (this.f36429d.f36424c) {
            return;
        }
        List listM = m(false);
        int size = listM.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = (n) listM.get(i4);
            if (!nVar.j()) {
                j jVar2 = nVar.f36429d;
                LinkedHashMap linkedHashMap = jVar.f36422a;
                for (Map.Entry entry : jVar2.f36422a.entrySet()) {
                    t tVar = (t) entry.getKey();
                    Object value = entry.getValue();
                    Object obj = linkedHashMap.get(tVar);
                    kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objInvoke = tVar.f36468b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(tVar, objInvoke);
                    }
                }
                nVar.l(jVar);
            }
        }
    }

    public final List m(boolean z2) {
        if (this.f36430e) {
            return wf.t.f35060a;
        }
        ArrayList arrayList = new ArrayList();
        b(this.f36428c, arrayList);
        if (z2) {
            j jVar = this.f36429d;
            LinkedHashMap linkedHashMap = jVar.f36422a;
            Object obj = linkedHashMap.get(q.f36457s);
            if (obj == null) {
                obj = null;
            }
            g gVar = (g) obj;
            if (gVar != null && jVar.f36423b && !arrayList.isEmpty()) {
                arrayList.add(a(gVar, new u.c(gVar, 14)));
            }
            t tVar = q.f36440a;
            if (linkedHashMap.containsKey(tVar) && !arrayList.isEmpty() && jVar.f36423b) {
                Object obj2 = linkedHashMap.get(tVar);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                String str = list != null ? (String) wf.m.m0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new w(str, 9)));
                }
            }
        }
        return arrayList;
    }
}
