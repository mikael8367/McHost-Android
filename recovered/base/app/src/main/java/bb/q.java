package bb;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements bc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Set f2268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Set f2269b;

    @Override // bc.b
    public final Object get() {
        if (this.f2269b == null) {
            synchronized (this) {
                try {
                    if (this.f2269b == null) {
                        this.f2269b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator it = this.f2268a.iterator();
                                while (it.hasNext()) {
                                    this.f2269b.add(((bc.b) it.next()).get());
                                }
                                this.f2268a = null;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return Collections.unmodifiableSet(this.f2269b);
    }
}
