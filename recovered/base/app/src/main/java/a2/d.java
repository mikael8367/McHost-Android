package a2;

import cf.l3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f68a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f69b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f70c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f71d;

    public d() {
        this.f68a = new StringBuilder(16);
        this.f69b = new ArrayList();
        this.f70c = new ArrayList();
        this.f71d = new ArrayList();
        new ArrayList();
    }

    public final void a(v vVar, int i4, int i10) {
        this.f69b.add(new c(vVar, i4, i10));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof g) {
            b((g) charSequence);
            return this;
        }
        this.f68a.append(charSequence);
        return this;
    }

    public final void b(g gVar) {
        StringBuilder sb2 = this.f68a;
        int length = sb2.length();
        sb2.append(gVar.f79a);
        List list = gVar.f80b;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                e eVar = (e) list.get(i4);
                a((v) eVar.f72a, eVar.f73b + length, eVar.f74c + length);
            }
        }
        List list2 = gVar.f81c;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                e eVar2 = (e) list2.get(i10);
                this.f70c.add(new c((q) eVar2.f72a, eVar2.f73b + length, eVar2.f74c + length));
            }
        }
        List list3 = gVar.f82d;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i11 = 0; i11 < size3; i11++) {
                e eVar3 = (e) list3.get(i11);
                this.f71d.add(new c(eVar3.f72a, eVar3.f73b + length, eVar3.f74c + length, eVar3.f75d));
            }
        }
    }

    public final g c() {
        StringBuilder sb2 = this.f68a;
        String string = sb2.toString();
        ArrayList arrayList = this.f69b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(((c) arrayList.get(i4)).a(sb2.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.f70c;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i10 = 0; i10 < size2; i10++) {
            arrayList4.add(((c) arrayList3.get(i10)).a(sb2.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.f71d;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i11 = 0; i11 < size3; i11++) {
            arrayList6.add(((c) arrayList5.get(i11)).a(sb2.length()));
        }
        return new g(string, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i4, int i10) {
        ?? arrayList;
        ?? arrayList2;
        boolean z2 = charSequence instanceof g;
        ?? r7 = this.f68a;
        if (z2) {
            g gVar = (g) charSequence;
            int length = r7.length();
            String str = gVar.f79a;
            r7.append(str, i4, i10);
            List listB = h.b(gVar, i4, i10);
            if (listB != null) {
                int size = listB.size();
                for (int i11 = 0; i11 < size; i11++) {
                    e eVar = (e) listB.get(i11);
                    a((v) eVar.f72a, eVar.f73b + length, eVar.f74c + length);
                }
            }
            ?? r10 = 0;
            r10 = 0;
            if (i4 == i10 || (arrayList = gVar.f81c) == 0) {
                arrayList = 0;
            } else if (i4 != 0 || i10 < str.length()) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    Object obj = arrayList.get(i12);
                    e eVar2 = (e) obj;
                    if (h.c(i4, i10, eVar2.f73b, eVar2.f74c)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    e eVar3 = (e) arrayList3.get(i13);
                    arrayList.add(new e(eVar3.f72a, l3.n(eVar3.f73b, i4, i10) - i4, l3.n(eVar3.f74c, i4, i10) - i4));
                }
            }
            if (arrayList != 0) {
                int size4 = arrayList.size();
                for (int i14 = 0; i14 < size4; i14++) {
                    e eVar4 = (e) arrayList.get(i14);
                    this.f70c.add(new c((q) eVar4.f72a, eVar4.f73b + length, eVar4.f74c + length));
                }
            }
            if (i4 != i10 && (arrayList2 = gVar.f82d) != 0) {
                if (i4 != 0 || i10 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    for (int i15 = 0; i15 < size5; i15++) {
                        Object obj2 = arrayList2.get(i15);
                        e eVar5 = (e) obj2;
                        if (h.c(i4, i10, eVar5.f73b, eVar5.f74c)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList4.size());
                    int size6 = arrayList4.size();
                    for (int i16 = 0; i16 < size6; i16++) {
                        e eVar6 = (e) arrayList4.get(i16);
                        arrayList2.add(new e(eVar6.f72a, l3.n(eVar6.f73b, i4, i10) - i4, l3.n(eVar6.f74c, i4, i10) - i4, eVar6.f75d));
                    }
                }
                r10 = arrayList2;
            }
            if (r10 != 0) {
                int size7 = r10.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    e eVar7 = (e) r10.get(i17);
                    this.f71d.add(new c(eVar7.f72a, eVar7.f73b + length, eVar7.f74c + length, eVar7.f75d));
                }
            }
            return this;
        }
        r7.append(charSequence, i4, i10);
        return this;
    }

    public d(g gVar) {
        this();
        b(gVar);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c10) {
        this.f68a.append(c10);
        return this;
    }
}
