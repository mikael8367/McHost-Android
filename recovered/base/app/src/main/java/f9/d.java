package f9;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.internal.ads.gq;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.ads.y0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final oc.b f21671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zb.d f21672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oc.b f21673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zb.d f21674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f21675f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f21676g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f21677h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f21678i = -1;
    public static Boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ThreadLocal f21679k = new ThreadLocal();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f0 f21680l = new f0(20);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final zb.d f21681m = new zb.d(16);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static i f21682n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static j f21683o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21684a;

    static {
        int i4 = 17;
        f21671b = new oc.b(i4);
        f21672c = new zb.d(i4);
        int i10 = 18;
        f21673d = new oc.b(i10);
        f21674e = new zb.d(i10);
    }

    public d(Context context) {
        this.f21684a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb2 = new StringBuilder(str.length() + 61);
            sb2.append("com.google.android.gms.dynamite.descriptors.");
            sb2.append(str);
            sb2.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb2.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (z.l(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 50 + str.length() + 1);
            sb3.append("Module descriptor id '");
            sb3.append(strValueOf);
            sb3.append("' didn't match expected id '");
            sb3.append(str);
            sb3.append("'");
            Log.e("DynamiteModule", sb3.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb4 = new StringBuilder(str.length() + 45);
            sb4.append("Local module descriptor class for ");
            sb4.append(str);
            sb4.append(" not found.");
            Log.w("DynamiteModule", sb4.toString());
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023c A[Catch: all -> 0x0225, a -> 0x0228, RemoteException -> 0x022b, TryCatch #10 {RemoteException -> 0x022b, a -> 0x0228, all -> 0x0225, blocks: (B:89:0x0216, B:102:0x025d, B:104:0x0263, B:105:0x026c, B:106:0x0273, B:96:0x022e, B:97:0x0237, B:100:0x023c, B:101:0x024d, B:107:0x0274, B:108:0x027d, B:109:0x027e, B:110:0x0287, B:118:0x0298), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x024d A[Catch: all -> 0x0225, a -> 0x0228, RemoteException -> 0x022b, TryCatch #10 {RemoteException -> 0x022b, a -> 0x0228, all -> 0x0225, blocks: (B:89:0x0216, B:102:0x025d, B:104:0x0263, B:105:0x026c, B:106:0x0273, B:96:0x022e, B:97:0x0237, B:100:0x023c, B:101:0x024d, B:107:0x0274, B:108:0x027d, B:109:0x027e, B:110:0x0287, B:118:0x0298), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0263 A[Catch: all -> 0x0225, a -> 0x0228, RemoteException -> 0x022b, TryCatch #10 {RemoteException -> 0x022b, a -> 0x0228, all -> 0x0225, blocks: (B:89:0x0216, B:102:0x025d, B:104:0x0263, B:105:0x026c, B:106:0x0273, B:96:0x022e, B:97:0x0237, B:100:0x023c, B:101:0x024d, B:107:0x0274, B:108:0x027d, B:109:0x027e, B:110:0x0287, B:118:0x0298), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x026c A[Catch: all -> 0x0225, a -> 0x0228, RemoteException -> 0x022b, TryCatch #10 {RemoteException -> 0x022b, a -> 0x0228, all -> 0x0225, blocks: (B:89:0x0216, B:102:0x025d, B:104:0x0263, B:105:0x026c, B:106:0x0273, B:96:0x022e, B:97:0x0237, B:100:0x023c, B:101:0x024d, B:107:0x0274, B:108:0x027d, B:109:0x027e, B:110:0x0287, B:118:0x0298), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0274 A[Catch: all -> 0x0225, a -> 0x0228, RemoteException -> 0x022b, TryCatch #10 {RemoteException -> 0x022b, a -> 0x0228, all -> 0x0225, blocks: (B:89:0x0216, B:102:0x025d, B:104:0x0263, B:105:0x026c, B:106:0x0273, B:96:0x022e, B:97:0x0237, B:100:0x023c, B:101:0x024d, B:107:0x0274, B:108:0x027d, B:109:0x027e, B:110:0x0287, B:118:0x0298), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x027e A[Catch: all -> 0x0225, a -> 0x0228, RemoteException -> 0x022b, TryCatch #10 {RemoteException -> 0x022b, a -> 0x0228, all -> 0x0225, blocks: (B:89:0x0216, B:102:0x025d, B:104:0x0263, B:105:0x026c, B:106:0x0273, B:96:0x022e, B:97:0x0237, B:100:0x023c, B:101:0x024d, B:107:0x0274, B:108:0x027d, B:109:0x027e, B:110:0x0287, B:118:0x0298), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x028c  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:136:0x0305  */
    /* JADX WARN: Code duplicated, block: B:139:0x030e  */
    /* JADX WARN: Code duplicated, block: B:144:0x031f A[Catch: all -> 0x00b8, TryCatch #11 {all -> 0x00b8, blocks: (B:5:0x0042, B:9:0x00b1, B:16:0x00bd, B:19:0x00c3, B:31:0x00ec, B:119:0x0299, B:120:0x02a3, B:128:0x02b2, B:130:0x02da, B:132:0x02eb, B:142:0x0317, B:143:0x031e, B:123:0x02a6, B:124:0x02a7, B:125:0x02ae, B:144:0x031f, B:145:0x033f, B:146:0x0340, B:147:0x038d), top: B:168:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00c3 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #11 {all -> 0x00b8, blocks: (B:5:0x0042, B:9:0x00b1, B:16:0x00bd, B:19:0x00c3, B:31:0x00ec, B:119:0x0299, B:120:0x02a3, B:128:0x02b2, B:130:0x02da, B:132:0x02eb, B:142:0x0317, B:143:0x031e, B:123:0x02a6, B:124:0x02a7, B:125:0x02ae, B:144:0x031f, B:145:0x033f, B:146:0x0340, B:147:0x038d), top: B:168:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00db  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7 A[Catch: all -> 0x0288, TryCatch #3 {all -> 0x0288, blocks: (B:34:0x00f1, B:36:0x00f7, B:37:0x00f9), top: B:161:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc A[Catch: all -> 0x0173, a -> 0x0178, RemoteException -> 0x017d, TRY_ENTER, TryCatch #11 {RemoteException -> 0x017d, a -> 0x0178, all -> 0x0173, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0152, B:58:0x015d, B:66:0x0197, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:65:0x0182, B:73:0x01b0, B:74:0x01b1, B:75:0x01b8, B:76:0x01b9, B:77:0x01c0, B:80:0x01c3, B:81:0x01c4, B:83:0x01f7, B:85:0x020a, B:87:0x0212), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[Catch: all -> 0x0173, a -> 0x0178, RemoteException -> 0x017d, TryCatch #11 {RemoteException -> 0x017d, a -> 0x0178, all -> 0x0173, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0152, B:58:0x015d, B:66:0x0197, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:65:0x0182, B:73:0x01b0, B:74:0x01b1, B:75:0x01b8, B:76:0x01b9, B:77:0x01c0, B:80:0x01c3, B:81:0x01c4, B:83:0x01f7, B:85:0x020a, B:87:0x0212), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0138 A[Catch: all -> 0x0173, a -> 0x0178, RemoteException -> 0x017d, TRY_ENTER, TryCatch #11 {RemoteException -> 0x017d, a -> 0x0178, all -> 0x0173, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0152, B:58:0x015d, B:66:0x0197, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:65:0x0182, B:73:0x01b0, B:74:0x01b1, B:75:0x01b8, B:76:0x01b9, B:77:0x01c0, B:80:0x01c3, B:81:0x01c4, B:83:0x01f7, B:85:0x020a, B:87:0x0212), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b9 A[Catch: all -> 0x0173, a -> 0x0178, RemoteException -> 0x017d, TryCatch #11 {RemoteException -> 0x017d, a -> 0x0178, all -> 0x0173, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0152, B:58:0x015d, B:66:0x0197, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:65:0x0182, B:73:0x01b0, B:74:0x01b1, B:75:0x01b8, B:76:0x01b9, B:77:0x01c0, B:80:0x01c3, B:81:0x01c4, B:83:0x01f7, B:85:0x020a, B:87:0x0212), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c4 A[Catch: all -> 0x0173, a -> 0x0178, RemoteException -> 0x017d, TryCatch #11 {RemoteException -> 0x017d, a -> 0x0178, all -> 0x0173, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0152, B:58:0x015d, B:66:0x0197, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:65:0x0182, B:73:0x01b0, B:74:0x01b1, B:75:0x01b8, B:76:0x01b9, B:77:0x01c0, B:80:0x01c3, B:81:0x01c4, B:83:0x01f7, B:85:0x020a, B:87:0x0212), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01f7 A[Catch: all -> 0x0173, a -> 0x0178, RemoteException -> 0x017d, TryCatch #11 {RemoteException -> 0x017d, a -> 0x0178, all -> 0x0173, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0152, B:58:0x015d, B:66:0x0197, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:65:0x0182, B:73:0x01b0, B:74:0x01b1, B:75:0x01b8, B:76:0x01b9, B:77:0x01c0, B:80:0x01c3, B:81:0x01c4, B:83:0x01f7, B:85:0x020a, B:87:0x0212), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x020a A[Catch: all -> 0x0173, a -> 0x0178, RemoteException -> 0x017d, TryCatch #11 {RemoteException -> 0x017d, a -> 0x0178, all -> 0x0173, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0152, B:58:0x015d, B:66:0x0197, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:65:0x0182, B:73:0x01b0, B:74:0x01b1, B:75:0x01b8, B:76:0x01b9, B:77:0x01c0, B:80:0x01c3, B:81:0x01c4, B:83:0x01f7, B:85:0x020a, B:87:0x0212), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0212 A[Catch: all -> 0x0173, a -> 0x0178, RemoteException -> 0x017d, TRY_LEAVE, TryCatch #11 {RemoteException -> 0x017d, a -> 0x0178, all -> 0x0173, blocks: (B:33:0x00f0, B:39:0x00fc, B:41:0x0103, B:42:0x0132, B:46:0x0138, B:48:0x0140, B:50:0x0144, B:51:0x0152, B:58:0x015d, B:66:0x0197, B:68:0x019f, B:69:0x01a6, B:70:0x01ad, B:65:0x0182, B:73:0x01b0, B:74:0x01b1, B:75:0x01b8, B:76:0x01b9, B:77:0x01c0, B:80:0x01c3, B:81:0x01c4, B:83:0x01f7, B:85:0x020a, B:87:0x0212), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x022e A[Catch: all -> 0x0225, a -> 0x0228, RemoteException -> 0x022b, TryCatch #10 {RemoteException -> 0x022b, a -> 0x0228, all -> 0x0225, blocks: (B:89:0x0216, B:102:0x025d, B:104:0x0263, B:105:0x026c, B:106:0x0273, B:96:0x022e, B:97:0x0237, B:100:0x023c, B:101:0x024d, B:107:0x0274, B:108:0x027d, B:109:0x027e, B:110:0x0287, B:118:0x0298), top: B:167:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0238  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [f9.c] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static d c(Context context, c cVar, String str) throws a {
        ?? r7;
        int i4;
        d dVar;
        Cursor cursor;
        int i10;
        ?? r10;
        Boolean bool;
        i iVarH;
        int i11;
        e9.a aVarI4;
        Object objG1;
        h hVar;
        j jVar;
        h hVar2;
        boolean z2;
        e9.a aVarI5;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new a("null application Context");
        }
        ThreadLocal threadLocal = f21679k;
        h hVar3 = (h) threadLocal.get();
        h hVar4 = new h();
        threadLocal.set(hVar4);
        f0 f0Var = f21680l;
        Long l10 = (Long) f0Var.get();
        long jLongValue = l10.longValue();
        try {
            f0Var.set(Long.valueOf(SystemClock.uptimeMillis()));
            y0 y0VarF = cVar.f(context, str, f21681m);
            int i12 = y0VarF.f14685a;
            int i13 = y0VarF.f14686b;
            StringBuilder sb2 = new StringBuilder(str.length() + 26 + String.valueOf(i12).length() + 19 + str.length() + 1 + String.valueOf(i13).length());
            sb2.append("Considering local module ");
            sb2.append(str);
            sb2.append(":");
            sb2.append(i12);
            sb2.append(" and remote module ");
            sb2.append(str);
            sb2.append(":");
            sb2.append(i13);
            Log.i("DynamiteModule", sb2.toString());
            int i14 = y0VarF.f14687c;
            if (i14 != 0) {
                if (i14 != -1) {
                    if (i14 == 1 || y0VarF.f14686b != 0) {
                        if (i14 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            d dVar2 = new d(applicationContext);
                            if (jLongValue == 0) {
                                f0Var.remove();
                            } else {
                                f0Var.set(l10);
                            }
                            cursor2 = hVar4.f21692a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(hVar3);
                            return dVar2;
                        }
                        if (i14 == 1) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i14).length() + 36);
                            sb3.append("VersionPolicy returned invalid code:");
                            sb3.append(i14);
                            throw new a(sb3.toString());
                        }
                        try {
                            try {
                                i10 = y0VarF.f14686b;
                                try {
                                    try {
                                        try {
                                            synchronized (d.class) {
                                                try {
                                                    if (e(context)) {
                                                        throw new a("Remote loading disabled");
                                                    }
                                                    bool = f21675f;
                                                    if (bool != null) {
                                                        throw new a("Failed to determine which loading route to use.");
                                                    }
                                                    if (bool.booleanValue()) {
                                                        StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                                                        sb4.append("Selected remote version of ");
                                                        sb4.append(str);
                                                        sb4.append(", version >= ");
                                                        sb4.append(i10);
                                                        Log.i("DynamiteModule", sb4.toString());
                                                        synchronized (d.class) {
                                                            jVar = f21683o;
                                                        }
                                                        if (jVar != null) {
                                                            throw new a("DynamiteLoaderV2 was not cached.");
                                                        }
                                                        hVar2 = (h) threadLocal.get();
                                                        if (hVar2 != null || hVar2.f21692a == null) {
                                                            throw new a("No result cursor");
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = hVar2.f21692a;
                                                        new e9.b(null);
                                                        synchronized (d.class) {
                                                            z2 = f21678i >= 2;
                                                        }
                                                        if (z2) {
                                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            aVarI5 = jVar.j4(new e9.b(applicationContext2), str, i10, new e9.b(cursor3));
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            aVarI5 = jVar.i4(new e9.b(applicationContext2), str, i10, new e9.b(cursor3));
                                                        }
                                                        Context context2 = (Context) e9.b.G1(aVarI5);
                                                        if (context2 == null) {
                                                            throw new a("Failed to get module context");
                                                        }
                                                        dVar = new d(context2);
                                                    } else {
                                                        StringBuilder sb5 = new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                                                        sb5.append("Selected remote version of ");
                                                        sb5.append(str);
                                                        sb5.append(", version >= ");
                                                        sb5.append(i10);
                                                        Log.i("DynamiteModule", sb5.toString());
                                                        iVarH = h(context);
                                                        if (iVarH != null) {
                                                            throw new a("Failed to create IDynamiteLoader.");
                                                        }
                                                        Parcel parcelI0 = iVarH.i0(iVarH.u0(), 6);
                                                        i11 = parcelI0.readInt();
                                                        parcelI0.recycle();
                                                        if (i11 >= 3) {
                                                            hVar = (h) threadLocal.get();
                                                            if (hVar != null) {
                                                                throw new a("No cached result cursor holder");
                                                            }
                                                            aVarI4 = iVarH.k4(new e9.b(context), str, i10, new e9.b(hVar.f21692a));
                                                        } else if (i11 == 2) {
                                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                            aVarI4 = iVarH.j4(new e9.b(context), str, i10);
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            aVarI4 = iVarH.i4(new e9.b(context), str, i10);
                                                        }
                                                        objG1 = e9.b.G1(aVarI4);
                                                        if (objG1 != null) {
                                                            throw new a("Failed to load remote module.");
                                                        }
                                                        dVar = new d((Context) objG1);
                                                    }
                                                    if (jLongValue == 0) {
                                                        f21680l.remove();
                                                    } else {
                                                        f21680l.set(l10);
                                                    }
                                                    cursor = hVar4.f21692a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    f21679k.set(hVar3);
                                                    return dVar;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (RemoteException e10) {
                                        e = e10;
                                        throw new a("Failed to load remote module.", e);
                                    } catch (a e11) {
                                        throw e11;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r10 = context;
                                        b9.b.a(r10, th);
                                        throw new a("Failed to load remote module.", th);
                                    }
                                } catch (RemoteException e12) {
                                    e = e12;
                                    throw new a("Failed to load remote module.", e);
                                } catch (a e13) {
                                    throw e13;
                                } catch (Throwable th5) {
                                    th = th5;
                                    r10 = f0Var;
                                    b9.b.a(r10, th);
                                    throw new a("Failed to load remote module.", th);
                                }
                            } catch (a e14) {
                                e = e14;
                                r7 = context;
                                String message = e.getMessage();
                                StringBuilder sb6 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb6.append("Failed to load remote module: ");
                                sb6.append(message);
                                Log.w("DynamiteModule", sb6.toString());
                                i4 = y0VarF.f14685a;
                                if (i4 != 0 || cVar.f(r7, str, new r9(i4, 13)).f14687c != -1) {
                                    throw new a("Remote load failed. No local fallback found.", e);
                                }
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                dVar = new d(applicationContext);
                            }
                        } catch (a e15) {
                            e = e15;
                            r7 = f0Var;
                            String message2 = e.getMessage();
                            StringBuilder sb7 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb7.append("Failed to load remote module: ");
                            sb7.append(message2);
                            Log.w("DynamiteModule", sb7.toString());
                            i4 = y0VarF.f14685a;
                            if (i4 != 0) {
                            }
                            throw new a("Remote load failed. No local fallback found.", e);
                        }
                    }
                } else if (y0VarF.f14685a != 0) {
                    i14 = -1;
                    if (i14 == 1) {
                    }
                    if (i14 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        d dVar3 = new d(applicationContext);
                        if (jLongValue == 0) {
                            f0Var.remove();
                        } else {
                            f0Var.set(l10);
                        }
                        cursor2 = hVar4.f21692a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(hVar3);
                        return dVar3;
                    }
                    if (i14 == 1) {
                        StringBuilder sb8 = new StringBuilder(String.valueOf(i14).length() + 36);
                        sb8.append("VersionPolicy returned invalid code:");
                        sb8.append(i14);
                        throw new a(sb8.toString());
                    }
                    i10 = y0VarF.f14686b;
                    synchronized (d.class) {
                        if (e(context)) {
                            throw new a("Remote loading disabled");
                        }
                        bool = f21675f;
                        if (bool != null) {
                            throw new a("Failed to determine which loading route to use.");
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb9 = new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                            sb9.append("Selected remote version of ");
                            sb9.append(str);
                            sb9.append(", version >= ");
                            sb9.append(i10);
                            Log.i("DynamiteModule", sb9.toString());
                            synchronized (d.class) {
                                jVar = f21683o;
                                if (jVar != null) {
                                    throw new a("DynamiteLoaderV2 was not cached.");
                                }
                                hVar2 = (h) threadLocal.get();
                                if (hVar2 != null) {
                                }
                                throw new a("No result cursor");
                            }
                        }
                        StringBuilder sb10 = new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                        sb10.append("Selected remote version of ");
                        sb10.append(str);
                        sb10.append(", version >= ");
                        sb10.append(i10);
                        Log.i("DynamiteModule", sb10.toString());
                        iVarH = h(context);
                        if (iVarH != null) {
                            throw new a("Failed to create IDynamiteLoader.");
                        }
                        Parcel parcelI1 = iVarH.i0(iVarH.u0(), 6);
                        i11 = parcelI1.readInt();
                        parcelI1.recycle();
                        if (i11 >= 3) {
                            hVar = (h) threadLocal.get();
                            if (hVar != null) {
                                throw new a("No cached result cursor holder");
                            }
                            aVarI4 = iVarH.k4(new e9.b(context), str, i10, new e9.b(hVar.f21692a));
                        } else if (i11 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            aVarI4 = iVarH.j4(new e9.b(context), str, i10);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            aVarI4 = iVarH.i4(new e9.b(context), str, i10);
                        }
                        objG1 = e9.b.G1(aVarI4);
                        if (objG1 != null) {
                            throw new a("Failed to load remote module.");
                        }
                        dVar = new d((Context) objG1);
                        if (jLongValue == 0) {
                            f21680l.remove();
                        } else {
                            f21680l.set(l10);
                        }
                        cursor = hVar4.f21692a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f21679k.set(hVar3);
                        return dVar;
                    }
                }
            }
            int i15 = y0VarF.f14685a;
            int i16 = y0VarF.f14686b;
            StringBuilder sb11 = new StringBuilder(str.length() + 46 + String.valueOf(i15).length() + 23 + String.valueOf(i16).length() + 1);
            sb11.append("No acceptable module ");
            sb11.append(str);
            sb11.append(" found. Local version is ");
            sb11.append(i15);
            sb11.append(" and remote version is ");
            sb11.append(i16);
            sb11.append(".");
            throw new a(sb11.toString());
        } catch (Throwable th6) {
            if (jLongValue == 0) {
                f21680l.remove();
            } else {
                f21680l.set(l10);
            }
            Cursor cursor4 = hVar4.f21692a;
            if (cursor4 != null) {
                cursor4.close();
            }
            f21679k.set(hVar3);
            throw th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3 A[Catch: all -> 0x003b, TryCatch #11 {all -> 0x003b, blocks: (B:10:0x002b, B:12:0x0037, B:52:0x00bc, B:17:0x0040, B:19:0x0047, B:21:0x004d, B:26:0x0053, B:28:0x0057, B:31:0x0060, B:33:0x0068, B:36:0x006f, B:43:0x009b, B:44:0x00a3, B:39:0x0076, B:41:0x007c, B:42:0x008d, B:47:0x00a6, B:50:0x00a9, B:51:0x00b3, B:18:0x0043), top: B:144:0x002b, inners: #12 }] */
    public static int d(Context context, String str, boolean z2) {
        Throwable th2;
        RemoteException e10;
        int i4;
        Cursor cursor;
        try {
            synchronized (d.class) {
                Boolean bool = f21675f;
                boolean z8 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        g(classLoader);
                                    } catch (a unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!e(context)) {
                                        return 0;
                                    }
                                    if (f21677h) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(context, str, z2, true);
                                                String str2 = f21676g;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderR = f.r();
                                                    if (classLoaderR == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            gq.c();
                                                            String str3 = f21676g;
                                                            z.h(str3);
                                                            classLoaderR = gq.b(ClassLoader.getSystemClassLoader(), str3);
                                                        } else {
                                                            String str4 = f21676g;
                                                            z.h(str4);
                                                            classLoaderR = new g(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    g(classLoaderR);
                                                    declaredField.set(null, classLoaderR);
                                                    f21675f = bool2;
                                                    return iF;
                                                }
                                                return iF;
                                            } catch (a unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                f21675f = bool;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e11) {
                        String string = e11.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 30);
                        sb2.append("Failed to load module via V2: ");
                        sb2.append(string);
                        Log.w("DynamiteModule", sb2.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z2, false);
                    } catch (a e12) {
                        String message = e12.getMessage();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb3.append("Failed to retrieve remote module version: ");
                        sb3.append(message);
                        Log.w("DynamiteModule", sb3.toString());
                        return 0;
                    }
                }
                i iVarH = h(context);
                try {
                    if (iVarH == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelI0 = iVarH.i0(iVarH.u0(), 6);
                        int i10 = parcelI0.readInt();
                        parcelI0.recycle();
                        if (i10 >= 3) {
                            ThreadLocal threadLocal = f21679k;
                            h hVar = (h) threadLocal.get();
                            if (hVar != null && (cursor = hVar.f21692a) != null) {
                                return cursor.getInt(0);
                            }
                            e9.b bVar = new e9.b(context);
                            long jLongValue = ((Long) f21680l.get()).longValue();
                            Parcel parcelU0 = iVarH.u0();
                            p9.g.b(parcelU0, bVar);
                            parcelU0.writeString(str);
                            parcelU0.writeInt(z2 ? 1 : 0);
                            parcelU0.writeLong(jLongValue);
                            Cursor cursor3 = (Cursor) e9.b.G1(s.f0.j(iVarH.i0(parcelU0, 7)));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i4 = cursor3.getInt(0);
                                        if (i4 > 0) {
                                            h hVar2 = (h) threadLocal.get();
                                            if (hVar2 == null || hVar2.f21692a != null) {
                                                z8 = false;
                                            } else {
                                                hVar2.f21692a = cursor3;
                                            }
                                            cursor2 = z8 ? null : cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e13) {
                                    e10 = e13;
                                    cursor2 = cursor3;
                                    String message2 = e10.getMessage();
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(message2).length() + 42);
                                    sb4.append("Failed to retrieve remote module version: ");
                                    sb4.append(message2);
                                    Log.w("DynamiteModule", sb4.toString());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th2;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i10 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            e9.b bVar2 = new e9.b(context);
                            Parcel parcelU1 = iVarH.u0();
                            p9.g.b(parcelU1, bVar2);
                            parcelU1.writeString(str);
                            parcelU1.writeInt(z2 ? 1 : 0);
                            Parcel parcelI1 = iVarH.i0(parcelU1, 5);
                            i4 = parcelI1.readInt();
                            parcelI1.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            e9.b bVar3 = new e9.b(context);
                            Parcel parcelU2 = iVarH.u0();
                            p9.g.b(parcelU2, bVar3);
                            parcelU2.writeString(str);
                            parcelU2.writeInt(z2 ? 1 : 0);
                            Parcel parcelI2 = iVarH.i0(parcelU2, 3);
                            i4 = parcelI2.readInt();
                            parcelI2.recycle();
                        }
                        return i4;
                    } catch (RemoteException e14) {
                        e10 = e14;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
        } catch (Throwable th6) {
            b9.b.a(context, th6);
            throw th6;
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(j)) {
            return true;
        }
        boolean z2 = false;
        if (j == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (v8.f.f34210b.d(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z2 = true;
            }
            j = Boolean.valueOf(z2);
            if (z2 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f21677h = true;
            }
        }
        if (!z2) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013a A[PHI: r3
      0x013a: PHI (r3v4 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:58:0x00f1, B:83:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    public static int f(Context context, String str, boolean z2, boolean z8) throws Throwable {
        Exception exc;
        Throwable th2;
        MatrixCursor matrixCursor;
        boolean z10;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z11 = true;
                Uri uriBuild = new Uri.Builder().scheme(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT).authority("com.google.android.gms.chimera").path(true != z2 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) f21680l.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z12 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i4 = 0; i4 < count; i4++) {
                                    if (!cursorQuery.moveToPosition(i4)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i10 = 0; i10 < columnCount; i10++) {
                                        int type = cursorQuery.getType(i10);
                                        if (type == 0) {
                                            objArr[i10] = null;
                                        } else if (type == 1) {
                                            objArr[i10] = Long.valueOf(cursorQuery.getLong(i10));
                                        } else if (type == 2) {
                                            objArr[i10] = Double.valueOf(cursorQuery.getDouble(i10));
                                        } else if (type == 3) {
                                            objArr[i10] = cursorQuery.getString(i10);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i10] = cursorQuery.getBlob(i10);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th3) {
                                try {
                                    cursorQuery.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th5) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th5;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i11 = matrixCursor.getInt(0);
                            if (i11 > 0) {
                                synchronized (d.class) {
                                    try {
                                        f21676g = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f21678i = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z10 = matrixCursor.getInt(columnIndex2) != 0;
                                            f21677h = z10;
                                        } else {
                                            z10 = false;
                                        }
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                }
                                h hVar = (h) f21679k.get();
                                if (hVar == null || hVar.f21692a != null) {
                                    z11 = false;
                                } else {
                                    hVar.f21692a = matrixCursor;
                                }
                                z12 = z10;
                                matrixCursor2 = z11 ? null : matrixCursor;
                            }
                            if (z8 && z12) {
                                throw new a("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i11;
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        if (exc instanceof a) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 25);
                        sb2.append("V2 version check failed: ");
                        sb2.append(message);
                        throw new a(sb2.toString(), exc);
                    } catch (Throwable th7) {
                        th2 = th7;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th2;
                        }
                        matrixCursor2.close();
                        throw th2;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new a("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th8) {
                th2 = th8;
            }
        } catch (Exception e11) {
            exc = e11;
        }
    }

    public static void g(ClassLoader classLoader) throws a {
        try {
            j jVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                jVar = iInterfaceQueryLocalInterface instanceof j ? (j) iInterfaceQueryLocalInterface : new j(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 6);
            }
            f21683o = jVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new a("Failed to instantiate dynamite loader", e10);
        }
    }

    public static i h(Context context) {
        i iVar;
        synchronized (d.class) {
            i iVar2 = f21682n;
            if (iVar2 != null) {
                return iVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    iVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    iVar = iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 6);
                }
                if (iVar != null) {
                    f21682n = iVar;
                    return iVar;
                }
            } catch (Exception e10) {
                String message = e10.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 45);
                sb2.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb2.append(message);
                Log.e("DynamiteModule", sb2.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) throws a {
        try {
            return (IBinder) this.f21684a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new a("Failed to instantiate module class: ".concat(str), e10);
        }
    }
}
