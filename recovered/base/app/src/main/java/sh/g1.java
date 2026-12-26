package sh;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f32245b = Collections.unmodifiableList(Arrays.asList("INVALID", "EPSILON", "RANGE", "RULE", "PREDICATE", "ATOM", "ACTION", "SET", "NOT_SET", "WILDCARD", "PRECEDENCE"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f32246a;

    static {
        mc.f fVar = new mc.f();
        fVar.put(s.class, 1);
        fVar.put(p0.class, 2);
        fVar.put(s0.class, 3);
        fVar.put(m0.class, 4);
        fVar.put(l.class, 5);
        fVar.put(j.class, 6);
        fVar.put(a1.class, 7);
        fVar.put(f0.class, 8);
        fVar.put(h1.class, 9);
        fVar.put(l0.class, 10);
        Collections.unmodifiableMap(fVar);
    }

    public g1(h hVar) {
        if (hVar == null) {
            throw new NullPointerException("target cannot be null.");
        }
        this.f32246a = hVar;
    }

    public abstract int a();

    public boolean b() {
        return this instanceof j;
    }

    public uh.d c() {
        return null;
    }

    public abstract boolean d(int i4, int i10);
}
