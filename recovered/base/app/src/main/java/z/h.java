package z;

import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;
import v.y0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ float D;
    public final /* synthetic */ kotlin.jvm.internal.a0 E;
    public final /* synthetic */ int F;
    public final /* synthetic */ kotlin.jvm.internal.c0 G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oj.a f36826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f36828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.z f36829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f36830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f36831f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(oj.a aVar, int i4, float f10, kotlin.jvm.internal.z zVar, y0 y0Var, kotlin.jvm.internal.x xVar, boolean z2, float f11, kotlin.jvm.internal.a0 a0Var, int i10, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f36826a = aVar;
        this.f36827b = i4;
        this.f36828c = f10;
        this.f36829d = zVar;
        this.f36830e = y0Var;
        this.f36831f = xVar;
        this.C = z2;
        this.D = f11;
        this.E = a0Var;
        this.F = i10;
        this.G = c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x0132  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e A[PHI: r3
      0x002e: PHI (r3v23 float) = (r3v10 float), (r3v27 float) binds: [B:11:0x003e, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object, java.util.List] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        androidx.compose.ui.node.a aVar;
        float fFloatValue;
        e eVar = e.f36816b;
        t.g gVar = (t.g) obj;
        oj.a aVar2 = this.f36826a;
        int i4 = this.f36827b;
        boolean zA = j.a(aVar2, i4);
        kotlin.jvm.internal.x xVar = this.f36831f;
        int i10 = this.F;
        boolean z2 = this.C;
        if (!zA) {
            float f10 = this.f36828c;
            if (f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                fFloatValue = ((Number) gVar.f32378e.getValue()).floatValue();
                if (fFloatValue <= f10) {
                    f10 = fFloatValue;
                }
            } else {
                fFloatValue = ((Number) gVar.f32378e.getValue()).floatValue();
                if (fFloatValue >= f10) {
                    f10 = fFloatValue;
                }
            }
            kotlin.jvm.internal.z zVar = this.f36829d;
            float f11 = f10 - zVar.f26134a;
            float fA = this.f36830e.a(f11);
            if (j.a(aVar2, i4) || i.j(z2, aVar2, i4, i10)) {
                if (i.j(z2, aVar2, i4, i10)) {
                    y.v vVar = (y.v) aVar2.f28842b;
                    com.google.android.gms.common.api.internal.j jVar = vVar.f36355c;
                    jVar.g(i4, i10);
                    jVar.f6010d = null;
                    nb.c cVar = vVar.f36368q;
                    ((LinkedHashMap) cVar.f28444a).clear();
                    cVar.f28445b = eVar;
                    aVar = vVar.f36365n;
                    if (aVar != null) {
                        aVar.j();
                    }
                    xVar.f26132a = false;
                    gVar.a();
                } else if (j.a(aVar2, i4)) {
                    throw new g(aVar2.f(i4), (t.i) this.G.f26126a);
                }
            } else if (f11 == fA) {
                zVar.f26134a += f11;
                float f12 = this.D;
                if (z2) {
                    if (((Number) gVar.f32378e.getValue()).floatValue() > f12) {
                        gVar.a();
                    }
                } else if (((Number) gVar.f32378e.getValue()).floatValue() < (-f12)) {
                    gVar.a();
                }
                kotlin.jvm.internal.a0 a0Var = this.E;
                if (z2) {
                    if (a0Var.f26120a >= 2) {
                        y.v vVar2 = (y.v) aVar2.f28842b;
                        y.r rVar = (y.r) wf.m.u0(vVar2.j().f36322g);
                        if (i4 - (rVar != null ? rVar.f36327a : 0) > 100) {
                            com.google.android.gms.common.api.internal.j jVar2 = vVar2.f36355c;
                            jVar2.g(i4 - 100, 0);
                            jVar2.f6010d = null;
                            nb.c cVar2 = vVar2.f36368q;
                            ((LinkedHashMap) cVar2.f28444a).clear();
                            cVar2.f28445b = eVar;
                            androidx.compose.ui.node.a aVar3 = vVar2.f36365n;
                            if (aVar3 != null) {
                                aVar3.j();
                            }
                        }
                    }
                } else if (a0Var.f26120a >= 2) {
                    y.v vVar3 = (y.v) aVar2.f28842b;
                    if (vVar3.h() - i4 > 100) {
                        com.google.android.gms.common.api.internal.j jVar3 = vVar3.f36355c;
                        jVar3.g(i4 + 100, 0);
                        jVar3.f6010d = null;
                        nb.c cVar3 = vVar3.f36368q;
                        ((LinkedHashMap) cVar3.f28444a).clear();
                        cVar3.f28445b = eVar;
                        androidx.compose.ui.node.a aVar4 = vVar3.f36365n;
                        if (aVar4 != null) {
                            aVar4.j();
                        }
                    }
                }
                if (i.j(z2, aVar2, i4, i10)) {
                    y.v vVar4 = (y.v) aVar2.f28842b;
                    com.google.android.gms.common.api.internal.j jVar4 = vVar4.f36355c;
                    jVar4.g(i4, i10);
                    jVar4.f6010d = null;
                    nb.c cVar4 = vVar4.f36368q;
                    ((LinkedHashMap) cVar4.f28444a).clear();
                    cVar4.f28445b = eVar;
                    aVar = vVar4.f36365n;
                    if (aVar != null) {
                        aVar.j();
                    }
                    xVar.f26132a = false;
                    gVar.a();
                } else if (j.a(aVar2, i4)) {
                    throw new g(aVar2.f(i4), (t.i) this.G.f26126a);
                }
            } else {
                gVar.a();
                xVar.f26132a = false;
            }
        } else if (i.j(z2, aVar2, i4, i10)) {
            y.v vVar5 = (y.v) aVar2.f28842b;
            com.google.android.gms.common.api.internal.j jVar5 = vVar5.f36355c;
            jVar5.g(i4, i10);
            jVar5.f6010d = null;
            nb.c cVar5 = vVar5.f36368q;
            ((LinkedHashMap) cVar5.f28444a).clear();
            cVar5.f28445b = eVar;
            aVar = vVar5.f36365n;
            if (aVar != null) {
                aVar.j();
            }
            xVar.f26132a = false;
            gVar.a();
        } else if (j.a(aVar2, i4)) {
            throw new g(aVar2.f(i4), (t.i) this.G.f26126a);
        }
        return vf.r.f34459a;
    }
}
