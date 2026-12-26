package com.unity3d.services.core.di;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class IServiceComponentKt {

    /* JADX INFO: renamed from: com.unity3d.services.core.di.IServiceComponentKt$inject$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class AnonymousClass1 implements kg.a {
        final /* synthetic */ String $named;
        final /* synthetic */ IServiceComponent $this_inject;

        public AnonymousClass1(IServiceComponent iServiceComponent, String str) {
            this.$this_inject = iServiceComponent;
            this.$named = str;
        }

        @Override // kg.a
        public final T invoke() {
            this.$this_inject.getServiceProvider().getRegistry();
            m.k();
            throw null;
        }
    }

    public static final <T> T get(IServiceComponent iServiceComponent, String named) {
        m.f(iServiceComponent, "<this>");
        m.f(named, "named");
        iServiceComponent.getServiceProvider().getRegistry();
        m.k();
        throw null;
    }

    public static Object get$default(IServiceComponent iServiceComponent, String named, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        m.f(iServiceComponent, "<this>");
        m.f(named, "named");
        iServiceComponent.getServiceProvider().getRegistry();
        m.k();
        throw null;
    }

    public static final <T> vf.d inject(IServiceComponent iServiceComponent, String named, vf.e mode) {
        m.f(iServiceComponent, "<this>");
        m.f(named, "named");
        m.f(mode, "mode");
        m.k();
        throw null;
    }

    public static vf.d inject$default(IServiceComponent iServiceComponent, String named, vf.e mode, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            named = "";
        }
        if ((i4 & 2) != 0) {
            mode = vf.e.f34443b;
        }
        m.f(iServiceComponent, "<this>");
        m.f(named, "named");
        m.f(mode, "mode");
        m.k();
        throw null;
    }
}
