package m;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f27977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f27978d;

    public /* synthetic */ u(Object obj, int i4, int i10, Object obj2) {
        this.f27975a = i10;
        this.f27977c = obj;
        this.f27978d = obj2;
        this.f27976b = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27975a) {
            case 0:
                ((TextView) this.f27977c).setTypeface((Typeface) this.f27978d, this.f27976b);
                break;
            case 1:
                ((p.f) this.f27978d).f29536b.e(this.f27976b, (Bundle) this.f27977c);
                break;
            default:
                ((u5.h) this.f27977c).a((Intent) this.f27978d, this.f27976b);
                break;
        }
    }

    public u(int i4, Bundle bundle, p.f fVar) {
        this.f27975a = 1;
        this.f27978d = fVar;
        this.f27976b = i4;
        this.f27977c = bundle;
    }
}
