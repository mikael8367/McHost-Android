package e5;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f20714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f20715d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public k(String name, boolean z2, List columns, List orders) {
        m.f(name, "name");
        m.f(columns, "columns");
        m.f(orders, "orders");
        this.f20712a = name;
        this.f20713b = z2;
        this.f20714c = columns;
        this.f20715d = orders;
        if (orders.isEmpty()) {
            int size = columns.size();
            orders = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                orders.add("ASC");
            }
        }
        this.f20715d = orders;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            String str = kVar.f20712a;
            if (this.f20713b == kVar.f20713b && m.a(this.f20714c, kVar.f20714c) && m.a(this.f20715d, kVar.f20715d)) {
                String str2 = this.f20712a;
                return r.Y(str2, "index_", false) ? r.Y(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f20712a;
        return this.f20715d.hashCode() + com.google.android.recaptcha.internal.a.e(this.f20714c, (((r.Y(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f20713b ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        return sg.l.H(sg.l.J("\n            |Index {\n            |   name = '" + this.f20712a + "',\n            |   unique = '" + this.f20713b + "',\n            |   columns = {" + f9.f.o(this.f20714c) + "\n            |   orders = {" + f9.f.n(this.f20715d) + "\n            |}\n        "));
    }
}
