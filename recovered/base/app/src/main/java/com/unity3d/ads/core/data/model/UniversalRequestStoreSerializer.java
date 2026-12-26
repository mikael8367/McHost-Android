package com.unity3d.ads.core.data.model;

import ag.c;
import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.m;
import vf.r;
import w3.b;
import w3.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UniversalRequestStoreSerializer implements t0 {
    private final UniversalRequestStoreOuterClass.UniversalRequestStore defaultValue;

    public UniversalRequestStoreSerializer() {
        UniversalRequestStoreOuterClass.UniversalRequestStore defaultInstance = UniversalRequestStoreOuterClass.UniversalRequestStore.getDefaultInstance();
        m.e(defaultInstance, "getDefaultInstance(...)");
        this.defaultValue = defaultInstance;
    }

    @Override // w3.t0
    public Object readFrom(InputStream inputStream, c cVar) throws b {
        try {
            UniversalRequestStoreOuterClass.UniversalRequestStore from = UniversalRequestStoreOuterClass.UniversalRequestStore.parseFrom(inputStream);
            m.e(from, "parseFrom(...)");
            return from;
        } catch (InvalidProtocolBufferException e10) {
            throw new b("Cannot read proto.", e10);
        } catch (Throwable th2) {
            throw new b("Error while reading proto file.", th2);
        }
    }

    @Override // w3.t0
    public UniversalRequestStoreOuterClass.UniversalRequestStore getDefaultValue() {
        return this.defaultValue;
    }

    @Override // w3.t0
    public Object writeTo(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, OutputStream outputStream, c cVar) {
        universalRequestStore.writeTo(outputStream);
        return r.f34459a;
    }
}
