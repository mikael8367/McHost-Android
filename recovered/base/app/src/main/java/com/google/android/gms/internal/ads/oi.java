package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oi extends Thread {
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final String I;
    public final boolean J;
    public final boolean K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f11328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ob f11329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11331f;

    public oi() {
        ob obVar = new ob(4, false);
        this.f11326a = false;
        this.f11327b = false;
        this.f11329d = obVar;
        this.f11328c = new Object();
        this.f11331f = ((Long) vm.f13926d.o()).intValue();
        this.C = ((Long) vm.f13923a.o()).intValue();
        this.D = ((Long) vm.f13927e.o()).intValue();
        this.E = ((Long) vm.f13925c.o()).intValue();
        ul ulVar = yl.N0;
        v7.r rVar = v7.r.f34166e;
        this.F = ((Integer) rVar.f34169c.a(ulVar)).intValue();
        ul ulVar2 = yl.O0;
        wl wlVar = rVar.f34169c;
        this.G = ((Integer) wlVar.a(ulVar2)).intValue();
        this.H = ((Integer) wlVar.a(yl.P0)).intValue();
        this.f11330e = ((Long) vm.f13928f.o()).intValue();
        this.I = (String) wlVar.a(yl.R0);
        this.J = ((Boolean) wlVar.a(yl.S0)).booleanValue();
        this.K = ((Boolean) wlVar.a(yl.T0)).booleanValue();
        ((Boolean) wlVar.a(yl.U0)).getClass();
        setName("ContentFetchTask");
    }

    public final q3 a(View view, ki kiVar) {
        if (view == null) {
            return new q3(this, 0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new q3(this, 0, 0);
            }
            kiVar.c(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new q3(this, 1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof u00)) {
            WebView webView = (WebView) view;
            synchronized (kiVar.f9836g) {
                kiVar.f9841m++;
            }
            webView.post(new s1(this, kiVar, webView, globalVisibleRect));
            return new q3(this, 0, 1);
        }
        if (!(view instanceof ViewGroup)) {
            return new q3(this, 0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i4 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            q3 q3VarA = a(viewGroup.getChildAt(i11), kiVar);
            i4 += q3VarA.f11887b;
            i10 += q3VarA.f11888c;
        }
        return new q3(this, i4, i10);
    }

    public final void b() {
        synchronized (this.f11328c) {
            this.f11327b = true;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("ContentFetchThread: paused, pause = true");
            String string = sb2.toString();
            int i4 = z7.z.f37050b;
            a8.m.a(string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00cd A[Catch: Exception -> 0x007e, InterruptedException -> 0x0080, TryCatch #7 {InterruptedException -> 0x0080, Exception -> 0x007e, blocks: (B:33:0x0069, B:35:0x0073, B:58:0x00d7, B:50:0x00b5, B:48:0x00a3, B:57:0x00cd, B:56:0x00c4, B:2:0x0000, B:3:0x0006, B:15:0x001b, B:18:0x002f, B:20:0x0035, B:21:0x0039, B:23:0x003f, B:25:0x004d, B:27:0x0053, B:29:0x0059, B:31:0x0063, B:55:0x00c3, B:4:0x0007, B:6:0x000e, B:7:0x0010, B:11:0x0015, B:41:0x0082, B:43:0x0088, B:45:0x0092), top: B:85:0x0069, inners: #0, #6 }] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        Application application;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        while (true) {
            try {
                b1.p pVar = u7.k.C.f33313g;
                synchronized (pVar.f1847b) {
                    try {
                        li liVar = (li) pVar.f1848c;
                        viewFindViewById = null;
                        application = liVar != null ? liVar.f10229b : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (application != null) {
                    ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
                    KeyguardManager keyguardManager = (KeyguardManager) application.getSystemService("keyguard");
                    if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ActivityManager.RunningAppProcessInfo next = it.next();
                                if (Process.myPid() == next.pid) {
                                    if (next.importance != 100 || keyguardManager.inKeyguardRestrictedInputMode() || (powerManager = (PowerManager) application.getSystemService("power")) == null || !powerManager.isScreenOn()) {
                                        break;
                                    }
                                    try {
                                        Activity activityK = u7.k.C.f33313g.k();
                                        if (activityK != null) {
                                            try {
                                                if (activityK.getWindow() != null && activityK.getWindow().getDecorView() != null) {
                                                    viewFindViewById = activityK.getWindow().getDecorView().findViewById(R.id.content);
                                                }
                                            } catch (Exception e10) {
                                                u7.k.C.f33314h.d("ContentFetchTask.extractContent", e10);
                                                int i4 = z7.z.f37050b;
                                                a8.m.a("Failed getting root view of activity. Content not extracted.");
                                            }
                                            if (viewFindViewById == null) {
                                                break;
                                            }
                                            viewFindViewById.post(new ka1(7, this, viewFindViewById, false));
                                            break;
                                        }
                                        int i10 = z7.z.f37050b;
                                        a8.m.a("ContentFetchThread: no activity. Sleeping.");
                                        b();
                                        break;
                                    } catch (InterruptedException e11) {
                                        int i11 = z7.z.f37050b;
                                        a8.m.d("Error in ContentFetchTask", e11);
                                    } catch (Exception e12) {
                                        int i12 = z7.z.f37050b;
                                        a8.m.d("Error in ContentFetchTask", e12);
                                        u7.k.C.f33314h.d("ContentFetchTask.run", e12);
                                    }
                                }
                            }
                            int i13 = z7.z.f37050b;
                            a8.m.a("ContentFetchTask: sleeping");
                            b();
                            break;
                        }
                    }
                    int i14 = z7.z.f37050b;
                    a8.m.a("ContentFetchTask: sleeping");
                    b();
                    break;
                }
                int i15 = z7.z.f37050b;
                a8.m.a("ContentFetchTask: sleeping");
                b();
                break;
            } catch (Throwable th3) {
                u7.k.C.f33314h.d("ContentFetchTask.isInForeground", th3);
            }
            Thread.sleep(this.f11330e * 1000);
            Object obj = this.f11328c;
            synchronized (obj) {
                while (this.f11327b) {
                    try {
                        int i16 = z7.z.f37050b;
                        a8.m.a("ContentFetchTask: waiting");
                        obj.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }
}
