package h8;

import android.util.Pair;
import com.google.android.gms.internal.ads.hn;
import com.google.android.gms.internal.ads.xe0;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.services.UnityAdsConstants;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends k8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f23198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xe0 f23199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f23203f;

    public r(q qVar, boolean z2, int i4, Boolean bool, xe0 xe0Var) {
        this.f23198a = qVar;
        this.f23200c = z2;
        this.f23201d = i4;
        this.f23203f = bool;
        this.f23199b = xe0Var;
        u7.k.C.f33316k.getClass();
        this.f23202e = System.currentTimeMillis();
    }

    @Override // k8.a
    public final void a(String str) {
        Pair pair = new Pair("sgf_reason", str);
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", "BANNER");
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        u7.k kVar = u7.k.C;
        kVar.f33316k.getClass();
        Pair pair6 = new Pair("lat_ms", Long.toString(System.currentTimeMillis() - this.f23202e));
        int i4 = this.f23201d;
        Pair pair7 = new Pair("sgpc_rn", Integer.toString(i4));
        Pair pair8 = new Pair("sgpc_lsu", String.valueOf(this.f23203f));
        boolean z2 = this.f23200c;
        e0.u(this.f23199b, "sgpcf", pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("tpc", true != z2 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION));
        kVar.f33316k.getClass();
        this.f23198a.b(z2, new s(null, str, ((Long) hn.f8706h.o()).longValue() + System.currentTimeMillis(), i4));
    }

    @Override // k8.a
    public final void b(r8.i iVar) {
        Pair pair = new Pair("se", "query_g");
        Pair pair2 = new Pair("ad_format", "BANNER");
        Pair pair3 = new Pair("rtype", Integer.toString(6));
        Pair pair4 = new Pair("scar", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        u7.k kVar = u7.k.C;
        kVar.f33316k.getClass();
        Pair pair5 = new Pair("lat_ms", Long.toString(System.currentTimeMillis() - this.f23202e));
        int i4 = this.f23201d;
        Pair pair6 = new Pair("sgpc_rn", Integer.toString(i4));
        Pair pair7 = new Pair("sgpc_lsu", String.valueOf(this.f23203f));
        boolean z2 = this.f23200c;
        e0.u(this.f23199b, "sgpcs", pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("tpc", true != z2 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION));
        kVar.f33316k.getClass();
        this.f23198a.b(z2, new s(iVar, "", ((Long) hn.f8706h.o()).longValue() + System.currentTimeMillis(), i4));
    }
}
