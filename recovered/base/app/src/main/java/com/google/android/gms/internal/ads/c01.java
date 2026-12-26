package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c01 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d01 f6734b;

    public /* synthetic */ c01(d01 d01Var, int i4) {
        this.f6733a = i4;
        this.f6734b = d01Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4;
        od odVar;
        v61 v61VarN;
        String string;
        switch (this.f6733a) {
            case 0:
                d01 d01Var = this.f6734b;
                if (!d01Var.f7077e || d01Var.f7083l.getAndSet(true)) {
                    return;
                }
                Context context = d01Var.f7073a;
                String str = d01Var.j;
                int i10 = d01Var.f7091t;
                double d10 = d01Var.f7081i;
                long j = d01Var.f7082k;
                Locale locale = Locale.getDefault();
                if (i10 == 1) {
                    np1.a();
                    throw null;
                }
                int iN = hf1.n(i10 - 2);
                od odVarZ = pd.z();
                long j10 = Build.VERSION.SDK_INT;
                odVarZ.c();
                ((pd) odVarZ.f6964b).C(j10);
                String str2 = Build.MODEL;
                odVarZ.c();
                ((pd) odVarZ.f6964b).D(str2);
                String language = locale.getLanguage();
                odVarZ.c();
                ((pd) odVarZ.f6964b).E(language);
                String country = locale.getCountry();
                odVarZ.c();
                ((pd) odVarZ.f6964b).F(country);
                odVarZ.c();
                ((pd) odVarZ.f6964b).I(str);
                odVarZ.c();
                ((pd) odVarZ.f6964b).O(iN);
                odVarZ.c();
                ((pd) odVarZ.f6964b).P(3);
                String packageName = context.getPackageName();
                odVarZ.c();
                ((pd) odVarZ.f6964b).G(packageName);
                odVarZ.c();
                ((pd) odVarZ.f6964b).L(j);
                if (d10 > 0.0d) {
                    long jRound = Math.round(1.0d / d10);
                    odVarZ.c();
                    ((pd) odVarZ.f6964b).K(jRound);
                }
                PackageManager packageManager = context.getPackageManager();
                try {
                    long j11 = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                    odVarZ.c();
                    ((pd) odVarZ.f6964b).H(j11);
                    break;
                } catch (Exception unused) {
                }
                try {
                    if (packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                        i4 = 5;
                    } else if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                        i4 = 4;
                    } else if (packageManager.hasSystemFeature("android.hardware.type.pc")) {
                        i4 = 7;
                    } else {
                        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
                        i4 = (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) ? 2 : 6;
                    }
                    odVarZ.c();
                    ((pd) odVarZ.f6964b).N(i4);
                    break;
                } catch (RuntimeException unused2) {
                }
                pd pdVar = (pd) odVarZ.e();
                synchronized (d01Var.f7084m) {
                    d01Var.f7087p.f(pdVar);
                    break;
                }
                return;
            default:
                d01 d01Var2 = this.f6734b;
                synchronized (d01Var2.f7084m) {
                    od odVar2 = d01Var2.f7087p;
                    cp1 cp1Var = (cp1) odVar2.f6963a.v(5, null);
                    cp1Var.f6964b = odVar2.d();
                    odVar = (od) cp1Var;
                    break;
                }
                synchronized (d01Var2.f7085n) {
                    ArrayList arrayList = d01Var2.f7088q;
                    v61VarN = v61.n(arrayList);
                    arrayList.clear();
                    d01Var2.f7089r = false;
                    break;
                }
                int size = v61VarN.size();
                int i11 = 0;
                int i12 = 0;
                while (i11 < size) {
                    b01 b01Var = (b01) v61VarN.get(i11);
                    if (i12 >= d01Var2.f7079g) {
                        d01Var2.b((pd) odVar.e());
                        odVar.c();
                        ((pd) odVar.f6964b).B();
                        i12 = 0;
                    }
                    wd wdVarZ = xd.z();
                    long j12 = b01Var.f6391a;
                    wdVarZ.c();
                    ((xd) wdVarZ.f6964b).A(j12);
                    long j13 = b01Var.f6392b;
                    wdVarZ.c();
                    ((xd) wdVarZ.f6964b).B(j13);
                    long j14 = b01Var.f6395e;
                    wdVarZ.c();
                    ((xd) wdVarZ.f6964b).E(j14);
                    String str3 = b01Var.f6394d;
                    if (str3 != null) {
                        wdVarZ.c();
                        ((xd) wdVarZ.f6964b).F(str3);
                    }
                    Throwable th2 = b01Var.f6393c;
                    int i13 = th2 == null ? 2 : 3;
                    wdVarZ.c();
                    ((xd) wdVarZ.f6964b).G(i13);
                    if (th2 != null) {
                        String name = th2.getClass().getName();
                        wdVarZ.c();
                        ((xd) wdVarZ.f6964b).C(name);
                        try {
                            StringWriter stringWriter = new StringWriter();
                            try {
                                PrintWriter printWriter = new PrintWriter(stringWriter);
                                try {
                                    th2.printStackTrace(printWriter);
                                    string = stringWriter.toString();
                                    printWriter.close();
                                    stringWriter.close();
                                    wdVarZ.c();
                                    ((xd) wdVarZ.f6964b).D(string);
                                } catch (Throwable th3) {
                                    try {
                                        printWriter.close();
                                        break;
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                    }
                                    throw th3;
                                }
                            } catch (Throwable th5) {
                                try {
                                    stringWriter.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                                throw th5;
                            }
                        } catch (IOException unused3) {
                            string = "";
                        }
                    }
                    xd xdVar = (xd) wdVarZ.e();
                    odVar.c();
                    ((pd) odVar.f6964b).A(xdVar);
                    i11++;
                    i12++;
                }
                if (i12 > 0) {
                    d01Var2.b((pd) odVar.e());
                    odVar.c();
                    ((pd) odVar.f6964b).B();
                    return;
                }
                return;
        }
    }
}
