package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hx0 implements vr0, r2.i, nc0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f8825f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8830e;

    public /* synthetic */ hx0(ab.g gVar, boolean z2, ArrayList arrayList, uj ujVar, zj zjVar) {
        this.f8827b = gVar;
        this.f8826a = z2;
        this.f8828c = arrayList;
        this.f8829d = ujVar;
        this.f8830e = zjVar;
    }

    public static hx0 a(xu0 xu0Var, zu0 zu0Var, bv0 bv0Var, bv0 bv0Var2, boolean z2) {
        if (bv0Var == bv0.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        xu0 xu0Var2 = xu0.DEFINED_BY_JAVASCRIPT;
        bv0 bv0Var3 = bv0.NATIVE;
        if (xu0Var == xu0Var2 && bv0Var == bv0Var3) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (zu0Var == zu0.DEFINED_BY_JAVASCRIPT && bv0Var == bv0Var3) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new hx0(xu0Var, zu0Var, bv0Var, bv0Var2, z2);
    }

    public static String m(mh mhVar) {
        qh qhVarG = rh.G();
        String strZ = mhVar.z().z();
        qhVarG.c();
        ((rh) qhVarG.f6964b).I(strZ);
        String strA = mhVar.z().A();
        qhVarG.c();
        ((rh) qhVarG.f6964b).J(strA);
        long jC = mhVar.z().C();
        qhVarG.c();
        ((rh) qhVarG.f6964b).L(jC);
        long jD = mhVar.z().D();
        qhVarG.c();
        ((rh) qhVarG.f6964b).M(jD);
        long jB = mhVar.z().B();
        qhVarG.c();
        ((rh) qhVarG.f6964b).K(jB);
        return b9.b.b(((rh) qhVarG.e()).b());
    }

    public static String n(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        ze zeVarZ = af.z();
        zeVarZ.c();
        ((af) zeVarZ.f6964b).D(5);
        oo1 oo1VarT = qo1.t(bArr, 0, bArr.length);
        zeVarZ.c();
        ((af) zeVarZ.f6964b).A(oo1VarT);
        return Base64.encodeToString(((af) zeVarZ.e()).b(), 11);
    }

    public synchronized String b(Context context) {
        byte[] bArrP;
        try {
            HashMap mapZzb = ((kx0) this.f8829d).zzb();
            mapZzb.put("f", "q");
            mapZzb.put("ctx", context);
            mapZzb.put("aid", null);
            bArrP = p(mapZzb);
            if (this.f8826a) {
                mapZzb.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return n(bArrP);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ef A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:5:0x000a, B:7:0x0019, B:9:0x0023, B:10:0x0028, B:14:0x002d, B:16:0x0043, B:19:0x004e, B:22:0x0059, B:31:0x009f, B:33:0x00bf, B:34:0x00c4, B:36:0x00c6, B:38:0x00d4, B:39:0x00d9, B:42:0x00dd, B:47:0x00e7, B:48:0x00ed, B:50:0x00ef, B:52:0x0125, B:53:0x0136, B:55:0x013c, B:56:0x0141, B:58:0x0143, B:60:0x014e, B:61:0x0155, B:63:0x015c, B:64:0x0163, B:66:0x017d, B:68:0x0189, B:69:0x018c, B:70:0x018f, B:71:0x0194, B:23:0x007c, B:25:0x0082, B:28:0x008d, B:29:0x009d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0125 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:5:0x000a, B:7:0x0019, B:9:0x0023, B:10:0x0028, B:14:0x002d, B:16:0x0043, B:19:0x004e, B:22:0x0059, B:31:0x009f, B:33:0x00bf, B:34:0x00c4, B:36:0x00c6, B:38:0x00d4, B:39:0x00d9, B:42:0x00dd, B:47:0x00e7, B:48:0x00ed, B:50:0x00ef, B:52:0x0125, B:53:0x0136, B:55:0x013c, B:56:0x0141, B:58:0x0143, B:60:0x014e, B:61:0x0155, B:63:0x015c, B:64:0x0163, B:66:0x017d, B:68:0x0189, B:69:0x018c, B:70:0x018f, B:71:0x0194, B:23:0x007c, B:25:0x0082, B:28:0x008d, B:29:0x009d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:55:0x013c A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:5:0x000a, B:7:0x0019, B:9:0x0023, B:10:0x0028, B:14:0x002d, B:16:0x0043, B:19:0x004e, B:22:0x0059, B:31:0x009f, B:33:0x00bf, B:34:0x00c4, B:36:0x00c6, B:38:0x00d4, B:39:0x00d9, B:42:0x00dd, B:47:0x00e7, B:48:0x00ed, B:50:0x00ef, B:52:0x0125, B:53:0x0136, B:55:0x013c, B:56:0x0141, B:58:0x0143, B:60:0x014e, B:61:0x0155, B:63:0x015c, B:64:0x0163, B:66:0x017d, B:68:0x0189, B:69:0x018c, B:70:0x018f, B:71:0x0194, B:23:0x007c, B:25:0x0082, B:28:0x008d, B:29:0x009d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0143 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:5:0x000a, B:7:0x0019, B:9:0x0023, B:10:0x0028, B:14:0x002d, B:16:0x0043, B:19:0x004e, B:22:0x0059, B:31:0x009f, B:33:0x00bf, B:34:0x00c4, B:36:0x00c6, B:38:0x00d4, B:39:0x00d9, B:42:0x00dd, B:47:0x00e7, B:48:0x00ed, B:50:0x00ef, B:52:0x0125, B:53:0x0136, B:55:0x013c, B:56:0x0141, B:58:0x0143, B:60:0x014e, B:61:0x0155, B:63:0x015c, B:64:0x0163, B:66:0x017d, B:68:0x0189, B:69:0x018c, B:70:0x018f, B:71:0x0194, B:23:0x007c, B:25:0x0082, B:28:0x008d, B:29:0x009d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x014e A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:5:0x000a, B:7:0x0019, B:9:0x0023, B:10:0x0028, B:14:0x002d, B:16:0x0043, B:19:0x004e, B:22:0x0059, B:31:0x009f, B:33:0x00bf, B:34:0x00c4, B:36:0x00c6, B:38:0x00d4, B:39:0x00d9, B:42:0x00dd, B:47:0x00e7, B:48:0x00ed, B:50:0x00ef, B:52:0x0125, B:53:0x0136, B:55:0x013c, B:56:0x0141, B:58:0x0143, B:60:0x014e, B:61:0x0155, B:63:0x015c, B:64:0x0163, B:66:0x017d, B:68:0x0189, B:69:0x018c, B:70:0x018f, B:71:0x0194, B:23:0x007c, B:25:0x0082, B:28:0x008d, B:29:0x009d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x015c A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:5:0x000a, B:7:0x0019, B:9:0x0023, B:10:0x0028, B:14:0x002d, B:16:0x0043, B:19:0x004e, B:22:0x0059, B:31:0x009f, B:33:0x00bf, B:34:0x00c4, B:36:0x00c6, B:38:0x00d4, B:39:0x00d9, B:42:0x00dd, B:47:0x00e7, B:48:0x00ed, B:50:0x00ef, B:52:0x0125, B:53:0x0136, B:55:0x013c, B:56:0x0141, B:58:0x0143, B:60:0x014e, B:61:0x0155, B:63:0x015c, B:64:0x0163, B:66:0x017d, B:68:0x0189, B:69:0x018c, B:70:0x018f, B:71:0x0194, B:23:0x007c, B:25:0x0082, B:28:0x008d, B:29:0x009d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x017d A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:5:0x000a, B:7:0x0019, B:9:0x0023, B:10:0x0028, B:14:0x002d, B:16:0x0043, B:19:0x004e, B:22:0x0059, B:31:0x009f, B:33:0x00bf, B:34:0x00c4, B:36:0x00c6, B:38:0x00d4, B:39:0x00d9, B:42:0x00dd, B:47:0x00e7, B:48:0x00ed, B:50:0x00ef, B:52:0x0125, B:53:0x0136, B:55:0x013c, B:56:0x0141, B:58:0x0143, B:60:0x014e, B:61:0x0155, B:63:0x015c, B:64:0x0163, B:66:0x017d, B:68:0x0189, B:69:0x018c, B:70:0x018f, B:71:0x0194, B:23:0x007c, B:25:0x0082, B:28:0x008d, B:29:0x009d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0189 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:5:0x000a, B:7:0x0019, B:9:0x0023, B:10:0x0028, B:14:0x002d, B:16:0x0043, B:19:0x004e, B:22:0x0059, B:31:0x009f, B:33:0x00bf, B:34:0x00c4, B:36:0x00c6, B:38:0x00d4, B:39:0x00d9, B:42:0x00dd, B:47:0x00e7, B:48:0x00ed, B:50:0x00ef, B:52:0x0125, B:53:0x0136, B:55:0x013c, B:56:0x0141, B:58:0x0143, B:60:0x014e, B:61:0x0155, B:63:0x015c, B:64:0x0163, B:66:0x017d, B:68:0x0189, B:69:0x018c, B:70:0x018f, B:71:0x0194, B:23:0x007c, B:25:0x0082, B:28:0x008d, B:29:0x009d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:80:0x018c A[SYNTHETIC] */
    public boolean c(mh mhVar, bc1 bc1Var) {
        boolean zA;
        long jCurrentTimeMillis;
        String string;
        SharedPreferences.Editor editorEdit;
        HashSet hashSet;
        rh rhVarQ;
        rh rhVarQ2;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (f8825f) {
            try {
                rh rhVarQ3 = q(1);
                String strZ = mhVar.z().z();
                if (rhVarQ3 != null && rhVarQ3.z().equals(strZ)) {
                    o(4014, jCurrentTimeMillis2);
                    return false;
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                File fileH = h(strZ);
                if (fileH.exists()) {
                    boolean zIsDirectory = fileH.isDirectory();
                    String str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                    if (true != zIsDirectory) {
                        str = "0";
                    }
                    boolean zIsFile = fileH.isFile();
                    String str2 = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                    if (true != zIsFile) {
                        str2 = "0";
                    }
                    StringBuilder sb2 = new StringBuilder(7);
                    sb2.append("d:");
                    sb2.append(str);
                    sb2.append(",f:");
                    sb2.append(str2);
                    ((ww0) this.f8830e).i(sb2.toString(), jCurrentTimeMillis3, 4023);
                    o(4015, jCurrentTimeMillis3);
                } else if (!fileH.mkdirs()) {
                    boolean zCanWrite = fileH.canWrite();
                    String str3 = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                    if (true != zCanWrite) {
                        str3 = "0";
                    }
                    ((ww0) this.f8830e).i("cw:".concat(str3), jCurrentTimeMillis3, 4024);
                    o(4015, jCurrentTimeMillis3);
                    return false;
                }
                File fileH2 = h(strZ);
                File file = new File(fileH2, "pcam.jar");
                File file2 = new File(fileH2, "pcbc");
                if (!bp1.B(file, mhVar.A().a())) {
                    o(4016, jCurrentTimeMillis2);
                    return false;
                }
                if (!bp1.B(file2, mhVar.B().a())) {
                    o(4017, jCurrentTimeMillis2);
                    return false;
                }
                if (bc1Var != null) {
                    try {
                        zA = iw0.a(file);
                    } catch (GeneralSecurityException unused) {
                        zA = false;
                    }
                    if (zA) {
                        String strM = m(mhVar);
                        jCurrentTimeMillis = System.currentTimeMillis();
                        SharedPreferences sharedPreferences = (SharedPreferences) this.f8828c;
                        string = sharedPreferences.getString("LATMTD".concat(String.valueOf((String) this.f8829d)), null);
                        editorEdit = sharedPreferences.edit();
                        editorEdit.putString("LATMTD".concat(String.valueOf((String) this.f8829d)), strM);
                        if (string != null) {
                            editorEdit.putString("FBAMTD".concat(String.valueOf((String) this.f8829d)), string);
                        }
                        if (!editorEdit.commit()) {
                            hashSet = new HashSet();
                            rhVarQ = q(1);
                            if (rhVarQ != null) {
                                hashSet.add(rhVarQ.z());
                            }
                            rhVarQ2 = q(2);
                            if (rhVarQ2 != null) {
                                hashSet.add(rhVarQ2.z());
                            }
                            for (File file3 : new File(((Context) this.f8827b).getDir("pccache", 0), (String) this.f8829d).listFiles()) {
                                if (!hashSet.contains(file3.getName())) {
                                    bp1.Q(file3);
                                }
                            }
                            o(5014, jCurrentTimeMillis2);
                            return true;
                        }
                        o(4019, jCurrentTimeMillis);
                    } else {
                        o(4018, jCurrentTimeMillis2);
                        bp1.Q(fileH2);
                    }
                } else {
                    String strM2 = m(mhVar);
                    jCurrentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferences2 = (SharedPreferences) this.f8828c;
                    string = sharedPreferences2.getString("LATMTD".concat(String.valueOf((String) this.f8829d)), null);
                    editorEdit = sharedPreferences2.edit();
                    editorEdit.putString("LATMTD".concat(String.valueOf((String) this.f8829d)), strM2);
                    if (string != null) {
                        editorEdit.putString("FBAMTD".concat(String.valueOf((String) this.f8829d)), string);
                    }
                    if (!editorEdit.commit()) {
                        hashSet = new HashSet();
                        rhVarQ = q(1);
                        if (rhVarQ != null) {
                            hashSet.add(rhVarQ.z());
                        }
                        rhVarQ2 = q(2);
                        if (rhVarQ2 != null) {
                            hashSet.add(rhVarQ2.z());
                        }
                        while (i < r8) {
                            if (!hashSet.contains(file3.getName())) {
                                bp1.Q(file3);
                            }
                        }
                        o(5014, jCurrentTimeMillis2);
                        return true;
                    }
                    o(4019, jCurrentTimeMillis);
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized String d(Context context, View view, Activity activity) {
        byte[] bArrP;
        try {
            HashMap mapZzc = ((kx0) this.f8829d).zzc();
            mapZzc.put("f", "v");
            mapZzc.put("ctx", context);
            mapZzc.put("aid", null);
            mapZzc.put("view", view);
            mapZzc.put("act", activity);
            bArrP = p(mapZzc);
            if (this.f8826a) {
                mapZzc.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return n(bArrP);
    }

    public boolean e(mh mhVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f8825f) {
            try {
                if (!bp1.B(new File(h(mhVar.z().z()), "pcbc"), mhVar.B().a())) {
                    o(4020, jCurrentTimeMillis);
                    return false;
                }
                String strM = m(mhVar);
                SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f8828c).edit();
                editorEdit.putString("LATMTD".concat(String.valueOf((String) this.f8829d)), strM);
                boolean zCommit = editorEdit.commit();
                if (zCommit) {
                    o(5015, jCurrentTimeMillis);
                } else {
                    o(4021, jCurrentTimeMillis);
                }
                return zCommit;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized String f(Context context, String str, View view, Activity activity) {
        byte[] bArrP;
        try {
            HashMap mapZzd = ((kx0) this.f8829d).zzd();
            mapZzd.put("f", "c");
            mapZzd.put("ctx", context);
            mapZzd.put("cs", str);
            mapZzd.put("aid", null);
            mapZzd.put("view", view);
            mapZzd.put("act", activity);
            bArrP = p(mapZzd);
            if (this.f8826a) {
                mapZzd.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return n(bArrP);
    }

    public synchronized void g(MotionEvent motionEvent) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap mapZze = ((kx0) this.f8829d).zze();
            mapZze.put("aid", null);
            mapZze.put("evt", motionEvent);
            Object obj = this.f8827b;
            obj.getClass().getDeclaredMethod("he", Map.class).invoke(obj, mapZze);
            ((kw0) this.f8830e).b(3003, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e10) {
            throw new ix0(2005, e10);
        }
    }

    public File h(String str) {
        return new File(new File(((Context) this.f8827b).getDir("pccache", 0), (String) this.f8829d), str);
    }

    public synchronized boolean i() {
        Object obj;
        try {
            obj = this.f8827b;
        } catch (Exception e10) {
            throw new ix0(2001, e10);
        }
        return ((Boolean) obj.getClass().getDeclaredMethod("init", null).invoke(obj, null)).booleanValue();
    }

    public synchronized void j() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = this.f8827b;
            obj.getClass().getDeclaredMethod("close", null).invoke(obj, null);
            ((kw0) this.f8830e).b(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e10) {
            throw new ix0(2003, e10);
        }
    }

    @Override // r2.i
    public /* synthetic */ Object k(r2.h hVar) {
        nz0 nz0Var = (nz0) this.f8827b;
        nz0Var.f11062a.execute(new lz0(nz0Var, (String) this.f8829d, hVar, this.f8826a, (String) this.f8828c, (byte[]) this.f8830e));
        return "";
    }

    public synchronized int l() {
        Object obj;
        try {
            obj = this.f8827b;
        } catch (Exception e10) {
            throw new ix0(2006, e10);
        }
        return ((Integer) obj.getClass().getDeclaredMethod("lcs", null).invoke(obj, null)).intValue();
    }

    public void o(int i4, long j) {
        ((ww0) this.f8830e).j(i4, j);
    }

    public synchronized byte[] p(Map map) {
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            obj = this.f8827b;
        } catch (Exception e10) {
            ((kw0) this.f8830e).c(2007, System.currentTimeMillis() - jCurrentTimeMillis, e10);
            return null;
        }
        return (byte[]) obj.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(obj, null, map);
    }

    public rh q(int i4) {
        yo1 yo1VarA;
        String str = (String) this.f8829d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f8828c;
        String string = i4 == 1 ? sharedPreferences.getString("LATMTD".concat(String.valueOf(str)), null) : sharedPreferences.getString("FBAMTD".concat(String.valueOf(str)), null);
        if (string != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                byte[] bArrN = b9.b.n(string);
                oo1 oo1VarT = qo1.t(bArrN, 0, bArrN.length);
                if (this.f8826a) {
                    yo1 yo1Var = yo1.f15347a;
                    int i10 = jo1.f9456a;
                    yo1VarA = yo1.f15348b;
                } else {
                    yo1VarA = yo1.a();
                }
                return rh.F(oo1VarT, yo1VarA);
            } catch (qp1 unused) {
            } catch (NullPointerException unused2) {
                o(2029, jCurrentTimeMillis);
            } catch (RuntimeException unused3) {
                o(2032, jCurrentTimeMillis);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.vr0
    public Object zza(Object obj) {
        long j;
        long j10;
        int i4;
        fi0 fi0Var = (fi0) ((ab.g) this.f8827b).f348c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (((z7.b0) fi0Var.f12057b).t()) {
            return null;
        }
        zj zjVar = (zj) this.f8830e;
        uj ujVar = (uj) this.f8829d;
        ArrayList arrayList = (ArrayList) this.f8828c;
        boolean z2 = this.f8826a;
        wj wjVarP = xj.P();
        wjVarP.c();
        ((xj) wjVarP.f6964b).D(arrayList);
        Context context = fi0Var.f8016d;
        int i10 = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 2 : 1;
        wjVarP.c();
        ((xj) wjVarP.f6964b).G(i10);
        TelephonyManager telephonyManager = fi0Var.f8018f;
        u7.k kVar = u7.k.C;
        kVar.f33312f.getClass();
        int i11 = (z7.d0.c(context) && telephonyManager.isDataEnabled()) ? 2 : 1;
        wjVarP.c();
        ((xj) wjVarP.f6964b).H(i11);
        di0 di0Var = fi0Var.f8019g;
        synchronized (di0Var.f7293h) {
            j = di0Var.f7288c;
        }
        wjVarP.c();
        ((xj) wjVarP.f6964b).B(j);
        synchronized (di0Var) {
            synchronized (di0Var.j) {
                j10 = di0Var.f7290e;
            }
        }
        wjVarP.c();
        ((xj) wjVarP.f6964b).C(j10);
        synchronized (di0Var.f7292g) {
            i4 = di0Var.f7287b;
        }
        wjVarP.c();
        ((xj) wjVarP.f6964b).I(i4);
        wjVarP.c();
        ((xj) wjVarP.f6964b).K(zjVar);
        wjVarP.c();
        ((xj) wjVarP.f6964b).E(ujVar);
        int i12 = fi0Var.f8020h;
        wjVarP.c();
        ((xj) wjVarP.f6964b).J(i12);
        int i13 = z2 ? 2 : 1;
        wjVarP.c();
        ((xj) wjVarP.f6964b).A(i13);
        long jA = di0Var.a();
        wjVarP.c();
        ((xj) wjVarP.f6964b).L(jA);
        kVar.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        wjVarP.c();
        ((xj) wjVarP.f6964b).z(jCurrentTimeMillis);
        int i14 = Settings.Global.getInt(context.getContentResolver(), "wifi_on", 0) != 0 ? 2 : 1;
        wjVarP.c();
        ((xj) wjVarP.f6964b).F(i14);
        byte[] bArrB = ((xj) wjVarP.e()).b();
        sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'completed_requests'");
        if (!z2) {
            sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'failed_requests'");
        }
        yv0.G(sQLiteDatabase, fi0Var.f8019g.a(), bArrB);
        return null;
    }

    public hx0(xu0 xu0Var, zu0 zu0Var, bv0 bv0Var, bv0 bv0Var2, boolean z2) {
        this.f8829d = xu0Var;
        this.f8830e = zu0Var;
        this.f8827b = bv0Var;
        this.f8828c = bv0Var2;
        this.f8826a = z2;
    }

    public /* synthetic */ hx0(nz0 nz0Var, String str, boolean z2, String str2, byte[] bArr) {
        this.f8827b = nz0Var;
        this.f8829d = str;
        this.f8826a = z2;
        this.f8828c = str2;
        this.f8830e = bArr;
    }

    public hx0(z02 z02Var, boolean[] zArr) {
        this.f8827b = z02Var;
        this.f8828c = zArr;
        int i4 = z02Var.f15508a;
        this.f8829d = new boolean[i4];
        this.f8830e = new boolean[i4];
    }

    public /* synthetic */ hx0(Object obj, Object obj2, Object obj3, Object obj4, boolean z2) {
        this.f8827b = obj;
        this.f8828c = obj2;
        this.f8829d = obj3;
        this.f8830e = obj4;
        this.f8826a = z2;
    }

    public hx0(Context context, lh lhVar, ww0 ww0Var, boolean z2) {
        this.f8826a = false;
        this.f8827b = context;
        this.f8829d = Integer.toString(lhVar.f10224a);
        this.f8828c = context.getSharedPreferences("pcvmspf", 0);
        this.f8830e = ww0Var;
        this.f8826a = z2;
    }

    @Override // com.google.android.gms.internal.ads.nc0, com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo33zza(Object obj) {
        ((zz1) obj).f(0, (vz1) ((u50) this.f8827b).f13491b, (nz1) this.f8828c, (sz1) this.f8829d, (IOException) this.f8830e, this.f8826a);
    }
}
