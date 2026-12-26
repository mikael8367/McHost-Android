package com.unity3d.ads.core.domain.capability;

import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface CapabilitiesChecker {
    List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> invoke();
}
