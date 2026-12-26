package com.unity3d.services.core.di;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ServicesRegistry implements IServicesRegistry {
    private final ConcurrentHashMap<ServiceKey, vf.d> _services = new ConcurrentHashMap<>();

    public static ServiceKey factory$default(ServicesRegistry servicesRegistry, String named, kg.a instance, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(named, "named");
        m.f(instance, "instance");
        m.k();
        throw null;
    }

    public static Object get$default(ServicesRegistry servicesRegistry, String named, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(named, "named");
        m.k();
        throw null;
    }

    public static Object getOrNull$default(ServicesRegistry servicesRegistry, String named, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(named, "named");
        m.k();
        throw null;
    }

    public static ServiceKey single$default(ServicesRegistry servicesRegistry, String named, kg.a instance, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(named, "named");
        m.f(instance, "instance");
        m.k();
        throw null;
    }

    public final <T> ServiceKey factory(String named, kg.a instance) {
        m.f(named, "named");
        m.f(instance, "instance");
        m.k();
        throw null;
    }

    public final <T> T get(String named) {
        m.f(named, "named");
        m.k();
        throw null;
    }

    public final <T> T getOrNull(String named) {
        m.f(named, "named");
        m.k();
        throw null;
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> T getService(String named, qg.c instance) {
        m.f(named, "named");
        m.f(instance, "instance");
        return (T) resolveService(new ServiceKey(named, instance));
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public Map<ServiceKey, vf.d> getServices() {
        return this._services;
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> T resolveService(ServiceKey key) {
        m.f(key, "key");
        vf.d dVar = getServices().get(key);
        if (dVar != null) {
            return (T) dVar.getValue();
        }
        throw new IllegalStateException("No service instance found for " + key);
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> T resolveServiceOrNull(ServiceKey key) {
        m.f(key, "key");
        vf.d dVar = getServices().get(key);
        if (dVar == null) {
            return null;
        }
        return (T) dVar.getValue();
    }

    public final <T> ServiceKey single(String named, kg.a instance) {
        m.f(named, "named");
        m.f(instance, "instance");
        m.k();
        throw null;
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> void updateService(ServiceKey key, vf.d instance) {
        m.f(key, "key");
        m.f(instance, "instance");
        if (!getServices().containsKey(key)) {
            this._services.put(key, instance);
        } else {
            throw new IllegalStateException(("Cannot have multiple identical services: " + key).toString());
        }
    }
}
