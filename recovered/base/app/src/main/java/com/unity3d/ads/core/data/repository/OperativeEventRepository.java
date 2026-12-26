package com.unity3d.ads.core.data.repository;

import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import kotlin.jvm.internal.m;
import xg.k;
import xg.p0;
import xg.r0;
import xg.t0;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OperativeEventRepository {
    private final p0 _operativeEvents;
    private final t0 operativeEvents;

    public OperativeEventRepository() {
        w0 w0VarA = k.a(10, 10, wg.a.f35066b);
        this._operativeEvents = w0VarA;
        this.operativeEvents = new r0(w0VarA);
    }

    public final void addOperativeEvent(OperativeEventRequestOuterClass.OperativeEventRequest operativeEventRequest) {
        m.f(operativeEventRequest, "operativeEventRequest");
        this._operativeEvents.e(operativeEventRequest);
    }

    public final t0 getOperativeEvents() {
        return this.operativeEvents;
    }
}
