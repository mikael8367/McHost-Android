package n1;

import af.t3;
import cf.hj;
import java.util.ArrayList;
import l0.n0;
import s1.f1;
import ug.b2;
import ug.d0;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends x0.n implements m2.b, f1 {
    public kg.e J;
    public b2 K;
    public h O;
    public h L = x.f28351a;
    public final n0.f M = new n0.f(new z[16]);
    public final n0.f N = new n0.f(new z[16]);
    public long P = 0;

    public a0(kg.e eVar) {
        this.J = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void A0(h hVar, i iVar) {
        n0.f fVar;
        int i4;
        Object[] objArr;
        int i10;
        z zVar;
        ug.m mVar;
        ug.m mVar2;
        synchronized (this.M) {
            n0.f fVar2 = this.N;
            fVar2.c(fVar2.f28283c, this.M);
        }
        try {
            int iOrdinal = iVar.ordinal();
            if (iOrdinal == 0) {
                fVar = this.N;
                i4 = fVar.f28283c;
                if (i4 > 0) {
                    objArr = fVar.f28281a;
                    i10 = 0;
                    do {
                        zVar = (z) objArr[i10];
                        if (iVar == zVar.f28359d && (mVar = zVar.f28358c) != null) {
                            zVar.f28358c = null;
                            mVar.resumeWith(hVar);
                        }
                        i10++;
                    } while (i10 < i4);
                }
            } else if (iOrdinal == 1) {
                n0.f fVar3 = this.N;
                int i11 = fVar3.f28283c;
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    Object[] objArr2 = fVar3.f28281a;
                    do {
                        z zVar2 = (z) objArr2[i12];
                        if (iVar == zVar2.f28359d && (mVar2 = zVar2.f28358c) != null) {
                            zVar2.f28358c = null;
                            mVar2.resumeWith(hVar);
                        }
                        i12--;
                    } while (i12 >= 0);
                }
            } else if (iOrdinal == 2) {
                fVar = this.N;
                i4 = fVar.f28283c;
                if (i4 > 0) {
                    objArr = fVar.f28281a;
                    i10 = 0;
                    do {
                        zVar = (z) objArr[i10];
                        if (iVar == zVar.f28359d) {
                            zVar.f28358c = null;
                            mVar.resumeWith(hVar);
                        }
                        i10++;
                    } while (i10 < i4);
                }
            }
        } finally {
            this.N.f();
        }
    }

    public final void B0() {
        b2 b2Var = this.K;
        if (b2Var != null) {
            b2Var.o(new n0("Pointer input was reset", 1));
            this.K = null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // s1.f1
    public final void F() {
        h hVar = this.O;
        if (hVar == null) {
            return;
        }
        ?? r7 = hVar.f28305a;
        int size = r7.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((q) r7.get(i4)).f28320d) {
                ArrayList arrayList = new ArrayList(r7.size());
                int size2 = r7.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    q qVar = (q) r7.get(i10);
                    long j = qVar.f28317a;
                    long j10 = qVar.f28319c;
                    long j11 = qVar.f28318b;
                    float f10 = qVar.f28321e;
                    boolean z2 = qVar.f28320d;
                    arrayList.add(new q(j, j11, j10, false, f10, j11, j10, z2, z2, 1, c1.c.f2936b));
                }
                h hVar2 = new h(arrayList, null);
                this.L = hVar2;
                A0(hVar2, i.f28309a);
                A0(hVar2, i.f28310b);
                A0(hVar2, i.f28311c);
                this.O = null;
                return;
            }
        }
    }

    @Override // s1.f1
    public final void S() {
        B0();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // s1.f1
    public final void X(h hVar, i iVar, long j) {
        this.P = j;
        if (iVar == i.f28309a) {
            this.L = hVar;
        }
        ag.c cVar = null;
        if (this.K == null) {
            this.K = e0.D(o0(), null, d0.f33525d, new t3(this, cVar, 16), 1);
        }
        A0(hVar, iVar);
        ?? r7 = hVar.f28305a;
        int size = r7.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (!o.c((q) r7.get(i4))) {
                this.O = hVar;
            }
        }
        hVar = null;
        this.O = hVar;
    }

    @Override // m2.b
    public final float b() {
        return s1.f.A(this).N.b();
    }

    @Override // m2.b
    public final float getFontScale() {
        return s1.f.A(this).N.getFontScale();
    }

    @Override // s1.f1
    public final void j0() {
        B0();
    }

    @Override // x0.n
    public final void t0() {
        B0();
    }

    public final Object z0(kg.e eVar, ag.c cVar) {
        ug.m mVar = new ug.m(1, hj.l(cVar));
        mVar.s();
        z zVar = new z(this, mVar);
        synchronized (this.M) {
            this.M.b(zVar);
            new ag.j(hj.l(hj.d(zVar, zVar, eVar)), bg.a.f2840a).resumeWith(vf.r.f34459a);
        }
        mVar.u(new b0.d(zVar, 14));
        return mVar.r();
    }
}
