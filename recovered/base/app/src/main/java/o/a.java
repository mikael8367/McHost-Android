package o;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f28502e = new HashMap();

    @Override // o.f
    public final c a(Object obj) {
        return (c) this.f28502e.get(obj);
    }

    @Override // o.f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f28502e.remove(obj);
        return objB;
    }
}
