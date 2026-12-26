package ia;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap f23692o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f23694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23695c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f23700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f23701i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.room.o f23704m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IInterface f23705n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f23696d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f23697e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f23698f = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ea.s f23702k = new ea.s(this, 2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f23703l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public c(Context context, y yVar, String str, Intent intent, b0 b0Var) {
        this.f23693a = context;
        this.f23694b = yVar;
        this.f23695c = str;
        this.f23700h = intent;
        this.f23701i = b0Var;
    }

    public static void b(c cVar, z zVar) {
        IInterface iInterface = cVar.f23705n;
        y yVar = cVar.f23694b;
        ArrayList arrayList = cVar.f23696d;
        int i4 = 0;
        if (iInterface != null || cVar.f23699g) {
            if (!cVar.f23699g) {
                zVar.run();
                return;
            } else {
                yVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(zVar);
                return;
            }
        }
        yVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(zVar);
        androidx.room.o oVar = new androidx.room.o(cVar, 4);
        cVar.f23704m = oVar;
        cVar.f23699g = true;
        if (cVar.f23693a.bindService(cVar.f23700h, oVar, 1)) {
            return;
        }
        yVar.b("Failed to bind to the service.", new Object[0]);
        cVar.f23699g = false;
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((z) obj).a(new d("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f23692o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f23695c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f23695c, 10);
                    handlerThread.start();
                    map.put(this.f23695c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f23695c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void c(z zVar, TaskCompletionSource taskCompletionSource) {
        a().post(new a0(this, zVar.c(), taskCompletionSource, zVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f23698f) {
            this.f23697e.remove(taskCompletionSource);
        }
        a().post(new b(this, 1));
    }

    public final void e() {
        HashSet hashSet = this.f23697e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f23695c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
