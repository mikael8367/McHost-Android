package com.unity3d.ads.injection;

import java.util.Map;
import kg.a;
import kotlin.jvm.internal.m;
import vf.d;
import vf.g;
import wf.a0;
import wf.u;
import wf.z;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Registry {
    private final q0 _services = k.c(u.f35061a);

    public static EntryKey factory$default(Registry registry, String named, a instance, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(named, "named");
        m.f(instance, "instance");
        m.k();
        throw null;
    }

    public static Object get$default(Registry registry, String named, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(named, "named");
        m.k();
        throw null;
    }

    public static Object getOrNull$default(Registry registry, String named, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(named, "named");
        m.k();
        throw null;
    }

    public static EntryKey single$default(Registry registry, String named, a instance, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(named, "named");
        m.f(instance, "instance");
        m.k();
        throw null;
    }

    public final <T> void add(EntryKey key, d instance) {
        h1 h1Var;
        Object value;
        m.f(key, "key");
        m.f(instance, "instance");
        if (getServices().containsKey(key)) {
            throw new IllegalStateException("Cannot have identical entries.");
        }
        q0 q0Var = this._services;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
        } while (!h1Var.i(value, z.t0((Map) value, a0.k0(new g(key, instance)))));
    }

    public final <T> EntryKey factory(String named, a instance) {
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

    public final Map<EntryKey, d> getServices() {
        return (Map) ((h1) this._services).getValue();
    }

    public final <T> EntryKey single(String named, a instance) {
        m.f(named, "named");
        m.f(instance, "instance");
        m.k();
        throw null;
    }
}
