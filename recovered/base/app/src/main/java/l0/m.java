package l0;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f26333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f26334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f26335e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a1 f26336f = p.M(t0.d.f32500d, o0.f26391d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f26337g;

    public m(o oVar, int i4, boolean z2, boolean z8, o0 o0Var) {
        this.f26337g = oVar;
        this.f26331a = i4;
        this.f26332b = z2;
        this.f26333c = z8;
    }

    @Override // l0.r
    public final void a(t tVar, t0.a aVar) {
        this.f26337g.f26365b.a(tVar, aVar);
    }

    @Override // l0.r
    public final void b() {
        this.f26337g.f26388z--;
    }

    @Override // l0.r
    public final boolean c() {
        return this.f26332b;
    }

    @Override // l0.r
    public final boolean d() {
        return this.f26333c;
    }

    @Override // l0.r
    public final e1 e() {
        return (e1) this.f26336f.getValue();
    }

    @Override // l0.r
    public final int f() {
        return this.f26331a;
    }

    @Override // l0.r
    public final ag.h g() {
        return this.f26337g.f26365b.g();
    }

    @Override // l0.r
    public final void h(t tVar) {
        o oVar = this.f26337g;
        r rVar = oVar.f26365b;
        rVar.h(oVar.f26370g);
        rVar.h(tVar);
    }

    @Override // l0.r
    public final void i(Set set) {
        HashSet hashSet = this.f26334d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f26334d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // l0.r
    public final void j(o oVar) {
        this.f26335e.add(oVar);
    }

    @Override // l0.r
    public final void k(t tVar) {
        this.f26337g.f26365b.k(tVar);
    }

    @Override // l0.r
    public final void l() {
        this.f26337g.f26388z++;
    }

    @Override // l0.r
    public final void m(o oVar) {
        HashSet<Set> hashSet = this.f26334d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                kotlin.jvm.internal.m.d(oVar, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(oVar.f26366c);
            }
        }
        kotlin.jvm.internal.f0.a(this.f26335e).remove(oVar);
    }

    @Override // l0.r
    public final void n(t tVar) {
        this.f26337g.f26365b.n(tVar);
    }

    public final void o() {
        LinkedHashSet<o> linkedHashSet = this.f26335e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f26334d;
        if (hashSet != null) {
            for (o oVar : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(oVar.f26366c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
