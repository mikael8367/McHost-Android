package n1;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f28321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f28323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28325i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f28326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f28327l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public cj.f f28328m;

    public q(long j, long j10, long j11, boolean z2, float f10, long j12, long j13, boolean z8, boolean z10, int i4, long j14) {
        this.f28317a = j;
        this.f28318b = j10;
        this.f28319c = j11;
        this.f28320d = z2;
        this.f28321e = f10;
        this.f28322f = j12;
        this.f28323g = j13;
        this.f28324h = z8;
        this.f28325i = i4;
        this.j = j14;
        this.f28327l = c1.c.f2936b;
        cj.f fVar = new cj.f();
        fVar.f5525b = z10;
        fVar.f5526c = z10;
        this.f28328m = fVar;
    }

    public final void a() {
        cj.f fVar = this.f28328m;
        fVar.f5526c = true;
        fVar.f5525b = true;
    }

    public final boolean b() {
        cj.f fVar = this.f28328m;
        return fVar.f5526c || fVar.f5525b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("PointerInputChange(id=");
        sb2.append((Object) p.b(this.f28317a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f28318b);
        sb2.append(", position=");
        sb2.append((Object) c1.c.i(this.f28319c));
        sb2.append(", pressed=");
        sb2.append(this.f28320d);
        sb2.append(", pressure=");
        sb2.append(this.f28321e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f28322f);
        sb2.append(", previousPosition=");
        sb2.append((Object) c1.c.i(this.f28323g));
        sb2.append(", previousPressed=");
        sb2.append(this.f28324h);
        sb2.append(", isConsumed=");
        sb2.append(b());
        sb2.append(", type=");
        int i4 = this.f28325i;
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
        sb2.append(", historical=");
        Object obj = this.f28326k;
        if (obj == null) {
            obj = wf.t.f35060a;
        }
        sb2.append(obj);
        sb2.append(",scrollDelta=");
        sb2.append((Object) c1.c.i(this.j));
        sb2.append(')');
        return sb2.toString();
    }

    public q(long j, long j10, long j11, boolean z2, float f10, long j12, long j13, boolean z8, int i4, ArrayList arrayList, long j14, long j15) {
        this(j, j10, j11, z2, f10, j12, j13, z8, false, i4, j14);
        this.f28326k = arrayList;
        this.f28327l = j15;
    }
}
