package com.unity3d.ads.core.domain.capability;

import android.content.ComponentName;
import android.content.Context;
import cf.n5;
import cf.th;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.List;
import kg.c;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;
import vf.h;
import xf.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkManagerCapabilitiesChecker implements CapabilitiesChecker {
    public static final Companion Companion = new Companion(null);
    private static final int NO_MATCH_FLAGS = 0;
    public static final String STARTUP_PROVIDER_CLASS = "androidx.startup.InitializationProvider";
    public static final String WORK_DATABASE_IMPL = "androidx.work.impl.WorkDatabase_Impl";
    public static final String WORK_MANAGER = "androidx.work.WorkManager";
    private final Context context;
    private final c isClassPresent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.capability.WorkManagerCapabilitiesChecker$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class AnonymousClass1 extends k implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, CapabilitiesCheckerKt.class, "isClassResolvable", "isClassResolvable(Ljava/lang/String;)Z", 1);
        }

        @Override // kg.c
        public final Boolean invoke(String p10) {
            m.f(p10, "p0");
            return Boolean.valueOf(CapabilitiesCheckerKt.isClassResolvable(p10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    public WorkManagerCapabilitiesChecker(Context context, c isClassPresent) {
        m.f(context, "context");
        m.f(isClassPresent, "isClassPresent");
        this.context = context;
        this.isClassPresent = isClassPresent;
    }

    private final boolean isStartupProviderRegistered() {
        Object objI;
        try {
            objI = this.context.getPackageManager().getProviderInfo(new ComponentName(this.context.getPackageName(), STARTUP_PROVIDER_CLASS), 0);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return !(objI instanceof h);
    }

    @Override // com.unity3d.ads.core.domain.capability.CapabilitiesChecker
    public List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> invoke() {
        b bVarR = th.r();
        if (((Boolean) this.isClassPresent.invoke(WORK_MANAGER)).booleanValue()) {
            bVarR.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_WORK_MANAGER);
        }
        if (((Boolean) this.isClassPresent.invoke(WORK_DATABASE_IMPL)).booleanValue()) {
            bVarR.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_WORK_MANAGER_DATABASE_IMPL);
        }
        if (isStartupProviderRegistered()) {
            bVarR.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_ANDROIDX_STARTUP_PROVIDER);
        }
        return th.g(bVarR);
    }

    public /* synthetic */ WorkManagerCapabilitiesChecker(Context context, c cVar, int i4, g gVar) {
        this(context, (i4 & 2) != 0 ? AnonymousClass1.INSTANCE : cVar);
    }
}
