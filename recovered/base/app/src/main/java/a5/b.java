package a5;

import com.google.android.gms.internal.ads.zu;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final oc.b f182c = new oc.b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f183d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zu f185b;

    public b(String str, boolean z2) {
        ReentrantLock reentrantLock;
        zu zuVar;
        synchronized (f182c) {
            try {
                LinkedHashMap linkedHashMap = f183d;
                Object reentrantLock2 = linkedHashMap.get(str);
                if (reentrantLock2 == null) {
                    reentrantLock2 = new ReentrantLock();
                    linkedHashMap.put(str, reentrantLock2);
                }
                reentrantLock = (ReentrantLock) reentrantLock2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f184a = reentrantLock;
        if (z2) {
            zuVar = new zu();
            zuVar.f15778a = str.concat(".lck");
        } else {
            zuVar = null;
        }
        this.f185b = zuVar;
    }
}
