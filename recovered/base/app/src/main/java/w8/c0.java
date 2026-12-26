package w8;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.ads.tx0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends tx0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f34740b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e eVar, Looper looper) {
        super(looper, 5);
        this.f34740b = eVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        u uVar;
        e eVar = this.f34740b;
        if (eVar.f34766x.get() != message.arg1) {
            int i4 = message.what;
            if ((i4 == 2 || i4 == 1 || i4 == 7) && (uVar = (u) message.obj) != null) {
                synchronized (uVar) {
                    uVar.f34848a = null;
                }
                e eVar2 = uVar.f34850c;
                synchronized (eVar2.f34754l) {
                    eVar2.f34754l.remove(uVar);
                }
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || i10 == 4 || i10 == 5) && !eVar.r()) {
            u uVar2 = (u) message.obj;
            if (uVar2 != null) {
                synchronized (uVar2) {
                    uVar2.f34848a = null;
                }
                e eVar3 = uVar2.f34850c;
                synchronized (eVar3.f34754l) {
                    eVar3.f34754l.remove(uVar2);
                }
                return;
            }
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            eVar.f34763u = new v8.b(message.arg2, null, null);
            if (!eVar.f34764v && !TextUtils.isEmpty(eVar.n()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(eVar.n());
                    if (!eVar.f34764v) {
                        eVar.u(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            v8.b bVar = eVar.f34763u;
            if (bVar == null) {
                bVar = new v8.b(8, null, null);
            }
            eVar.j.a(bVar);
            System.currentTimeMillis();
            return;
        }
        if (i11 == 5) {
            v8.b bVar2 = eVar.f34763u;
            if (bVar2 == null) {
                bVar2 = new v8.b(8, null, null);
            }
            eVar.j.a(bVar2);
            System.currentTimeMillis();
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            eVar.j.a(new v8.b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i11 == 6) {
            eVar.u(5, null);
            b bVar3 = eVar.f34757o;
            if (bVar3 != null) {
                bVar3.m(message.arg2);
            }
            System.currentTimeMillis();
            eVar.t(5, 1, null);
            return;
        }
        if (i11 == 2 && !eVar.q()) {
            u uVar3 = (u) message.obj;
            if (uVar3 != null) {
                synchronized (uVar3) {
                    uVar3.f34848a = null;
                }
                e eVar4 = uVar3.f34850c;
                synchronized (eVar4.f34754l) {
                    eVar4.f34754l.remove(uVar3);
                }
                return;
            }
            return;
        }
        int i12 = message.what;
        if (i12 != 2 && i12 != 1 && i12 != 7) {
            Log.wtf("GmsClient", s.f0.m(i12, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i12).length() + 34)), new Exception());
            return;
        }
        u uVar4 = (u) message.obj;
        synchronized (uVar4) {
            try {
                bool = uVar4.f34848a;
                if (uVar4.f34849b) {
                    String string = uVar4.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(string);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bool != null) {
            e eVar5 = uVar4.f34853f;
            int i13 = uVar4.f34851d;
            if (i13 != 0) {
                eVar5.u(1, null);
                Bundle bundle = uVar4.f34852e;
                uVar4.b(new v8.b(i13, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!uVar4.a()) {
                eVar5.u(1, null);
                uVar4.b(new v8.b(8, null, null));
            }
        }
        synchronized (uVar4) {
            uVar4.f34849b = true;
        }
        synchronized (uVar4) {
            uVar4.f34848a = null;
        }
        e eVar6 = uVar4.f34850c;
        synchronized (eVar6.f34754l) {
            eVar6.f34754l.remove(uVar4);
        }
    }
}
