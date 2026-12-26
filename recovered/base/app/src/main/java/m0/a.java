package m0;

import com.google.android.gms.internal.ads.lc;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0.o f28021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xc.c f28022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28023c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28027g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f28031l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final lc f28024d = new lc();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28025e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1.g f28028h = new h1.g(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28029i = -1;
    public int j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28030k = -1;

    public a(l0.o oVar, xc.c cVar) {
        this.f28021a = oVar;
        this.f28022b = cVar;
    }

    public final void a() {
        h1.g gVar = this.f28028h;
        if (gVar.f22978a.isEmpty()) {
            this.f28027g++;
        } else {
            ArrayList arrayList = gVar.f22978a;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i4;
        a aVar = this;
        int i10 = aVar.f28027g;
        int i11 = 0;
        if (i10 > 0) {
            a0 a0Var = (a0) aVar.f28022b.f35910b;
            x xVar = x.f28066c;
            int i12 = xVar.f28069b;
            a0Var.h(xVar);
            a.a.k(a0Var, 0, i10);
            int i13 = a0Var.f28038g;
            int i14 = xVar.f28068a;
            i4 = 1;
            if (i13 != a0.a(a0Var, i14) || a0Var.f28039h != a0.a(a0Var, i12)) {
                StringBuilder sb2 = new StringBuilder();
                int i15 = 0;
                while (i15 < i14) {
                    int i16 = i14;
                    if (((1 << i15) & a0Var.f28038g) != 0) {
                        if (i11 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(xVar.b(i15));
                        i11++;
                    }
                    i15++;
                    i14 = i16;
                }
                String string = sb2.toString();
                StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
                int i17 = 0;
                int i18 = 0;
                while (i18 < i12) {
                    int i19 = i12;
                    if (((1 << i18) & a0Var.f28039h) != 0) {
                        if (i11 > 0) {
                            sbP.append(", ");
                        }
                        sbP.append(xVar.c(i18));
                        i17++;
                    }
                    i18++;
                    i12 = i19;
                }
                String string2 = sbP.toString();
                kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(xVar);
                sb3.append(". Not all arguments were provided. Missing ");
                l.c.u(sb3, i11, " int arguments (", string, ") and ");
                throw new IllegalStateException(l.c.l(sb3, i17, " object arguments (", string2, ").").toString());
            }
            aVar.f28027g = 0;
        } else {
            i4 = 1;
            aVar = this;
        }
        h1.g gVar = aVar.f28028h;
        ArrayList arrayList = gVar.f22978a;
        ArrayList arrayList2 = gVar.f22978a;
        if (arrayList.isEmpty()) {
            return;
        }
        xc.c cVar = aVar.f28022b;
        int size = arrayList2.size();
        Object[] objArr = new Object[size];
        for (int i20 = 0; i20 < size; i20++) {
            objArr[i20] = arrayList2.get(i20);
        }
        cVar.getClass();
        if (size != 0) {
            a0 a0Var2 = (a0) cVar.f35910b;
            e eVar = e.f28044c;
            int i21 = eVar.f28069b;
            int i22 = eVar.f28068a;
            a0Var2.h(eVar);
            a.a.l(a0Var2, 0, objArr);
            if (a0Var2.f28038g != a0.a(a0Var2, i22) || a0Var2.f28039h != a0.a(a0Var2, i21)) {
                StringBuilder sb4 = new StringBuilder();
                int i23 = 0;
                for (int i24 = 0; i24 < i22; i24++) {
                    if (((i4 << i24) & a0Var2.f28038g) != 0) {
                        if (i23 > 0) {
                            sb4.append(", ");
                        }
                        sb4.append(eVar.b(i24));
                        i23++;
                    }
                }
                String string3 = sb4.toString();
                StringBuilder sbP2 = l.c.p(string3, "StringBuilder().apply(builderAction).toString()");
                int i25 = 0;
                int i26 = 0;
                while (i25 < i21) {
                    int i27 = i21;
                    if (((i4 << i25) & a0Var2.f28039h) != 0) {
                        if (i23 > 0) {
                            sbP2.append(", ");
                        }
                        sbP2.append(eVar.c(i25));
                        i26++;
                    }
                    i25++;
                    i21 = i27;
                }
                String string4 = sbP2.toString();
                kotlin.jvm.internal.m.e(string4, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb5 = new StringBuilder("Error while pushing ");
                sb5.append(eVar);
                sb5.append(". Not all arguments were provided. Missing ");
                l.c.u(sb5, i23, " int arguments (", string3, ") and ");
                throw new IllegalStateException(l.c.l(sb5, i26, " object arguments (", string4, ").").toString());
            }
        }
        arrayList2.clear();
    }

    public final void c() {
        int i4 = this.f28031l;
        if (i4 > 0) {
            int i10 = this.f28029i;
            if (i10 >= 0) {
                b();
                a0 a0Var = (a0) this.f28022b.f35910b;
                r rVar = r.f28060c;
                int i11 = rVar.f28069b;
                a0Var.h(rVar);
                a.a.k(a0Var, 0, i10);
                a.a.k(a0Var, 1, i4);
                int i12 = a0Var.f28038g;
                int i13 = rVar.f28068a;
                if (i12 != a0.a(a0Var, i13) || a0Var.f28039h != a0.a(a0Var, i11)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i14 = 0;
                    int i15 = 0;
                    while (i15 < i13) {
                        int i16 = i13;
                        if (((1 << i15) & a0Var.f28038g) != 0) {
                            if (i14 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(rVar.b(i15));
                            i14++;
                        }
                        i15++;
                        i13 = i16;
                    }
                    String string = sb2.toString();
                    StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
                    int i17 = 0;
                    int i18 = 0;
                    while (i18 < i11) {
                        int i19 = i11;
                        if (((1 << i18) & a0Var.f28039h) != 0) {
                            if (i14 > 0) {
                                sbP.append(", ");
                            }
                            sbP.append(rVar.c(i18));
                            i17++;
                        }
                        i18++;
                        i11 = i19;
                    }
                    String string2 = sbP.toString();
                    kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(rVar);
                    sb3.append(". Not all arguments were provided. Missing ");
                    l.c.u(sb3, i14, " int arguments (", string, ") and ");
                    throw new IllegalStateException(l.c.l(sb3, i17, " object arguments (", string2, ").").toString());
                }
                this.f28029i = -1;
            } else {
                int i20 = this.f28030k;
                int i21 = this.j;
                b();
                a0 a0Var2 = (a0) this.f28022b.f35910b;
                o oVar = o.f28057c;
                int i22 = oVar.f28069b;
                a0Var2.h(oVar);
                a.a.k(a0Var2, 1, i20);
                a.a.k(a0Var2, 0, i21);
                a.a.k(a0Var2, 2, i4);
                int i23 = a0Var2.f28038g;
                int i24 = oVar.f28068a;
                if (i23 != a0.a(a0Var2, i24) || a0Var2.f28039h != a0.a(a0Var2, i22)) {
                    int i25 = 0;
                    StringBuilder sb4 = new StringBuilder();
                    for (int i26 = 0; i26 < i24; i26++) {
                        if (((1 << i26) & a0Var2.f28038g) != 0) {
                            if (i25 > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(oVar.b(i26));
                            i25++;
                        }
                    }
                    String string3 = sb4.toString();
                    StringBuilder sbP2 = l.c.p(string3, "StringBuilder().apply(builderAction).toString()");
                    int i27 = 0;
                    int i28 = 0;
                    while (i27 < i22) {
                        int i29 = i22;
                        if (((1 << i27) & a0Var2.f28039h) != 0) {
                            if (i25 > 0) {
                                sbP2.append(", ");
                            }
                            sbP2.append(oVar.c(i27));
                            i28++;
                        }
                        i27++;
                        i22 = i29;
                    }
                    String string4 = sbP2.toString();
                    kotlin.jvm.internal.m.e(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(oVar);
                    sb5.append(". Not all arguments were provided. Missing ");
                    l.c.u(sb5, i25, " int arguments (", string3, ") and ");
                    throw new IllegalStateException(l.c.l(sb5, i28, " object arguments (", string4, ").").toString());
                }
                this.j = -1;
                this.f28030k = -1;
            }
            this.f28031l = 0;
        }
    }

    public final void d(boolean z2) {
        l0.o oVar = this.f28021a;
        int i4 = z2 ? oVar.F.f26419i : oVar.F.f26417g;
        int i10 = i4 - this.f28026f;
        if (i10 < 0) {
            l0.p.z("Tried to seek backward");
            throw null;
        }
        if (i10 > 0) {
            a0 a0Var = (a0) this.f28022b.f35910b;
            c cVar = c.f28042c;
            int i11 = cVar.f28069b;
            a0Var.h(cVar);
            a.a.k(a0Var, 0, i10);
            int i12 = a0Var.f28038g;
            int i13 = cVar.f28068a;
            if (i12 == a0.a(a0Var, i13) && a0Var.f28039h == a0.a(a0Var, i11)) {
                this.f28026f = i4;
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i14 = 0;
            for (int i15 = 0; i15 < i13; i15++) {
                if (((1 << i15) & a0Var.f28038g) != 0) {
                    if (i14 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(cVar.b(i15));
                    i14++;
                }
            }
            String string = sb2.toString();
            StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
            int i16 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                if (((1 << i17) & a0Var.f28039h) != 0) {
                    if (i14 > 0) {
                        sbP.append(", ");
                    }
                    sbP.append(cVar.c(i17));
                    i16++;
                }
            }
            String string2 = sbP.toString();
            kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(cVar);
            sb3.append(". Not all arguments were provided. Missing ");
            l.c.u(sb3, i14, " int arguments (", string, ") and ");
            throw new IllegalStateException(l.c.l(sb3, i16, " object arguments (", string2, ").").toString());
        }
    }

    public final void e(int i4, int i10) {
        if (i10 > 0) {
            if (i4 < 0) {
                l0.p.z(("Invalid remove index " + i4).toString());
                throw null;
            }
            if (this.f28029i == i4) {
                this.f28031l += i10;
                return;
            }
            c();
            this.f28029i = i4;
            this.f28031l = i10;
        }
    }
}
