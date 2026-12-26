package ec;

import cc.j;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f20859d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f20860e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f20861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f20862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20863c;

    public d() {
        if (zb.d.f37143c == null) {
            Pattern pattern = j.f3148c;
            zb.d.f37143c = new zb.d(19);
        }
        zb.d dVar = zb.d.f37143c;
        if (j.f3149d == null) {
            j.f3149d = new j(dVar);
        }
        this.f20861a = j.f3149d;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    public final synchronized boolean a() {
        boolean z2;
        if (this.f20863c != 0) {
            this.f20861a.f3150a.getClass();
            if (System.currentTimeMillis() > this.f20862b) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        return z2;
    }

    public final synchronized void b(int i4) {
        long jMin;
        if ((i4 >= 200 && i4 < 300) || i4 == 401 || i4 == 404) {
            synchronized (this) {
                this.f20863c = 0;
            }
            return;
        }
        this.f20863c++;
        synchronized (this) {
            try {
                if (i4 == 429 || (i4 >= 500 && i4 < 600)) {
                    double dPow = Math.pow(2.0d, this.f20863c);
                    this.f20861a.getClass();
                    jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f20860e);
                } else {
                    jMin = f20859d;
                }
                this.f20861a.f3150a.getClass();
                this.f20862b = System.currentTimeMillis() + jMin;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return;
        throw th;
    }
}
