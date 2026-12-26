package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.measurement.ph;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1318b;

    public j(ph phVar, int i4) {
        if (phVar == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(s.f0.m(i4, "invalid index: ", new StringBuilder(String.valueOf(i4).length() + 15)));
        }
        this.f1317a = i4;
        this.f1318b = phVar;
    }

    public abstract void a(int i4);

    public abstract int b();

    public abstract boolean c();

    public abstract void d(int i4);

    public abstract int e(int i4);

    public abstract boolean f();

    public abstract g g();

    public abstract double h();

    public abstract int i();

    public abstract int j();

    public abstract long k();

    public abstract float l();

    public abstract int m();

    public abstract long n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract String s();

    public abstract String t();

    public abstract int u();

    public abstract int v();

    public abstract long w();

    public abstract boolean x(int i4);

    public void y() {
        boolean zX;
        do {
            int iU = u();
            if (iU == 0) {
                return;
            }
            int i4 = this.f1317a;
            if (i4 >= 100) {
                throw new a0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f1317a = i4 + 1;
            zX = x(iU);
            this.f1317a--;
        } while (zX);
    }

    public abstract void z(b4.t tVar, Object obj);
}
