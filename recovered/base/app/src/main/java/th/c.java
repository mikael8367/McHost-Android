package th;

import cf.v;
import java.util.ArrayList;
import java.util.Arrays;
import sh.d;
import sh.e;
import sh.w;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33026a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f33027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c[] f33028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w f33031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f33032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b[] f33033h;

    public c(e eVar) {
        new ArrayList(7);
        new d(sh.c.f32224f);
        this.f33029d = false;
        this.f33027b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f33027b.equals(((c) obj).f33027b);
        }
        return false;
    }

    public final int hashCode() {
        return v.y(v.P(7, this.f33027b.hashCode()), 1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33026a);
        sb2.append(":");
        sb2.append(this.f33027b);
        if (this.f33029d) {
            sb2.append("=>");
            b[] bVarArr = this.f33033h;
            if (bVarArr != null) {
                sb2.append(Arrays.toString(bVarArr));
            } else {
                sb2.append(this.f33030e);
            }
        }
        return sb2.toString();
    }
}
