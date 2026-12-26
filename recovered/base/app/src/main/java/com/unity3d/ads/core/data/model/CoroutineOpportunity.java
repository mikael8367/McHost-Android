package com.unity3d.ads.core.data.model;

import ag.f;
import ag.g;
import ag.h;
import cf.sj;
import com.google.protobuf.ByteString;
import kg.e;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CoroutineOpportunity implements f {
    public static final Key Key = new Key(null);
    private final ByteString value;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Key implements g {
        public /* synthetic */ Key(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Key() {
        }
    }

    public CoroutineOpportunity(ByteString value) {
        m.f(value, "value");
        this.value = value;
    }

    @Override // ag.h
    public <R> R fold(R r7, e eVar) {
        return (R) sj.g(this, r7, eVar);
    }

    @Override // ag.h
    public <E extends f> E get(g gVar) {
        return (E) sj.h(this, gVar);
    }

    @Override // ag.f
    public g getKey() {
        return Key;
    }

    public final ByteString getValue() {
        return this.value;
    }

    @Override // ag.h
    public h minusKey(g gVar) {
        return sj.m(this, gVar);
    }

    @Override // ag.h
    public h plus(h hVar) {
        return sj.q(this, hVar);
    }
}
