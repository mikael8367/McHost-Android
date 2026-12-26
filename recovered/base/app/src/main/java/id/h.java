package id;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k[] f23853c = new k[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f23854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k[] f23855b;

    @Override // id.k
    public final m a(b bVar, Map map) {
        c(map);
        return b(bVar);
    }

    public final m b(b bVar) throws i {
        k[] kVarArr = this.f23855b;
        if (kVarArr != null) {
            for (k kVar : kVarArr) {
                try {
                    return kVar.a(bVar, this.f23854a);
                } catch (l unused) {
                }
            }
        }
        throw i.f23856c;
    }

    public final void c(Map map) {
        this.f23854a = map;
        boolean z2 = map != null && map.containsKey(d.f23845d);
        Collection collection = map == null ? null : (Collection) map.get(d.f23844c);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z8 = collection.contains(a.K) || collection.contains(a.L) || collection.contains(a.D) || collection.contains(a.C) || collection.contains(a.f23835b) || collection.contains(a.f23836c) || collection.contains(a.f23837d) || collection.contains(a.f23838e) || collection.contains(a.E) || collection.contains(a.I) || collection.contains(a.J);
            if (z8 && !z2) {
                arrayList.add(new wd.g(0, map));
            }
            if (collection.contains(a.H)) {
                arrayList.add(new ee.a());
            }
            if (collection.contains(a.f23839f)) {
                arrayList.add(new rd.a());
            }
            if (collection.contains(a.f23834a)) {
                arrayList.add(new jd.a());
            }
            if (collection.contains(a.G)) {
                arrayList.add(new ae.b());
            }
            if (collection.contains(a.F)) {
                arrayList.add(new ud.a());
            }
            if (z8 && z2) {
                arrayList.add(new wd.g(0, map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new wd.g(0, map));
            }
            arrayList.add(new ee.a());
            arrayList.add(new rd.a());
            arrayList.add(new jd.a());
            arrayList.add(new ae.b());
            arrayList.add(new ud.a());
            if (z2) {
                arrayList.add(new wd.g(0, map));
            }
        }
        this.f23855b = (k[]) arrayList.toArray(f23853c);
    }

    @Override // id.k
    public final void reset() {
        k[] kVarArr = this.f23855b;
        if (kVarArr != null) {
            for (k kVar : kVarArr) {
                kVar.reset();
            }
        }
    }
}
