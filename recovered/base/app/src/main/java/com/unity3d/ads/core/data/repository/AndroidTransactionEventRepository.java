package com.unity3d.ads.core.data.repository;

import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import kotlin.jvm.internal.m;
import xg.k;
import xg.p0;
import xg.r0;
import xg.t0;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidTransactionEventRepository implements TransactionEventRepository {
    private final p0 _transactionEvents;
    private final t0 transactionEvents;

    public AndroidTransactionEventRepository() {
        w0 w0VarA = k.a(10, 10, wg.a.f35066b);
        this._transactionEvents = w0VarA;
        this.transactionEvents = new r0(w0VarA);
    }

    @Override // com.unity3d.ads.core.data.repository.TransactionEventRepository
    public void addTransactionEvent(TransactionEventRequestOuterClass.TransactionEventRequest transactionEventRequest) {
        m.f(transactionEventRequest, "transactionEventRequest");
        this._transactionEvents.e(transactionEventRequest);
    }

    @Override // com.unity3d.ads.core.data.repository.TransactionEventRepository
    public t0 getTransactionEvents() {
        return this.transactionEvents;
    }
}
