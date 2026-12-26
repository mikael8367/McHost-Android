package jh;

import cf.f0;
import cf.j5;
import cf.l3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import wf.t;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class m implements hh.d, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f25101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25103d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f25104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List[] f25105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f25106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f25107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f25108i;
    public final Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f25109k;

    public m(String str, e eVar, int i4) {
        this.f25100a = str;
        this.f25101b = eVar;
        this.f25102c = i4;
        String[] strArr = new String[i4];
        for (int i10 = 0; i10 < i4; i10++) {
            strArr[i10] = "[UNINITIALIZED]";
        }
        this.f25104e = strArr;
        int i11 = this.f25102c;
        this.f25105f = new List[i11];
        this.f25106g = new boolean[i11];
        this.f25107h = u.f35061a;
        vf.e eVar2 = vf.e.f34442a;
        final int i12 = 0;
        this.f25108i = j5.y(eVar2, new kg.a(this) { // from class: jh.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f25099b;

            {
                this.f25099b = this;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, vf.d] */
            @Override // kg.a
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return this.f25099b.f25101b.b();
                    default:
                        m mVar = this.f25099b;
                        hh.d[] typeParams = (hh.d[]) mVar.j.getValue();
                        kotlin.jvm.internal.m.f(typeParams, "typeParams");
                        int iHashCode = (mVar.a().hashCode() * 31) + Arrays.hashCode(typeParams);
                        int iE = mVar.e();
                        int i13 = 1;
                        while (true) {
                            int iHashCode2 = 0;
                            if (iE > 0) {
                                int i14 = iE - 1;
                                int i15 = i13 * 31;
                                String strA = mVar.h(mVar.e() - iE).a();
                                if (strA != null) {
                                    iHashCode2 = strA.hashCode();
                                }
                                i13 = i15 + iHashCode2;
                                iE = i14;
                            } else {
                                int iE2 = mVar.e();
                                int iHashCode3 = 1;
                                while (true) {
                                    if (!(iE2 > 0)) {
                                        return Integer.valueOf((((iHashCode * 31) + i13) * 31) + iHashCode3);
                                    }
                                    int i16 = iE2 - 1;
                                    int i17 = iHashCode3 * 31;
                                    f0 kind = mVar.h(mVar.e() - iE2).getKind();
                                    iHashCode3 = i17 + (kind != null ? kind.hashCode() : 0);
                                    iE2 = i16;
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.j = j5.y(eVar2, new com.unity3d.services.core.di.k(this));
        final int i13 = 1;
        this.f25109k = j5.y(eVar2, new kg.a(this) { // from class: jh.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f25099b;

            {
                this.f25099b = this;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, vf.d] */
            @Override // kg.a
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return this.f25099b.f25101b.b();
                    default:
                        m mVar = this.f25099b;
                        hh.d[] typeParams = (hh.d[]) mVar.j.getValue();
                        kotlin.jvm.internal.m.f(typeParams, "typeParams");
                        int iHashCode = (mVar.a().hashCode() * 31) + Arrays.hashCode(typeParams);
                        int iE = mVar.e();
                        int i14 = 1;
                        while (true) {
                            int iHashCode2 = 0;
                            if (iE > 0) {
                                int i15 = iE - 1;
                                int i16 = i14 * 31;
                                String strA = mVar.h(mVar.e() - iE).a();
                                if (strA != null) {
                                    iHashCode2 = strA.hashCode();
                                }
                                i14 = i16 + iHashCode2;
                                iE = i15;
                            } else {
                                int iE2 = mVar.e();
                                int iHashCode3 = 1;
                                while (true) {
                                    if (!(iE2 > 0)) {
                                        return Integer.valueOf((((iHashCode * 31) + i14) * 31) + iHashCode3);
                                    }
                                    int i17 = iE2 - 1;
                                    int i18 = iHashCode3 * 31;
                                    f0 kind = mVar.h(mVar.e() - iE2).getKind();
                                    iHashCode3 = i18 + (kind != null ? kind.hashCode() : 0);
                                    iE2 = i17;
                                }
                            }
                        }
                        break;
                }
            }
        });
    }

    @Override // hh.d
    public final String a() {
        return this.f25100a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // jh.b
    public final Set b() {
        return this.f25107h.keySet();
    }

    @Override // hh.d
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // hh.d
    public final int d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        Integer num = (Integer) this.f25107h.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // hh.d
    public final int e() {
        return this.f25102c;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, vf.d] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            hh.d dVar = (hh.d) obj;
            if (this.f25100a.equals(dVar.a()) && Arrays.equals((hh.d[]) this.j.getValue(), (hh.d[]) ((m) obj).j.getValue())) {
                int iE = dVar.e();
                int i4 = this.f25102c;
                if (i4 == iE) {
                    for (int i10 = 0; i10 < i4; i10++) {
                        if (kotlin.jvm.internal.m.a(h(i10).a(), dVar.h(i10).a()) && kotlin.jvm.internal.m.a(h(i10).getKind(), dVar.h(i10).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hh.d
    public final String f(int i4) {
        return this.f25104e[i4];
    }

    @Override // hh.d
    public final List g(int i4) {
        List list = this.f25105f[i4];
        return list == null ? t.f35060a : list;
    }

    @Override // hh.d
    public final List getAnnotations() {
        return t.f35060a;
    }

    @Override // hh.d
    public final f0 getKind() {
        return hh.f.f23470f;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, vf.d] */
    @Override // hh.d
    public final hh.d h(int i4) {
        return ((fh.a[]) this.f25108i.getValue())[i4].i();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, vf.d] */
    public int hashCode() {
        return ((Number) this.f25109k.getValue()).intValue();
    }

    @Override // hh.d
    public final boolean i(int i4) {
        return this.f25106g[i4];
    }

    @Override // hh.d
    public boolean isInline() {
        return false;
    }

    public final void j(String str, boolean z2) {
        int i4 = this.f25103d + 1;
        this.f25103d = i4;
        String[] strArr = this.f25104e;
        strArr[i4] = str;
        this.f25106g[i4] = z2;
        this.f25105f[i4] = null;
        if (i4 == this.f25102c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                map.put(strArr[i10], Integer.valueOf(i10));
            }
            this.f25107h = map;
        }
    }

    public final String toString() {
        return wf.m.s0(l3.L(0, this.f25102c), ", ", this.f25100a.concat("("), ")", new af.i(this, 29), 24);
    }
}
