package hb;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f23289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f23290b;

    public m(n nVar, long j) {
        this.f23290b = nVar;
        this.f23289a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.f23289a);
        this.f23290b.f23302k.h(bundle);
        return null;
    }
}
