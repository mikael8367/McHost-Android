package d0;

import android.graphics.Paint;
import android.os.Bundle;
import bf.a3;
import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f19097f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        super(1);
        this.f19092a = i4;
        this.f19093b = obj;
        this.f19094c = obj2;
        this.f19095d = obj3;
        this.f19096e = obj4;
        this.f19097f = obj5;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        List listSubList;
        int i4 = this.f19092a;
        vf.r rVar = vf.r.f34459a;
        float fFloatValue = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Object obj2 = this.f19096e;
        Object obj3 = this.f19095d;
        Object obj4 = this.f19094c;
        Object obj5 = this.f19097f;
        Object obj6 = this.f19093b;
        switch (i4) {
            case 0:
                s1.h0 h0Var = (s1.h0) obj;
                h0Var.a();
                f1.b bVar = h0Var.f31833a;
                float fM = l3.m(((Number) ((t.b) obj6).d()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                if (fM != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    long j = ((g2.u) obj3).f21873b;
                    int i10 = a2.a0.f51c;
                    int iE = ((g2.o) obj4).e((int) (j >> 32));
                    a2 a2VarD = ((z1) obj2).d();
                    c1.d dVarC = a2VarD != null ? a2VarD.f18967a.c(iE) : new c1.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    float fW = h0Var.W(l1.f19127b);
                    float f10 = fW / 2;
                    float f11 = dVarC.f2942a + f10;
                    float fD = c1.f.d(bVar.f()) - f10;
                    if (f11 > fD) {
                        f11 = fD;
                    }
                    if (f11 >= f10) {
                        f10 = f11;
                    }
                    long jA = d9.a.a(f10, dVarC.f2943b);
                    long jA2 = d9.a.a(f10, dVarC.f2945d);
                    d1.o0 o0Var = (d1.o0) obj5;
                    d1.s sVar = bVar.f21507a.f21505c;
                    d1.g gVarG = bVar.f21510d;
                    if (gVarG == null) {
                        gVarG = d1.h0.g();
                        gVarG.A(1);
                        bVar.f21510d = gVarG;
                    }
                    Paint paint = (Paint) gVarG.f19306c;
                    o0Var.a(fM, bVar.f(), gVarG);
                    if (!kotlin.jvm.internal.m.a((d1.m) gVarG.f19308e, null)) {
                        gVarG.t(null);
                    }
                    if (gVarG.f19305b != 3) {
                        gVarG.r(3);
                    }
                    if (paint.getStrokeWidth() != fW) {
                        gVarG.z(fW);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        paint.setStrokeMiter(4.0f);
                    }
                    if (gVarG.n() != 0) {
                        gVarG.x(0);
                    }
                    if (gVarG.o() != 0) {
                        gVarG.y(0);
                    }
                    if (!kotlin.jvm.internal.m.a((d1.j) gVarG.f19309f, null)) {
                        gVarG.v(null);
                    }
                    if (!paint.isFilterBitmap()) {
                        gVarG.u(1);
                    }
                    sVar.f(jA, jA2, gVarG);
                }
                return rVar;
            case 1:
                e.a aVar = (e.a) obj6;
                aVar.f20345a = ((g.i) obj4).c((String) obj3, (h.a) obj2, new e.b((l0.t0) obj5));
                return new a3(aVar, 2);
            case 2:
                q2.u uVar = (q2.u) obj6;
                uVar.J.addView(uVar, uVar.K);
                uVar.j((kg.a) obj4, (q2.y) obj3, (String) obj2, (m2.l) obj5);
                return new a3(uVar, 8);
            case 3:
                r4.k entry = (r4.k) obj;
                kotlin.jvm.internal.a0 a0Var = (kotlin.jvm.internal.a0) obj3;
                kotlin.jvm.internal.m.f(entry, "entry");
                ((kotlin.jvm.internal.x) obj6).f26132a = true;
                ArrayList arrayList = (ArrayList) obj4;
                int iIndexOf = arrayList.indexOf(entry);
                if (iIndexOf != -1) {
                    int i11 = iIndexOf + 1;
                    listSubList = arrayList.subList(a0Var.f26120a, i11);
                    a0Var.f26120a = i11;
                } else {
                    listSubList = wf.t.f35060a;
                }
                ((r4.a0) obj2).a(entry.f31339b, (Bundle) obj5, entry, listSubList);
                return rVar;
            default:
                s.l lVar = (s.l) obj;
                Map map = (Map) obj6;
                if (!((List) ((h2) obj5).getValue()).contains(lVar.a())) {
                    return new s.t(s.c0.f31695b, s.d0.f31703b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12);
                }
                Float f12 = (Float) map.get(((r4.k) lVar.a()).f31343f);
                if (f12 != null) {
                    fFloatValue = f12.floatValue();
                } else {
                    map.put(((r4.k) lVar.a()).f31343f, Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                }
                if (!kotlin.jvm.internal.m.a(((r4.k) lVar.c()).f31343f, ((r4.k) lVar.a()).f31343f)) {
                    fFloatValue = ((Boolean) ((s4.i) obj4).f31943c.getValue()).booleanValue() ? fFloatValue - 1.0f : fFloatValue + 1.0f;
                }
                map.put(((r4.k) lVar.c()).f31343f, Float.valueOf(fFloatValue));
                return new s.t((s.c0) ((kg.c) obj3).invoke(lVar), (s.d0) ((kg.c) obj2).invoke(lVar), fFloatValue, 8);
        }
    }
}
