package g2;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import cf.e1;
import cf.l3;
import cf.rc;
import com.unity3d.services.UnityAdsConstants;
import d1.h0;
import t1.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1.s f21833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k9.e f21834b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f21841i;
    public u j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a2.y f21842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o f21843l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c1.d f21845n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c1.d f21846o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21835c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public kotlin.jvm.internal.n f21844m = e.f21828c;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f21847p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f21848q = d1.c0.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Matrix f21849r = new Matrix();

    public f(t1.s sVar, k9.e eVar) {
        this.f21833a = sVar;
        this.f21834b = eVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r3v3, types: [kg.c, kotlin.jvm.internal.n] */
    public final void a() {
        k9.e eVar = this.f21834b;
        ?? r7 = eVar.f25507c;
        InputMethodManager inputMethodManager = (InputMethodManager) r7.getValue();
        View view = (View) eVar.f25506b;
        if (inputMethodManager.isActive(view)) {
            ?? r10 = this.f21844m;
            float[] fArr = this.f21848q;
            r10.invoke(new d1.c0(fArr));
            t1.s sVar = this.f21833a;
            sVar.v();
            d1.c0.e(fArr, sVar.f32688i0);
            float fD = c1.c.d(sVar.f32692m0);
            float fE = c1.c.e(sVar.f32692m0);
            float[] fArr2 = sVar.h0;
            d1.c0.d(fArr2);
            d1.c0.f(fArr2, fD, fE);
            f0.x(fArr, fArr2);
            Matrix matrix = this.f21849r;
            h0.r(matrix, fArr);
            u uVar = this.j;
            kotlin.jvm.internal.m.c(uVar);
            long j = uVar.f21873b;
            o oVar = this.f21843l;
            kotlin.jvm.internal.m.c(oVar);
            a2.y yVar = this.f21842k;
            kotlin.jvm.internal.m.c(yVar);
            c1.d dVar = this.f21845n;
            kotlin.jvm.internal.m.c(dVar);
            c1.d dVar2 = this.f21846o;
            kotlin.jvm.internal.m.c(dVar2);
            boolean z2 = this.f21838f;
            boolean z8 = this.f21839g;
            boolean z10 = this.f21840h;
            boolean z11 = this.f21841i;
            CursorAnchorInfo.Builder builder = this.f21847p;
            builder.reset();
            builder.setMatrix(matrix);
            a2.a0 a0Var = uVar.f21874c;
            int iE = a2.a0.e(j);
            builder.setSelectionRange(iE, a2.a0.d(j));
            l2.h hVar = l2.h.f26513b;
            if (z2 && iE >= 0) {
                int iE2 = oVar.e(iE);
                c1.d dVarC = yVar.c(iE2);
                float fM = l3.m(dVarC.f2942a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (yVar.f157c >> 32));
                boolean zG = rc.g(dVar, fM, dVarC.f2943b);
                boolean zG2 = rc.g(dVar, fM, dVarC.f2945d);
                boolean z12 = yVar.a(iE2) == hVar;
                int i4 = (zG || zG2) ? 1 : 0;
                if (!zG || !zG2) {
                    i4 |= 2;
                }
                if (z12) {
                    i4 |= 4;
                }
                float f10 = dVarC.f2943b;
                float f11 = dVarC.f2945d;
                builder.setInsertionMarkerLocation(fM, f10, f11, f11, i4);
            }
            if (z8) {
                int iE3 = a0Var != null ? a2.a0.e(a0Var.f52a) : -1;
                int iD = a0Var != null ? a2.a0.d(a0Var.f52a) : -1;
                if (iE3 >= 0 && iE3 < iD) {
                    builder.setComposingText(iE3, uVar.f21872a.f79a.subSequence(iE3, iD));
                    int iE4 = oVar.e(iE3);
                    int iE5 = oVar.e(iD);
                    float[] fArr3 = new float[(iE5 - iE4) * 4];
                    a2.l lVar = yVar.f156b;
                    long jB = e1.b(iE4, iE5);
                    lVar.c(a2.a0.e(jB));
                    lVar.d(a2.a0.d(jB));
                    kotlin.jvm.internal.a0 a0Var2 = new kotlin.jvm.internal.a0();
                    a0Var2.f26120a = 0;
                    cf.v.x(lVar.f97h, jB, new a2.k(jB, fArr3, a0Var2, new kotlin.jvm.internal.z()));
                    int i10 = iE3;
                    while (i10 < iD) {
                        int iE6 = oVar.e(i10);
                        int i11 = (iE6 - iE4) * 4;
                        float f12 = fArr3[i11];
                        int i12 = iD;
                        float f13 = fArr3[i11 + 1];
                        float f14 = fArr3[i11 + 2];
                        int i13 = i10;
                        float f15 = fArr3[i11 + 3];
                        o oVar2 = oVar;
                        int i14 = (dVar.f2944c <= f12 || f14 <= dVar.f2942a || dVar.f2945d <= f13 || f15 <= dVar.f2943b) ? 0 : 1;
                        if (!rc.g(dVar, f12, f13) || !rc.g(dVar, f14, f15)) {
                            i14 |= 2;
                        }
                        if (yVar.a(iE6) == hVar) {
                            i14 |= 4;
                        }
                        builder.addCharacterBounds(i13, f12, f13, f14, f15, i14);
                        i10 = i13 + 1;
                        iD = i12;
                        oVar = oVar2;
                    }
                }
            }
            int i15 = Build.VERSION.SDK_INT;
            if (i15 >= 33 && z10) {
                c.a(builder, dVar2);
            }
            if (i15 >= 34 && z11) {
                d.a(builder, yVar, dVar);
            }
            ((InputMethodManager) r7.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.f21837e = false;
        }
    }
}
