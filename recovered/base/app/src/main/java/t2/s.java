package t2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f32804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f32805c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f32806d = new HashSet();

    public s(Context context) {
        this.f32803a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f32804b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(r rVar) {
        boolean z2;
        ArrayDeque arrayDeque = rVar.f32801d;
        ComponentName componentName = rVar.f32798a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (rVar.f32799b) {
            z2 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f32803a;
            boolean zBindService = context.bindService(component, this, 33);
            rVar.f32799b = zBindService;
            if (zBindService) {
                rVar.f32802e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z2 = rVar.f32799b;
        }
        if (!z2 || rVar.f32800c == null) {
            b(rVar);
            return;
        }
        while (true) {
            p pVar = (p) arrayDeque.peek();
            if (pVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + pVar);
                }
                pVar.a(rVar.f32800c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e10) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e10);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(rVar);
    }

    public final void b(r rVar) {
        ComponentName componentName = rVar.f32798a;
        ArrayDeque arrayDeque = rVar.f32801d;
        Handler handler = this.f32804b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i4 = rVar.f32802e;
        int i10 = i4 + 1;
        rVar.f32802e = i10;
        if (i10 <= 6) {
            int i11 = (1 << i4) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i11 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i11);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + rVar.f32802e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i4 = message.what;
        c.c cVar = null;
        if (i4 == 0) {
            p pVar = (p) message.obj;
            String string = Settings.Secure.getString(this.f32803a.getContentResolver(), "enabled_notification_listeners");
            synchronized (t.f32807c) {
                if (string != null) {
                    try {
                        if (!string.equals(t.f32808d)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            t.f32809e = hashSet2;
                            t.f32808d = string;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                hashSet = t.f32809e;
            }
            if (!hashSet.equals(this.f32806d)) {
                this.f32806d = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.f32803a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.f32805c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f32805c.put(componentName2, new r(componentName2));
                    }
                }
                Iterator it = this.f32805c.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        r rVar = (r) entry.getValue();
                        if (rVar.f32799b) {
                            this.f32803a.unbindService(this);
                            rVar.f32799b = false;
                        }
                        rVar.f32800c = null;
                        it.remove();
                    }
                }
            }
            for (r rVar2 : this.f32805c.values()) {
                rVar2.f32801d.add(pVar);
                a(rVar2);
            }
        } else if (i4 == 1) {
            q qVar = (q) message.obj;
            ComponentName componentName3 = qVar.f32796a;
            IBinder iBinder = qVar.f32797b;
            r rVar3 = (r) this.f32805c.get(componentName3);
            if (rVar3 != null) {
                int i10 = c.b.f2921a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(c.c.f2922k);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c.c)) {
                        c.a aVar = new c.a();
                        aVar.f2920a = iBinder;
                        cVar = aVar;
                    } else {
                        cVar = (c.c) iInterfaceQueryLocalInterface;
                    }
                }
                rVar3.f32800c = cVar;
                rVar3.f32802e = 0;
                a(rVar3);
                return true;
            }
        } else if (i4 == 2) {
            r rVar4 = (r) this.f32805c.get((ComponentName) message.obj);
            if (rVar4 != null) {
                if (rVar4.f32799b) {
                    this.f32803a.unbindService(this);
                    rVar4.f32799b = false;
                }
                rVar4.f32800c = null;
                return true;
            }
        } else {
            if (i4 != 3) {
                return false;
            }
            r rVar5 = (r) this.f32805c.get((ComponentName) message.obj);
            if (rVar5 != null) {
                a(rVar5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f32804b.obtainMessage(1, new q(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f32804b.obtainMessage(2, componentName).sendToTarget();
    }
}
