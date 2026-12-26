package p;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f29527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f29528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f29529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f29530e;

    public d(f fVar, int i4, Uri uri, boolean z2, Bundle bundle) {
        this.f29530e = fVar;
        this.f29526a = i4;
        this.f29527b = uri;
        this.f29528c = z2;
        this.f29529d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29530e.f29536b.g(this.f29526a, this.f29527b, this.f29528c, this.f29529d);
    }
}
