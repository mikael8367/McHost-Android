package df;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f20054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f20055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f20056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f20057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20058g;

    public n0(String serverId, String str, List list, ArrayList arrayList, List list2, File workDir, String key) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(workDir, "workDir");
        kotlin.jvm.internal.m.f(key, "key");
        this.f20052a = serverId;
        this.f20053b = str;
        this.f20054c = list;
        this.f20055d = arrayList;
        this.f20056e = list2;
        this.f20057f = workDir;
        this.f20058g = key;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return kotlin.jvm.internal.m.a(this.f20052a, n0Var.f20052a) && this.f20053b.equals(n0Var.f20053b) && this.f20054c.equals(n0Var.f20054c) && this.f20055d.equals(n0Var.f20055d) && this.f20056e.equals(n0Var.f20056e) && kotlin.jvm.internal.m.a(this.f20057f, n0Var.f20057f) && kotlin.jvm.internal.m.a(this.f20058g, n0Var.f20058g);
    }

    public final int hashCode() {
        return this.f20058g.hashCode() + ((this.f20057f.hashCode() + com.google.android.recaptcha.internal.a.e(this.f20056e, (this.f20055d.hashCode() + com.google.android.recaptcha.internal.a.e(this.f20054c, com.google.android.recaptcha.internal.a.d(this.f20052a.hashCode() * 31, 31, this.f20053b), 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Recipe(serverId=");
        sb2.append(this.f20052a);
        sb2.append(", exe=");
        sb2.append(this.f20053b);
        sb2.append(", head=");
        sb2.append(this.f20054c);
        sb2.append(", directTail=");
        sb2.append(this.f20055d);
        sb2.append(", env=");
        sb2.append(this.f20056e);
        sb2.append(", workDir=");
        sb2.append(this.f20057f);
        sb2.append(", key=");
        return l.c.m(sb2, this.f20058g, ')');
    }
}
