package i3;

import android.os.CancellationSignal;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f23622b;

    public /* synthetic */ e(CancellationSignal cancellationSignal, int i4) {
        this.f23621a = i4;
        this.f23622b = cancellationSignal;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f23621a) {
            case 0:
                this.f23622b.cancel();
                break;
            default:
                this.f23622b.cancel();
                break;
        }
        return r.f34459a;
    }
}
