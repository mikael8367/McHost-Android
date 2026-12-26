package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.StatFs;
import android.os.ext.SdkExtensions;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.CookieManager;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sf implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12816b;

    public /* synthetic */ sf(Object obj, int i4) {
        this.f12815a = i4;
        this.f12816b = obj;
    }

    private final Object a() {
        HashMap map;
        df0 df0Var = (df0) ((rm0) this.f12816b).f12451c;
        synchronized (df0Var) {
            map = new HashMap();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.X8)).booleanValue()) {
                df0Var.b();
                for (Map.Entry entry : df0Var.f7262a.entrySet()) {
                    map.put((cf0) entry.getKey(), new ArrayDeque((Collection) entry.getValue()));
                }
            }
        }
        return new vn0(map, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x004f A[Catch: IOException -> 0x0036, TryCatch #3 {IOException -> 0x0036, blocks: (B:3:0x0005, B:5:0x001e, B:7:0x0030, B:12:0x003b, B:17:0x0061, B:18:0x0086, B:26:0x0093, B:28:0x00a5, B:30:0x00bb, B:32:0x00c4, B:37:0x00e6, B:39:0x0104, B:40:0x0123, B:54:0x014f, B:55:0x0154, B:68:0x016e, B:69:0x0173, B:77:0x018c, B:75:0x0188, B:61:0x0167, B:66:0x016c, B:35:0x00d6, B:25:0x0092, B:15:0x004f, B:20:0x0089, B:21:0x008d, B:56:0x0155, B:57:0x0163, B:41:0x0124, B:42:0x012b, B:46:0x013d, B:47:0x0142, B:51:0x0147, B:52:0x014d, B:64:0x016a, B:43:0x012c, B:44:0x013a, B:70:0x0174, B:71:0x0182), top: B:86:0x0005, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0061 A[Catch: IOException -> 0x0036, TryCatch #3 {IOException -> 0x0036, blocks: (B:3:0x0005, B:5:0x001e, B:7:0x0030, B:12:0x003b, B:17:0x0061, B:18:0x0086, B:26:0x0093, B:28:0x00a5, B:30:0x00bb, B:32:0x00c4, B:37:0x00e6, B:39:0x0104, B:40:0x0123, B:54:0x014f, B:55:0x0154, B:68:0x016e, B:69:0x0173, B:77:0x018c, B:75:0x0188, B:61:0x0167, B:66:0x016c, B:35:0x00d6, B:25:0x0092, B:15:0x004f, B:20:0x0089, B:21:0x008d, B:56:0x0155, B:57:0x0163, B:41:0x0124, B:42:0x012b, B:46:0x013d, B:47:0x0142, B:51:0x0147, B:52:0x014d, B:64:0x016a, B:43:0x012c, B:44:0x013a, B:70:0x0174, B:71:0x0182), top: B:86:0x0005, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6 A[Catch: IOException -> 0x0036, TryCatch #3 {IOException -> 0x0036, blocks: (B:3:0x0005, B:5:0x001e, B:7:0x0030, B:12:0x003b, B:17:0x0061, B:18:0x0086, B:26:0x0093, B:28:0x00a5, B:30:0x00bb, B:32:0x00c4, B:37:0x00e6, B:39:0x0104, B:40:0x0123, B:54:0x014f, B:55:0x0154, B:68:0x016e, B:69:0x0173, B:77:0x018c, B:75:0x0188, B:61:0x0167, B:66:0x016c, B:35:0x00d6, B:25:0x0092, B:15:0x004f, B:20:0x0089, B:21:0x008d, B:56:0x0155, B:57:0x0163, B:41:0x0124, B:42:0x012b, B:46:0x013d, B:47:0x0142, B:51:0x0147, B:52:0x014d, B:64:0x016a, B:43:0x012c, B:44:0x013a, B:70:0x0174, B:71:0x0182), top: B:86:0x0005, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6 A[Catch: IOException -> 0x0036, TryCatch #3 {IOException -> 0x0036, blocks: (B:3:0x0005, B:5:0x001e, B:7:0x0030, B:12:0x003b, B:17:0x0061, B:18:0x0086, B:26:0x0093, B:28:0x00a5, B:30:0x00bb, B:32:0x00c4, B:37:0x00e6, B:39:0x0104, B:40:0x0123, B:54:0x014f, B:55:0x0154, B:68:0x016e, B:69:0x0173, B:77:0x018c, B:75:0x0188, B:61:0x0167, B:66:0x016c, B:35:0x00d6, B:25:0x0092, B:15:0x004f, B:20:0x0089, B:21:0x008d, B:56:0x0155, B:57:0x0163, B:41:0x0124, B:42:0x012b, B:46:0x013d, B:47:0x0142, B:51:0x0147, B:52:0x014d, B:64:0x016a, B:43:0x012c, B:44:0x013a, B:70:0x0174, B:71:0x0182), top: B:86:0x0005, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0104 A[Catch: IOException -> 0x0036, TryCatch #3 {IOException -> 0x0036, blocks: (B:3:0x0005, B:5:0x001e, B:7:0x0030, B:12:0x003b, B:17:0x0061, B:18:0x0086, B:26:0x0093, B:28:0x00a5, B:30:0x00bb, B:32:0x00c4, B:37:0x00e6, B:39:0x0104, B:40:0x0123, B:54:0x014f, B:55:0x0154, B:68:0x016e, B:69:0x0173, B:77:0x018c, B:75:0x0188, B:61:0x0167, B:66:0x016c, B:35:0x00d6, B:25:0x0092, B:15:0x004f, B:20:0x0089, B:21:0x008d, B:56:0x0155, B:57:0x0163, B:41:0x0124, B:42:0x012b, B:46:0x013d, B:47:0x0142, B:51:0x0147, B:52:0x014d, B:64:0x016a, B:43:0x012c, B:44:0x013a, B:70:0x0174, B:71:0x0182), top: B:86:0x0005, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x013d A[Catch: all -> 0x0145, TRY_ENTER, TryCatch #2 {all -> 0x0145, blocks: (B:41:0x0124, B:42:0x012b, B:46:0x013d, B:47:0x0142, B:51:0x0147, B:52:0x014d, B:64:0x016a, B:43:0x012c, B:44:0x013a), top: B:85:0x0124, outer: #3, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0147 A[Catch: all -> 0x0145, TryCatch #2 {all -> 0x0145, blocks: (B:41:0x0124, B:42:0x012b, B:46:0x013d, B:47:0x0142, B:51:0x0147, B:52:0x014d, B:64:0x016a, B:43:0x012c, B:44:0x013a), top: B:85:0x0124, outer: #3, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x016d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final Object b() {
        qy0 qy0Var;
        boolean z2;
        boolean z8;
        vy0 vy0VarF;
        ry0 ry0VarH;
        long jLongValue;
        boolean zT;
        ry0 ry0Var;
        boolean z10;
        qy0 qy0VarA;
        dm0 dm0Var = (dm0) this.f12816b;
        try {
            Context context = (Context) dm0Var.f7325c;
            boolean zA = ((rq0) dm0Var.f7324b).a();
            qy0 qy0Var2 = new qy0();
            qy0 qy0Var3 = new qy0();
            if (zA) {
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15098m4)).booleanValue()) {
                    return new yn0(true);
                }
            }
            if (!zA) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.i4)).booleanValue()) {
                    uy0 uy0VarF = uy0.f(context);
                    long jLongValue2 = ((Long) v7.r.f34166e.f34169c.a(yl.f15214t4)).longValue();
                    boolean zT2 = u7.k.C.f33314h.g().t();
                    uy0VarF.getClass();
                    synchronized (uy0.class) {
                        qy0Var2 = uy0VarF.a(null, null, jLongValue2, zT2);
                    }
                } else if (zA) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15062k4)).booleanValue()) {
                        uy0 uy0VarF2 = uy0.f(context);
                        long jLongValue3 = ((Long) v7.r.f34166e.f34169c.a(yl.f15214t4)).longValue();
                        boolean zT3 = u7.k.C.f33314h.g().t();
                        uy0VarF2.getClass();
                        synchronized (uy0.class) {
                        }
                        qy0Var2 = uy0VarF2.a(null, null, jLongValue3, zT3);
                    }
                }
            } else if (zA) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15062k4)).booleanValue()) {
                    uy0 uy0VarF3 = uy0.f(context);
                    long jLongValue4 = ((Long) v7.r.f34166e.f34169c.a(yl.f15214t4)).longValue();
                    boolean zT4 = u7.k.C.f33314h.g().t();
                    uy0VarF3.getClass();
                    synchronized (uy0.class) {
                        qy0Var2 = uy0VarF3.a(null, null, jLongValue4, zT4);
                    }
                }
            }
            ul ulVar = yl.f15163q4;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                if (((a8.a) dm0Var.f7327e).f276c < ((Integer) rVar.f34169c.a(yl.f15147p4)).intValue()) {
                    vy0.f(context).g();
                }
            }
            if (zA) {
                if (zA) {
                    if (((Boolean) rVar.f34169c.a(yl.f15080l4)).booleanValue()) {
                        vy0VarF = vy0.f(context);
                        ry0VarH = ry0.h(context);
                        if (((a8.a) dm0Var.f7327e).f276c >= ((Integer) rVar.f34169c.a(yl.f15147p4)).intValue()) {
                            jLongValue = ((Long) rVar.f34169c.a(yl.u4)).longValue();
                            zT = u7.k.C.f33314h.g().t();
                            vy0VarF.getClass();
                            synchronized (vy0.class) {
                                ry0Var = vy0VarF.f13376g;
                                ry0Var.getClass();
                                synchronized (ry0.class) {
                                    z10 = ((SharedPreferences) ((u50) ry0Var.f12567b).f13492c).getBoolean("paidv2_publisher_option", true);
                                    if (z10) {
                                        qy0VarA = vy0VarF.a(null, null, jLongValue, zT);
                                    } else {
                                        qy0VarA = new qy0();
                                    }
                                    qy0Var3 = qy0VarA;
                                    ry0VarH.getClass();
                                    synchronized (ry0.class) {
                                        z2 = ((SharedPreferences) ((u50) ry0VarH.f12567b).f13492c).getBoolean("paidv2_publisher_option", true);
                                    }
                                }
                            }
                        } else {
                            z2 = true;
                        }
                        ry0VarH.getClass();
                        synchronized (ry0.class) {
                            qy0Var = qy0Var3;
                            z8 = ((SharedPreferences) ((u50) ry0VarH.f12567b).f13492c).getBoolean("paidv2_user_option", true);
                        }
                    }
                }
                qy0Var = qy0Var3;
                z2 = true;
                z8 = true;
            } else {
                if (((Boolean) rVar.f34169c.a(yl.f15045j4)).booleanValue()) {
                    vy0VarF = vy0.f(context);
                    ry0VarH = ry0.h(context);
                    if (((a8.a) dm0Var.f7327e).f276c >= ((Integer) rVar.f34169c.a(yl.f15147p4)).intValue()) {
                        jLongValue = ((Long) rVar.f34169c.a(yl.u4)).longValue();
                        zT = u7.k.C.f33314h.g().t();
                        vy0VarF.getClass();
                        synchronized (vy0.class) {
                            ry0Var = vy0VarF.f13376g;
                            ry0Var.getClass();
                            synchronized (ry0.class) {
                                z10 = ((SharedPreferences) ((u50) ry0Var.f12567b).f13492c).getBoolean("paidv2_publisher_option", true);
                                if (z10) {
                                    qy0VarA = new qy0();
                                } else {
                                    qy0VarA = vy0VarF.a(null, null, jLongValue, zT);
                                }
                                qy0Var3 = qy0VarA;
                                ry0VarH.getClass();
                                synchronized (ry0.class) {
                                    z2 = ((SharedPreferences) ((u50) ry0VarH.f12567b).f13492c).getBoolean("paidv2_publisher_option", true);
                                }
                            }
                        }
                    } else {
                        z2 = true;
                    }
                    ry0VarH.getClass();
                    synchronized (ry0.class) {
                        qy0Var = qy0Var3;
                        z8 = ((SharedPreferences) ((u50) ry0VarH.f12567b).f13492c).getBoolean("paidv2_user_option", true);
                    }
                } else {
                    if (zA) {
                        if (((Boolean) rVar.f34169c.a(yl.f15080l4)).booleanValue()) {
                            vy0VarF = vy0.f(context);
                            ry0VarH = ry0.h(context);
                            if (((a8.a) dm0Var.f7327e).f276c >= ((Integer) rVar.f34169c.a(yl.f15147p4)).intValue()) {
                                jLongValue = ((Long) rVar.f34169c.a(yl.u4)).longValue();
                                zT = u7.k.C.f33314h.g().t();
                                vy0VarF.getClass();
                                synchronized (vy0.class) {
                                    try {
                                        ry0Var = vy0VarF.f13376g;
                                        ry0Var.getClass();
                                        synchronized (ry0.class) {
                                            z10 = ((SharedPreferences) ((u50) ry0Var.f12567b).f13492c).getBoolean("paidv2_publisher_option", true);
                                        }
                                        if (z10) {
                                            qy0VarA = new qy0();
                                        } else {
                                            qy0VarA = vy0VarF.a(null, null, jLongValue, zT);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                qy0Var3 = qy0VarA;
                                ry0VarH.getClass();
                                synchronized (ry0.class) {
                                    z2 = ((SharedPreferences) ((u50) ry0VarH.f12567b).f13492c).getBoolean("paidv2_publisher_option", true);
                                }
                            } else {
                                z2 = true;
                            }
                            ry0VarH.getClass();
                            synchronized (ry0.class) {
                            }
                            qy0Var = qy0Var3;
                            z8 = ((SharedPreferences) ((u50) ry0VarH.f12567b).f13492c).getBoolean("paidv2_user_option", true);
                        }
                    }
                    qy0Var = qy0Var3;
                    z2 = true;
                    z8 = true;
                }
            }
            return new yn0(qy0Var2, qy0Var, z2, z8, zA);
        } catch (IOException e10) {
            u7.k.C.f33314h.d("PerAppIdSignal", e10);
            return new yn0(((rq0) dm0Var.f7324b).a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0123  */
    /* JADX WARN: Code duplicated, block: B:29:0x0130  */
    /* JADX WARN: Code duplicated, block: B:31:0x0140  */
    /* JADX WARN: Code duplicated, block: B:43:0x0191 A[EDGE_INSN: B:43:0x0191->B:44:0x0193 BREAK  A[LOOP:1: B:37:0x0165->B:42:0x018e]] */
    /* JADX WARN: Code duplicated, block: B:49:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01fd  */
    private final Object c() {
        ActivityInfo activityInfo;
        boolean z2;
        String string;
        String str;
        String string2;
        String language;
        ul ulVar;
        v7.r rVar;
        String str2;
        String str3;
        List<ResolveInfo> listQueryIntentActivities;
        boolean zEquals;
        ul ulVar2;
        wl wlVar;
        boolean z8;
        String strJ;
        boolean z10;
        dm0 dm0Var = (dm0) this.f12816b;
        Context context = (Context) dm0Var.f7325c;
        PackageManager packageManager = context.getPackageManager();
        Locale locale = Locale.getDefault();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=donuts")), 65536);
        ResolveInfo resolveInfoResolveActivity2 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com")), 65536);
        String country = locale.getCountry();
        z7.d0 d0Var = u7.k.C.f33309c;
        a8.f fVar = v7.p.f34156g.f34157a;
        boolean zT = a8.f.t();
        boolean zK = b9.b.k(context);
        boolean zP = b9.b.p(context);
        String language2 = locale.getLanguage();
        ArrayList arrayList = new ArrayList();
        LocaleList localeList = LocaleList.getDefault();
        for (int i4 = 0; i4 < localeList.size(); i4++) {
            arrayList.add(localeList.get(i4).getLanguage());
        }
        ResolveInfo resolveInfoResolveActivity3 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.gms.ads")), 65536);
        if (resolveInfoResolveActivity3 == null || (activityInfo = resolveInfoResolveActivity3.activityInfo) == null) {
            string = null;
            z2 = true;
        } else {
            z2 = true;
            try {
                PackageInfo packageInfoC = d9.b.a(context).c(0, activityInfo.packageName);
                if (packageInfoC != null) {
                    int i10 = packageInfoC.versionCode;
                    String str4 = activityInfo.packageName;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 1 + String.valueOf(str4).length());
                    sb2.append(i10);
                    sb2.append(".");
                    sb2.append(str4);
                    string = sb2.toString();
                } else {
                    string = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        try {
            PackageInfo packageInfoC2 = d9.b.a(context).c(128, "com.android.vending");
            if (packageInfoC2 != null) {
                int i11 = packageInfoC2.versionCode;
                String str5 = packageInfoC2.packageName;
                str = string;
                try {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 1 + String.valueOf(str5).length());
                    sb3.append(i11);
                    sb3.append(".");
                    sb3.append(str5);
                    string2 = sb3.toString();
                } catch (Exception unused2) {
                    string2 = null;
                }
                String str6 = Build.FINGERPRINT;
                language = Locale.getDefault().getLanguage();
                ulVar = yl.f15305yf;
                rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    y80 y80VarI = z7.d0.I(context);
                    String str7 = y80VarI.f14794a;
                    str3 = y80VarI.f14795b;
                    str2 = str7;
                } else {
                    if (((Boolean) rVar.f34169c.a(yl.f15288xf)).booleanValue()) {
                        language = z7.d0.I(context).f14794a;
                    }
                    str2 = language;
                    str3 = null;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                ResolveInfo resolveInfoResolveActivity4 = packageManager.resolveActivity(intent, 0);
                listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
                if (listQueryIntentActivities == null || resolveInfoResolveActivity4 == null) {
                    zEquals = false;
                    break;
                }
                int i12 = 0;
                while (true) {
                    if (i12 >= listQueryIntentActivities.size()) {
                        zEquals = false;
                        break;
                    }
                    if (resolveInfoResolveActivity4.activityInfo.name.equals(listQueryIntentActivities.get(i12).activityInfo.name)) {
                        zEquals = resolveInfoResolveActivity4.activityInfo.packageName.equals(on1.a(context));
                        break;
                    }
                    i12++;
                }
                z7.d0 d0Var2 = u7.k.C.f33309c;
                long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                ulVar2 = yl.f15007gd;
                wlVar = v7.r.f34166e.f34169c;
                if (((Boolean) wlVar.a(ulVar2)).booleanValue() || !z7.d0.d(context)) {
                    z8 = false;
                } else {
                    z8 = z2;
                }
                if (((Boolean) wlVar.a(yl.f15071kd)).booleanValue()) {
                    strJ = "";
                } else if (((Boolean) wlVar.a(yl.f15105md)).booleanValue()) {
                    strJ = (String) dm0Var.f7327e;
                } else {
                    strJ = a8.f.j(context);
                }
                String str8 = strJ;
                if (resolveInfoResolveActivity2 != null) {
                    z10 = z2;
                } else {
                    z10 = false;
                }
                if (resolveInfoResolveActivity == null) {
                    z2 = false;
                }
                tg0 tg0Var = (tg0) dm0Var.f7324b;
                String str9 = Build.MODEL;
                return new ko0(z2, z10, country, zT, zK, zP, language2, arrayList, str, string2, zEquals, availableBytes, z8, str8, Build.VERSION.SDK_INT, str2, str3, tg0Var.a());
            }
            str = string;
        } catch (Exception unused3) {
        }
        string2 = null;
        String str10 = Build.FINGERPRINT;
        language = Locale.getDefault().getLanguage();
        ulVar = yl.f15305yf;
        rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            y80 y80VarI2 = z7.d0.I(context);
            String str11 = y80VarI2.f14794a;
            str3 = y80VarI2.f14795b;
            str2 = str11;
        } else {
            if (((Boolean) rVar.f34169c.a(yl.f15288xf)).booleanValue()) {
                language = z7.d0.I(context).f14794a;
            }
            str2 = language;
            str3 = null;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity5 = packageManager.resolveActivity(intent2, 0);
        listQueryIntentActivities = packageManager.queryIntentActivities(intent2, 65536);
        if (listQueryIntentActivities == null) {
            zEquals = false;
            break;
        }
        zEquals = false;
        break;
        z7.d0 d0Var3 = u7.k.C.f33309c;
        long availableBytes2 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
        ulVar2 = yl.f15007gd;
        wlVar = v7.r.f34166e.f34169c;
        if (((Boolean) wlVar.a(ulVar2)).booleanValue()) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (((Boolean) wlVar.a(yl.f15071kd)).booleanValue()) {
            strJ = "";
        } else if (((Boolean) wlVar.a(yl.f15105md)).booleanValue()) {
            strJ = (String) dm0Var.f7327e;
        } else {
            strJ = a8.f.j(context);
        }
        String str12 = strJ;
        if (resolveInfoResolveActivity2 != null) {
            z10 = z2;
        } else {
            z10 = false;
        }
        if (resolveInfoResolveActivity == null) {
            z2 = false;
        }
        tg0 tg0Var2 = (tg0) dm0Var.f7324b;
        String str13 = Build.MODEL;
        return new ko0(z2, z10, country, zT, zK, zP, language2, arrayList, str, string2, zEquals, availableBytes2, z8, str12, Build.VERSION.SDK_INT, str2, str3, tg0Var2.a());
    }

    /* JADX WARN: Code duplicated, block: B:184:0x03df  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:252:0x053d -> B:254:0x0549). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j;
        byte[] byteArray;
        ub1 ub1Var;
        int extensionVersion;
        boolean z2;
        int i4;
        int streamMaxVolume;
        int intExtra;
        boolean zIsCharging;
        int intExtra2;
        JSONObject jSONObject;
        ViewGroup viewGroup;
        v7.r rVar;
        String str;
        boolean z8;
        int i10;
        int i11 = -1;
        int i12 = 2;
        String strEncodeToString = null;
        Boolean boolValueOf = null;
        Bundle bundle = null;
        strEncodeToString = null;
        boolean z10 = true;
        boolean z11 = true;
        z = true;
        z = true;
        z = true;
        boolean z12 = true;
        int i13 = 0;
        boolean zIsActiveNetworkMetered = false;
        switch (this.f12815a) {
            case 0:
                Context context = (Context) this.f12816b;
                try {
                    return r41.c(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
                } catch (Throwable unused) {
                    return null;
                }
            case 1:
                Context context2 = ((ey) this.f12816b).f7768e;
                int i14 = wv.f14329a;
                Context applicationContext = context2.getApplicationContext();
                if (applicationContext != null) {
                    context2 = applicationContext;
                }
                ArrayList arrayList = new ArrayList();
                try {
                    PackageInfo packageInfoC = d9.b.a(context2).c(CodedOutputStream.DEFAULT_BUFFER_SIZE, context2.getApplicationInfo().packageName);
                    if (packageInfoC.requestedPermissions != null && packageInfoC.requestedPermissionsFlags != null) {
                        while (true) {
                            String[] strArr = packageInfoC.requestedPermissions;
                            if (i13 < strArr.length) {
                                if ((packageInfoC.requestedPermissionsFlags[i13] & 2) != 0) {
                                    arrayList.add(strArr[i13]);
                                }
                                i13++;
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                return arrayList;
            case 2:
                pz pzVar = (pz) this.f12816b;
                return Boolean.valueOf(pzVar.f11794c.k(pzVar.f11795d, pzVar.f11796e, pzVar));
            case 3:
                g00 g00Var = (g00) this.f12816b;
                g00Var.getClass();
                fj fjVar = u7.k.C.j;
                jj jjVar = g00Var.J;
                synchronized (fjVar.f8023c) {
                    try {
                        j = -2;
                        if (((kj) fjVar.f8026f) != null) {
                            if (((ij) fjVar.f8024d).v()) {
                                try {
                                    kj kjVar = (kj) fjVar.f8026f;
                                    Parcel parcelG1 = kjVar.g1();
                                    vh.c(parcelG1, jjVar);
                                    Parcel parcelZ1 = kjVar.z1(parcelG1, 3);
                                    long j10 = parcelZ1.readLong();
                                    parcelZ1.recycle();
                                    j = j10;
                                } catch (RemoteException e10) {
                                    int i15 = z7.z.f37050b;
                                    a8.m.d("Unable to call into cache service.", e10);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return Long.valueOf(j);
            case 4:
                CookieManager cookieManager = (CookieManager) this.f12816b;
                return cookieManager == null ? "" : cookieManager.getCookie((String) v7.r.f34166e.f34169c.a(yl.H1));
            case 5:
                return ((bi0) this.f12816b).getWritableDatabase();
            case 6:
                return ((ji0) this.f12816b).getWritableDatabase();
            case 7:
                dm0 dm0Var = (dm0) this.f12816b;
                ArrayList arrayList2 = new ArrayList();
                View view = (ViewGroup) dm0Var.f7327e;
                while (view != null) {
                    ViewParent parent = view.getParent();
                    if (parent != null) {
                        int iIndexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(HandleInvocationsFromAdViewer.KEY_AD_TYPE, parent.getClass().getName());
                        bundle2.putInt("index_of_child", iIndexOfChild);
                        arrayList2.add(bundle2);
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                    }
                    return new em0(i13, (Context) dm0Var.f7325c, ((rq0) dm0Var.f7324b).f12492f, arrayList2);
                }
                return new em0(i13, (Context) dm0Var.f7325c, ((rq0) dm0Var.f7324b).f12492f, arrayList2);
            case 8:
                hm0 hm0Var = (hm0) this.f12816b;
                ul ulVar = yl.f15084l8;
                v7.r rVar2 = v7.r.f34166e;
                if (((Boolean) rVar2.f34169c.a(ulVar)).booleanValue()) {
                    if ((((Boolean) rVar2.f34169c.a(yl.f15117n8)).booleanValue() ? Arrays.asList(((String) rVar2.f34169c.a(yl.f15133o8)).split(",")) : Arrays.asList(((String) rVar2.f34169c.a(yl.m8)).split(","))).contains(z7.e0.r(z7.e0.s(hm0Var.f8692c.f12490d)))) {
                        try {
                            lf1 lf1Var = lf1.f10213b;
                            synchronized (lf1Var) {
                                HashMap map = lf1Var.f10214a;
                                if (!map.containsKey("AES128_GCM")) {
                                    throw new GeneralSecurityException("Name AES128_GCM does not exist");
                                }
                                ub1Var = (ub1) map.get("AES128_GCM");
                            }
                            rb1 rb1VarR = rb1.r(new ps0(ub1Var, 7));
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    rb1VarR.m().c(byteArrayOutputStream);
                                    byteArrayOutputStream.close();
                                    byteArray = byteArrayOutputStream.toByteArray();
                                    strEncodeToString = Base64.encodeToString(byteArray, 11);
                                } catch (Throwable th3) {
                                    byteArrayOutputStream.close();
                                    throw th3;
                                }
                            } catch (IOException e11) {
                                e = e11;
                                throw new GeneralSecurityException("Serialize keyset failed", e);
                            } catch (IllegalArgumentException e12) {
                                e = e12;
                                throw new GeneralSecurityException("Serialize keyset failed", e);
                            }
                        } catch (GeneralSecurityException e13) {
                            z7.z.k("Failed to generate key".concat(e13.toString()));
                            u7.k.C.f33314h.d("CryptoUtils.generateKey", e13);
                            byteArray = new byte[0];
                        }
                    }
                }
                return new im0(strEncodeToString, i13);
            case 9:
                dm0 dm0Var2 = (dm0) this.f12816b;
                List<String> listAsList = Arrays.asList(((String) v7.r.f34166e.f34169c.a(yl.f15060k2)).split(";"));
                Bundle bundle3 = new Bundle();
                for (String str2 : listAsList) {
                    try {
                        ar0 ar0VarA = ((ge0) dm0Var2.f7325c).a(str2, new JSONObject());
                        ar0VarA.a();
                        boolean z13 = ((sf0) dm0Var2.f7324b).f12818b;
                        Bundle bundle4 = new Bundle();
                        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15286xd)).booleanValue() || z13) {
                            try {
                                wt wtVarQ3 = ar0VarA.f6316a.Q3();
                                if (wtVarQ3 != null) {
                                    try {
                                        bundle4.putString("sdk_version", wtVarQ3.toString());
                                    } catch (uq0 unused3) {
                                    }
                                }
                            } catch (Throwable th4) {
                                throw new uq0(th4);
                            }
                        }
                        try {
                            wt wtVarQ = ar0VarA.f6316a.Q();
                            if (wtVarQ != null) {
                                try {
                                    bundle4.putString("adapter_version", wtVarQ.toString());
                                } catch (uq0 unused4) {
                                }
                            }
                            bundle3.putBundle(str2, bundle4);
                        } catch (Throwable th5) {
                            throw new uq0(th5);
                        }
                    } catch (uq0 unused5) {
                    }
                }
                nm0 nm0Var = new nm0(0, bundle3);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15286xd)).booleanValue()) {
                    ((om0) dm0Var2.f7327e).f11364b = nm0Var;
                }
                return nm0Var;
            case 10:
                ContentResolver contentResolver = (ContentResolver) this.f12816b;
                return new qm0(i13, Settings.Secure.getString(contentResolver, "advertising_id"), Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 0) == 1);
            case 11:
                jm0 jm0Var = (jm0) this.f12816b;
                return new qm0(i12, ((rq0) jm0Var.f9435c).f12496k, ((gy) jm0Var.f9436d).C);
            case 12:
                a8.a aVar = (a8.a) ((rm0) this.f12816b).f12451c;
                ul ulVar2 = yl.Nb;
                wl wlVar = v7.r.f34166e.f34169c;
                if (!((Boolean) wlVar.a(ulVar2)).booleanValue()) {
                    return new xm0(null, 0);
                }
                z7.d0 d0Var = u7.k.C.f33309c;
                try {
                    int i16 = Build.VERSION.SDK_INT;
                    extensionVersion = (i16 < 30 || SdkExtensions.getExtensionVersion(30) <= 3) ? (!((Boolean) wlVar.a(yl.Qb)).booleanValue() || aVar.f276c < ((Integer) wlVar.a(yl.Pb)).intValue() || i16 < 31 || SdkExtensions.getExtensionVersion(31) < 9) ? 0 : SdkExtensions.getExtensionVersion(31) : SdkExtensions.getExtensionVersion(1000000);
                } catch (Exception e14) {
                    u7.k.C.f33314h.d("AdUtil.getAdServicesExtensionVersion", e14);
                }
                return new xm0(Integer.valueOf(extensionVersion), 0);
            case 13:
                AudioManager audioManager = (AudioManager) ((pm0) this.f12816b).f11705c.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                u7.k kVar = u7.k.C;
                float fA = kVar.f33315i.a();
                z7.a aVar2 = kVar.f33315i;
                synchronized (aVar2) {
                    z2 = aVar2.f36937a;
                }
                if (audioManager == null) {
                    return new zm0(-1, false, false, -1, -1, -1, -1, -1, fA, z2, true);
                }
                int mode = audioManager.getMode();
                boolean zIsMusicActive = audioManager.isMusicActive();
                boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
                int streamVolume = audioManager.getStreamVolume(3);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Mc)).booleanValue()) {
                    int iX = kVar.f33312f.x(audioManager);
                    streamMaxVolume = audioManager.getStreamMaxVolume(3);
                    i4 = iX;
                } else {
                    i4 = -1;
                    streamMaxVolume = -1;
                }
                return new zm0(mode, zIsMusicActive, zIsSpeakerphoneOn, streamVolume, i4, streamMaxVolume, audioManager.getRingerMode(), audioManager.getStreamVolume(2), fA, z2, false);
            case 14:
                pm0 pm0Var = (pm0) this.f12816b;
                double intExtra3 = -1.0d;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Rd)).booleanValue()) {
                    BatteryManager batteryManager = (BatteryManager) pm0Var.f11705c.getSystemService("batterymanager");
                    intExtra3 = batteryManager != null ? ((double) batteryManager.getIntProperty(4)) / 100.0d : -1.0d;
                    if (batteryManager != null) {
                        zIsCharging = batteryManager.isCharging();
                    } else {
                        Intent intentA = pm0Var.a();
                        if (intentA == null || ((intExtra2 = intentA.getIntExtra("status", -1)) != 2 && intExtra2 != 5)) {
                            z12 = false;
                        }
                    }
                    return new cn0(intExtra3, zIsCharging);
                }
                Intent intentA2 = pm0Var.a();
                if (intentA2 == null || ((intExtra = intentA2.getIntExtra("status", -1)) != 2 && intExtra != 5)) {
                    z12 = false;
                }
                if (intentA2 != null) {
                    intExtra3 = ((double) intentA2.getIntExtra("level", -1)) / ((double) intentA2.getIntExtra("scale", -1));
                }
                zIsCharging = z12;
                return new cn0(intExtra3, zIsCharging);
            case 15:
                dm0 dm0Var3 = (dm0) this.f12816b;
                rq0 rq0Var = (rq0) dm0Var3.f7324b;
                ie0 ie0Var = (ie0) dm0Var3.f7325c;
                String str3 = rq0Var.f12493g;
                String str4 = (String) dm0Var3.f7327e;
                ie0Var.getClass();
                ul ulVar3 = yl.f15063k5;
                wl wlVar2 = v7.r.f34166e.f34169c;
                if (!((Boolean) wlVar2.a(ulVar3)).booleanValue() || str3 == null || str4 == null) {
                    jSONObject = null;
                } else {
                    if (!ie0Var.f9027d) {
                        ie0Var.a();
                        if (((Boolean) wlVar2.a(yl.f15081l5)).booleanValue() && !ie0Var.f9029f.getAndSet(true)) {
                            u7.k.C.f33314h.g().f36947c.add(new he0(ie0Var, 0));
                        }
                    }
                    Map map2 = (Map) ie0Var.f9024a.get(str4);
                    if (map2 == null) {
                        jSONObject = null;
                    } else {
                        jSONObject = (JSONObject) map2.get(str3);
                        if (jSONObject == null) {
                            String strM = bp1.m(ie0Var.f9028e, str3, str4);
                            if (strM != null) {
                                jSONObject = (JSONObject) map2.get(strM);
                            } else {
                                jSONObject = null;
                            }
                        }
                    }
                }
                return new in0(i13, jSONObject, ((Boolean) wlVar2.a(yl.f15099m5)).booleanValue() ? ie0Var.f9025b : null);
            case 16:
                Context context3 = ((pm0) this.f12816b).f11705c;
                z7.d0 d0Var2 = u7.k.C.f33309c;
                ul ulVar4 = yl.f15101m7;
                wl wlVar3 = v7.r.f34166e.f34169c;
                String string = !((Boolean) wlVar3.a(ulVar4)).booleanValue() ? "" : context3.getSharedPreferences("mobileads_consent", 0).getString("consent_string", "");
                String string2 = ((Boolean) wlVar3.a(yl.f15132o7)).booleanValue() ? context3.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", "") : "";
                if (((Boolean) wlVar3.a(yl.f15116n7)).booleanValue()) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context3);
                    Bundle bundle5 = new Bundle();
                    if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                        bundle5.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
                    }
                    String[] strArr2 = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
                    for (int i17 = 0; i17 < 4; i17++) {
                        String str5 = strArr2[i17];
                        if (defaultSharedPreferences.contains(str5)) {
                            bundle5.putString(str5, defaultSharedPreferences.getString(str5, null));
                        }
                    }
                    bundle = bundle5;
                }
                return new on0(string, string2, bundle);
            case 17:
                pm0 pm0Var2 = (pm0) this.f12816b;
                z7.d0 d0Var3 = u7.k.C.f33309c;
                Object systemService = pm0Var2.f11705c.getSystemService("display");
                return new xm0(systemService instanceof DisplayManager ? Integer.valueOf(((DisplayManager) systemService).getDisplays().length) : null, 1);
            case 18:
                return new bm0(2, "requester_type_2".equals(z7.e0.s(((hm0) this.f12816b).f8692c.f12490d)));
            case 19:
                dm0 dm0Var4 = (dm0) this.f12816b;
                Set set = (Set) dm0Var4.f7324b;
                ul ulVar5 = yl.f14968e7;
                v7.r rVar3 = v7.r.f34166e;
                if (((Boolean) rVar3.f34169c.a(ulVar5)).booleanValue() && (viewGroup = (ViewGroup) dm0Var4.f7327e) != null && set.contains("banner")) {
                    return new pn0(Boolean.valueOf(viewGroup.isHardwareAccelerated()), 0);
                }
                if (((Boolean) rVar3.f34169c.a(yl.f14986f7)).booleanValue() && set.contains("native")) {
                    Context context4 = (Context) dm0Var4.f7325c;
                    if (context4 instanceof Activity) {
                        Activity activity = (Activity) context4;
                        Window window = activity.getWindow();
                        if (window == null || (window.getAttributes().flags & 16777216) == 0) {
                            try {
                                if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).flags & 512) == 0) {
                                    z11 = false;
                                }
                                boolValueOf = Boolean.valueOf(z11);
                                break;
                            } catch (PackageManager.NameNotFoundException unused6) {
                            }
                        } else {
                            boolValueOf = Boolean.TRUE;
                        }
                        return new pn0(boolValueOf, 0);
                    }
                }
                return new pn0(null, 0);
            case 20:
                gg0 gg0Var = (gg0) ((rm0) this.f12816b).f12451c;
                synchronized (gg0Var) {
                    ul ulVar6 = yl.Ca;
                    rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar6)).booleanValue() && gg0Var.f()) {
                        long j11 = gg0Var.f8286q;
                        u7.k.C.f33316k.getClass();
                        if (j11 < System.currentTimeMillis() / 1000) {
                            gg0Var.f8284o = "{}";
                            gg0Var.f8286q = Long.MAX_VALUE;
                            str = "";
                        } else if (gg0Var.f8284o.equals("{}")) {
                            str = "";
                        } else {
                            str = gg0Var.f8284o;
                        }
                    } else {
                        str = "";
                    }
                }
                String str6 = str;
                synchronized (gg0Var) {
                    z8 = gg0Var.f8288s;
                }
                return new rn0(str6, z8, u7.k.C.f33320o.g(), gg0Var.f8285p != null, gg0Var.f8292w < ((Long) rVar.f34169c.a(yl.Xa)).longValue());
            case 21:
                dm0 dm0Var5 = (dm0) this.f12816b;
                return new em0(z10 ? 1 : 0, (rq0) dm0Var5.f7324b, (PackageInfo) dm0Var5.f7325c, (z7.b0) dm0Var5.f7327e);
            case 22:
                return a();
            case 23:
                return b();
            case 24:
                jm0 jm0Var2 = (jm0) this.f12816b;
                kx kxVar = (kx) jm0Var2.f9434b;
                Context context5 = (Context) jm0Var2.f9436d;
                if (!kxVar.a(context5)) {
                    return new co0(null, null, null, null, null);
                }
                String strB = kxVar.b(context5);
                String str7 = strB == null ? "" : strB;
                String strC = kxVar.c(context5);
                String str8 = strC == null ? "" : strC;
                String strD = kxVar.d(context5);
                String str9 = strD == null ? "" : strD;
                String str10 = true != kxVar.a(context5) ? null : "fa";
                return new co0(str7, str8, str9, str10 == null ? "" : str10, "TIME_OUT".equals(str8) ? (Long) v7.r.f34166e.f34169c.a(yl.f14926c1) : null);
            case 25:
                dm0 dm0Var6 = (dm0) this.f12816b;
                Context context6 = (Context) dm0Var6.f7325c;
                boolean zD = d9.b.a(context6).d();
                z7.d0 d0Var4 = u7.k.C.f33309c;
                boolean zF = z7.d0.f(context6);
                String str11 = ((a8.a) dm0Var6.f7324b).f274a;
                int iMyUid = Process.myUid();
                boolean z14 = iMyUid == 0 || iMyUid == 1000;
                ApplicationInfo applicationInfo = context6.getApplicationInfo();
                return new do0(zD, zF, str11, z14, applicationInfo == null ? 0 : applicationInfo.targetSdkVersion, f9.d.d(context6, ModuleDescriptor.MODULE_ID, false), f9.d.a(context6, ModuleDescriptor.MODULE_ID), (String) dm0Var6.f7327e);
            case 26:
                return new nm0(3, f9.f.u(((pm0) this.f12816b).f11705c, (String) v7.r.f34166e.f34169c.a(yl.f15150p7)));
            case 27:
                Context context7 = ((pm0) this.f12816b).f11705c;
                return new jo0(iz.J(context7, "init_without_write"), iz.J(context7, "crash_without_write"));
            case 28:
                return c();
            default:
                Context context8 = ((pm0) this.f12816b).f11705c;
                TelephonyManager telephonyManager = (TelephonyManager) context8.getSystemService("phone");
                String networkOperator = telephonyManager.getNetworkOperator();
                int phoneType = telephonyManager.getPhoneType();
                u7.k kVar2 = u7.k.C;
                z7.d0 d0Var5 = kVar2.f33309c;
                if (z7.d0.c(context8)) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context8.getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        int type = activeNetworkInfo.getType();
                        int iOrdinal = activeNetworkInfo.getDetailedState().ordinal();
                        i10 = type;
                        i11 = iOrdinal;
                    } else {
                        i10 = -1;
                    }
                    zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                } else {
                    i10 = -2;
                }
                return new lo0(networkOperator, i10, kVar2.f33312f.y(context8), phoneType, zIsActiveNetworkMetered, i11);
        }
    }
}
