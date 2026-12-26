package ga;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import androidx.room.o;
import bb.m;
import com.google.android.gms.tasks.TaskCompletionSource;
import ea.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f22180n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.h f22182b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f22188h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o f22191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f22192m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f22184d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f22185e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f22186f = new Object();
    public final s j = new s(this, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f22190k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22183c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f22189i = new WeakReference(null);

    public h(Context context, a8.h hVar, Intent intent) {
        this.f22181a = context;
        this.f22182b = hVar;
        this.f22188h = intent;
    }

    public static void b(h hVar, fa.e eVar) {
        d dVar = hVar.f22192m;
        a8.h hVar2 = hVar.f22182b;
        ArrayList arrayList = hVar.f22184d;
        int i4 = 0;
        if (dVar != null || hVar.f22187g) {
            if (!hVar.f22187g) {
                eVar.run();
                return;
            } else {
                hVar2.c("Waiting to bind to the service.", new Object[0]);
                arrayList.add(eVar);
                return;
            }
        }
        hVar2.c("Initiate binding to the service.", new Object[0]);
        arrayList.add(eVar);
        o oVar = new o(hVar, 2);
        hVar.f22191l = oVar;
        hVar.f22187g = true;
        if (hVar.f22181a.bindService(hVar.f22188h, oVar, 1)) {
            return;
        }
        hVar2.c("Failed to bind to the service.", new Object[0]);
        hVar.f22187g = false;
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            m mVar = new m("Failed to bind to the service.", 12);
            TaskCompletionSource taskCompletionSource = ((e) obj).f22174a;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(mVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f22180n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f22183c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f22183c, 10);
                    handlerThread.start();
                    map.put(this.f22183c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f22183c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void c() {
        HashSet hashSet = this.f22185e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f22183c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
