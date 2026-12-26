package qf;

import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30675c;

    public /* synthetic */ h(int i4, Object obj, Object obj2) {
        this.f30673a = i4;
        this.f30674b = obj;
        this.f30675c = obj2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f30673a) {
            case 0:
                ((ConnectivityManager) this.f30674b).unregisterNetworkCallback((i) this.f30675c);
                return vf.r.f34459a;
            case 1:
                ((ConnectivityManager) this.f30674b).unregisterNetworkCallback((i) this.f30675c);
                return vf.r.f34459a;
            case 2:
                return ((sg.i) this.f30674b).b((CharSequence) this.f30675c);
            default:
                ug.e0.D((zg.d) this.f30674b, null, null, new ze.g0((ze.u) this.f30675c, null, 2), 3);
                return vf.r.f34459a;
        }
    }
}
