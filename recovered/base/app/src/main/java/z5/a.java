package z5;

import a6.j;
import a6.r;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import b6.k;
import cf.rc;
import h1.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import r5.m;
import r5.v;
import s5.h;
import s5.p;
import t2.c;
import ug.i1;
import w5.b;
import w5.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f, s5.a {
    public static final String F = v.g("SystemFgDispatcher");
    public final HashMap C;
    public final g D;
    public SystemForegroundService E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f36927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c6.a f36928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f36929c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f36930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f36931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f36932f;

    public a(Context context) {
        p pVarD = p.d(context);
        this.f36927a = pVarD;
        this.f36928b = pVarD.f32027d;
        this.f36930d = null;
        this.f36931e = new LinkedHashMap();
        this.C = new HashMap();
        this.f36932f = new HashMap();
        this.D = new g(pVarD.j);
        pVarD.f32029f.a(this);
    }

    public static Intent a(Context context, j jVar, m mVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", jVar.f195a);
        intent.putExtra("KEY_GENERATION", jVar.f196b);
        intent.putExtra("KEY_NOTIFICATION_ID", mVar.f31473a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", mVar.f31474b);
        intent.putExtra("KEY_NOTIFICATION", mVar.f31475c);
        return intent;
    }

    public final void b(Intent intent) {
        if (this.E == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i4 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        j jVar = new j(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        v.e().a(F, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        m mVar = new m(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f36931e;
        linkedHashMap.put(jVar, mVar);
        m mVar2 = (m) linkedHashMap.get(this.f36930d);
        if (mVar2 == null) {
            this.f36930d = jVar;
        } else {
            this.E.f1797d.notify(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i4 |= ((m) ((Map.Entry) it.next()).getValue()).f31474b;
                }
                mVar = new m(mVar2.f31473a, mVar2.f31475c, i4);
            } else {
                mVar = mVar2;
            }
        }
        SystemForegroundService systemForegroundService = this.E;
        int i10 = mVar.f31473a;
        int i11 = mVar.f31474b;
        Notification notification2 = mVar.f31475c;
        systemForegroundService.getClass();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 31) {
            c.g(systemForegroundService, i10, notification2, i11);
        } else if (i12 >= 29) {
            c.f(systemForegroundService, i10, notification2, i11);
        } else {
            systemForegroundService.startForeground(i10, notification2);
        }
    }

    public final void c() {
        this.E = null;
        synchronized (this.f36929c) {
            try {
                Iterator it = this.C.values().iterator();
                while (it.hasNext()) {
                    ((i1) it.next()).cancel(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f36927a.f32029f.f(this);
    }

    @Override // s5.a
    public final void d(j jVar, boolean z2) {
        Map.Entry entry;
        synchronized (this.f36929c) {
            try {
                i1 i1Var = ((r) this.f36932f.remove(jVar)) != null ? (i1) this.C.remove(jVar) : null;
                if (i1Var != null) {
                    i1Var.cancel(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m mVar = (m) this.f36931e.remove(jVar);
        if (jVar.equals(this.f36930d)) {
            if (this.f36931e.size() > 0) {
                Iterator it = this.f36931e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f36930d = (j) entry.getKey();
                if (this.E != null) {
                    m mVar2 = (m) entry.getValue();
                    SystemForegroundService systemForegroundService = this.E;
                    int i4 = mVar2.f31473a;
                    int i10 = mVar2.f31474b;
                    Notification notification = mVar2.f31475c;
                    systemForegroundService.getClass();
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 31) {
                        c.g(systemForegroundService, i4, notification, i10);
                    } else if (i11 >= 29) {
                        c.f(systemForegroundService, i4, notification, i10);
                    } else {
                        systemForegroundService.startForeground(i4, notification);
                    }
                    this.E.f1797d.cancel(mVar2.f31473a);
                }
            } else {
                this.f36930d = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.E;
        if (mVar == null || systemForegroundService2 == null) {
            return;
        }
        v.e().a(F, "Removing Notification (id: " + mVar.f31473a + ", workSpecId: " + jVar + ", notificationType: " + mVar.f31474b);
        systemForegroundService2.f1797d.cancel(mVar.f31473a);
    }

    @Override // w5.f
    public final void e(r rVar, w5.c cVar) {
        if (cVar instanceof b) {
            String str = rVar.f222a;
            v.e().a(F, "Constraints unmet for WorkSpec " + str);
            j jVarK = rc.k(rVar);
            int i4 = ((b) cVar).f34720a;
            p pVar = this.f36927a;
            pVar.f32027d.a(new k(pVar.f32029f, new h(jVarK), true, i4));
        }
    }

    public final void f(int i4, int i10) {
        v.e().f(F, "Foreground service timed out, FGS type: " + i10);
        for (Map.Entry entry : this.f36931e.entrySet()) {
            if (((m) entry.getValue()).f31474b == i10) {
                j jVar = (j) entry.getKey();
                p pVar = this.f36927a;
                pVar.f32027d.a(new k(pVar.f32029f, new h(jVar), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.E;
        if (systemForegroundService != null) {
            systemForegroundService.f1795b = true;
            v.e().a(SystemForegroundService.f1794e, "Shutting down.");
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i4);
        }
    }
}
