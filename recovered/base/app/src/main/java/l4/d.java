package l4;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    public /* synthetic */ d(int i4) {
        this(a.f26537b);
    }

    @Override // l4.c
    public final Object a(b key) {
        m.f(key, "key");
        return this.f26538a.get(key);
    }

    public d(c initialExtras) {
        m.f(initialExtras, "initialExtras");
        this.f26538a.putAll(initialExtras.f26538a);
    }
}
