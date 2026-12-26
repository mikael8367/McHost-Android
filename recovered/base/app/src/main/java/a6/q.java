package a6;

import java.util.ArrayList;
import java.util.List;
import r5.e0;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r5.i f206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r5.e f210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f212i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f215m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f216n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f218p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f219q;

    public q(String id2, e0 e0Var, r5.i output, long j, long j10, long j11, r5.e eVar, int i4, int i10, long j12, long j13, int i11, int i12, long j14, int i13, ArrayList tags, ArrayList progress) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(output, "output");
        com.google.android.recaptcha.internal.a.r(i10, "backoffPolicy");
        kotlin.jvm.internal.m.f(tags, "tags");
        kotlin.jvm.internal.m.f(progress, "progress");
        this.f204a = id2;
        this.f205b = e0Var;
        this.f206c = output;
        this.f207d = j;
        this.f208e = j10;
        this.f209f = j11;
        this.f210g = eVar;
        this.f211h = i4;
        this.f212i = i10;
        this.j = j12;
        this.f213k = j13;
        this.f214l = i11;
        this.f215m = i12;
        this.f216n = j14;
        this.f217o = i13;
        this.f218p = tags;
        this.f219q = progress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.m.a(this.f204a, qVar.f204a) && this.f205b == qVar.f205b && kotlin.jvm.internal.m.a(this.f206c, qVar.f206c) && this.f207d == qVar.f207d && this.f208e == qVar.f208e && this.f209f == qVar.f209f && this.f210g.equals(qVar.f210g) && this.f211h == qVar.f211h && this.f212i == qVar.f212i && this.j == qVar.j && this.f213k == qVar.f213k && this.f214l == qVar.f214l && this.f215m == qVar.f215m && this.f216n == qVar.f216n && this.f217o == qVar.f217o && kotlin.jvm.internal.m.a(this.f218p, qVar.f218p) && kotlin.jvm.internal.m.a(this.f219q, qVar.f219q);
    }

    public final int hashCode() {
        return this.f219q.hashCode() + com.google.android.recaptcha.internal.a.e(this.f218p, com.google.android.recaptcha.internal.a.u(this.f217o, f0.g(com.google.android.recaptcha.internal.a.u(this.f215m, com.google.android.recaptcha.internal.a.u(this.f214l, f0.g(f0.g((t.f.d(this.f212i) + com.google.android.recaptcha.internal.a.u(this.f211h, (this.f210g.hashCode() + f0.g(f0.g(f0.g((this.f206c.hashCode() + ((this.f205b.hashCode() + (this.f204a.hashCode() * 31)) * 31)) * 31, this.f207d, 31), this.f208e, 31), this.f209f, 31)) * 31, 31)) * 31, this.j, 31), this.f213k, 31), 31), 31), this.f216n, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("WorkInfoPojo(id=");
        sb2.append(this.f204a);
        sb2.append(", state=");
        sb2.append(this.f205b);
        sb2.append(", output=");
        sb2.append(this.f206c);
        sb2.append(", initialDelay=");
        sb2.append(this.f207d);
        sb2.append(", intervalDuration=");
        sb2.append(this.f208e);
        sb2.append(", flexDuration=");
        sb2.append(this.f209f);
        sb2.append(", constraints=");
        sb2.append(this.f210g);
        sb2.append(", runAttemptCount=");
        sb2.append(this.f211h);
        sb2.append(", backoffPolicy=");
        int i4 = this.f212i;
        if (i4 != 1) {
            str = i4 != 2 ? "null" : "LINEAR";
        } else {
            str = "EXPONENTIAL";
        }
        sb2.append(str);
        sb2.append(", backoffDelayDuration=");
        sb2.append(this.j);
        sb2.append(", lastEnqueueTime=");
        sb2.append(this.f213k);
        sb2.append(", periodCount=");
        sb2.append(this.f214l);
        sb2.append(", generation=");
        sb2.append(this.f215m);
        sb2.append(", nextScheduleTimeOverride=");
        sb2.append(this.f216n);
        sb2.append(", stopReason=");
        sb2.append(this.f217o);
        sb2.append(", tags=");
        sb2.append(this.f218p);
        sb2.append(", progress=");
        sb2.append(this.f219q);
        sb2.append(')');
        return sb2.toString();
    }
}
