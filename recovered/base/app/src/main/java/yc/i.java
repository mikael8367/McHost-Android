package yc;

import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements com.google.android.gms.common.api.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f36569a = new AtomicReference();

    @Override // com.google.android.gms.common.api.internal.b
    public final void a(boolean z2) {
        Random random = j.j;
        synchronized (j.class) {
            Iterator it = j.f36570k.values().iterator();
            while (it.hasNext()) {
                ((b) it.next()).c(z2);
            }
        }
    }
}
