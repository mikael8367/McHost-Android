package l2;

import cf.hj;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f26516b = new j(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f26517c = new j(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f26518d = new j(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26519a;

    public j(int i4) {
        this.f26519a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return this.f26519a == ((j) obj).f26519a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26519a;
    }

    public final String toString() {
        int i4 = this.f26519a;
        if (i4 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i4 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i4 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return l.c.m(new StringBuilder("TextDecoration["), hj.g(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
