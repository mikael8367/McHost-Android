package a2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f80b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f81c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f82d;

    public g(String str, List list, List list2, List list3) {
        this.f79a = str;
        this.f80b = list;
        this.f81c = list2;
        this.f82d = list3;
        if (list2 != null) {
            List listH0 = wf.m.H0(list2, new f(0));
            int size = listH0.size();
            int i4 = -1;
            int i10 = 0;
            while (i10 < size) {
                e eVar = (e) listH0.get(i10);
                int i11 = eVar.f73b;
                int i12 = eVar.f74c;
                if (i11 < i4) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                if (i12 > this.f79a.length()) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + eVar.f73b + ", " + i12 + ") is out of boundary").toString());
                }
                i10++;
                i4 = i12;
            }
        }
    }

    public final List a(int i4, int i10, String str) {
        List list = this.f82d;
        if (list == null) {
            return wf.t.f35060a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            e eVar = (e) obj;
            if ((eVar.f72a instanceof String) && str.equals(eVar.f75d) && h.c(i4, i10, eVar.f73b, eVar.f74c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final g subSequence(int i4, int i10) {
        if (i4 > i10) {
            throw new IllegalArgumentException(("start (" + i4 + ") should be less or equal to end (" + i10 + ')').toString());
        }
        String str = this.f79a;
        if (i4 == 0 && i10 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i4, i10);
        kotlin.jvm.internal.m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new g(strSubstring, h.a(this.f80b, i4, i10), h.a(this.f81c, i4, i10), h.a(this.f82d, i4, i10));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f79a.charAt(i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.m.a(this.f79a, gVar.f79a) && kotlin.jvm.internal.m.a(this.f80b, gVar.f80b) && kotlin.jvm.internal.m.a(this.f81c, gVar.f81c) && kotlin.jvm.internal.m.a(this.f82d, gVar.f82d);
    }

    public final int hashCode() {
        int iHashCode = this.f79a.hashCode() * 31;
        List list = this.f80b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f81c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f82d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f79a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f79a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(int i4, String str, ArrayList arrayList) {
        List list = (i4 & 2) != 0 ? wf.t.f35060a : arrayList;
        this(str, list.isEmpty() ? null : list, null, null);
    }
}
