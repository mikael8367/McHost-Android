package h1;

import com.unity3d.services.UnityAdsConstants;
import d1.o0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f22945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f22949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f22951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f22952i;
    public final d j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22953k;

    public e(String str, float f10, float f11, float f12, float f13, long j, int i4, boolean z2, int i10) {
        str = (i10 & 1) != 0 ? "" : str;
        long j10 = (i10 & 32) != 0 ? d1.u.f19349g : j;
        int i11 = (i10 & 64) != 0 ? 5 : i4;
        this.f22944a = str;
        this.f22945b = f10;
        this.f22946c = f11;
        this.f22947d = f12;
        this.f22948e = f13;
        this.f22949f = j10;
        this.f22950g = i11;
        this.f22951h = z2;
        ArrayList arrayList = new ArrayList();
        this.f22952i = arrayList;
        d dVar = new d(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 1023);
        this.j = dVar;
        arrayList.add(dVar);
    }

    public static void a(e eVar, ArrayList arrayList, o0 o0Var) {
        eVar.c();
        ((d) l.c.d(1, eVar.f22952i)).j.add(new l0("", arrayList, 0, o0Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
    }

    public final f b() {
        c();
        while (true) {
            ArrayList arrayList = this.f22952i;
            if (arrayList.size() <= 1) {
                d dVar = this.j;
                f fVar = new f(this.f22944a, this.f22945b, this.f22946c, this.f22947d, this.f22948e, new h0(dVar.f22934a, dVar.f22935b, dVar.f22936c, dVar.f22937d, dVar.f22938e, dVar.f22939f, dVar.f22940g, dVar.f22941h, dVar.f22942i, dVar.j), this.f22949f, this.f22950g, this.f22951h);
                this.f22953k = true;
                return fVar;
            }
            c();
            d dVar2 = (d) arrayList.remove(arrayList.size() - 1);
            ((d) l.c.d(1, arrayList)).j.add(new h0(dVar2.f22934a, dVar2.f22935b, dVar2.f22936c, dVar2.f22937d, dVar2.f22938e, dVar2.f22939f, dVar2.f22940g, dVar2.f22941h, dVar2.f22942i, dVar2.j));
        }
    }

    public final void c() {
        if (this.f22953k) {
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
    }
}
