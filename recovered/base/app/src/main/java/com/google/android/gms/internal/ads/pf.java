package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.NetworkCapabilities;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pf implements of {
    public static volatile hg S = null;
    public static final Object T = new Object();
    public static boolean U = false;
    public static long V;
    public static vf W;
    public static pg X;
    public static e2 Y;
    public static zq0 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static dl0 f11636a0;
    public double F;
    public double G;
    public double H;
    public float I;
    public float J;
    public float K;
    public float L;
    public final DisplayMetrics O;
    public final e9 P;
    public final b1.p Q;
    public mg R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MotionEvent f11637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f11638b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11639c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11640d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11641e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11642f = 0;
    public long C = 0;
    public long D = 0;
    public long E = 0;
    public boolean M = false;
    public boolean N = false;

    public pf(Context context, b1.p pVar) {
        try {
            ef.a();
            this.O = context.getResources().getDisplayMetrics();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.P3)).booleanValue()) {
                this.P = new e9();
            }
        } catch (Throwable unused) {
        }
        new HashMap();
        this.Q = pVar;
    }

    public static hg n(Context context, boolean z2) {
        if (S == null) {
            synchronized (T) {
                try {
                    if (S == null) {
                        hg hgVarA = hg.a(context, z2, f11636a0);
                        if (hgVarA.f8648n) {
                            try {
                                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15262w4)).booleanValue()) {
                                    hgVarA.c("bfw5IHsKaCfsUR8ZsMZaZX2nD1/L2wbGGcnXyH/M2lJLhchh0T+80186x5aftws2", "i8mAdwbsd68hBaSQrE+z2u+th3TYAPVhYQrCCL6Gk2A=", new Class[0]);
                                }
                            } catch (IllegalStateException unused) {
                            }
                            hgVarA.c("12aV5CsAoy5fVyoKI8rv1Fb9/odLGOnRl5PggltGjYjyyskhW5fwpVEWgWmYsJQu", "XIsUH/ICKFxo+Zu8mpDkLnONAiVOrcYjrRZjBOznm+M=", Context.class);
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.A4)).booleanValue()) {
                                hgVarA.c("Dsuuh9zFUNR9eujY9ForFH3HnvHSyJZ6IpD+mYwKs8+2A4HbkgDuy2K4/YuRYYuE", "Pl1vP1sFHPI7fmZyCJQA2haTl6Y/gtqwJVzNcK/duUw=", new Class[0]);
                            }
                            hgVarA.c("1bSMI9gtrb/6DFih4hkOd9khQZ24/v9AA5GSj7Q51UAxl5p5xEQJQqApre3l/qe1", "sKQcJmt2Y5CCra93mMKp8imJbWnEO7kxeAvbY1EsgKo=", Context.class);
                            hgVarA.c("OMIkKkze+2oS5rKE0AgnXxEyEgkFs1kR2zAHokfUBSjbvOKi2WmToSQD7cE9iakR", "JlWZq3R71evFvCoApPRiHmYv3OARdN7jQdew17n0tIs=", Context.class);
                            hgVarA.c("fUOZxUYRWSrmCYljRXALaL4mtJY2kforh1a9OtEVbPk4fsIvQVwzLFav+rB7f2tx", "fWNSdz1TkY6OkzXsM9q0GiRgZuxFRMq5z60cr8yn5EA=", Context.class);
                            hgVarA.c("iRn9mXRBQFygYtwSEOdoYDhrSS0taZLlsRBLj4dS5mtUOXsnmQdi372xgnOVvbyG", "y6ljlrSa0fq6gt6x8YEbpSYBGVIsTMQBTIn4PX93OQU=", Context.class);
                            Class cls = Boolean.TYPE;
                            hgVarA.c("oV5C//Ksoskol477gFUb2RWueLgQXI+NjeJFuX7QNxfQYH3xMswhWcYG8FvnmINo", "Gm5Esq6QJvfaQzK+JcnYzv9G4I8+p+Ggtol6TUc2QQc=", Context.class, cls);
                            hgVarA.c("O8qfkV4xiwXPHiRd2hJ4MmfnNAmVkjY5RlomMTcyKvcjXsKUKdcw5SdTGzigSGvF", "Ho2oXpvwAH2wkTK/qQg7551UqKcxBHGQPl8v/EyXYgQ=", Context.class);
                            hgVarA.c("FyVzDtLpepPODM8rHCqlpJ7mRF4hOLizoQ7m+OELl5heeUSWM0ddA07DvIt274Yp", "Ze5bQm636R9gguAR8HfthID2Ye3jtW2CtZF5SdDl7G4=", Context.class);
                            hgVarA.c("1WS46w6qhkjg1yOC9LTNOop94+h8drfE/O3fC8dzVsG5k2MkfCMstnaKyykUqjSN", "+/4LPu3KTzAdgyypjgq+RhO2PMLvLQ0ssyh7FFHX9HU=", MotionEvent.class, DisplayMetrics.class);
                            hgVarA.c("Jcq9U2mtFVanVe7guIv467FNLJrv5fSCoJDBA+m1ih0PmlNWGbWlNpgr0CfNhKXj", "lfTSaeHgGXcPM+R6RHTujE6IyLkRM6nPU3+Ji2AWDI4=", MotionEvent.class, DisplayMetrics.class);
                            hgVarA.c("GN3pwajeSKC9vStuq8/7toSg5Hl8NuHCGYd/lap9KB2W9wK7JFaYvfpiW9ms3dza", "qP7oA5YZCnlM0GasGhjRykxMC65mV5SDJ64BQ3cUrQM=", new Class[0]);
                            hgVarA.c("a1bl2YBsMX8ZEuh7Sv9mAYHDtkJKMbhmkeCE0yHazhDqHtE6BFZ+lcW5byAL/cKe", "lj7uKl20Z39le8FFlGLjX0UxKMr0Ru+oOKgfaN7408I=", new Class[0]);
                            hgVarA.c("2b0e/8kjL/JJaZQF+qskNLXwBtDvq9td5KivSMoLh+S5/XNjSHz7CAAxVtNPdCQT", "bgWvsXamVnI491RFt5WDaLbzxI4oxEjQdP0Cd+Kk7dY=", new Class[0]);
                            hgVarA.c("eyBYeoGjEgfxCFt0zBq150mjeuYBZZfRFjwfGjyxK5zsnU3NgxYxzLWRWzJttpW0", "PgfPBTz/xAC8BcaE7LzXUISk9rXlu5fG+DY0yfrGG7A=", new Class[0]);
                            hgVarA.c("/JTivgRoct9ikgssPIiQVzCI0kNPYiayO78jO5/dem1ZrF7Yt5UwETss7pIj1ois", "vigwgBhnlQhzvrsrA0nJteS1TlzLnPhKS3FDHvdvPUw=", new Class[0]);
                            hgVarA.c("yqbsjshUWeXWCmXix2S4X8f061MbNeryT6W/PbupOEHLPKjx/EpzXhDLNyWloRp7", "cftsF+P0KaORnSr1rqTMLuenqLHeL16vZ1HXshLqxJc=", new Class[0]);
                            hgVarA.c("5tUk9VxyvTk3voVA19VssXEpkgkE0rID8yw+7qBRH7R71EgY9frXFegVq0zGNcs6", "aaiDbhpe3WNQUBV6TnvkJc6bxYe8eeWPm6eGk9+g6C8=", Context.class, cls, String.class);
                            hgVarA.c("GZf/veAWBQM0/jbyrn8H67cJiuqpXpAd+9T53BBfmWzP5T3uqttu9ou0WokFZSq8", "O4B/kAjR/YQMOddpgzIrgUcoaK62iIn/Qlm3PN6Mw/o=", StackTraceElement[].class);
                            hgVarA.c("VzDqK2Qhy8m7H6PB3RHMrYQm7t7BOqRME2wj8aNqSR2BjSd40n1j7ifz58mO7qiY", "hfynBEe6dOlNQP0Wi5l4Y33EmMRACcuQi8Wz4tphvls=", View.class, DisplayMetrics.class, cls, cls);
                            hgVarA.c("+itqyWABhjkXWCrP+LwEc7+wh38E9mu5dWERZiHrTPoJ6fPCVtHVwfYISIenqwzi", "LLeJbxD3ywwWaUj9EY4DZz0z20ls4UWdNUANUE/kGMo=", Context.class, cls);
                            hgVarA.c("QyYMDi1LgA5BLpFAKlMkwtyQ7ImSzOvajxXj984RYUAaZnlZhFCfUXIG8OVC2W7R", "1ge5AUvIi0iL/j5B0zvENe2mm1b5DmQtOieWYx8cLeo=", View.class, Activity.class, cls);
                            Class cls2 = Long.TYPE;
                            hgVarA.c("uSD+CiV7I7tsadG9ogkeFViGtrSRVJxupLuHakWX5hwAfRBTyhysGKuyr4wnj+1s", "ixbxgJnXLn8A0/JkQkN6ZoXaTnLM2gufE7Jz4GvMA7k=", cls2);
                            hgVarA.c("3AhSPry/E1fYNbnF2O83WMVkZBW0B8/z3oPj99Oii/90cvunh/rZO+lax0shEYak", "OKFACVZrXxQ1sI0SAr7pfIH1wzltllJwYiKIbizZ+ng=", new Class[0]);
                            hgVarA.c("jEkShiaVCdbWK5K8KFjNS1GKPCqZ+IFEh2TRJcT/Iu2xFgvEe75qCwilibBDhYE9", "KKcbzxEcE2MWwd1xH2pvw3sTr922MugNg6p/ZAuVV8s=", Context.class);
                            hgVarA.c("mvEeCdbKl0UtetArsSPQA7SJ2bQ+/xbTKTNUfbWs4GUJ+C8cYcWlIBETlZPzous2", "HNEOxj5vLj+LgSL0J7uuzLYxZkAV3VVT7cUL+NRJ4IQ=", Context.class);
                            hgVarA.c("doPNhtWFgjK86AYDqjLnkjmRU6pVmlnTYvKAFVlvd1J+haSnVQfplqwhHFumdMPj", "JZhG+MCqbcF5vZPXuiPwkxfhXvLZOSaUPhCvw50g47U=", NetworkCapabilities.class, cls2, cls2);
                            hgVarA.c("GPSX0oVi73Ib8ecKWrSO3VUHY/Mu2TTTkcz/0tATF/nBEKf0stmuRgI/3NEubSXp", "0ZzYmiv0qxgWNUCiGggnRm3zxanwNQmqihAv5i6tqkg=", List.class);
                            hgVarA.c("E/sg0vUYFi5Bw2LDcnUx8YELJ5gJbWpKSsyXBS4wtTA0vM6aRXc8TfjEIpMXOBOU", "C6Zx/ReDfes3xuOLYM/P73Od5EVB6nq/3rtPt/P4yDY=", cls2, cls2, cls2, cls2);
                        }
                        S = hgVarA;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return S;
    }

    public static ig p(hg hgVar, MotionEvent motionEvent, DisplayMetrics displayMetrics) throws bg {
        Method methodD = hgVar.d("1WS46w6qhkjg1yOC9LTNOop94+h8drfE/O3fC8dzVsG5k2MkfCMstnaKyykUqjSN", "+/4LPu3KTzAdgyypjgq+RhO2PMLvLQ0ssyh7FFHX9HU=");
        if (methodD == null || motionEvent == null) {
            throw new bg();
        }
        try {
            return new ig((String) methodD.invoke(null, motionEvent, displayMetrics));
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new bg(e10);
        }
    }

    public static final void r(List list) {
        ExecutorService executorService;
        if (S == null || (executorService = S.f8637b) == null || list.isEmpty()) {
            return;
        }
        try {
            executorService.invokeAll(list, ((Long) v7.r.f34166e.f34169c.a(yl.E3)).longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            char[] cArr = jg.f9393a;
            StringWriter stringWriter = new StringWriter();
            e10.printStackTrace(new PrintWriter(stringWriter));
            Log.d("pf", "class methods got exception: " + stringWriter.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final synchronized void a(int i4, int i10, int i11) {
        try {
            if (this.f11637a != null) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.B3)).booleanValue()) {
                    m();
                } else {
                    this.f11637a.recycle();
                }
            }
            DisplayMetrics displayMetrics = this.O;
            if (displayMetrics != null) {
                float f10 = displayMetrics.density;
                this.f11637a = MotionEvent.obtain(0L, i11, 1, i4 * f10, i10 * f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0);
            } else {
                this.f11637a = null;
            }
            this.N = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final synchronized void b(MotionEvent motionEvent) {
        Long l10;
        try {
            if (this.M) {
                m();
                this.M = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.F = 0.0d;
                this.G = motionEvent.getRawX();
                this.H = motionEvent.getRawY();
            } else if (action == 1 || action == 2) {
                double rawX = motionEvent.getRawX();
                double rawY = motionEvent.getRawY();
                double d10 = rawX - this.G;
                double d11 = rawY - this.H;
                this.F += Math.sqrt((d11 * d11) + (d10 * d10));
                this.G = rawX;
                this.H = rawY;
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                try {
                    if (action2 == 1) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        this.f11637a = motionEventObtain;
                        LinkedList linkedList = this.f11638b;
                        linkedList.add(motionEventObtain);
                        if (linkedList.size() > 6) {
                            ((MotionEvent) linkedList.remove()).recycle();
                        }
                        this.f11641e++;
                        this.C = l(new Throwable().getStackTrace());
                    } else if (action2 == 2) {
                        this.f11640d += (long) (motionEvent.getHistorySize() + 1);
                        ig igVarK = k(motionEvent);
                        Long l11 = igVarK.f9042r0;
                        if (l11 != null && igVarK.f9045u0 != null) {
                            this.D = l11.longValue() + igVarK.f9045u0.longValue() + this.D;
                        }
                        if (this.O != null && (l10 = igVarK.f9043s0) != null && igVarK.f9046v0 != null) {
                            this.E = l10.longValue() + igVarK.f9046v0.longValue() + this.E;
                        }
                    } else if (action2 == 3) {
                        this.f11642f++;
                    }
                } catch (bg unused) {
                }
            } else {
                this.I = motionEvent.getX();
                this.J = motionEvent.getY();
                this.K = motionEvent.getRawX();
                this.L = motionEvent.getRawY();
                this.f11639c++;
            }
            this.N = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String c(Context context, String str, View view, Activity activity) {
        return o(context, str, 3, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String d(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void e(StackTraceElement[] stackTraceElementArr) {
        e9 e9Var;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.P3)).booleanValue() || (e9Var = this.P) == null) {
            return;
        }
        e9Var.f7592a = new ArrayList(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String f(Context context) {
        char[] cArr = jg.f9393a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return o(context, null, 1, null, null);
        }
        throw new IllegalStateException("The caller must not be called from the UI thread.");
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void g(View view) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.H3)).booleanValue()) {
            if (this.R == null) {
                hg hgVar = S;
                this.R = new mg(hgVar.f8636a, hgVar.f8649o);
            }
            this.R.a(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String h(Context context, String str, View view) {
        return o(context, str, 3, view, null);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String i(Context context, View view, Activity activity) {
        return o(context, null, 2, view, activity);
    }

    public final zd j(Context context) {
        long j;
        pg pgVar = X;
        if (pgVar != null && pgVar.f11651d) {
            pgVar.f11649b = System.currentTimeMillis();
        }
        e2 e2Var = Y;
        e2Var.f7515b = e2Var.f7514a;
        e2Var.f7514a = SystemClock.uptimeMillis();
        zd zdVarH0 = ne.H0();
        b1.p pVar = this.Q;
        String str = (String) pVar.f1847b;
        if (!TextUtils.isEmpty(str)) {
            zdVarH0.c();
            ((ne) zdVarH0.f6964b).K0(str);
        }
        hg hgVarN = n(context, pVar.f1846a);
        if (hgVarN.f8637b != null) {
            int iE = hgVarN.e();
            ArrayList arrayList = new ArrayList();
            if (hgVarN.f8648n) {
                arrayList.add(new sg(hgVarN, zdVarH0, iE, context, (vd) pVar.f1848c, Z));
                arrayList.add(new ug(hgVarN, zdVarH0, V, iE));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 3));
                arrayList.add(new qg(hgVarN, zdVarH0, iE, context));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 4));
                arrayList.add(new rg(hgVarN, zdVarH0, iE, context));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 7));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 9));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 10));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 0));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 2));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 13));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 6));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 12));
                arrayList.add(new xg(hgVarN, zdVarH0, iE));
                pg pgVar2 = X;
                long j10 = -1;
                if (pgVar2 != null) {
                    long j11 = pgVar2.f11651d ? pgVar2.f11649b - pgVar2.f11648a : -1L;
                    long j12 = pgVar2.f11650c;
                    pgVar2.f11650c = -1L;
                    j10 = j11;
                    j = j12;
                } else {
                    j = -1;
                }
                arrayList.add(new wg(hgVarN, zdVarH0, iE, W, j10, j));
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 11));
                tg tgVar = new tg(hgVarN, "mvEeCdbKl0UtetArsSPQA7SJ2bQ+/xbTKTNUfbWs4GUJ+C8cYcWlIBETlZPzous2", "HNEOxj5vLj+LgSL0J7uuzLYxZkAV3VVT7cUL+NRJ4IQ=", zdVarH0, iE, 76, 8);
                zdVarH0 = zdVarH0;
                arrayList.add(tgVar);
                arrayList.add(new tg(hgVarN, zdVarH0, iE, 5));
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.A4)).booleanValue()) {
                    tg tgVar2 = new tg(hgVarN, "Dsuuh9zFUNR9eujY9ForFH3HnvHSyJZ6IpD+mYwKs8+2A4HbkgDuy2K4/YuRYYuE", "Pl1vP1sFHPI7fmZyCJQA2haTl6Y/gtqwJVzNcK/duUw=", zdVarH0, iE, 82, 1);
                    zdVarH0 = zdVarH0;
                    arrayList.add(tgVar2);
                }
            } else {
                zdVarH0.i(16384L);
            }
            r(arrayList);
        }
        return zdVarH0;
    }

    public final ig k(MotionEvent motionEvent) throws bg {
        Method methodD = S.d("Jcq9U2mtFVanVe7guIv467FNLJrv5fSCoJDBA+m1ih0PmlNWGbWlNpgr0CfNhKXj", "lfTSaeHgGXcPM+R6RHTujE6IyLkRM6nPU3+Ji2AWDI4=");
        if (methodD == null || motionEvent == null) {
            throw new bg();
        }
        try {
            return new ig((String) methodD.invoke(null, motionEvent, this.O));
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new bg(e10);
        }
    }

    public final long l(StackTraceElement[] stackTraceElementArr) throws bg {
        Method methodD = S.d("GZf/veAWBQM0/jbyrn8H67cJiuqpXpAd+9T53BBfmWzP5T3uqttu9ou0WokFZSq8", "O4B/kAjR/YQMOddpgzIrgUcoaK62iIn/Qlm3PN6Mw/o=");
        if (methodD == null || stackTraceElementArr == null) {
            throw new bg();
        }
        try {
            return new tf((String) methodD.invoke(null, stackTraceElementArr)).f13222p0.longValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new bg(e10);
        }
    }

    public final void m() {
        this.C = 0L;
        this.f11639c = 0L;
        this.f11640d = 0L;
        this.f11641e = 0L;
        this.f11642f = 0L;
        this.D = 0L;
        this.E = 0L;
        LinkedList linkedList = this.f11638b;
        if (linkedList.isEmpty()) {
            MotionEvent motionEvent = this.f11637a;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            linkedList.clear();
        }
        this.f11637a = null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128 A[Catch: Exception -> 0x0189, TryCatch #3 {Exception -> 0x0189, blocks: (B:70:0x0119, B:73:0x0128, B:75:0x013a, B:77:0x015c, B:86:0x0174, B:76:0x0152, B:96:0x018c), top: B:114:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x013a A[Catch: Exception -> 0x0189, TryCatch #3 {Exception -> 0x0189, blocks: (B:70:0x0119, B:73:0x0128, B:75:0x013a, B:77:0x015c, B:86:0x0174, B:76:0x0152, B:96:0x018c), top: B:114:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0152 A[Catch: Exception -> 0x0189, TryCatch #3 {Exception -> 0x0189, blocks: (B:70:0x0119, B:73:0x0128, B:75:0x013a, B:77:0x015c, B:86:0x0174, B:76:0x0152, B:96:0x018c), top: B:114:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final String o(Context context, String str, int i4, View view, Activity activity) {
        nf nfVar;
        String str2;
        boolean z2;
        Exception exc;
        zd zdVarH0;
        int i10;
        char c10;
        ?? r10;
        ?? r11;
        int i11;
        ?? r12;
        int i12;
        int i13;
        int i14;
        ze zeVarB;
        byte[] bArrB;
        String strEncodeToString;
        int i15;
        int i16;
        int i17;
        int i18 = i4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.D3)).booleanValue();
        if (zBooleanValue) {
            nfVar = S != null ? S.f8645k : null;
            str2 = "be";
        } else {
            nfVar = null;
            str2 = null;
        }
        try {
            if (i18 == 3) {
                try {
                    pg pgVar = X;
                    if (pgVar != null && pgVar.f11651d) {
                        pgVar.f11649b = System.currentTimeMillis();
                    }
                    e2 e2Var = Y;
                    e2Var.f7521h = e2Var.f7520g;
                    e2Var.f7520g = SystemClock.uptimeMillis();
                    zdVarH0 = ne.H0();
                    b1.p pVar = this.Q;
                    String str3 = (String) pVar.f1847b;
                    if (!TextUtils.isEmpty(str3)) {
                        zdVarH0.c();
                        ((ne) zdVarH0.f6964b).K0(str3);
                    }
                    int i19 = 2;
                    q(n(context, pVar.f1846a), zdVarH0, view, activity, true, context);
                    try {
                        this.M = true;
                        i16 = 1002;
                        i17 = i19;
                    } catch (Exception e10) {
                        exc = e10;
                        z2 = true;
                        i10 = i19;
                        if (zBooleanValue) {
                            c10 = 3;
                            r10 = i18;
                        } else {
                            c10 = 3;
                            r10 = i18;
                        }
                        r11 = r10;
                        i13 = i10;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (zdVarH0 != null) {
                            try {
                                if (((ne) zdVarH0.e()).d(null) != 0) {
                                    ne neVar = (ne) zdVarH0.e();
                                    Charset charset = ef.f7635a;
                                    zeVarB = ef.b(str, neVar.b());
                                    if (zeVarB == null) {
                                        zd zdVarH1 = ne.H0();
                                        zdVarH1.i(4096L);
                                        bArrB = ef.d(str, z2, ((ne) zdVarH1.e()).b());
                                    } else {
                                        bArrB = ((af) zeVarB.e()).b();
                                    }
                                    strEncodeToString = Base64.encodeToString(bArrB, 11);
                                    if (zBooleanValue) {
                                        return strEncodeToString;
                                    }
                                    return strEncodeToString;
                                }
                            } catch (Exception e11) {
                                e = e11;
                            }
                        }
                        return Integer.toString(5);
                    }
                } catch (Exception e12) {
                    e = e12;
                    i10 = 2;
                    z2 = true;
                    exc = e;
                    zdVarH0 = null;
                    if (zBooleanValue) {
                        c10 = 3;
                        r10 = i18;
                    } else {
                        c10 = 3;
                        r10 = i18;
                    }
                    r11 = r10;
                    i13 = i10;
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (zdVarH0 != null) {
                        if (((ne) zdVarH0.e()).d(null) != 0) {
                            ne neVar2 = (ne) zdVarH0.e();
                            Charset charset2 = ef.f7635a;
                            zeVarB = ef.b(str, neVar2.b());
                            if (zeVarB == null) {
                                zd zdVarH2 = ne.H0();
                                zdVarH2.i(4096L);
                                bArrB = ef.d(str, z2, ((ne) zdVarH2.e()).b());
                            } else {
                                bArrB = ((af) zeVarB.e()).b();
                            }
                            strEncodeToString = Base64.encodeToString(bArrB, 11);
                            if (zBooleanValue) {
                                return strEncodeToString;
                            }
                            return strEncodeToString;
                        }
                    }
                    return Integer.toString(5);
                }
            } else {
                int i20 = 2;
                if (i18 == 2) {
                    pg pgVar2 = X;
                    if (pgVar2 != null && pgVar2.f11651d) {
                        pgVar2.f11649b = System.currentTimeMillis();
                    }
                    Y.b(context, view);
                    zdVarH0 = ne.H0();
                    b1.p pVar2 = this.Q;
                    String str4 = (String) pVar2.f1847b;
                    zdVarH0.c();
                    ((ne) zdVarH0.f6964b).K0(str4);
                    q(n(context, pVar2.f1846a), zdVarH0, view, activity, false, context);
                    i16 = 1008;
                    i17 = i20;
                } else {
                    zdVarH0 = j(context);
                    i16 = 1000;
                    i17 = i20;
                }
            }
            if (!zBooleanValue || nfVar == null) {
                z2 = true;
            } else {
                try {
                    z2 = true;
                    try {
                        nfVar.a(i16, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                    } catch (Exception e13) {
                        e = e13;
                        exc = e;
                        i10 = i17;
                        if (zBooleanValue || nfVar == null) {
                            c10 = 3;
                            r10 = i18;
                        } else {
                            c10 = 3;
                            if (i18 == 3) {
                                i12 = 1003;
                            } else {
                                if (i18 == i10) {
                                    i12 = 1009;
                                } else {
                                    i11 = 1001;
                                    r12 = z2;
                                }
                                nfVar.a(i11, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                                r10 = r12;
                            }
                            i11 = i12;
                            r12 = i18;
                            nfVar.a(i11, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                            r10 = r12;
                        }
                        r11 = r10;
                        i13 = i10;
                    }
                } catch (Exception e14) {
                    e = e14;
                    z2 = true;
                }
            }
            r11 = i18 == true ? 1 : 0;
            c10 = 3;
            i13 = i17;
        } catch (Exception e15) {
            e = e15;
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (zdVarH0 != null) {
            if (((ne) zdVarH0.e()).d(null) != 0) {
                ne neVar3 = (ne) zdVarH0.e();
                Charset charset3 = ef.f7635a;
                zeVarB = ef.b(str, neVar3.b());
                if (zeVarB == null) {
                    zd zdVarH3 = ne.H0();
                    zdVarH3.i(4096L);
                    bArrB = ef.d(str, z2, ((ne) zdVarH3.e()).b());
                } else {
                    bArrB = ((af) zeVarB.e()).b();
                }
                strEncodeToString = Base64.encodeToString(bArrB, 11);
                if (zBooleanValue || nfVar == null) {
                    return strEncodeToString;
                }
                if (r11 == c10) {
                    i15 = 1006;
                } else {
                    i15 = r11 == i13 ? 1010 : 1004;
                }
                nf nfVar2 = nfVar;
                String str5 = str2;
                try {
                    nfVar2.a(i15, -1, System.currentTimeMillis() - jCurrentTimeMillis4, str5, null);
                    return strEncodeToString;
                } catch (Exception e16) {
                    e = e16;
                    nfVar = nfVar2;
                    str2 = str5;
                    Exception exc2 = e;
                    String string = Integer.toString(7);
                    if (!zBooleanValue || nfVar == null) {
                        return string;
                    }
                    if (r11 == c10) {
                        i14 = 1007;
                    } else {
                        i14 = r11 == i13 ? 1011 : 1005;
                    }
                    nfVar.a(i14, -1, System.currentTimeMillis() - jCurrentTimeMillis4, str2, exc2);
                    return string;
                }
            }
        }
        return Integer.toString(5);
    }

    public final void q(hg hgVar, zd zdVar, View view, Activity activity, boolean z2, Context context) {
        long j;
        long j10;
        MotionEvent motionEvent;
        List listAsList;
        int i4 = 2;
        boolean z8 = false;
        if (hgVar.f8648n) {
            synchronized (this) {
                try {
                    try {
                        ig igVarP = p(hgVar, this.f11637a, this.O);
                        Long l10 = igVarP.f9039o0;
                        if (l10 != null) {
                            long jLongValue = l10.longValue();
                            zdVar.c();
                            ((ne) zdVar.f6964b).Q0(jLongValue);
                        }
                        Long l11 = igVarP.f9040p0;
                        if (l11 != null) {
                            long jLongValue2 = l11.longValue();
                            zdVar.c();
                            ((ne) zdVar.f6964b).R0(jLongValue2);
                        }
                        Long l12 = igVarP.f9041q0;
                        if (l12 != null) {
                            long jLongValue3 = l12.longValue();
                            zdVar.c();
                            ((ne) zdVar.f6964b).S0(jLongValue3);
                        }
                        if (this.N) {
                            Long l13 = igVarP.f9042r0;
                            if (l13 != null) {
                                long jLongValue4 = l13.longValue();
                                zdVar.c();
                                ((ne) zdVar.f6964b).H(jLongValue4);
                            }
                            Long l14 = igVarP.f9043s0;
                            if (l14 != null) {
                                long jLongValue5 = l14.longValue();
                                zdVar.c();
                                ((ne) zdVar.f6964b).I(jLongValue5);
                            }
                        }
                    } catch (bg unused) {
                    }
                    je jeVarZ = ke.z();
                    if (this.f11639c > 0) {
                        DisplayMetrics displayMetrics = this.O;
                        char[] cArr = jg.f9393a;
                        if ((displayMetrics == null || displayMetrics.density == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? false : true) {
                            long jB = jg.b(this.F, displayMetrics);
                            jeVarZ.c();
                            ((ke) jeVarZ.f6964b).N(jB);
                            long jB2 = jg.b(this.K - this.I, this.O);
                            jeVarZ.c();
                            ((ke) jeVarZ.f6964b).O(jB2);
                            long jB3 = jg.b(this.L - this.J, this.O);
                            jeVarZ.c();
                            ((ke) jeVarZ.f6964b).P(jB3);
                            long jB4 = jg.b(this.I, this.O);
                            jeVarZ.c();
                            ((ke) jeVarZ.f6964b).S(jB4);
                            long jB5 = jg.b(this.J, this.O);
                            jeVarZ.c();
                            ((ke) jeVarZ.f6964b).T(jB5);
                            if (this.N && (motionEvent = this.f11637a) != null) {
                                long jB6 = jg.b(((this.I - this.K) + motionEvent.getRawX()) - this.f11637a.getX(), this.O);
                                if (jB6 != 0) {
                                    jeVarZ.c();
                                    ((ke) jeVarZ.f6964b).Q(jB6);
                                }
                                long jB7 = jg.b(((this.J - this.L) + this.f11637a.getRawY()) - this.f11637a.getY(), this.O);
                                if (jB7 != 0) {
                                    jeVarZ.c();
                                    ((ke) jeVarZ.f6964b).R(jB7);
                                }
                            }
                        }
                    }
                    try {
                        ig igVarK = k(this.f11637a);
                        Long l15 = igVarK.f9039o0;
                        if (l15 != null) {
                            long jLongValue6 = l15.longValue();
                            jeVarZ.c();
                            ((ke) jeVarZ.f6964b).A(jLongValue6);
                        }
                        Long l16 = igVarK.f9040p0;
                        if (l16 != null) {
                            long jLongValue7 = l16.longValue();
                            jeVarZ.c();
                            ((ke) jeVarZ.f6964b).B(jLongValue7);
                        }
                        long jLongValue8 = igVarK.f9041q0.longValue();
                        jeVarZ.c();
                        ((ke) jeVarZ.f6964b).I(jLongValue8);
                        if (this.N) {
                            Long l17 = igVarK.f9043s0;
                            if (l17 != null) {
                                long jLongValue9 = l17.longValue();
                                jeVarZ.c();
                                ((ke) jeVarZ.f6964b).C(jLongValue9);
                            }
                            Long l18 = igVarK.f9042r0;
                            if (l18 != null) {
                                long jLongValue10 = l18.longValue();
                                jeVarZ.c();
                                ((ke) jeVarZ.f6964b).F(jLongValue10);
                            }
                            Long l19 = igVarK.f9044t0;
                            if (l19 != null) {
                                int i10 = l19.longValue() != 0 ? 2 : 1;
                                jeVarZ.c();
                                ((ke) jeVarZ.f6964b).H(i10);
                            }
                            long j11 = this.f11640d;
                            if (j11 > 0) {
                                DisplayMetrics displayMetrics2 = this.O;
                                char[] cArr2 = jg.f9393a;
                                Long lValueOf = displayMetrics2 != null && (displayMetrics2.density > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : (displayMetrics2.density == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : -1)) != 0 ? Long.valueOf(Math.round(this.E / j11)) : null;
                                if (lValueOf != null) {
                                    long jLongValue11 = lValueOf.longValue();
                                    jeVarZ.c();
                                    ((ke) jeVarZ.f6964b).D(jLongValue11);
                                } else {
                                    jeVarZ.c();
                                    ((ke) jeVarZ.f6964b).E();
                                }
                                long jRound = Math.round(this.D / this.f11640d);
                                jeVarZ.c();
                                ((ke) jeVarZ.f6964b).G(jRound);
                            }
                            Long l20 = igVarK.f9047w0;
                            if (l20 != null) {
                                long jLongValue12 = l20.longValue();
                                jeVarZ.c();
                                ((ke) jeVarZ.f6964b).K(jLongValue12);
                            }
                            Long l21 = igVarK.f9048x0;
                            if (l21 != null) {
                                long jLongValue13 = l21.longValue();
                                jeVarZ.c();
                                ((ke) jeVarZ.f6964b).J(jLongValue13);
                            }
                            Long l22 = igVarK.f9049y0;
                            if (l22 != null) {
                                int i11 = l22.longValue() != 0 ? 2 : 1;
                                jeVarZ.c();
                                ((ke) jeVarZ.f6964b).L(i11);
                            }
                        }
                    } catch (bg unused2) {
                    }
                    long j12 = this.C;
                    if (j12 > 0) {
                        jeVarZ.c();
                        ((ke) jeVarZ.f6964b).M(j12);
                    }
                    ke keVar = (ke) jeVarZ.e();
                    zdVar.c();
                    ((ne) zdVar.f6964b).X(keVar);
                    long j13 = this.f11639c;
                    if (j13 > 0) {
                        zdVar.c();
                        ((ne) zdVar.f6964b).L(j13);
                    }
                    long j14 = this.f11640d;
                    if (j14 > 0) {
                        zdVar.c();
                        ((ne) zdVar.f6964b).K(j14);
                    }
                    long j15 = this.f11641e;
                    if (j15 > 0) {
                        zdVar.c();
                        ((ne) zdVar.f6964b).J(j15);
                    }
                    long j16 = this.f11642f;
                    if (j16 > 0) {
                        zdVar.c();
                        ((ne) zdVar.f6964b).M(j16);
                    }
                    try {
                        LinkedList linkedList = this.f11638b;
                        int size = linkedList.size() - 1;
                        if (size > 0) {
                            zdVar.c();
                            ((ne) zdVar.f6964b).a0();
                            for (int i12 = 0; i12 < size; i12++) {
                                ig igVarP2 = p(S, (MotionEvent) linkedList.get(i12), this.O);
                                je jeVarZ2 = ke.z();
                                long jLongValue14 = igVarP2.f9039o0.longValue();
                                jeVarZ2.c();
                                ((ke) jeVarZ2.f6964b).A(jLongValue14);
                                long jLongValue15 = igVarP2.f9040p0.longValue();
                                jeVarZ2.c();
                                ((ke) jeVarZ2.f6964b).B(jLongValue15);
                                ke keVar2 = (ke) jeVarZ2.e();
                                zdVar.c();
                                ((ne) zdVar.f6964b).Y(keVar2);
                            }
                        }
                    } catch (bg unused3) {
                        zdVar.c();
                        ((ne) zdVar.f6964b).a0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            ArrayList arrayList = new ArrayList();
            listAsList = arrayList;
            if (hgVar.f8637b != null) {
                int iE = hgVar.e();
                ul ulVar = yl.O3;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    arrayList.add(new sg(hgVar, zdVar, iE, context, (vd) this.Q.f1848c, Z));
                    arrayList.add(new rg(hgVar, zdVar, iE, context));
                    arrayList.add(new qg(hgVar, zdVar, iE, context));
                    arrayList.add(new tg(hgVar, zdVar, iE, 4));
                    pg pgVar = X;
                    if (pgVar != null) {
                        long j17 = pgVar.f11651d ? pgVar.f11649b - pgVar.f11648a : -1L;
                        long j18 = pgVar.f11650c;
                        pgVar.f11650c = -1L;
                        j10 = j17;
                        j = j18;
                    } else {
                        j = -1;
                        j10 = -1;
                    }
                    arrayList.add(new wg(hgVar, zdVar, iE, W, j10, j));
                    arrayList.add(new tg(hgVar, zdVar, iE, 11));
                }
                arrayList.add(new a6.u(i4, hgVar, zdVar, z8));
                arrayList.add(new tg(hgVar, zdVar, iE, 3));
                arrayList.add(new ug(hgVar, zdVar, V, iE));
                arrayList.add(new tg(hgVar, zdVar, iE, 0));
                arrayList.add(new tg(hgVar, zdVar, iE, 9));
                arrayList.add(new tg(hgVar, zdVar, iE, 10));
                arrayList.add(new tg(hgVar, zdVar, iE, 2));
                arrayList.add(new tg(hgVar, zdVar, iE, 7));
                arrayList.add(new tg(hgVar, zdVar, iE, 13));
                arrayList.add(new tg(hgVar, zdVar, iE, 6));
                arrayList.add(new tg(hgVar, zdVar, iE, 12));
                arrayList.add(new vg(hgVar, zdVar, iE, new Throwable().getStackTrace()));
                arrayList.add(new vg(hgVar, zdVar, iE, view));
                arrayList.add(new xg(hgVar, zdVar, iE));
                if (((Boolean) rVar.f34169c.a(yl.F3)).booleanValue()) {
                    arrayList.add(new qg(hgVar, zdVar, iE, view, activity));
                }
                arrayList.add(new tg(hgVar, zdVar, iE, 5));
                if (z2) {
                    listAsList = arrayList;
                    if (((Boolean) rVar.f34169c.a(yl.H3)).booleanValue()) {
                        arrayList.add(new yg(hgVar, zdVar, iE, this.R));
                        listAsList = arrayList;
                    }
                } else {
                    arrayList.add(new vg(hgVar, zdVar, iE, Y));
                    arrayList.add(new vg(hgVar, zdVar, iE, this.P));
                    listAsList = arrayList;
                }
            }
        } else {
            zdVar.i(16384L);
            listAsList = Arrays.asList(new a6.u(i4, hgVar, zdVar, z8));
        }
        r(listAsList);
    }
}
