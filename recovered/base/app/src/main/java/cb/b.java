package cb;

import android.app.Activity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import cf.n5;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import qf.w4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements h, OnCompleteListener, l7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3094e;

    public /* synthetic */ b(com.google.android.gms.internal.consent_sdk.d dVar, Iterable iterable, d7.i iVar, long j) {
        this.f3090a = 3;
        this.f3091b = dVar;
        this.f3094e = iterable;
        this.f3093d = iVar;
        this.f3092c = j;
    }

    @Override // l7.b
    public Object a() {
        com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f3091b;
        Iterable iterable = (Iterable) this.f3094e;
        d7.i iVar = (d7.i) this.f3093d;
        k7.i iVar2 = (k7.i) ((k7.d) dVar.f15909c);
        iVar2.getClass();
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + k7.i.n0(iterable);
            SQLiteDatabase sQLiteDatabaseK = iVar2.k();
            sQLiteDatabaseK.beginTransaction();
            try {
                sQLiteDatabaseK.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseK.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        iVar2.l0(cursorRawQuery.getInt(0), g7.c.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseK.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseK.setTransactionSuccessful();
                sQLiteDatabaseK.endTransaction();
            } catch (Throwable th3) {
                sQLiteDatabaseK.endTransaction();
                throw th3;
            }
        }
        iVar2.Q(new k7.f(((m7.a) dVar.f15913g).b() + this.f3092c, iVar));
        return null;
    }

    @Override // cb.h
    public ScheduledFuture b(xc.c cVar) {
        switch (this.f3090a) {
            case 0:
                g gVar = (g) this.f3091b;
                Runnable runnable = (Runnable) this.f3094e;
                return gVar.f3113b.schedule(new e(gVar, runnable, cVar, 1), this.f3092c, (TimeUnit) this.f3093d);
            default:
                g gVar2 = (g) this.f3091b;
                Callable callable = (Callable) this.f3094e;
                return gVar2.f3113b.schedule(new f(0, gVar2, callable, cVar), this.f3092c, (TimeUnit) this.f3093d);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task request) {
        Object objI;
        Activity activity = (Activity) this.f3091b;
        hf.l lVar = (hf.l) this.f3094e;
        fa.d dVar = (fa.d) this.f3093d;
        m.f(request, "request");
        hf.i.f23412a = false;
        boolean zIsSuccessful = request.isSuccessful();
        if (!zIsSuccessful) {
            hf.i.f23413b = SystemClock.elapsedRealtime() + 600000;
        }
        boolean z2 = !activity.isFinishing() && activity.hasWindowFocus();
        if (zIsSuccessful && z2) {
            try {
                objI = dVar.a(activity, (fa.a) request.getResult());
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                return;
            }
            activity.getSharedPreferences("rating_prompt", 0).edit().putInt("asked_count", lVar.f23423a + 1).putLong("last_asked_at", this.f3092c).apply();
            w4 w4Var = w4.f31098a;
            activity.getSharedPreferences("retention_signals", 0).edit().remove("friends_moment_at").apply();
            a8.g gVar = ff.f.f21752a;
            ff.f.h("rating_review_requested");
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, long j, Object obj3, int i4) {
        this.f3090a = i4;
        this.f3091b = obj;
        this.f3094e = obj2;
        this.f3092c = j;
        this.f3093d = obj3;
    }
}
