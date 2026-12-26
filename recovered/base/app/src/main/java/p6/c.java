package p6;

import android.graphics.Bitmap;
import s.f0;
import ug.p0;
import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f29642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f29643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f29644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f29645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s6.c f29646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q6.d f29647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f29648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f29650i;
    public final b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f29651k;

    public c() {
        bh.e eVar = p0.f33590a;
        vg.d dVar = zg.n.f37547a.f34468e;
        bh.d dVar2 = bh.d.f2868b;
        q6.d dVar3 = q6.d.f30357c;
        Bitmap.Config config = t6.e.f32839b;
        b bVar = b.f29637c;
        this.f29642a = dVar;
        this.f29643b = dVar2;
        this.f29644c = dVar2;
        this.f29645d = dVar2;
        this.f29646e = s6.e.f32062a;
        this.f29647f = dVar3;
        this.f29648g = config;
        this.f29649h = true;
        this.f29650i = bVar;
        this.j = bVar;
        this.f29651k = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.m.a(this.f29642a, cVar.f29642a) && kotlin.jvm.internal.m.a(this.f29643b, cVar.f29643b) && kotlin.jvm.internal.m.a(this.f29644c, cVar.f29644c) && kotlin.jvm.internal.m.a(this.f29645d, cVar.f29645d) && kotlin.jvm.internal.m.a(this.f29646e, cVar.f29646e) && this.f29647f == cVar.f29647f && this.f29648g == cVar.f29648g && this.f29649h == cVar.f29649h && this.f29650i == cVar.f29650i && this.j == cVar.j && this.f29651k == cVar.f29651k;
    }

    public final int hashCode() {
        int iHashCode = (this.f29645d.hashCode() + ((this.f29644c.hashCode() + ((this.f29643b.hashCode() + (this.f29642a.hashCode() * 31)) * 31)) * 31)) * 31;
        this.f29646e.getClass();
        return this.f29651k.hashCode() + ((this.j.hashCode() + ((this.f29650i.hashCode() + f0.f(f0.f((this.f29648g.hashCode() + ((this.f29647f.hashCode() + ((s6.c.class.hashCode() + iHashCode) * 31)) * 31)) * 31, 31, this.f29649h), 923521, false)) * 31)) * 31);
    }
}
