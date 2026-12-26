package be;

import com.unity3d.services.UnityAdsConstants;
import id.i;
import id.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final od.b f2286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f2287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f2288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f2289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f2290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2294i;

    public c(od.b bVar, o oVar, o oVar2, o oVar3, o oVar4) throws i {
        boolean z2 = oVar == null || oVar2 == null;
        boolean z8 = oVar3 == null || oVar4 == null;
        if (z2 && z8) {
            throw i.f23856c;
        }
        if (z2) {
            oVar = new o(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar3.f23874b);
            oVar2 = new o(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar4.f23874b);
        } else if (z8) {
            int i4 = bVar.f28606a;
            oVar3 = new o(i4 - 1, oVar.f23874b);
            oVar4 = new o(i4 - 1, oVar2.f23874b);
        }
        this.f2286a = bVar;
        this.f2287b = oVar;
        this.f2288c = oVar2;
        this.f2289d = oVar3;
        this.f2290e = oVar4;
        this.f2291f = (int) Math.min(oVar.f23873a, oVar2.f23873a);
        this.f2292g = (int) Math.max(oVar3.f23873a, oVar4.f23873a);
        this.f2293h = (int) Math.min(oVar.f23874b, oVar3.f23874b);
        this.f2294i = (int) Math.max(oVar2.f23874b, oVar4.f23874b);
    }

    public c(c cVar) {
        this.f2286a = cVar.f2286a;
        this.f2287b = cVar.f2287b;
        this.f2288c = cVar.f2288c;
        this.f2289d = cVar.f2289d;
        this.f2290e = cVar.f2290e;
        this.f2291f = cVar.f2291f;
        this.f2292g = cVar.f2292g;
        this.f2293h = cVar.f2293h;
        this.f2294i = cVar.f2294i;
    }
}
