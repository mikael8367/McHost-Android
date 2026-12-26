package v0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class c extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f33900n = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kg.c f33901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kg.c f33902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n0.b f33904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f33905i;
    public k j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f33906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f33907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f33908m;

    public c(int i4, k kVar, kg.c cVar, kg.c cVar2) {
        super(i4, kVar);
        this.f33901e = cVar;
        this.f33902f = cVar2;
        this.j = k.f33938e;
        this.f33906k = f33900n;
        this.f33907l = 1;
    }

    public c A(kg.c cVar, kg.c cVar2) throws Throwable {
        if (this.f33930c) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot");
        }
        if (this.f33908m && this.f33931d < 0) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        y(d());
        Object obj = m.f33947b;
        synchronized (obj) {
            try {
                int i4 = m.f33949d;
                m.f33949d = i4 + 1;
                m.f33948c = m.f33948c.g(i4);
                k kVarE = e();
                r(kVarE.g(i4));
                try {
                    d dVar = new d(i4, m.e(kVarE, d() + 1, i4), m.k(cVar, this.f33901e, true), m.b(cVar2, this.f33902f), this);
                    if (this.f33908m || this.f33930c) {
                        return dVar;
                    }
                    int iD = d();
                    synchronized (obj) {
                        int i10 = m.f33949d;
                        m.f33949d = i10 + 1;
                        q(i10);
                        m.f33948c = m.f33948c.g(d());
                    }
                    r(m.e(e(), iD + 1, d()));
                    return dVar;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // v0.g
    public final void b() {
        m.f33948c = m.f33948c.d(d()).a(this.j);
    }

    @Override // v0.g
    public void c() {
        if (this.f33930c) {
            return;
        }
        this.f33930c = true;
        synchronized (m.f33947b) {
            int i4 = this.f33931d;
            if (i4 >= 0) {
                m.t(i4);
                this.f33931d = -1;
            }
        }
        l();
    }

    @Override // v0.g
    public final kg.c f() {
        return this.f33901e;
    }

    @Override // v0.g
    public boolean g() {
        return false;
    }

    @Override // v0.g
    public int h() {
        return this.f33903g;
    }

    @Override // v0.g
    public final kg.c i() {
        return this.f33902f;
    }

    @Override // v0.g
    public void k() {
        this.f33907l++;
    }

    @Override // v0.g
    public void l() {
        int i4 = this.f33907l;
        if (i4 <= 0) {
            throw new IllegalArgumentException("no pending nested snapshots");
        }
        int i10 = i4 - 1;
        this.f33907l = i10;
        if (i10 != 0 || this.f33908m) {
            return;
        }
        n0.b bVarW = w();
        if (bVarW != null) {
            if (this.f33908m) {
                throw new IllegalStateException("Unsupported operation on a snapshot that has been applied");
            }
            z(null);
            int iD = d();
            Object[] objArr = bVarW.f28274b;
            int i11 = bVarW.f28273a;
            for (int i12 = 0; i12 < i11; i12++) {
                Object obj = objArr[i12];
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                for (b0 b0VarA = ((z) obj).a(); b0VarA != null; b0VarA = b0VarA.f33899b) {
                    int i13 = b0VarA.f33898a;
                    if (i13 == iD || wf.m.e0(this.j, Integer.valueOf(i13))) {
                        b0VarA.f33898a = 0;
                    }
                }
            }
        }
        a();
    }

    @Override // v0.g
    public void m() {
        if (this.f33908m || this.f33930c) {
            return;
        }
        u();
    }

    @Override // v0.g
    public void n(z zVar) {
        n0.b bVarW = w();
        if (bVarW == null) {
            bVarW = new n0.b();
            z(bVarW);
        }
        bVarW.add(zVar);
    }

    @Override // v0.g
    public final void o() {
        int length = this.f33906k.length;
        for (int i4 = 0; i4 < length; i4++) {
            m.t(this.f33906k[i4]);
        }
        int i10 = this.f33931d;
        if (i10 >= 0) {
            m.t(i10);
            this.f33931d = -1;
        }
    }

    @Override // v0.g
    public void s(int i4) {
        this.f33903g = i4;
    }

    @Override // v0.g
    public g t(kg.c cVar) {
        e eVar;
        if (this.f33930c) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot");
        }
        if (this.f33908m && this.f33931d < 0) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        int iD = d();
        y(d());
        Object obj = m.f33947b;
        synchronized (obj) {
            int i4 = m.f33949d;
            m.f33949d = i4 + 1;
            m.f33948c = m.f33948c.g(i4);
            eVar = new e(i4, m.e(e(), iD + 1, i4), cVar, this);
        }
        if (this.f33908m || this.f33930c) {
            return eVar;
        }
        int iD2 = d();
        synchronized (obj) {
            int i10 = m.f33949d;
            m.f33949d = i10 + 1;
            q(i10);
            m.f33948c = m.f33948c.g(d());
        }
        r(m.e(e(), iD2 + 1, d()));
        return eVar;
    }

    public final void u() {
        y(d());
        if (this.f33908m || this.f33930c) {
            return;
        }
        int iD = d();
        synchronized (m.f33947b) {
            int i4 = m.f33949d;
            m.f33949d = i4 + 1;
            q(i4);
            m.f33948c = m.f33948c.g(d());
        }
        r(m.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public s v() {
        HashMap mapC;
        n0.b bVar;
        ?? r7;
        n0.b bVarW = w();
        if (bVarW != null) {
            AtomicReference atomicReference = m.f33954i;
            mapC = m.c((c) atomicReference.get(), this, m.f33948c.d(((b) atomicReference.get()).f33929b));
        } else {
            mapC = null;
        }
        wf.t tVar = wf.t.f35060a;
        synchronized (m.f33947b) {
            try {
                m.d(this);
                if (bVarW == null || bVarW.f28273a == 0) {
                    b();
                    b bVar2 = (b) m.f33954i.get();
                    m.u(bVar2, l.f33944c);
                    bVar = bVar2.f33904h;
                    if (bVar == null || bVar.isEmpty()) {
                        bVar = null;
                        r7 = tVar;
                    } else {
                        r7 = m.f33952g;
                    }
                } else {
                    b bVar3 = (b) m.f33954i.get();
                    s sVarX = x(m.f33949d, mapC, m.f33948c.d(bVar3.f33929b));
                    if (!sVarX.equals(i.f33932c)) {
                        return sVarX;
                    }
                    b();
                    m.u(bVar3, l.f33944c);
                    bVar = bVar3.f33904h;
                    z(null);
                    bVar3.f33904h = null;
                    r7 = m.f33952g;
                }
                this.f33908m = true;
                if (bVar != null && !bVar.isEmpty()) {
                    int size = r7.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ((kg.e) r7.get(i4)).invoke(bVar, this);
                    }
                }
                if (bVarW != null && !bVarW.isEmpty()) {
                    int size2 = r7.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((kg.e) r7.get(i10)).invoke(bVarW, this);
                    }
                }
                synchronized (m.f33947b) {
                    try {
                        o();
                        m.g();
                        if (bVar != null) {
                            Object[] objArr = bVar.f28274b;
                            int i11 = bVar.f28273a;
                            for (int i12 = 0; i12 < i11; i12++) {
                                Object obj = objArr[i12];
                                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                                m.p((z) obj);
                            }
                        }
                        if (bVarW != null) {
                            Object[] objArr2 = bVarW.f28274b;
                            int i13 = bVarW.f28273a;
                            for (int i14 = 0; i14 < i13; i14++) {
                                Object obj2 = objArr2[i14];
                                kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                                m.p((z) obj2);
                            }
                        }
                        ArrayList arrayList = this.f33905i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i15 = 0; i15 < size3; i15++) {
                                m.p((z) arrayList.get(i15));
                            }
                        }
                        this.f33905i = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return i.f33932c;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public n0.b w() {
        return this.f33904h;
    }

    public final s x(int i4, HashMap map, k kVar) {
        b0 b0VarR;
        k kVar2;
        b0 b0VarE;
        k kVarF = e().g(d()).f(this.j);
        n0.b bVarW = w();
        kotlin.jvm.internal.m.c(bVarW);
        Object[] objArr = bVarW.f28274b;
        int i10 = bVarW.f28273a;
        int i11 = 0;
        ArrayList arrayList = null;
        ArrayList arrayListA0 = null;
        while (i11 < i10) {
            Object obj = objArr[i11];
            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            z zVar = (z) obj;
            b0 b0VarA = zVar.a();
            b0 b0VarR2 = m.r(b0VarA, i4, kVar);
            if (b0VarR2 == null || (b0VarR = m.r(b0VarA, d(), kVarF)) == null || b0VarR2.equals(b0VarR)) {
                kVar2 = kVarF;
            } else {
                kVar2 = kVarF;
                b0 b0VarR3 = m.r(b0VarA, d(), e());
                if (b0VarR3 == null) {
                    m.q();
                    throw null;
                }
                if (map == null || (b0VarE = (b0) map.get(b0VarR2)) == null) {
                    b0VarE = zVar.e(b0VarR, b0VarR2, b0VarR3);
                }
                if (b0VarE == null) {
                    return new h();
                }
                if (!b0VarE.equals(b0VarR3)) {
                    if (b0VarE.equals(b0VarR2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new vf.g(zVar, b0VarR2.b()));
                        if (arrayListA0 == null) {
                            arrayListA0 = new ArrayList();
                        }
                        arrayListA0.add(zVar);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(!b0VarE.equals(b0VarR) ? new vf.g(zVar, b0VarE) : new vf.g(zVar, b0VarR.b()));
                    }
                }
            }
            i11++;
            kVarF = kVar2;
        }
        if (arrayList != null) {
            u();
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                vf.g gVar = (vf.g) arrayList.get(i12);
                z zVar2 = (z) gVar.f34445a;
                b0 b0Var = (b0) gVar.f34446b;
                b0Var.f33898a = d();
                synchronized (m.f33947b) {
                    b0Var.f33899b = zVar2.a();
                    zVar2.d(b0Var);
                }
            }
        }
        if (arrayListA0 != null) {
            int size2 = arrayListA0.size();
            for (int i13 = 0; i13 < size2; i13++) {
                bVarW.remove((z) arrayListA0.get(i13));
            }
            ArrayList arrayList2 = this.f33905i;
            if (arrayList2 != null) {
                arrayListA0 = wf.m.A0(arrayListA0, arrayList2);
            }
            this.f33905i = arrayListA0;
        }
        return i.f33932c;
    }

    public final void y(int i4) {
        synchronized (m.f33947b) {
            this.j = this.j.g(i4);
        }
    }

    public void z(n0.b bVar) {
        this.f33904h = bVar;
    }
}
