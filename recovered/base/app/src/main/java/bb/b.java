package bb;

import cf.ii;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f2234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f2235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f2238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f2239g;

    public b(String str, Set set, Set set2, int i4, int i10, e eVar, Set set3) {
        this.f2233a = str;
        this.f2234b = Collections.unmodifiableSet(set);
        this.f2235c = Collections.unmodifiableSet(set2);
        this.f2236d = i4;
        this.f2237e = i10;
        this.f2238f = eVar;
        this.f2239g = Collections.unmodifiableSet(set3);
    }

    public static a a(u uVar) {
        return new a(uVar, new u[0]);
    }

    public static a b(Class cls) {
        return new a(cls, new Class[0]);
    }

    public static b c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(u.a(cls));
        for (Class cls2 : clsArr) {
            ii.e(cls2, "Null interface");
            hashSet.add(u.a(cls2));
        }
        return new b(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new b7.b(obj, 1), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f2234b.toArray()) + ">{" + this.f2236d + ", type=" + this.f2237e + ", deps=" + Arrays.toString(this.f2235c.toArray()) + "}";
    }
}
