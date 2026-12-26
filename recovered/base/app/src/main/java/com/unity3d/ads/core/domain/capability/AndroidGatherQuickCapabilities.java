package com.unity3d.ads.core.domain.capability;

import af.y;
import cf.j5;
import com.google.protobuf.kotlin.DslList;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.QuickCapabilitiesKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.m;
import vf.d;
import wf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGatherQuickCapabilities implements GatherQuickCapabilities {
    private final d capabilities$delegate;
    private final List<CapabilitiesChecker> checkers;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidGatherQuickCapabilities(List<? extends CapabilitiesChecker> checkers) {
        m.f(checkers, "checkers");
        this.checkers = checkers;
        this.capabilities$delegate = j5.z(new y(this, 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializationRequestOuterClass.QuickCapabilities.Android capabilities_delegate$lambda$2(AndroidGatherQuickCapabilities androidGatherQuickCapabilities) {
        QuickCapabilitiesKt quickCapabilitiesKt = QuickCapabilitiesKt.INSTANCE;
        QuickCapabilitiesKt.AndroidKt.Dsl.Companion companion = QuickCapabilitiesKt.AndroidKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Android.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.Android.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        QuickCapabilitiesKt.AndroidKt.Dsl dsl_create = companion._create(builderNewBuilder);
        DslList capabilities = dsl_create.getCapabilities();
        List<CapabilitiesChecker> list = androidGatherQuickCapabilities.checkers;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            r.Y(((CapabilitiesChecker) it.next()).invoke(), arrayList);
        }
        dsl_create.addAllCapabilities(capabilities, wf.m.f0(arrayList));
        return dsl_create._build();
    }

    private final InitializationRequestOuterClass.QuickCapabilities.Android getCapabilities() {
        return (InitializationRequestOuterClass.QuickCapabilities.Android) this.capabilities$delegate.getValue();
    }

    @Override // com.unity3d.ads.core.domain.capability.GatherQuickCapabilities
    public InitializationRequestOuterClass.QuickCapabilities.Android invoke() {
        return getCapabilities();
    }
}
