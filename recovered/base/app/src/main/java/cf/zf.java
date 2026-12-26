package cf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class zf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f5439d;

    public zf(String str, String str2, String str3, Map map) {
        this.f5436a = str;
        this.f5437b = str2;
        this.f5438c = str3;
        this.f5439d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zf)) {
            return false;
        }
        zf zfVar = (zf) obj;
        return kotlin.jvm.internal.m.a(this.f5436a, zfVar.f5436a) && kotlin.jvm.internal.m.a(this.f5437b, zfVar.f5437b) && kotlin.jvm.internal.m.a(this.f5438c, zfVar.f5438c) && kotlin.jvm.internal.m.a(this.f5439d, zfVar.f5439d);
    }

    public final int hashCode() {
        return this.f5439d.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f5436a.hashCode() * 31, 31, this.f5437b), 31, this.f5438c);
    }

    public final String toString() {
        return "Role(id=" + this.f5436a + ", version=" + this.f5437b + ", reason=" + this.f5438c + ", aliases=" + this.f5439d + ')';
    }
}
