package com.unity3d.services;

import ag.a;
import ag.h;
import com.unity3d.services.core.log.DeviceLog;
import ug.a0;
import ug.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class SDKErrorHandler$special$$inlined$CoroutineExceptionHandler$1 extends a implements a0 {
    public SDKErrorHandler$special$$inlined$CoroutineExceptionHandler$1(z zVar) {
        super(zVar);
    }

    @Override // ug.a0
    public void handleException(h hVar, Throwable th2) {
        DeviceLog.error("SDKErrorHandler encountered an exception: %s", th2);
    }
}
