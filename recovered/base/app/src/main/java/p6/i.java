package p6;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.List;
import okhttp3.Headers;
import s.f0;
import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r6.a f29679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap.Config f29680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q6.d f29681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f29682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s6.e f29683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Headers f29684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f29685i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f29686k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f29687l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f29688m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f29689n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f29690o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f29691p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y f29692q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final y f29693r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final y f29694s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final y f29695t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final androidx.lifecycle.p f29696u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final q6.h f29697v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q6.f f29698w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final n f29699x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d f29700y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f29701z;

    public i(Context context, Object obj, r6.a aVar, Bitmap.Config config, q6.d dVar, List list, s6.e eVar, Headers headers, p pVar, boolean z2, boolean z8, boolean z10, boolean z11, b bVar, b bVar2, b bVar3, y yVar, y yVar2, y yVar3, y yVar4, androidx.lifecycle.p pVar2, q6.h hVar, q6.f fVar, n nVar, d dVar2, c cVar) {
        this.f29677a = context;
        this.f29678b = obj;
        this.f29679c = aVar;
        this.f29680d = config;
        this.f29681e = dVar;
        this.f29682f = list;
        this.f29683g = eVar;
        this.f29684h = headers;
        this.f29685i = pVar;
        this.j = z2;
        this.f29686k = z8;
        this.f29687l = z10;
        this.f29688m = z11;
        this.f29689n = bVar;
        this.f29690o = bVar2;
        this.f29691p = bVar3;
        this.f29692q = yVar;
        this.f29693r = yVar2;
        this.f29694s = yVar3;
        this.f29695t = yVar4;
        this.f29696u = pVar2;
        this.f29697v = hVar;
        this.f29698w = fVar;
        this.f29699x = nVar;
        this.f29700y = dVar2;
        this.f29701z = cVar;
    }

    public static h a(i iVar) {
        Context context = iVar.f29677a;
        iVar.getClass();
        return new h(iVar, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.m.a(this.f29677a, iVar.f29677a) && this.f29678b.equals(iVar.f29678b) && kotlin.jvm.internal.m.a(this.f29679c, iVar.f29679c) && this.f29680d == iVar.f29680d && this.f29681e == iVar.f29681e && kotlin.jvm.internal.m.a(this.f29682f, iVar.f29682f) && kotlin.jvm.internal.m.a(this.f29683g, iVar.f29683g) && kotlin.jvm.internal.m.a(this.f29684h, iVar.f29684h) && this.f29685i.equals(iVar.f29685i) && this.j == iVar.j && this.f29686k == iVar.f29686k && this.f29687l == iVar.f29687l && this.f29688m == iVar.f29688m && this.f29689n == iVar.f29689n && this.f29690o == iVar.f29690o && this.f29691p == iVar.f29691p && kotlin.jvm.internal.m.a(this.f29692q, iVar.f29692q) && kotlin.jvm.internal.m.a(this.f29693r, iVar.f29693r) && kotlin.jvm.internal.m.a(this.f29694s, iVar.f29694s) && kotlin.jvm.internal.m.a(this.f29695t, iVar.f29695t) && kotlin.jvm.internal.m.a(this.f29696u, iVar.f29696u) && this.f29697v.equals(iVar.f29697v) && this.f29698w == iVar.f29698w && this.f29699x.equals(iVar.f29699x) && this.f29700y.equals(iVar.f29700y) && kotlin.jvm.internal.m.a(this.f29701z, iVar.f29701z);
    }

    public final int hashCode() {
        int iHashCode = (this.f29678b.hashCode() + (this.f29677a.hashCode() * 31)) * 31;
        r6.a aVar = this.f29679c;
        return this.f29701z.hashCode() + ((this.f29700y.hashCode() + l.c.c((this.f29698w.hashCode() + ((this.f29697v.hashCode() + ((this.f29696u.hashCode() + ((this.f29695t.hashCode() + ((this.f29694s.hashCode() + ((this.f29693r.hashCode() + ((this.f29692q.hashCode() + ((this.f29691p.hashCode() + ((this.f29690o.hashCode() + ((this.f29689n.hashCode() + f0.f(f0.f(f0.f(f0.f(l.c.c((((this.f29683g.hashCode() + com.google.android.recaptcha.internal.a.e(this.f29682f, (this.f29681e.hashCode() + ((this.f29680d.hashCode() + ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 923521)) * 961)) * 29791, 31)) * 31) + Arrays.hashCode(this.f29684h.f28950a)) * 31, 31, this.f29685i.f29727a), 31, this.j), 31, this.f29686k), 31, this.f29687l), 31, this.f29688m)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, -1807454463, this.f29699x.f29718a)) * 31);
    }
}
