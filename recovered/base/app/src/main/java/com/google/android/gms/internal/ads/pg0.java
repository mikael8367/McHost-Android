package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pg0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11653b;

    public /* synthetic */ pg0(Object obj, int i4) {
        this.f11652a = i4;
        this.f11653b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f11652a) {
            case 0:
                zg0 zg0Var = (zg0) this.f11653b;
                ef0 ef0Var = zg0Var.f15669c;
                ef0Var.getClass();
                for (qf0 qf0Var : zg0Var.f15670d) {
                    if (!qf0Var.f12046d && qf0Var.f12045c) {
                        fx1 fx1VarO = qf0Var.f12044b.o();
                        qf0Var.f12044b = new ab.g(5);
                        qf0Var.f12045c = false;
                        ef0Var.e(qf0Var.f12043a, fx1VarO);
                    }
                    aq0 aq0Var = zg0Var.f15668b;
                    aq0Var.getClass();
                    if (aq0Var.f6314a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f11653b;
                dVar.getClass();
                int i4 = message.what;
                if (i4 == 1) {
                    ((un0) dVar.f15912f).a();
                    return true;
                }
                if (i4 == 2) {
                    ((io0) dVar.f15913g).a();
                    return true;
                }
                if (i4 == 3) {
                    ((qo0) dVar.f15914h).a();
                    return true;
                }
                if (i4 != 4) {
                    return false;
                }
                ((vo0) dVar.f15915i).a();
                return true;
        }
    }
}
