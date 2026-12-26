package p;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f29533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f29534d;

    public e(f fVar, int i4, int i10, Bundle bundle) {
        this.f29534d = fVar;
        this.f29531a = i4;
        this.f29532b = i10;
        this.f29533c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29534d.f29536b.c(this.f29531a, this.f29532b, this.f29533c);
    }
}
