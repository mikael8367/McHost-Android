package a4;

import java.util.Map;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f168a = new b(1);

    @Override // kg.c
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        m.f(entry, "entry");
        Object value = entry.getValue();
        return a.j(new StringBuilder("  "), ((f) entry.getKey()).f176a, " = ", value instanceof byte[] ? l.N((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
    }
}
