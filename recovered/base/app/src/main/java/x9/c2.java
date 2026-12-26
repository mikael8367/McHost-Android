package x9;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c2 implements Runnable {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ k2 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f35404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f35406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f35407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f35408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f35409f;

    public c2(k2 k2Var, String str, String str2, long j, long j10, Bundle bundle, boolean z2, boolean z8, boolean z10) {
        this.f35404a = str;
        this.f35405b = str2;
        this.f35406c = j;
        this.f35407d = j10;
        this.f35408e = bundle;
        this.f35409f = z2;
        this.C = z8;
        this.D = z10;
        this.E = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.E.H(this.f35404a, this.f35405b, this.f35406c, this.f35407d, this.f35408e, this.f35409f, this.C, this.D);
    }
}
