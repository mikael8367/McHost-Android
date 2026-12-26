package i0;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;
import l0.a1;
import l0.o0;
import ug.e0;
import ug.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c1.c f23558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f23561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Float f23562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c1.c f23563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t.b f23564g = t.c.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t.b f23565h = t.c.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t.b f23566i = t.c.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    public final t j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a1 f23567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a1 f23568l;

    public i(c1.c cVar, float f10, boolean z2) {
        this.f23558a = cVar;
        this.f23559b = f10;
        this.f23560c = z2;
        t tVar = new t(true);
        tVar.D(null);
        this.j = tVar;
        Boolean bool = Boolean.FALSE;
        o0 o0Var = o0.f26392e;
        this.f23567k = l0.p.M(bool, o0Var);
        this.f23568l = l0.p.M(bool, o0Var);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(cg.c cVar) {
        f fVar;
        i iVar;
        Object objM;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i4 = fVar.f23551d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fVar.f23551d = i4 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object obj = fVar.f23549b;
        bg.a aVar = bg.a.f2840a;
        int i10 = fVar.f23551d;
        vf.r rVar = vf.r.f34459a;
        ag.c cVar2 = null;
        if (i10 == 0) {
            n5.y(obj);
            fVar.f23548a = this;
            fVar.f23551d = 1;
            Object objM2 = e0.m(new h(this, cVar2, 0), fVar);
            if (objM2 != aVar) {
                objM2 = rVar;
            }
            if (objM2 != aVar) {
                iVar = this;
            }
            return aVar;
        }
        if (i10 == 1) {
            iVar = fVar.f23548a;
            n5.y(obj);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return rVar;
            }
            iVar = fVar.f23548a;
            n5.y(obj);
        }
        fVar.f23548a = null;
        fVar.f23551d = 3;
        iVar.getClass();
        objM = e0.m(new h(iVar, cVar2, 1), fVar);
        if (objM != aVar) {
            objM = rVar;
        }
        if (objM != aVar) {
            return aVar;
        }
        return rVar;
        iVar.f23567k.setValue(Boolean.TRUE);
        t tVar = iVar.j;
        fVar.f23548a = iVar;
        fVar.f23551d = 2;
        if (tVar.m(fVar) != aVar) {
            fVar.f23548a = null;
            fVar.f23551d = 3;
            iVar.getClass();
            objM = e0.m(new h(iVar, cVar2, 1), fVar);
            if (objM != aVar) {
                objM = rVar;
            }
            if (objM != aVar) {
                return rVar;
            }
        }
        return aVar;
    }
}
