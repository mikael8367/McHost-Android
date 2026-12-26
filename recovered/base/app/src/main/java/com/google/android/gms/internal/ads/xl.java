package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.ConditionVariable;
import android.os.StrictMode;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xl implements j51 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f14586b;

    public /* synthetic */ xl(Context context, int i4) {
        this.f14585a = i4;
        this.f14586b = context;
    }

    public ListenableFuture a(boolean z2) {
        try {
            y4.b bVar = new y4.b(z2);
            w4.a aVarA = w4.a.a(this.f14586b);
            return aVarA != null ? aVarA.b(bVar) : r41.z(new IllegalStateException());
        } catch (Exception e10) {
            return r41.z(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd A[Catch: all -> 0x006c, TRY_ENTER, TryCatch #5 {all -> 0x006c, blocks: (B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072, B:72:0x012c), top: B:120:0x005f, outer: #2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1 A[Catch: all -> 0x006c, TryCatch #5 {all -> 0x006c, blocks: (B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072, B:72:0x012c), top: B:120:0x005f, outer: #2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0101 A[Catch: all -> 0x006c, TRY_ENTER, TryCatch #5 {all -> 0x006c, blocks: (B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072, B:72:0x012c), top: B:120:0x005f, outer: #2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0111  */
    /* JADX WARN: Code duplicated, block: B:67:0x0112 A[Catch: all -> 0x006c, TryCatch #5 {all -> 0x006c, blocks: (B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072, B:72:0x012c), top: B:120:0x005f, outer: #2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0120 A[Catch: all -> 0x006c, TryCatch #5 {all -> 0x006c, blocks: (B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072, B:72:0x012c), top: B:120:0x005f, outer: #2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0162 A[Catch: all -> 0x0028, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0028, blocks: (B:11:0x0021, B:13:0x0025, B:17:0x002b, B:19:0x0030, B:20:0x0032, B:22:0x0044, B:23:0x0048, B:24:0x004a, B:51:0x00c3, B:52:0x00c7, B:53:0x00ca, B:62:0x00fc, B:81:0x0162, B:102:0x01d6, B:103:0x01dd, B:105:0x01df, B:106:0x01e6, B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072), top: B:115:0x0021, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0168 A[Catch: all -> 0x006c, TRY_ENTER, TryCatch #5 {all -> 0x006c, blocks: (B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072, B:72:0x012c), top: B:120:0x005f, outer: #2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0176 A[Catch: all -> 0x006c, TryCatch #5 {all -> 0x006c, blocks: (B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072, B:72:0x012c), top: B:120:0x005f, outer: #2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0199 A[Catch: all -> 0x006c, TryCatch #5 {all -> 0x006c, blocks: (B:26:0x005f, B:40:0x007c, B:43:0x0088, B:44:0x0092, B:46:0x0098, B:48:0x00a8, B:50:0x00bf, B:55:0x00cd, B:57:0x00d1, B:59:0x00e1, B:61:0x00f8, B:64:0x0101, B:76:0x0158, B:83:0x0168, B:85:0x0176, B:87:0x0184, B:88:0x018b, B:90:0x0199, B:92:0x019d, B:93:0x01a0, B:95:0x01a4, B:97:0x01c4, B:99:0x01d0, B:100:0x01d3, B:101:0x01d4, B:67:0x0112, B:69:0x0120, B:71:0x0128, B:73:0x0148, B:74:0x014b, B:78:0x015c, B:79:0x015f, B:29:0x0065, B:35:0x0072, B:72:0x012c), top: B:120:0x005f, outer: #2, inners: #4 }] */
    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public Object mo48zza() {
        Context applicationContext;
        SharedPreferences sharedPreferencesO;
        SharedPreferences sharedPreferences;
        StrictMode.ThreadPolicy threadPolicy;
        String string;
        v7.r rVar;
        SharedPreferences sharedPreferences2;
        StrictMode.ThreadPolicy threadPolicy2;
        SharedPreferences sharedPreferences3;
        ConditionVariable conditionVariable;
        ob obVar;
        switch (this.f14585a) {
            case 0:
                ul ulVar = yl.f14888a;
                wl wlVar = v7.r.f34166e.f34169c;
                Context applicationContext2 = this.f14586b;
                if (!wlVar.f14229c) {
                    synchronized (wlVar.f14227a) {
                        try {
                            if (!wlVar.f14229c) {
                                if (!wlVar.f14230d) {
                                    wlVar.f14230d = true;
                                }
                                wlVar.f14235i = TextUtils.equals(applicationContext2.getPackageName(), "com.google.android.gms");
                                if (applicationContext2.getApplicationContext() != null) {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                }
                                wlVar.f14233g = applicationContext2;
                                try {
                                    wlVar.f14232f = d9.b.a(applicationContext2).b(128, wlVar.f14233g.getPackageName()).metaData;
                                    break;
                                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                                }
                                try {
                                    Context context = wlVar.f14233g;
                                    if (context == null) {
                                        context = null;
                                    } else {
                                        try {
                                            applicationContext = context.createPackageContext("com.google.android.gms", 0);
                                        } catch (PackageManager.NameNotFoundException unused2) {
                                            applicationContext = null;
                                        }
                                        if (applicationContext != null || (applicationContext = context.getApplicationContext()) != null) {
                                            context = applicationContext;
                                        }
                                    }
                                    if (context != null) {
                                        bc1 bc1Var = v7.r.f34166e.f34168b;
                                        sharedPreferencesO = bc1.o(context);
                                    } else {
                                        sharedPreferencesO = null;
                                    }
                                    if (sharedPreferencesO != null) {
                                        rn.f12460a.set(new vl(wlVar, sharedPreferencesO));
                                    }
                                    if (!wlVar.f14235i) {
                                        ob obVar2 = wm.f14248d;
                                        if (((Long) obVar2.o()).longValue() > 0 && iz.J(wlVar.f14233g, "crash_without_write") >= ((Long) obVar2.o()).longValue()) {
                                            wlVar.j = true;
                                            wlVar.f14229c = true;
                                            wlVar.f14230d = false;
                                            conditionVariable = wlVar.f14228b;
                                        } else if (wlVar.f14235i) {
                                            Context context2 = wlVar.f14233g;
                                            if (!((Boolean) cn.f6935k.o()).booleanValue()) {
                                                if (((Boolean) cn.f6936l.o()).booleanValue()) {
                                                    threadPolicy = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                    string = sharedPreferences.getString("app_settings_json", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy);
                                                    if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                    }
                                                }
                                                if (context == null) {
                                                    wlVar.f14230d = false;
                                                    conditionVariable = wlVar.f14228b;
                                                } else {
                                                    rVar = v7.r.f34166e;
                                                    bc1 bc1Var2 = rVar.f34168b;
                                                    wlVar.f14231e = bc1.o(context);
                                                    if (!wlVar.f14235i) {
                                                        rVar.f34170d.a(wlVar.f14233g);
                                                    }
                                                    if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                    }
                                                    sharedPreferences2 = wlVar.f14231e;
                                                    if (sharedPreferences2 != null) {
                                                        threadPolicy2 = StrictMode.getThreadPolicy();
                                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                        String string2 = sharedPreferences2.getString("flag_configuration", "{}");
                                                        StrictMode.setThreadPolicy(threadPolicy2);
                                                        wlVar.f14234h = new JSONObject(string2);
                                                    }
                                                    wlVar.f14229c = true;
                                                    wlVar.f14230d = false;
                                                    wlVar.f14228b.open();
                                                }
                                            }
                                            context = wlVar.f14233g;
                                            if (context == null) {
                                                wlVar.f14230d = false;
                                                conditionVariable = wlVar.f14228b;
                                            } else {
                                                rVar = v7.r.f34166e;
                                                bc1 bc1Var3 = rVar.f34168b;
                                                wlVar.f14231e = bc1.o(context);
                                                if (!wlVar.f14235i) {
                                                    rVar.f34170d.a(wlVar.f14233g);
                                                }
                                                if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                    sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                }
                                                sharedPreferences2 = wlVar.f14231e;
                                                if (sharedPreferences2 != null) {
                                                    threadPolicy2 = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                    String string3 = sharedPreferences2.getString("flag_configuration", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                    wlVar.f14234h = new JSONObject(string3);
                                                }
                                                wlVar.f14229c = true;
                                                wlVar.f14230d = false;
                                                wlVar.f14228b.open();
                                            }
                                        } else {
                                            obVar = wm.f14250f;
                                            if (((Long) obVar.o()).longValue() > 0 || iz.J(wlVar.f14233g, "init_without_write") < ((Long) obVar.o()).longValue()) {
                                                Context context3 = wlVar.f14233g;
                                                if (!((Boolean) cn.f6935k.o()).booleanValue()) {
                                                    if (((Boolean) cn.f6936l.o()).booleanValue() && (sharedPreferences = context3.getSharedPreferences("admob", 0)) != null) {
                                                        threadPolicy = StrictMode.getThreadPolicy();
                                                        try {
                                                            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                            string = sharedPreferences.getString("app_settings_json", "{}");
                                                            StrictMode.setThreadPolicy(threadPolicy);
                                                            try {
                                                                if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                                }
                                                            } catch (JSONException unused3) {
                                                            }
                                                        } catch (Throwable th2) {
                                                            StrictMode.setThreadPolicy(threadPolicy);
                                                            throw th2;
                                                        }
                                                    }
                                                    if (context == null) {
                                                        wlVar.f14230d = false;
                                                        conditionVariable = wlVar.f14228b;
                                                    } else {
                                                        rVar = v7.r.f34166e;
                                                        bc1 bc1Var4 = rVar.f34168b;
                                                        wlVar.f14231e = bc1.o(context);
                                                        if (!wlVar.f14235i && ((Boolean) cn.f6930e.o()).booleanValue()) {
                                                            rVar.f34170d.a(wlVar.f14233g);
                                                        }
                                                        if (!((Boolean) cn.f6928c.o()).booleanValue() && (sharedPreferences3 = wlVar.f14231e) != null) {
                                                            sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                        }
                                                        sharedPreferences2 = wlVar.f14231e;
                                                        if (sharedPreferences2 != null) {
                                                            try {
                                                                threadPolicy2 = StrictMode.getThreadPolicy();
                                                                try {
                                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                                    String string4 = sharedPreferences2.getString("flag_configuration", "{}");
                                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                                    wlVar.f14234h = new JSONObject(string4);
                                                                } catch (Throwable th3) {
                                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                                    throw th3;
                                                                }
                                                            } catch (JSONException unused4) {
                                                            }
                                                        }
                                                        wlVar.f14229c = true;
                                                        wlVar.f14230d = false;
                                                        wlVar.f14228b.open();
                                                    }
                                                }
                                                context = wlVar.f14233g;
                                                if (context == null) {
                                                    wlVar.f14230d = false;
                                                    conditionVariable = wlVar.f14228b;
                                                } else {
                                                    rVar = v7.r.f34166e;
                                                    bc1 bc1Var5 = rVar.f34168b;
                                                    wlVar.f14231e = bc1.o(context);
                                                    if (!wlVar.f14235i) {
                                                        rVar.f34170d.a(wlVar.f14233g);
                                                    }
                                                    if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                    }
                                                    sharedPreferences2 = wlVar.f14231e;
                                                    if (sharedPreferences2 != null) {
                                                        threadPolicy2 = StrictMode.getThreadPolicy();
                                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                        String string5 = sharedPreferences2.getString("flag_configuration", "{}");
                                                        StrictMode.setThreadPolicy(threadPolicy2);
                                                        wlVar.f14234h = new JSONObject(string5);
                                                    }
                                                    wlVar.f14229c = true;
                                                    wlVar.f14230d = false;
                                                    wlVar.f14228b.open();
                                                }
                                            } else {
                                                wlVar.j = true;
                                                wlVar.f14229c = true;
                                                wlVar.f14230d = false;
                                                conditionVariable = wlVar.f14228b;
                                            }
                                        }
                                        conditionVariable.open();
                                    } else if (wlVar.f14235i) {
                                        obVar = wm.f14250f;
                                        if (((Long) obVar.o()).longValue() > 0) {
                                            Context context4 = wlVar.f14233g;
                                            if (!((Boolean) cn.f6935k.o()).booleanValue()) {
                                                if (((Boolean) cn.f6936l.o()).booleanValue()) {
                                                    threadPolicy = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                    string = sharedPreferences.getString("app_settings_json", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy);
                                                    if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                    }
                                                }
                                                if (context == null) {
                                                    wlVar.f14230d = false;
                                                    conditionVariable = wlVar.f14228b;
                                                    conditionVariable.open();
                                                } else {
                                                    rVar = v7.r.f34166e;
                                                    bc1 bc1Var6 = rVar.f34168b;
                                                    wlVar.f14231e = bc1.o(context);
                                                    if (!wlVar.f14235i) {
                                                        rVar.f34170d.a(wlVar.f14233g);
                                                    }
                                                    if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                    }
                                                    sharedPreferences2 = wlVar.f14231e;
                                                    if (sharedPreferences2 != null) {
                                                        threadPolicy2 = StrictMode.getThreadPolicy();
                                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                        String string6 = sharedPreferences2.getString("flag_configuration", "{}");
                                                        StrictMode.setThreadPolicy(threadPolicy2);
                                                        wlVar.f14234h = new JSONObject(string6);
                                                    }
                                                    wlVar.f14229c = true;
                                                    wlVar.f14230d = false;
                                                    wlVar.f14228b.open();
                                                }
                                            }
                                            context = wlVar.f14233g;
                                            if (context == null) {
                                                wlVar.f14230d = false;
                                                conditionVariable = wlVar.f14228b;
                                                conditionVariable.open();
                                            } else {
                                                rVar = v7.r.f34166e;
                                                bc1 bc1Var7 = rVar.f34168b;
                                                wlVar.f14231e = bc1.o(context);
                                                if (!wlVar.f14235i) {
                                                    rVar.f34170d.a(wlVar.f14233g);
                                                }
                                                if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                    sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                }
                                                sharedPreferences2 = wlVar.f14231e;
                                                if (sharedPreferences2 != null) {
                                                    threadPolicy2 = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                    String string7 = sharedPreferences2.getString("flag_configuration", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                    wlVar.f14234h = new JSONObject(string7);
                                                }
                                                wlVar.f14229c = true;
                                                wlVar.f14230d = false;
                                                wlVar.f14228b.open();
                                            }
                                        } else {
                                            Context context5 = wlVar.f14233g;
                                            if (!((Boolean) cn.f6935k.o()).booleanValue()) {
                                                if (((Boolean) cn.f6936l.o()).booleanValue()) {
                                                    threadPolicy = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                    string = sharedPreferences.getString("app_settings_json", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy);
                                                    if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                    }
                                                }
                                                if (context == null) {
                                                    wlVar.f14230d = false;
                                                    conditionVariable = wlVar.f14228b;
                                                    conditionVariable.open();
                                                } else {
                                                    rVar = v7.r.f34166e;
                                                    bc1 bc1Var8 = rVar.f34168b;
                                                    wlVar.f14231e = bc1.o(context);
                                                    if (!wlVar.f14235i) {
                                                        rVar.f34170d.a(wlVar.f14233g);
                                                    }
                                                    if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                    }
                                                    sharedPreferences2 = wlVar.f14231e;
                                                    if (sharedPreferences2 != null) {
                                                        threadPolicy2 = StrictMode.getThreadPolicy();
                                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                        String string8 = sharedPreferences2.getString("flag_configuration", "{}");
                                                        StrictMode.setThreadPolicy(threadPolicy2);
                                                        wlVar.f14234h = new JSONObject(string8);
                                                    }
                                                    wlVar.f14229c = true;
                                                    wlVar.f14230d = false;
                                                    wlVar.f14228b.open();
                                                }
                                            }
                                            context = wlVar.f14233g;
                                            if (context == null) {
                                                wlVar.f14230d = false;
                                                conditionVariable = wlVar.f14228b;
                                                conditionVariable.open();
                                            } else {
                                                rVar = v7.r.f34166e;
                                                bc1 bc1Var9 = rVar.f34168b;
                                                wlVar.f14231e = bc1.o(context);
                                                if (!wlVar.f14235i) {
                                                    rVar.f34170d.a(wlVar.f14233g);
                                                }
                                                if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                    sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                }
                                                sharedPreferences2 = wlVar.f14231e;
                                                if (sharedPreferences2 != null) {
                                                    threadPolicy2 = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                    String string9 = sharedPreferences2.getString("flag_configuration", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                    wlVar.f14234h = new JSONObject(string9);
                                                }
                                                wlVar.f14229c = true;
                                                wlVar.f14230d = false;
                                                wlVar.f14228b.open();
                                            }
                                        }
                                    } else {
                                        Context context6 = wlVar.f14233g;
                                        if (!((Boolean) cn.f6935k.o()).booleanValue()) {
                                            if (((Boolean) cn.f6936l.o()).booleanValue()) {
                                                threadPolicy = StrictMode.getThreadPolicy();
                                                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                string = sharedPreferences.getString("app_settings_json", "{}");
                                                StrictMode.setThreadPolicy(threadPolicy);
                                                if (new JSONObject(string).optBoolean("local_flags_enabled")) {
                                                }
                                            }
                                            if (context == null) {
                                                wlVar.f14230d = false;
                                                conditionVariable = wlVar.f14228b;
                                                conditionVariable.open();
                                            } else {
                                                rVar = v7.r.f34166e;
                                                bc1 bc1Var10 = rVar.f34168b;
                                                wlVar.f14231e = bc1.o(context);
                                                if (!wlVar.f14235i) {
                                                    rVar.f34170d.a(wlVar.f14233g);
                                                }
                                                if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                    sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                                }
                                                sharedPreferences2 = wlVar.f14231e;
                                                if (sharedPreferences2 != null) {
                                                    threadPolicy2 = StrictMode.getThreadPolicy();
                                                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                    String string10 = sharedPreferences2.getString("flag_configuration", "{}");
                                                    StrictMode.setThreadPolicy(threadPolicy2);
                                                    wlVar.f14234h = new JSONObject(string10);
                                                }
                                                wlVar.f14229c = true;
                                                wlVar.f14230d = false;
                                                wlVar.f14228b.open();
                                            }
                                        }
                                        context = wlVar.f14233g;
                                        if (context == null) {
                                            wlVar.f14230d = false;
                                            conditionVariable = wlVar.f14228b;
                                            conditionVariable.open();
                                        } else {
                                            rVar = v7.r.f34166e;
                                            bc1 bc1Var11 = rVar.f34168b;
                                            wlVar.f14231e = bc1.o(context);
                                            if (!wlVar.f14235i) {
                                                rVar.f34170d.a(wlVar.f14233g);
                                            }
                                            if (!((Boolean) cn.f6928c.o()).booleanValue()) {
                                                sharedPreferences3.registerOnSharedPreferenceChangeListener(wlVar);
                                            }
                                            sharedPreferences2 = wlVar.f14231e;
                                            if (sharedPreferences2 != null) {
                                                threadPolicy2 = StrictMode.getThreadPolicy();
                                                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().permitDiskWrites().build());
                                                String string11 = sharedPreferences2.getString("flag_configuration", "{}");
                                                StrictMode.setThreadPolicy(threadPolicy2);
                                                wlVar.f14234h = new JSONObject(string11);
                                            }
                                            wlVar.f14229c = true;
                                            wlVar.f14230d = false;
                                            wlVar.f14228b.open();
                                        }
                                    }
                                } catch (Throwable th4) {
                                    wlVar.f14230d = false;
                                    wlVar.f14228b.open();
                                    throw th4;
                                }
                                break;
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
                return null;
            default:
                int i4 = lu1.A;
                return new q(this.f14586b);
        }
    }
}
