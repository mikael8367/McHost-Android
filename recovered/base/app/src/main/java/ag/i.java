package ag;

import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements h, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f965a = new i();

    @Override // ag.h
    public final f get(g key) {
        m.f(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // ag.h
    public final h minusKey(g key) {
        m.f(key, "key");
        return this;
    }

    @Override // ag.h
    public final h plus(h context) {
        m.f(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return obj;
    }
}
