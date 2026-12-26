package e7;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m7.a f20750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m7.a f20751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20752d;

    public b(Context context, m7.a aVar, m7.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f20749a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f20750b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f20751c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f20752d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            b bVar = (b) ((c) obj);
            if (this.f20749a.equals(bVar.f20749a) && this.f20750b.equals(bVar.f20750b) && this.f20751c.equals(bVar.f20751c) && this.f20752d.equals(bVar.f20752d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f20749a.hashCode() ^ 1000003) * 1000003) ^ this.f20750b.hashCode()) * 1000003) ^ this.f20751c.hashCode()) * 1000003) ^ this.f20752d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f20749a);
        sb2.append(", wallClock=");
        sb2.append(this.f20750b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f20751c);
        sb2.append(", backendName=");
        return l.c.n(sb2, this.f20752d, "}");
    }
}
