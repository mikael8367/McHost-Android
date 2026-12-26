package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sq0 implements f90, ja1, OnCompleteListener, i51, cn1, ve0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12909b;

    public sq0(int i4, byte b10) {
        this.f12908a = i4;
        switch (i4) {
            case 8:
                this.f12909b = new AtomicBoolean(false);
                break;
            default:
                this.f12909b = new int[2];
                break;
        }
    }

    public JSONObject a(View view) {
        if (view == null) {
            return aw0.a(0, 0, 0, 0);
        }
        int[] iArr = (int[]) this.f12909b;
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(iArr);
        return aw0.a(iArr[0], iArr[1], width, height);
    }

    public void b(String str, rt1 rt1Var) {
        if (rt1Var == null) {
            throw new NullPointerException("provider");
        }
        ((LinkedHashMap) this.f12909b).put(str, rt1Var);
    }

    @Override // com.google.android.gms.internal.ads.i51
    public /* synthetic */ Iterator d(b1.p pVar, CharSequence charSequence) {
        return new f51(pVar, charSequence, (u41) this.f12909b, 0);
    }

    public void e(String str, rt1 rt1Var) {
        b(str, rt1Var);
    }

    public int f() {
        int iOptInt = ((JSONObject) this.f12909b).optInt("media_type", -1);
        if (iOptInt != 0) {
            return iOptInt != 1 ? 3 : 1;
        }
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        switch (this.f12908a) {
            case 2:
                du0 du0Var = (du0) this.f12909b;
                du0Var.f7392m.set(false);
                if ((th2 instanceof bu0) && ((bu0) th2).f6674a == 0) {
                    throw null;
                }
                du0Var.d(true);
                return;
            default:
                return;
        }
    }

    public pt1 h() {
        return new pt1((LinkedHashMap) this.f12909b);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public /* synthetic */ void onComplete(Task task) {
        yy0 yy0Var = (yy0) this.f12909b;
        if (task.isCanceled()) {
            yy0Var.cancel(false);
            return;
        }
        if (task.isSuccessful()) {
            yy0Var.d(task.getResult());
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            throw new IllegalStateException();
        }
        yy0Var.f(exception);
    }

    @Override // com.google.android.gms.internal.ads.cn1
    public Object zza(String str) throws GeneralSecurityException {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            Provider provider = Security.getProvider(strArr[i10]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        int size = arrayList.size();
        Exception exc = null;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            try {
                return ((fn1) this.f12909b).d(str, (Provider) obj);
            } catch (Exception e10) {
                if (exc == null) {
                    exc = e10;
                }
            }
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        Object obj2;
        switch (this.f12908a) {
            case 2:
                du0 du0Var = (du0) this.f12909b;
                if (obj != null) {
                    du0Var.f7390k.a();
                    v7.w1 w1VarJ = du0Var.j(obj);
                    double d10 = !(w1VarJ instanceof h70) ? 0.0d : ((h70) w1VarJ).F;
                    v7.w1 w1VarJ2 = du0Var.j(obj);
                    obj2 = obj;
                    lu0 lu0Var = new lu0(obj2, du0Var.f7397r, d10, w1VarJ2 instanceof h70 ? ((h70) w1VarJ2).G : 2);
                    Queue queue = du0Var.j;
                    synchronized (queue) {
                        queue.add(lu0Var);
                        break;
                    }
                    v7.w1 w1VarJ3 = du0Var.j(obj2);
                    du0Var.f7397r.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (du0Var.f7395p.get()) {
                        z7.d0.f36977l.post(new yo0(du0Var, w1VarJ3));
                    }
                    ScheduledExecutorService scheduledExecutorService = du0Var.f7393n;
                    scheduledExecutorService.execute(new u1(du0Var, jCurrentTimeMillis, w1VarJ3));
                    if (du0Var.f7386f != null) {
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.I)).booleanValue()) {
                            yr0 yr0Var = du0Var.f7394o;
                            mu0 mu0Var = new mu0(du0Var, 4);
                            long jA = lu0Var.a();
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            yr0Var.a(mu0Var, jA);
                        } else {
                            scheduledExecutorService.schedule(new mu0(du0Var, 3), lu0Var.a(), TimeUnit.MILLISECONDS);
                        }
                    } else {
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.I)).booleanValue()) {
                            yr0 yr0Var2 = du0Var.f7394o;
                            mu0 mu0Var2 = new mu0(du0Var);
                            long jA2 = lu0Var.a();
                            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                            yr0Var2.a(mu0Var2, jA2);
                        } else {
                            scheduledExecutorService.schedule(new mu0(du0Var), lu0Var.a(), TimeUnit.MILLISECONDS);
                        }
                    }
                } else {
                    obj2 = obj;
                }
                du0Var.f7392m.set(false);
                if (obj2 == null || du0Var.f7386f == null) {
                    du0Var.d(obj2 == null);
                    return;
                }
                return;
            default:
                i01 i01Var = (i01) obj;
                d01 d01Var = (d01) ((m01) this.f12909b).f10409c;
                synchronized (d01Var.f7084m) {
                    od odVar = d01Var.f7087p;
                    String strZza = i01Var.zza();
                    odVar.c();
                    ((pd) odVar.f6964b).J(strZza);
                    break;
                }
                return;
        }
    }

    public /* synthetic */ sq0(fw1 fw1Var, ku1 ku1Var) {
        this.f12908a = 13;
        this.f12909b = ku1Var;
    }

    public /* synthetic */ sq0(fw1 fw1Var, jy1 jy1Var, fu1 fu1Var) {
        this.f12908a = 12;
        this.f12909b = jy1Var;
    }

    public /* synthetic */ sq0(Object obj, int i4) {
        this.f12908a = i4;
        this.f12909b = obj;
    }

    public sq0(int i4) {
        this.f12908a = 10;
        this.f12909b = hn1.d(i4);
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        switch (this.f12908a) {
            case 1:
                bs0 bs0Var = (bs0) this.f12909b;
                ((fs0) obj).l(bs0Var.f6667b);
                break;
            case 11:
                ((fe) obj).H((sr) this.f12909b);
                break;
            case 12:
                ((gw1) obj).m((jy1) this.f12909b);
                break;
            default:
                ((gw1) obj).h((ku1) this.f12909b);
                break;
        }
    }

    private final void c(Throwable th2) {
    }
}
