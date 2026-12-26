package ff;

import af.t0;
import com.unity3d.services.UnityAdsConstants;
import ea.z;
import l0.o;
import l0.p;
import lf.x;
import vf.r;
import x.d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f21779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f21780c;

    public /* synthetic */ l(int i4, kg.a aVar, kg.c cVar) {
        this.f21778a = 3;
        this.f21780c = aVar;
        this.f21779b = cVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21778a) {
            case 0:
                ((Integer) obj2).getClass();
                g.d(p.X(55), this.f21780c, this.f21779b, (o) obj);
                break;
            case 1:
                ((Integer) obj2).getClass();
                x.g0(p.X(1), this.f21780c, this.f21779b, (o) obj);
                break;
            case 2:
                o oVar = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    z.a(androidx.compose.foundation.layout.a.l(x0.a.b(androidx.compose.foundation.layout.c.d(1.0f), new d0(3, 13)), 12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), null, t0.f.b(oVar, -261190280, new t0(12, this.f21780c, this.f21779b)), oVar, 3072, 6);
                }
                return r.f34459a;
            default:
                ((Integer) obj2).getClass();
                x.E(p.X(7), this.f21780c, this.f21779b, (o) obj);
                break;
        }
        return r.f34459a;
    }

    public /* synthetic */ l(kg.a aVar, kg.c cVar) {
        this.f21778a = 2;
        this.f21780c = aVar;
        this.f21779b = cVar;
    }

    public /* synthetic */ l(kg.c cVar, kg.a aVar, int i4, int i10) {
        this.f21778a = i10;
        this.f21779b = cVar;
        this.f21780c = aVar;
    }
}
