package n1;

import java.util.ArrayList;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f28337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f28340i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f28341k;

    public s(long j, long j10, long j11, long j12, boolean z2, float f10, int i4, boolean z8, ArrayList arrayList, long j13, long j14) {
        this.f28332a = j;
        this.f28333b = j10;
        this.f28334c = j11;
        this.f28335d = j12;
        this.f28336e = z2;
        this.f28337f = f10;
        this.f28338g = i4;
        this.f28339h = z8;
        this.f28340i = arrayList;
        this.j = j13;
        this.f28341k = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return p.a(this.f28332a, sVar.f28332a) && this.f28333b == sVar.f28333b && c1.c.b(this.f28334c, sVar.f28334c) && c1.c.b(this.f28335d, sVar.f28335d) && this.f28336e == sVar.f28336e && Float.compare(this.f28337f, sVar.f28337f) == 0 && this.f28338g == sVar.f28338g && this.f28339h == sVar.f28339h && this.f28340i.equals(sVar.f28340i) && c1.c.b(this.j, sVar.j) && c1.c.b(this.f28341k, sVar.f28341k);
    }

    public final int hashCode() {
        int iG = f0.g(Long.hashCode(this.f28332a) * 31, this.f28333b, 31);
        int i4 = c1.c.f2939e;
        return Long.hashCode(this.f28341k) + f0.g((this.f28340i.hashCode() + f0.f(com.google.android.recaptcha.internal.a.u(this.f28338g, f0.d(this.f28337f, f0.f(f0.g(f0.g(iG, this.f28334c, 31), this.f28335d, 31), 31, this.f28336e), 31), 31), 31, this.f28339h)) * 31, this.j, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("PointerInputEventData(id=");
        sb2.append((Object) p.b(this.f28332a));
        sb2.append(", uptime=");
        sb2.append(this.f28333b);
        sb2.append(", positionOnScreen=");
        sb2.append((Object) c1.c.i(this.f28334c));
        sb2.append(", position=");
        sb2.append((Object) c1.c.i(this.f28335d));
        sb2.append(", down=");
        sb2.append(this.f28336e);
        sb2.append(", pressure=");
        sb2.append(this.f28337f);
        sb2.append(", type=");
        int i4 = this.f28338g;
        if (i4 == 1) {
            str = "Touch";
        } else if (i4 == 2) {
            str = "Mouse";
        } else if (i4 != 3) {
            str = i4 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb2.append((Object) str);
        sb2.append(", issuesEnterExit=");
        sb2.append(this.f28339h);
        sb2.append(", historical=");
        sb2.append(this.f28340i);
        sb2.append(", scrollDelta=");
        sb2.append((Object) c1.c.i(this.j));
        sb2.append(", originalEventPosition=");
        sb2.append((Object) c1.c.i(this.f28341k));
        sb2.append(')');
        return sb2.toString();
    }
}
