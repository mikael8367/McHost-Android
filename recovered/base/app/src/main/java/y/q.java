package y;

import java.util.List;
import java.util.Map;
import q1.i0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f36316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f36319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f36320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f36321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f36322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f36323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f36324i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f36325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i0 f36326l;

    public q(r rVar, int i4, boolean z2, float f10, i0 i0Var, float f11, boolean z8, List list, int i10, int i11, int i12, int i13) {
        this.f36316a = rVar;
        this.f36317b = i4;
        this.f36318c = z2;
        this.f36319d = f10;
        this.f36320e = f11;
        this.f36321f = z8;
        this.f36322g = list;
        this.f36323h = i10;
        this.f36324i = i11;
        this.j = i12;
        this.f36325k = i13;
        this.f36326l = i0Var;
    }

    @Override // q1.i0
    public final Map a() {
        return this.f36326l.a();
    }

    @Override // q1.i0
    public final void b() {
        this.f36326l.b();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    public final boolean c(int i4, boolean z2) {
        r rVar;
        if (!this.f36321f) {
            ?? r7 = this.f36322g;
            if (!r7.isEmpty() && (rVar = this.f36316a) != null) {
                int i10 = rVar.f36340o;
                int i11 = this.f36317b - i4;
                if (i11 >= 0 && i11 < i10) {
                    r rVar2 = (r) wf.m.k0(r7);
                    r rVar3 = (r) wf.m.t0(r7);
                    if (!rVar2.f36342q && !rVar3.f36342q) {
                        int i12 = this.f36324i;
                        int i13 = this.f36323h;
                        if (i4 >= 0 ? Math.min(i13 - rVar2.f36338m, i12 - rVar3.f36338m) > i4 : Math.min((rVar2.f36338m + rVar2.f36340o) - i13, (rVar3.f36338m + rVar3.f36340o) - i12) > (-i4)) {
                            this.f36317b -= i4;
                            int size = r7.size();
                            for (int i14 = 0; i14 < size; i14++) {
                                r rVar4 = (r) r7.get(i14);
                                int[] iArr = rVar4.f36344s;
                                boolean z8 = rVar4.f36329c;
                                if (!rVar4.f36342q) {
                                    rVar4.f36338m += i4;
                                    int length = iArr.length;
                                    for (int i15 = 0; i15 < length; i15++) {
                                        if ((z8 && i15 % 2 == 1) || (!z8 && i15 % 2 == 0)) {
                                            iArr[i15] = iArr[i15] + i4;
                                        }
                                    }
                                    if (z2) {
                                        int size2 = rVar4.f36328b.size();
                                        for (int i16 = 0; i16 < size2; i16++) {
                                        }
                                    }
                                }
                            }
                            this.f36319d = i4;
                            if (!this.f36318c && i4 > 0) {
                                this.f36318c = true;
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // q1.i0
    public final int getHeight() {
        return this.f36326l.getHeight();
    }

    @Override // q1.i0
    public final int getWidth() {
        return this.f36326l.getWidth();
    }
}
