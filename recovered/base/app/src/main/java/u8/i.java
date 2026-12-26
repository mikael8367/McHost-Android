package u8;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import s1.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f33357b;

    public /* synthetic */ i(k kVar, int i4) {
        this.f33356a = i4;
        this.f33357b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33356a) {
            case 0:
                k kVar = this.f33357b;
                synchronized (kVar) {
                    if (kVar.f33361a == 1) {
                        kVar.b("Timed out while binding");
                    }
                    break;
                }
                return;
            case 1:
                break;
            default:
                this.f33357b.b("Service disconnected");
                return;
        }
        while (true) {
            k kVar2 = this.f33357b;
            synchronized (kVar2) {
                try {
                    if (kVar2.f33361a != 2) {
                        return;
                    }
                    ArrayDeque arrayDeque = kVar2.f33364d;
                    if (arrayDeque.isEmpty()) {
                        kVar2.d();
                        return;
                    }
                    l lVar = (l) arrayDeque.poll();
                    SparseArray sparseArray = kVar2.f33365e;
                    int i4 = lVar.f33367a;
                    sparseArray.put(i4, lVar);
                    ((ScheduledExecutorService) kVar2.f33366f.f33376d).schedule(new j(0, kVar2, lVar), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(lVar)));
                    }
                    m mVar = kVar2.f33366f;
                    Messenger messenger = kVar2.f33362b;
                    int i10 = lVar.f33369c;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i10;
                    messageObtain.arg1 = i4;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", lVar.a());
                    bundle.putString("pkg", ((Context) mVar.f33375c).getPackageName());
                    bundle.putBundle("data", lVar.f33370d);
                    messageObtain.setData(bundle);
                    try {
                        v vVar = kVar2.f33363c;
                        Messenger messenger2 = (Messenger) vVar.f31915b;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            f fVar = (f) vVar.f31916c;
                            if (fVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            fVar.f33352a.send(messageObtain);
                        }
                    } catch (RemoteException e10) {
                        kVar2.b(e10.getMessage());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
