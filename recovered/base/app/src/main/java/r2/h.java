package r2;

import com.google.android.gms.internal.play_billing.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f31259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f31260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f31261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31262d;

    public final void a(Object obj) {
        this.f31262d = true;
        k kVar = this.f31260b;
        if (kVar == null || !kVar.f31264b.k(obj)) {
            return;
        }
        this.f31259a = null;
        this.f31260b = null;
        this.f31261c = null;
    }

    public final void b(Throwable th2) {
        this.f31262d = true;
        k kVar = this.f31260b;
        if (kVar == null || !kVar.f31264b.l(th2)) {
            return;
        }
        this.f31259a = null;
        this.f31260b = null;
        this.f31261c = null;
    }

    public final void finalize() {
        m mVar;
        k kVar = this.f31260b;
        if (kVar != null) {
            j jVar = kVar.f31264b;
            if (!jVar.isDone()) {
                jVar.l(new v1("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f31259a, 4));
            }
        }
        if (this.f31262d || (mVar = this.f31261c) == null) {
            return;
        }
        mVar.k(null);
    }
}
