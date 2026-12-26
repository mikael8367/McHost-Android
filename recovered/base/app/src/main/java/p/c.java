package p;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f29524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f29525d;

    public /* synthetic */ c(f fVar, String str, Bundle bundle, int i4) {
        this.f29522a = i4;
        this.f29525d = fVar;
        this.f29523b = str;
        this.f29524c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29522a) {
            case 0:
                this.f29525d.f29536b.a(this.f29524c, this.f29523b);
                break;
            default:
                this.f29525d.f29536b.f(this.f29524c, this.f29523b);
                break;
        }
    }
}
