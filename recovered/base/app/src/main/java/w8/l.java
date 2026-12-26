package w8;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements d, b, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static l f34808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f34809c = new m(0, 0, 0, false, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34810a;

    public /* synthetic */ l(Object obj) {
        this.f34810a = obj;
    }

    public static synchronized l b() {
        try {
            if (f34808b == null) {
                f34808b = new l();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f34808b;
    }

    @Override // w8.c
    public void M(v8.b bVar) {
        ((com.google.android.gms.common.api.k) this.f34810a).M(bVar);
    }

    @Override // w8.d
    public void a(v8.b bVar) {
        e eVar = (e) this.f34810a;
        if (bVar.f34195b == 0) {
            eVar.k(null, eVar.l());
            return;
        }
        c cVar = eVar.f34758p;
        if (cVar != null) {
            cVar.M(bVar);
        }
    }

    @Override // w8.b
    public void m(int i4) {
        ((com.google.android.gms.common.api.j) this.f34810a).m(i4);
    }

    @Override // w8.b
    public void onConnected() {
        ((com.google.android.gms.common.api.j) this.f34810a).onConnected();
    }

    public l(e eVar) {
        Objects.requireNonNull(eVar);
        this.f34810a = eVar;
    }
}
