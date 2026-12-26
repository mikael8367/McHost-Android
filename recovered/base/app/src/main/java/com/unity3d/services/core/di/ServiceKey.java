package com.unity3d.services.core.di;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceKey {
    private final qg.c instanceClass;
    private final String named;

    public ServiceKey(String named, qg.c instanceClass) {
        m.f(named, "named");
        m.f(instanceClass, "instanceClass");
        this.named = named;
        this.instanceClass = instanceClass;
    }

    public static /* synthetic */ ServiceKey copy$default(ServiceKey serviceKey, String str, qg.c cVar, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = serviceKey.named;
        }
        if ((i4 & 2) != 0) {
            cVar = serviceKey.instanceClass;
        }
        return serviceKey.copy(str, cVar);
    }

    public final String component1() {
        return this.named;
    }

    public final qg.c component2() {
        return this.instanceClass;
    }

    public final ServiceKey copy(String named, qg.c instanceClass) {
        m.f(named, "named");
        m.f(instanceClass, "instanceClass");
        return new ServiceKey(named, instanceClass);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceKey)) {
            return false;
        }
        ServiceKey serviceKey = (ServiceKey) obj;
        return m.a(this.named, serviceKey.named) && m.a(this.instanceClass, serviceKey.instanceClass);
    }

    public final qg.c getInstanceClass() {
        return this.instanceClass;
    }

    public final String getNamed() {
        return this.named;
    }

    public int hashCode() {
        return ((kotlin.jvm.internal.f) this.instanceClass).hashCode() + (this.named.hashCode() * 31);
    }

    public String toString() {
        return "ServiceKey(named=" + this.named + ", instanceClass=" + this.instanceClass + ')';
    }

    public /* synthetic */ ServiceKey(String str, qg.c cVar, int i4, kotlin.jvm.internal.g gVar) {
        this((i4 & 1) != 0 ? "" : str, cVar);
    }
}
