package y6;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f36520a = new c(0);

    @Override // kg.a
    public final Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
