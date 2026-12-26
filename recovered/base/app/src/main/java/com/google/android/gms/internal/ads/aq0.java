package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class aq0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f6313b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f6314a;

    public aq0(Handler handler) {
        this.f6314a = handler;
    }

    public static /* synthetic */ void h(xp0 xp0Var) {
        ArrayList arrayList = f6313b;
        synchronized (arrayList) {
            try {
                if (arrayList.size() < 50) {
                    arrayList.add(xp0Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static xp0 i() {
        xp0 xp0Var;
        ArrayList arrayList = f6313b;
        synchronized (arrayList) {
            try {
                xp0Var = arrayList.isEmpty() ? new xp0() : (xp0) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xp0Var;
    }

    public final boolean a() {
        return this.f6314a.hasMessages(37);
    }

    public final xp0 b(int i4) {
        xp0 xp0VarI = i();
        xp0VarI.f14615a = this.f6314a.obtainMessage(i4);
        return xp0VarI;
    }

    public final xp0 c(int i4, Object obj) {
        xp0 xp0VarI = i();
        xp0VarI.f14615a = this.f6314a.obtainMessage(i4, obj);
        return xp0VarI;
    }

    public final boolean d(xp0 xp0Var) {
        Message message = xp0Var.f14615a;
        message.getClass();
        boolean zSendMessageAtFrontOfQueue = this.f6314a.sendMessageAtFrontOfQueue(message);
        xp0Var.f14615a = null;
        h(xp0Var);
        return zSendMessageAtFrontOfQueue;
    }

    public final boolean e(int i4) {
        return this.f6314a.sendEmptyMessage(i4);
    }

    public final void f(int i4) {
        this.f6314a.removeMessages(i4);
    }

    public final boolean g(Runnable runnable) {
        return this.f6314a.post(runnable);
    }
}
