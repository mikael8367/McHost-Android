package h1;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import cf.e1;
import com.unity3d.services.UnityAdsConstants;
import l0.a1;
import l0.o0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f22967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f22970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.n f22971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a1 f22972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d1.m f22973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a1 f22974i;
    public long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f22975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f22976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f22977m;

    public f0(c cVar) {
        this.f22967b = cVar;
        cVar.f22922i = new e0(this, 0);
        this.f22968c = "";
        this.f22969d = true;
        this.f22970e = new a();
        this.f22971f = h.f22982c;
        o0 o0Var = o0.f26392e;
        this.f22972g = l0.p.M(null, o0Var);
        this.f22974i = l0.p.M(new c1.f(c1.f.f2954b), o0Var);
        this.j = c1.f.f2955c;
        this.f22975k = 1.0f;
        this.f22976l = 1.0f;
        this.f22977m = new e0(this, 1);
    }

    @Override // h1.d0
    public final void a(f1.d dVar) {
        e(dVar, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0101  */
    public final void e(f1.d dVar, float f10, d1.m mVar) {
        int i4;
        d1.m mVar2;
        d1.f fVarF;
        char c10;
        long j;
        long j10;
        ColorFilter porterDuffColorFilter;
        int i10;
        int i11;
        d1.m mVar3 = mVar;
        c cVar = this.f22967b;
        boolean z2 = cVar.f22917d;
        a1 a1Var = this.f22972g;
        if (!z2 || cVar.f22918e == d1.u.f19349g) {
            i4 = 0;
        } else {
            d1.m mVar4 = (d1.m) a1Var.getValue();
            int i12 = i0.f23008a;
            if (mVar4 == null ? mVar4 != null : !((i11 = mVar4.f19335c) == 5 || i11 == 3)) {
                i4 = 0;
            } else if (mVar3 == null ? mVar3 != null : !((i10 = mVar3.f19335c) == 5 || i10 == 3)) {
                i4 = 0;
            } else {
                i4 = 1;
            }
        }
        boolean z8 = this.f22969d;
        a aVar = this.f22970e;
        if (z8 || !c1.f.a(this.j, dVar.f())) {
            if (i4 == 1) {
                j10 = cVar.f22918e;
                if (Build.VERSION.SDK_INT >= 29) {
                    porterDuffColorFilter = d1.o.f19336a.a(j10, 5);
                } else {
                    porterDuffColorFilter = new PorterDuffColorFilter(d1.h0.u(j10), d1.h0.w(5));
                }
                mVar2 = new d1.m(j10, 5, porterDuffColorFilter);
            } else {
                mVar2 = null;
            }
            this.f22973h = mVar2;
            float fD = c1.f.d(dVar.f());
            a1 a1Var2 = this.f22974i;
            this.f22975k = fD / c1.f.d(((c1.f) a1Var2.getValue()).f2957a);
            this.f22976l = c1.f.b(dVar.f()) / c1.f.b(((c1.f) a1Var2.getValue()).f2957a);
            long jA = e1.a((int) Math.ceil(c1.f.d(dVar.f())), (int) Math.ceil(c1.f.b(dVar.f())));
            m2.l layoutDirection = dVar.getLayoutDirection();
            fVarF = aVar.f22906a;
            d1.d dVarA = aVar.f22907b;
            if (fVarF != null || dVarA == null) {
                c10 = ' ';
                j = 4294967295L;
            } else {
                int i13 = (int) (jA >> 32);
                Bitmap bitmap = fVarF.f19301a;
                c10 = ' ';
                j = 4294967295L;
                if (i13 > bitmap.getWidth() || ((int) (jA & 4294967295L)) > bitmap.getHeight() || aVar.f22909d != i4) {
                }
                aVar.f22908c = jA;
                f1.b bVar = aVar.f22910e;
                long jK = e1.K(jA);
                f1.a aVar2 = bVar.f21507a;
                m2.b bVar2 = aVar2.f21503a;
                m2.l lVar = aVar2.f21504b;
                d1.s sVar = aVar2.f21505c;
                long j11 = aVar2.f21506d;
                aVar2.f21503a = dVar;
                aVar2.f21504b = layoutDirection;
                aVar2.f21505c = dVarA;
                aVar2.f21506d = jK;
                dVarA.g();
                f1.d.s(bVar, d1.u.f19344b, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 62);
                this.f22977m.invoke(bVar);
                dVarA.q();
                f1.a aVar3 = bVar.f21507a;
                aVar3.f21503a = bVar2;
                aVar3.f21504b = lVar;
                aVar3.f21505c = sVar;
                aVar3.f21506d = j11;
                fVarF.f19301a.prepareToDraw();
                this.f22969d = false;
                this.j = dVar.f();
            }
            fVarF = d1.h0.f((int) (jA >> c10), (int) (jA & j), i4);
            dVarA = d1.h0.a(fVarF);
            aVar.f22906a = fVarF;
            aVar.f22907b = dVarA;
            aVar.f22909d = i4;
            aVar.f22908c = jA;
            f1.b bVar3 = aVar.f22910e;
            long jK2 = e1.K(jA);
            f1.a aVar4 = bVar3.f21507a;
            m2.b bVar4 = aVar4.f21503a;
            m2.l lVar2 = aVar4.f21504b;
            d1.s sVar2 = aVar4.f21505c;
            long j12 = aVar4.f21506d;
            aVar4.f21503a = dVar;
            aVar4.f21504b = layoutDirection;
            aVar4.f21505c = dVarA;
            aVar4.f21506d = jK2;
            dVarA.g();
            f1.d.s(bVar3, d1.u.f19344b, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 62);
            this.f22977m.invoke(bVar3);
            dVarA.q();
            f1.a aVar5 = bVar3.f21507a;
            aVar5.f21503a = bVar4;
            aVar5.f21504b = lVar2;
            aVar5.f21505c = sVar2;
            aVar5.f21506d = j12;
            fVarF.f19301a.prepareToDraw();
            this.f22969d = false;
            this.j = dVar.f();
        } else {
            d1.f fVar = aVar.f22906a;
            if (i4 != (fVar != null ? fVar.a() : 0)) {
                if (i4 == 1) {
                    j10 = cVar.f22918e;
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = d1.o.f19336a.a(j10, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(d1.h0.u(j10), d1.h0.w(5));
                    }
                    mVar2 = new d1.m(j10, 5, porterDuffColorFilter);
                } else {
                    mVar2 = null;
                }
                this.f22973h = mVar2;
                float fD2 = c1.f.d(dVar.f());
                a1 a1Var3 = this.f22974i;
                this.f22975k = fD2 / c1.f.d(((c1.f) a1Var3.getValue()).f2957a);
                this.f22976l = c1.f.b(dVar.f()) / c1.f.b(((c1.f) a1Var3.getValue()).f2957a);
                long jA2 = e1.a((int) Math.ceil(c1.f.d(dVar.f())), (int) Math.ceil(c1.f.b(dVar.f())));
                m2.l layoutDirection2 = dVar.getLayoutDirection();
                fVarF = aVar.f22906a;
                d1.d dVarA2 = aVar.f22907b;
                if (fVarF != null) {
                    c10 = ' ';
                    j = 4294967295L;
                    fVarF = d1.h0.f((int) (jA2 >> c10), (int) (jA2 & j), i4);
                    dVarA2 = d1.h0.a(fVarF);
                    aVar.f22906a = fVarF;
                    aVar.f22907b = dVarA2;
                    aVar.f22909d = i4;
                } else {
                    c10 = ' ';
                    j = 4294967295L;
                    fVarF = d1.h0.f((int) (jA2 >> c10), (int) (jA2 & j), i4);
                    dVarA2 = d1.h0.a(fVarF);
                    aVar.f22906a = fVarF;
                    aVar.f22907b = dVarA2;
                    aVar.f22909d = i4;
                }
                aVar.f22908c = jA2;
                f1.b bVar5 = aVar.f22910e;
                long jK3 = e1.K(jA2);
                f1.a aVar6 = bVar5.f21507a;
                m2.b bVar6 = aVar6.f21503a;
                m2.l lVar3 = aVar6.f21504b;
                d1.s sVar3 = aVar6.f21505c;
                long j13 = aVar6.f21506d;
                aVar6.f21503a = dVar;
                aVar6.f21504b = layoutDirection2;
                aVar6.f21505c = dVarA2;
                aVar6.f21506d = jK3;
                dVarA2.g();
                f1.d.s(bVar5, d1.u.f19344b, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 62);
                this.f22977m.invoke(bVar5);
                dVarA2.q();
                f1.a aVar7 = bVar5.f21507a;
                aVar7.f21503a = bVar6;
                aVar7.f21504b = lVar3;
                aVar7.f21505c = sVar3;
                aVar7.f21506d = j13;
                fVarF.f19301a.prepareToDraw();
                this.f22969d = false;
                this.j = dVar.f();
            }
        }
        if (mVar3 == null) {
            mVar3 = ((d1.m) a1Var.getValue()) != null ? (d1.m) a1Var.getValue() : this.f22973h;
        }
        d1.m mVar5 = mVar3;
        d1.f fVar2 = aVar.f22906a;
        if (fVar2 == null) {
            throw new IllegalStateException("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        f1.d.I(dVar, fVar2, 0L, aVar.f22908c, 0L, 0L, f10, mVar5, 0, 858);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Params: \tname: ");
        sb2.append(this.f22968c);
        sb2.append("\n\tviewportWidth: ");
        a1 a1Var = this.f22974i;
        sb2.append(c1.f.d(((c1.f) a1Var.getValue()).f2957a));
        sb2.append("\n\tviewportHeight: ");
        sb2.append(c1.f.b(((c1.f) a1Var.getValue()).f2957a));
        sb2.append("\n");
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
