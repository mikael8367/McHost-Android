package h1;

import d1.o0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f22915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f22916c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22917d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22918e = d1.u.f19349g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f22919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d1.i f22921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public kg.c f22922i;
    public final b0.d j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f22923k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f22924l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f22925m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f22926n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f22927o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f22928p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f22929q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f22930r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f22931s;

    public c() {
        int i4 = i0.f23008a;
        this.f22919f = wf.t.f35060a;
        this.f22920g = true;
        this.j = new b0.d(this, 8);
        this.f22923k = "";
        this.f22927o = 1.0f;
        this.f22928p = 1.0f;
        this.f22931s = true;
    }

    @Override // h1.d0
    public final void a(f1.d dVar) {
        if (this.f22931s) {
            float[] fArrA = this.f22915b;
            if (fArrA == null) {
                fArrA = d1.c0.a();
                this.f22915b = fArrA;
            } else {
                d1.c0.d(fArrA);
            }
            d1.c0.f(fArrA, this.f22929q + this.f22925m, this.f22930r + this.f22926n);
            double d10 = (((double) this.f22924l) * 3.141592653589793d) / 180.0d;
            float fCos = (float) Math.cos(d10);
            float fSin = (float) Math.sin(d10);
            float f10 = fArrA[0];
            float f11 = fArrA[4];
            float f12 = (fSin * f11) + (fCos * f10);
            float f13 = -fSin;
            float f14 = (f11 * fCos) + (f10 * f13);
            float f15 = fArrA[1];
            float f16 = fArrA[5];
            float f17 = (fSin * f16) + (fCos * f15);
            float f18 = (f16 * fCos) + (f15 * f13);
            float f19 = fArrA[2];
            float f20 = fArrA[6];
            float f21 = (fSin * f20) + (fCos * f19);
            float f22 = (f20 * fCos) + (f19 * f13);
            float f23 = fArrA[3];
            float f24 = fArrA[7];
            float f25 = (fSin * f24) + (fCos * f23);
            float f26 = (fCos * f24) + (f13 * f23);
            fArrA[0] = f12;
            fArrA[1] = f17;
            fArrA[2] = f21;
            fArrA[3] = f25;
            fArrA[4] = f14;
            fArrA[5] = f18;
            fArrA[6] = f22;
            fArrA[7] = f26;
            float f27 = this.f22927o;
            float f28 = this.f22928p;
            fArrA[0] = f12 * f27;
            fArrA[1] = f17 * f27;
            fArrA[2] = f21 * f27;
            fArrA[3] = f25 * f27;
            fArrA[4] = f14 * f28;
            fArrA[5] = f18 * f28;
            fArrA[6] = f22 * f28;
            fArrA[7] = f26 * f28;
            fArrA[8] = fArrA[8] * 1.0f;
            fArrA[9] = fArrA[9] * 1.0f;
            fArrA[10] = fArrA[10] * 1.0f;
            fArrA[11] = fArrA[11] * 1.0f;
            d1.c0.f(fArrA, -this.f22925m, -this.f22926n);
            this.f22931s = false;
        }
        if (this.f22920g) {
            if (!this.f22919f.isEmpty()) {
                d1.i iVarH = this.f22921h;
                if (iVarH == null) {
                    iVarH = d1.h0.h();
                    this.f22921h = iVarH;
                }
                b.c(this.f22919f, iVarH);
            }
            this.f22920g = false;
        }
        com.google.android.gms.internal.p000firebaseauthapi.f fVarZ = dVar.Z();
        long jI = fVarZ.i();
        fVarZ.h().g();
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = (com.google.android.gms.internal.p000firebaseauthapi.f) ((r8.i) fVarZ.f16406b).f31512a;
        float[] fArr = this.f22915b;
        if (fArr != null) {
            fVar.h().j(fArr);
        }
        d1.i iVar = this.f22921h;
        if (!this.f22919f.isEmpty() && iVar != null) {
            fVar.h().m(iVar);
        }
        ArrayList arrayList = this.f22916c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((d0) arrayList.get(i4)).a(dVar);
        }
        fVarZ.h().q();
        fVarZ.m(jI);
    }

    @Override // h1.d0
    public final kg.c b() {
        return this.f22922i;
    }

    @Override // h1.d0
    public final void d(b0.d dVar) {
        this.f22922i = dVar;
    }

    public final void e(int i4, d0 d0Var) {
        ArrayList arrayList = this.f22916c;
        if (i4 < arrayList.size()) {
            arrayList.set(i4, d0Var);
        } else {
            arrayList.add(d0Var);
        }
        g(d0Var);
        d0Var.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.f22917d) {
            long j10 = d1.u.f19349g;
            if (j != j10) {
                long j11 = this.f22918e;
                if (j11 == j10) {
                    this.f22918e = j;
                    return;
                }
                int i4 = i0.f23008a;
                if (d1.u.i(j11) == d1.u.i(j) && d1.u.h(j11) == d1.u.h(j) && d1.u.f(j11) == d1.u.f(j)) {
                    return;
                }
                this.f22917d = false;
                this.f22918e = j10;
            }
        }
    }

    public final void g(d0 d0Var) {
        if (!(d0Var instanceof i)) {
            if (d0Var instanceof c) {
                c cVar = (c) d0Var;
                if (cVar.f22917d && this.f22917d) {
                    f(cVar.f22918e);
                    return;
                } else {
                    this.f22917d = false;
                    this.f22918e = d1.u.f19349g;
                    return;
                }
            }
            return;
        }
        i iVar = (i) d0Var;
        d1.q qVar = iVar.f22990b;
        if (this.f22917d && qVar != null) {
            if (qVar instanceof o0) {
                f(((o0) qVar).f19337a);
            } else {
                this.f22917d = false;
                this.f22918e = d1.u.f19349g;
            }
        }
        d1.q qVar2 = iVar.f22995g;
        if (this.f22917d && qVar2 != null) {
            if (qVar2 instanceof o0) {
                f(((o0) qVar2).f19337a);
            } else {
                this.f22917d = false;
                this.f22918e = d1.u.f19349g;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VGroup: ");
        sb2.append(this.f22923k);
        ArrayList arrayList = this.f22916c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            d0 d0Var = (d0) arrayList.get(i4);
            sb2.append("\t");
            sb2.append(d0Var.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
