package ze;

import af.p2;
import af.x2;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.LocaleList;
import android.os.SystemClock;
import android.util.Log;
import cf.hj;
import cf.j3;
import cf.th;
import com.google.android.gms.internal.ads.h3;
import com.google.android.gms.internal.ads.q3;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.d6;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.HttpsURLConnection;
import x9.a4;
import x9.j1;
import x9.w0;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class f implements ActivityComponentBuilder, x9.u0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static f f37294e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f37296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f37297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f37298d;

    public /* synthetic */ f(int i4, Object obj, Object obj2, Object obj3) {
        this.f37295a = i4;
        this.f37296b = obj;
        this.f37297c = obj2;
        this.f37298d = obj3;
    }

    public static Object a(Task task) throws IOException {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e10) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e10);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e11);
        }
    }

    public static String f(String str, HashMap map) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb2.append((String) entry.getKey());
        sb2.append("=");
        sb2.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb2.append("&");
            sb2.append((String) entry2.getKey());
            sb2.append("=");
            sb2.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String string = sb2.toString();
        if (string.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return l.c.i(str, "?", string);
        }
        if (!str.endsWith("&")) {
            string = "&".concat(string);
        }
        return l.c.y(str, string);
    }

    public static int k(int i4, int i10, od.a aVar) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (aVar.e(i4 + i12)) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }

    public synchronized void A(int i4, int i10, long j, long j10) {
        ((j1) this.f37296b).G.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = (AtomicLong) this.f37298d;
        if (atomicLong.get() != -1 && jElapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        ((y8.d) this.f37297c).d(new w8.n(0, Arrays.asList(new w8.k(36301, i4, 0, j, j10, null, null, 0, i10)))).addOnFailureListener(new h3(this, jElapsedRealtime));
    }

    @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
    public ActivityComponentBuilder activity(Activity activity) {
        activity.getClass();
        this.f37298d = activity;
        return this;
    }

    public d7.i b() {
        String strConcat = ((String) this.f37296b) == null ? " backendName" : "";
        if (((a7.d) this.f37298d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new d7.i((String) this.f37296b, (byte[]) this.f37297c, (a7.d) this.f37298d);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
    public ActivityComponent build() {
        j3.d((Activity) this.f37298d, Activity.class);
        return new ue.a((ue.f) this.f37296b, (ue.b) this.f37297c);
    }

    public void c() {
        yi.a aVar = (yi.a) this.f37297c;
        while (true) {
            cj.e eVarF = aVar.f36791a.f();
            if (eVarF == null || eVarF.b() != 2) {
                return;
            }
            cj.c cVar = (cj.c) eVarF;
            for (int i4 : (int[]) this.f37298d) {
                if (cVar.f5519c == i4) {
                    ((ArrayList) this.f37296b).add(new yi.b((cj.c) aVar.f36791a.d()));
                }
            }
            return;
        }
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.f37295a) {
            case 3:
                f fVar = new f(((com.google.android.gms.internal.measurement.b) this.f37296b).clone());
                ArrayList arrayList = (ArrayList) this.f37298d;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((ArrayList) fVar.f37298d).add(((com.google.android.gms.internal.measurement.b) obj).clone());
                }
                return fVar;
            default:
                return super.clone();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x001b, B:19:0x0065, B:22:0x0089, B:13:0x002c, B:15:0x0052, B:17:0x005d, B:18:0x0061), top: B:27:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0052 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x001b, B:19:0x0065, B:22:0x0089, B:13:0x002c, B:15:0x0052, B:17:0x005d, B:18:0x0061), top: B:27:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:17:0x005d A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x001b, B:19:0x0065, B:22:0x0089, B:13:0x002c, B:15:0x0052, B:17:0x005d, B:18:0x0061), top: B:27:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0061 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x001b, B:19:0x0065, B:22:0x0089, B:13:0x002c, B:15:0x0052, B:17:0x005d, B:18:0x0061), top: B:27:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0065 A[Catch: all -> 0x001e, PHI: r7
      0x0065: PHI (r7v8 int) = (r7v2 int), (r7v0 int) binds: [B:12:0x002a, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x001e, blocks: (B:4:0x001b, B:19:0x0065, B:22:0x0089, B:13:0x002c, B:15:0x0052, B:17:0x005d, B:18:0x0061), top: B:27:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // x9.u0
    public void d(String str, int i4, Throwable th2, byte[] bArr, Map map) {
        w0 w0Var;
        x9.m mVar;
        String strSubstring;
        Object obj;
        long j = ((a4) this.f37297c).f35365a;
        z3 z3Var = (z3) this.f37298d;
        String str2 = (String) this.f37296b;
        z3Var.h().x();
        z3Var.l0();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                z3Var.Q = false;
                z3Var.O();
            }
        }
        if (i4 == 200) {
            if (th2 == null) {
                x9.m mVar2 = z3Var.f35878c;
                z3.T(mVar2);
                mVar2.F(Long.valueOf(j));
                z3Var.c().J.g("Successfully uploaded batch from upload queue. appId, status", str2, Integer.valueOf(i4));
                w0Var = z3Var.f35876b;
                z3.T(w0Var);
                if (w0Var.B()) {
                    mVar = z3Var.f35878c;
                    z3.T(mVar);
                    if (mVar.E(str2)) {
                        z3Var.t(str2);
                    } else {
                        z3Var.N();
                    }
                } else {
                    z3Var.N();
                }
            } else {
                String str3 = new String(bArr, StandardCharsets.UTF_8);
                strSubstring = str3.substring(0, Math.min(32, str3.length()));
                xs xsVar = z3Var.c().G;
                Integer numValueOf = Integer.valueOf(i4);
                obj = th2;
                if (th2 == null) {
                    obj = strSubstring;
                }
                xsVar.h("Network upload failed. Will retry later. appId, status, error", str2, numValueOf, obj);
                x9.m mVar3 = z3Var.f35878c;
                z3.T(mVar3);
                mVar3.L(Long.valueOf(j));
                z3Var.N();
            }
        } else if (i4 == 204) {
            i4 = 204;
            if (th2 == null) {
                x9.m mVar4 = z3Var.f35878c;
                z3.T(mVar4);
                mVar4.F(Long.valueOf(j));
                z3Var.c().J.g("Successfully uploaded batch from upload queue. appId, status", str2, Integer.valueOf(i4));
                w0Var = z3Var.f35876b;
                z3.T(w0Var);
                if (w0Var.B()) {
                    mVar = z3Var.f35878c;
                    z3.T(mVar);
                    if (mVar.E(str2)) {
                        z3Var.t(str2);
                    } else {
                        z3Var.N();
                    }
                } else {
                    z3Var.N();
                }
            } else {
                String str4 = new String(bArr, StandardCharsets.UTF_8);
                strSubstring = str4.substring(0, Math.min(32, str4.length()));
                xs xsVar2 = z3Var.c().G;
                Integer numValueOf2 = Integer.valueOf(i4);
                obj = th2;
                if (th2 == null) {
                    obj = strSubstring;
                }
                xsVar2.h("Network upload failed. Will retry later. appId, status, error", str2, numValueOf2, obj);
                x9.m mVar5 = z3Var.f35878c;
                z3.T(mVar5);
                mVar5.L(Long.valueOf(j));
                z3Var.N();
            }
        } else {
            String str5 = new String(bArr, StandardCharsets.UTF_8);
            strSubstring = str5.substring(0, Math.min(32, str5.length()));
            xs xsVar3 = z3Var.c().G;
            Integer numValueOf3 = Integer.valueOf(i4);
            obj = th2;
            if (th2 == null) {
                obj = strSubstring;
            }
            xsVar3.h("Network upload failed. Will retry later. appId, status, error", str2, numValueOf3, obj);
            x9.m mVar6 = z3Var.f35878c;
            z3.T(mVar6);
            mVar6.L(Long.valueOf(j));
            z3Var.N();
        }
    }

    public List e() {
        try {
            return (ArrayList) this.f37296b;
        } finally {
            this.f37296b = new ArrayList();
        }
    }

    public String g(int i4, StringBuilder sb2) throws id.e {
        String str = null;
        while (true) {
            zd.h hVarH = h(i4, str);
            String strA = zd.j.a(hVarH.f37225c);
            if (strA != null) {
                sb2.append(strA);
            }
            String strValueOf = hVarH.f37227e ? String.valueOf(hVarH.f37226d) : null;
            int i10 = hVarH.f12996b;
            if (i4 == i10) {
                return sb2.toString();
            }
            i4 = i10;
            str = strValueOf;
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0232  */
    /* JADX WARN: Code duplicated, block: B:141:0x023a  */
    /* JADX WARN: Code duplicated, block: B:142:0x023f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0348  */
    /* JADX WARN: Code duplicated, block: B:211:0x034a  */
    /* JADX WARN: Code duplicated, block: B:214:0x034f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x0357  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    public zd.h h(int i4, String str) throws id.e {
        boolean zE;
        boolean z2;
        boolean z8;
        ab.g gVar;
        boolean z10;
        boolean z11;
        zd.i iVar;
        int i10;
        int i11;
        int i12;
        int iK;
        int iK2;
        int iK3;
        char c10;
        zd.g gVar2;
        zd.g gVar3;
        int i13;
        boolean z12;
        int i14;
        int i15;
        int i16;
        int iK4;
        int iK5;
        char c11;
        zd.g gVar4;
        zd.g gVar5;
        od.a aVar = (od.a) this.f37296b;
        q3 q3Var = (q3) this.f37297c;
        StringBuilder sb2 = (StringBuilder) this.f37298d;
        sb2.setLength(0);
        if (str != null) {
            sb2.append(str);
        }
        q3Var.f11887b = i4;
        do {
            int i17 = q3Var.f11887b;
            int i18 = q3Var.f11888c;
            int i19 = 16;
            if (i18 != 2) {
                if (i18 == 3) {
                    while (true) {
                        int i20 = q3Var.f11887b;
                        if (i20 + 5 <= aVar.f28605b && (((iK = k(i20, 5, aVar)) >= 5 && iK < i19) || (i20 + 7 <= aVar.f28605b && (((iK2 = k(i20, 7, aVar)) >= 64 && iK2 < 116) || (i20 + 8 <= aVar.f28605b && (iK3 = k(i20, 8, aVar)) >= 232 && iK3 < 253))))) {
                            int i21 = q3Var.f11887b;
                            int iK6 = k(i21, 5, aVar);
                            if (iK6 == 15) {
                                gVar3 = new zd.g('$', i21 + 5);
                            } else {
                                if (iK6 < 5 || iK6 >= 15) {
                                    int iK7 = k(i21, 7, aVar);
                                    if (iK7 >= 64 && iK7 < 90) {
                                        gVar2 = new zd.g((char) (iK7 + 1), i21 + 7);
                                    } else if (iK7 < 90 || iK7 >= 116) {
                                        switch (k(i21, 8, aVar)) {
                                            case 232:
                                                c10 = '!';
                                                break;
                                            case 233:
                                                c10 = '\"';
                                                break;
                                            case 234:
                                                c10 = '%';
                                                break;
                                            case 235:
                                                c10 = '&';
                                                break;
                                            case 236:
                                                c10 = '\'';
                                                break;
                                            case 237:
                                                c10 = '(';
                                                break;
                                            case 238:
                                                c10 = ')';
                                                break;
                                            case 239:
                                                c10 = '*';
                                                break;
                                            case 240:
                                                c10 = '+';
                                                break;
                                            case 241:
                                                c10 = ',';
                                                break;
                                            case 242:
                                                c10 = '-';
                                                break;
                                            case 243:
                                                c10 = '.';
                                                break;
                                            case 244:
                                                c10 = '/';
                                                break;
                                            case 245:
                                                c10 = ':';
                                                break;
                                            case 246:
                                                c10 = ';';
                                                break;
                                            case 247:
                                                c10 = '<';
                                                break;
                                            case 248:
                                                c10 = '=';
                                                break;
                                            case 249:
                                                c10 = '>';
                                                break;
                                            case 250:
                                                c10 = '?';
                                                break;
                                            case 251:
                                                c10 = '_';
                                                break;
                                            case 252:
                                                c10 = ' ';
                                                break;
                                            default:
                                                throw id.e.a();
                                        }
                                        gVar2 = new zd.g(c10, i21 + 8);
                                    } else {
                                        gVar2 = new zd.g((char) (iK7 + 7), i21 + 7);
                                    }
                                } else {
                                    gVar2 = new zd.g((char) (iK6 + 43), i21 + 5);
                                }
                                gVar3 = gVar2;
                            }
                            int i22 = gVar3.f12996b;
                            q3Var.f11887b = i22;
                            char c12 = gVar3.f37224c;
                            if (c12 == '$') {
                                gVar = new ab.g(10, new zd.h(i22, sb2.toString()), true);
                            } else {
                                sb2.append(c12);
                                i19 = 16;
                            }
                        } else {
                            int i23 = q3Var.f11887b;
                            int i24 = i23 + 3;
                            if (i24 <= aVar.f28605b) {
                                while (true) {
                                    if (i23 >= i24) {
                                        q3Var.f11887b += 3;
                                        q3Var.f11888c = 1;
                                    } else if (!aVar.e(i23)) {
                                        i23++;
                                    } else if (q(q3Var.f11887b)) {
                                        i10 = q3Var.f11887b;
                                        i11 = i10 + 5;
                                        i12 = aVar.f28605b;
                                        if (i11 < i12) {
                                            q3Var.f11887b = i10 + 5;
                                        } else {
                                            q3Var.f11887b = i12;
                                        }
                                        q3Var.f11888c = 2;
                                    }
                                }
                            } else if (q(q3Var.f11887b)) {
                                i10 = q3Var.f11887b;
                                i11 = i10 + 5;
                                i12 = aVar.f28605b;
                                if (i11 < i12) {
                                    q3Var.f11887b = i10 + 5;
                                } else {
                                    q3Var.f11887b = i12;
                                }
                                q3Var.f11888c = 2;
                            }
                            gVar = new ab.g(10, null, false);
                        }
                    }
                    z11 = gVar.f347b;
                } else {
                    while (true) {
                        int i25 = q3Var.f11887b;
                        int i26 = i25 + 7;
                        int i27 = aVar.f28605b;
                        if (i26 > i27) {
                            zE = i25 + 4 <= i27;
                        } else {
                            int i28 = i25;
                            while (true) {
                                int i29 = i25 + 3;
                                if (i28 >= i29) {
                                    zE = aVar.e(i29);
                                } else if (!aVar.e(i28)) {
                                    i28++;
                                }
                            }
                        }
                        if (zE) {
                            int i30 = q3Var.f11887b;
                            int i31 = i30 + 7;
                            if (i31 > aVar.f28605b) {
                                int iK8 = k(i30, 4, aVar);
                                iVar = iK8 == 0 ? new zd.i(aVar.f28605b, 10, 10) : new zd.i(aVar.f28605b, iK8 - 1, 10);
                            } else {
                                int iK9 = k(i30, 7, aVar) - 8;
                                iVar = new zd.i(i31, iK9 / 11, iK9 % 11);
                            }
                            int i32 = iVar.f12996b;
                            q3Var.f11887b = i32;
                            int i33 = iVar.f37228c;
                            boolean z13 = i33 == 10;
                            int i34 = iVar.f37229d;
                            if (z13) {
                                gVar = new ab.g(10, i34 == 10 ? new zd.h(i32, sb2.toString()) : new zd.h(i32, i34, sb2.toString()), true);
                                z2 = true;
                            } else {
                                sb2.append(i33);
                                if (i34 == 10) {
                                    z2 = true;
                                    gVar = new ab.g(10, new zd.h(q3Var.f11887b, sb2.toString()), z2);
                                } else {
                                    sb2.append(i34);
                                }
                            }
                            z10 = false;
                        } else {
                            z2 = true;
                            int i35 = q3Var.f11887b;
                            if (i35 + 1 > aVar.f28605b) {
                                z8 = false;
                            } else {
                                int i36 = 0;
                                while (true) {
                                    if (i36 < 4) {
                                        int i37 = i36 + i35;
                                        if (i37 < aVar.f28605b) {
                                            if (aVar.e(i37)) {
                                                z8 = false;
                                            } else {
                                                i36++;
                                            }
                                        }
                                    }
                                    z8 = true;
                                }
                            }
                            if (z8) {
                                q3Var.f11888c = 2;
                                q3Var.f11887b += 4;
                            }
                            z10 = false;
                            gVar = new ab.g(10, null, z10);
                        }
                    }
                    z11 = gVar.f347b;
                }
                i13 = q3Var.f11887b;
                if (i17 != i13) {
                    z12 = z2;
                } else {
                    z12 = z10;
                }
                if (!z12 || z11) {
                }
                zd.h hVar = (zd.h) gVar.f348c;
                return (hVar == null && hVar.f37227e) ? new zd.h(i13, hVar.f37226d, sb2.toString()) : new zd.h(i13, sb2.toString());
            }
            while (true) {
                int i38 = q3Var.f11887b;
                if (i38 + 5 <= aVar.f28605b && (((iK4 = k(i38, 5, aVar)) >= 5 && iK4 < 16) || (i38 + 6 <= aVar.f28605b && (iK5 = k(i38, 6, aVar)) >= 16 && iK5 < 63))) {
                    int i39 = q3Var.f11887b;
                    int iK10 = k(i39, 5, aVar);
                    if (iK10 == 15) {
                        gVar5 = new zd.g('$', i39 + 5);
                    } else {
                        if (iK10 < 5 || iK10 >= 15) {
                            int iK11 = k(i39, 6, aVar);
                            if (iK11 < 32 || iK11 >= 58) {
                                switch (iK11) {
                                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                                        c11 = '*';
                                        break;
                                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                                        c11 = ',';
                                        break;
                                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                                        c11 = '-';
                                        break;
                                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                                        c11 = '.';
                                        break;
                                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                                        c11 = '/';
                                        break;
                                    default:
                                        throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(iK11)));
                                }
                                gVar4 = new zd.g(c11, i39 + 6);
                            } else {
                                gVar4 = new zd.g((char) (iK11 + 33), i39 + 6);
                            }
                        } else {
                            gVar4 = new zd.g((char) (iK10 + 43), i39 + 5);
                        }
                        gVar5 = gVar4;
                    }
                    int i40 = gVar5.f12996b;
                    q3Var.f11887b = i40;
                    char c13 = gVar5.f37224c;
                    if (c13 == '$') {
                        gVar = new ab.g(10, new zd.h(i40, sb2.toString()), true);
                    } else {
                        sb2.append(c13);
                    }
                } else {
                    int i41 = q3Var.f11887b;
                    int i42 = i41 + 3;
                    if (i42 <= aVar.f28605b) {
                        while (true) {
                            if (i41 >= i42) {
                                q3Var.f11887b += 3;
                                q3Var.f11888c = 1;
                            } else if (!aVar.e(i41)) {
                                i41++;
                            } else if (q(q3Var.f11887b)) {
                                i14 = q3Var.f11887b;
                                i15 = i14 + 5;
                                i16 = aVar.f28605b;
                                if (i15 < i16) {
                                    q3Var.f11887b = i14 + 5;
                                } else {
                                    q3Var.f11887b = i16;
                                }
                                q3Var.f11888c = 3;
                            }
                        }
                    } else if (q(q3Var.f11887b)) {
                        i14 = q3Var.f11887b;
                        i15 = i14 + 5;
                        i16 = aVar.f28605b;
                        if (i15 < i16) {
                            q3Var.f11887b = i14 + 5;
                        } else {
                            q3Var.f11887b = i16;
                        }
                        q3Var.f11888c = 3;
                    }
                    gVar = new ab.g(10, null, false);
                }
            }
            z11 = gVar.f347b;
            z10 = false;
            z2 = true;
            i13 = q3Var.f11887b;
            if (i17 != i13) {
                z12 = z2;
            } else {
                z12 = z10;
            }
            if (!z12) {
            }
            zd.h hVar2 = (zd.h) gVar.f348c;
            if (hVar2 == null) {
            }
        } while (!z11);
        zd.h hVar3 = (zd.h) gVar.f348c;
        if (hVar3 == null) {
        }
    }

    public Object i(String str, long j, q qVar) {
        return th.J(qVar, (AppDatabase_Impl) this.f37296b, new bf.t0(str, 3, j), true, false);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    public ja.c j() throws Throwable {
        Throwable th2;
        HttpsURLConnection httpsURLConnection;
        ib.d.b();
        InputStream inputStream = null;
        String string = null;
        inputStream = null;
        try {
            try {
                String strF = f((String) this.f37296b, (HashMap) this.f37297c);
                String str = "GET Request URL: " + strF;
                try {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str, null);
                    }
                    httpsURLConnection = (HttpsURLConnection) new URL(strF).openConnection();
                    try {
                        httpsURLConnection.setReadTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                        httpsURLConnection.setConnectTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                        httpsURLConnection.setRequestMethod("GET");
                        for (Map.Entry entry : ((HashMap) this.f37298d).entrySet()) {
                            httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        httpsURLConnection.connect();
                        int responseCode = httpsURLConnection.getResponseCode();
                        InputStream inputStream2 = httpsURLConnection.getInputStream();
                        if (inputStream2 != null) {
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                                char[] cArr = new char[8192];
                                StringBuilder sb2 = new StringBuilder();
                                while (true) {
                                    int i4 = bufferedReader.read(cArr);
                                    if (i4 == -1) {
                                        break;
                                    }
                                    sb2.append(cArr, 0, i4);
                                }
                                string = sb2.toString();
                            } catch (Throwable th3) {
                                th2 = th3;
                                inputStream = inputStream2;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                throw th2;
                            }
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        httpsURLConnection.disconnect();
                        return new ja.c(responseCode, string);
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th2 = th;
                    httpsURLConnection = null;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    throw th2;
                }
            } catch (Throwable th6) {
                th2 = th6;
                httpsURLConnection = null;
                if (inputStream != null) {
                    inputStream.close();
                }
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public Object l() {
        if (Thread.currentThread().getId() == l0.b.f26231a) {
            return this.f37298d;
        }
        t0.e eVar = (t0.e) ((AtomicReference) this.f37296b).get();
        int iA = eVar.a(Thread.currentThread().getId());
        if (iA >= 0) {
            return eVar.f32503c[iA];
        }
        return null;
    }

    public Object m(String str, cg.c cVar) {
        return th.J(cVar, (AppDatabase_Impl) this.f37296b, new p2(str, 28), true, false);
    }

    public h2.b n() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((oc.b) this.f37298d)) {
            try {
                h2.b bVar = (h2.b) this.f37297c;
                if (bVar != null && localeList == ((LocaleList) this.f37296b)) {
                    return bVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList.add(new h2.a(new r8.i(localeList.get(i4))));
                }
                h2.b bVar2 = new h2.b(arrayList);
                this.f37296b = localeList;
                this.f37297c = bVar2;
                return bVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void o(String str, String str2) {
        ((HashMap) this.f37298d).put(str, str2);
    }

    public Object p(l lVar, q qVar) {
        return th.J(qVar, (AppDatabase_Impl) this.f37296b, new e(this, lVar, 0), false, true);
    }

    public boolean q(int i4) {
        int i10;
        int i11 = i4 + 1;
        od.a aVar = (od.a) this.f37296b;
        if (i11 > aVar.f28605b) {
            return false;
        }
        for (int i12 = 0; i12 < 5 && (i10 = i12 + i4) < aVar.f28605b; i12++) {
            if (i12 == 2) {
                if (!aVar.e(i4 + 2)) {
                    return false;
                }
            } else if (aVar.e(i10)) {
                return false;
            }
        }
        return true;
    }

    public void r(String str, String str2, String str3, String str4) throws IOException {
        ra.e eVar = (ra.e) this.f37297c;
        if (str2 == null || str3 == null) {
            throw new IOException("FIS auth token or FIS ID is empty");
        }
        eVar.a();
        ra.h hVar = eVar.f31528c;
        String str5 = hVar.f31547h;
        eVar.a();
        String str6 = hVar.f31540a;
        if (str5 == null) {
            throw new IOException("Project ID or API Key is missing");
        }
        URL url = new URL(a4.a.j(a4.a.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/"), str, ":", str4));
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sbL = a4.a.l("Topic ", str4, " for: ", str, " with url: ");
            sbL.append(url);
            Log.d("FirebaseMessaging", sbL.toString());
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("x-goog-api-key", str6);
        httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
        httpURLConnection.setDoOutput(false);
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused) {
                }
                try {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                } catch (IOException unused2) {
                }
                httpURLConnection.disconnect();
                if (responseCode >= 200 && responseCode < 300) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", l.c.j("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                    }
                    throw new IOException(com.google.android.recaptcha.internal.a.l("Topic ", str4, " failed: ", responseMessage));
                }
                if (responseCode >= 500) {
                    throw new IOException("INTERNAL_SERVER_ERROR");
                }
                throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
            } catch (IOException e10) {
                throw new IOException("SERVICE_NOT_AVAILABLE", e10);
            }
        } catch (Throwable th2) {
            try {
                InputStream inputStream2 = httpURLConnection.getInputStream();
                if (inputStream2 != null) {
                    inputStream2.close();
                }
            } catch (IOException unused3) {
            }
            try {
                InputStream errorStream2 = httpURLConnection.getErrorStream();
                if (errorStream2 != null) {
                    errorStream2.close();
                }
            } catch (IOException unused4) {
            }
            httpURLConnection.disconnect();
            throw th2;
        }
    }

    public boolean s(int i4, int i10, int i11, int i12) {
        if (i4 < 0) {
            i4 += i11;
            i10 += 4 - ((i11 + 4) & 7);
        }
        if (i10 < 0) {
            i10 += i12;
            i4 += 4 - ((i12 + 4) & 7);
        }
        ((od.b) this.f37297c).g(i10, i4);
        return ((od.b) this.f37296b).c(i10, i4);
    }

    public int t(int i4, int i10, int i11, int i12) {
        int i13 = i4 - 2;
        int i14 = i10 - 2;
        int i15 = (s(i13, i14, i11, i12) ? 1 : 0) << 1;
        int i16 = i10 - 1;
        if (s(i13, i16, i11, i12)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        int i18 = i4 - 1;
        if (s(i18, i14, i11, i12)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        if (s(i18, i16, i11, i12)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        if (s(i18, i10, i11, i12)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (s(i4, i14, i11, i12)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (s(i4, i16, i11, i12)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        return s(i4, i10, i11, i12) ? i23 | 1 : i23;
    }

    public String toString() {
        switch (this.f37295a) {
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f37296b);
                sb2.append('{');
                com.google.android.gms.internal.play_billing.p pVar = ((com.google.android.gms.internal.play_billing.p) this.f37297c).f18063b;
                String str = "";
                while (pVar != null) {
                    Object obj = pVar.f18062a;
                    sb2.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    pVar = pVar.f18063b;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 13:
                String str2 = (String) this.f37298d;
                String str3 = (String) this.f37297c;
                StringBuilder sb3 = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f37296b;
                if (uri != null) {
                    sb3.append(" uri=");
                    sb3.append(String.valueOf(uri));
                }
                if (str3 != null) {
                    sb3.append(" action=");
                    sb3.append(str3);
                }
                if (str2 != null) {
                    sb3.append(" mimetype=");
                    sb3.append(str2);
                }
                sb3.append(" }");
                String string = sb3.toString();
                kotlin.jvm.internal.m.e(string, "sb.toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public Object u(long j, q qVar) {
        return th.J(qVar, (AppDatabase_Impl) this.f37296b, new zb.g(1, j), true, false);
    }

    public Object v(long j, q qVar) {
        return th.J(qVar, (AppDatabase_Impl) this.f37296b, new zb.g(3, j), true, false);
    }

    public void w(Object obj) {
        long id2 = Thread.currentThread().getId();
        if (id2 == l0.b.f26231a) {
            this.f37298d = obj;
            return;
        }
        synchronized (this.f37297c) {
            t0.e eVar = (t0.e) ((AtomicReference) this.f37296b).get();
            int iA = eVar.a(id2);
            if (iA < 0) {
                ((AtomicReference) this.f37296b).set(eVar.b(id2, obj));
            } else {
                eVar.f32503c[iA] = obj;
            }
        }
    }

    public void x(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f37296b = str;
    }

    public Object y(l lVar, cg.c cVar) {
        return th.J(cVar, (AppDatabase_Impl) this.f37296b, new e(this, lVar, 1), false, true);
    }

    public File z() {
        String str = (String) ((ka.j) this.f37297c).get();
        String str2 = (String) ((ka.j) this.f37298d).get();
        return new File(s.f0.q(new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3), str, "/", str2, ".pb"));
    }

    public /* synthetic */ f(int i4, boolean z2) {
        this.f37295a = i4;
    }

    public f(int i4) {
        this.f37295a = i4;
        switch (i4) {
            case 7:
                this.f37296b = new e2.b(16);
                e2.c cVar = new e2.c();
                cVar.f20520a = e2.a.f20511a;
                cVar.f20521b = e2.a.f20512b;
                cVar.f20522c = 0;
                this.f37297c = cVar;
                this.f37298d = new oc.b(23);
                break;
            case 8:
                this.f37298d = new oc.b(23);
                break;
            case 9:
            default:
                this.f37296b = new com.google.android.gms.internal.measurement.b("", 0L, null);
                this.f37297c = new com.google.android.gms.internal.measurement.b("", 0L, null);
                this.f37298d = new ArrayList();
                break;
            case 10:
                this.f37296b = new AtomicReference(t0.f.f32504a);
                this.f37297c = new Object();
                break;
        }
    }

    public f(Context context, j1 j1Var) {
        this.f37295a = 16;
        this.f37298d = new AtomicLong(-1L);
        this.f37297c = new y8.d(context, y8.d.I, new w8.o("measurement:api"), com.google.android.gms.common.api.h.f5951c);
        this.f37296b = j1Var;
    }

    public f(com.google.android.gms.internal.measurement.r0 r0Var, String str) {
        this.f37295a = 4;
        this.f37296b = na.d.f28431c;
        this.f37297c = hj.m(new d6(4, this, r0Var));
        this.f37298d = hj.m(new d6(3, this, str));
    }

    public f(z3 z3Var, String str, a4 a4Var) {
        this.f37295a = 17;
        this.f37296b = str;
        this.f37297c = a4Var;
        this.f37298d = z3Var;
    }

    public f(String str) {
        this.f37295a = 5;
        com.google.android.gms.internal.play_billing.p pVar = new com.google.android.gms.internal.play_billing.p();
        this.f37297c = pVar;
        this.f37298d = pVar;
        this.f37296b = str;
    }

    public f(com.google.android.gms.internal.measurement.b bVar) {
        this.f37295a = 3;
        this.f37296b = bVar;
        this.f37297c = bVar.clone();
        this.f37298d = new ArrayList();
    }

    public f(AppDatabase_Impl appDatabase_Impl) {
        this.f37295a = 0;
        this.f37296b = appDatabase_Impl;
        this.f37297c = new x2(10);
        this.f37298d = new we.c(5);
    }

    public f(od.b bVar) throws id.e {
        int i4;
        int i10;
        this.f37295a = 14;
        int i11 = bVar.f28607b;
        if (i11 >= 8 && i11 <= 144 && (i4 = i11 & 1) == 0) {
            int i12 = bVar.f28606a;
            sd.b[] bVarArr = sd.b.f32103h;
            if (i4 == 0 && (i12 & 1) == 0) {
                sd.b[] bVarArr2 = sd.b.f32103h;
                for (int i13 = 0; i13 < 30; i13++) {
                    sd.b bVar2 = bVarArr2[i13];
                    int i14 = bVar2.f32105b;
                    if (i14 == i11 && (i10 = bVar2.f32106c) == i12) {
                        this.f37298d = bVar2;
                        if (i11 == i14) {
                            int i15 = bVar2.f32107d;
                            int i16 = bVar2.f32108e;
                            int i17 = i14 / i15;
                            int i18 = i10 / i16;
                            od.b bVar3 = new od.b(i18 * i16, i17 * i15);
                            for (int i19 = 0; i19 < i17; i19++) {
                                int i20 = i19 * i15;
                                for (int i21 = 0; i21 < i18; i21++) {
                                    int i22 = i21 * i16;
                                    for (int i23 = 0; i23 < i15; i23++) {
                                        int i24 = ((i15 + 2) * i19) + 1 + i23;
                                        int i25 = i20 + i23;
                                        for (int i26 = 0; i26 < i16; i26++) {
                                            if (bVar.c(((i16 + 2) * i21) + 1 + i26, i24)) {
                                                bVar3.g(i22 + i26, i25);
                                            }
                                        }
                                    }
                                }
                            }
                            this.f37296b = bVar3;
                            this.f37297c = new od.b(bVar3.f28606a, bVar3.f28607b);
                            return;
                        }
                        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
                    }
                }
                throw id.e.a();
            }
            throw id.e.a();
        }
        throw id.e.a();
    }

    public f(String str, HashMap map) {
        this.f37295a = 11;
        this.f37296b = str;
        this.f37297c = map;
        this.f37298d = new HashMap();
    }

    public f(ij.e eVar, int[] iArr) {
        this.f37295a = 18;
        this.f37297c = new yi.a(eVar);
        this.f37298d = iArr;
        this.f37296b = new ArrayList();
    }

    public f(od.a aVar) {
        this.f37295a = 19;
        q3 q3Var = new q3(10, (byte) 0);
        q3Var.f11887b = 0;
        q3Var.f11888c = 1;
        this.f37297c = q3Var;
        this.f37298d = new StringBuilder();
        this.f37296b = aVar;
    }

    public f(ra.e eVar, FirebaseMessaging firebaseMessaging, cc.d dVar) {
        this.f37295a = 9;
        this.f37296b = dVar;
        this.f37297c = eVar;
        this.f37298d = firebaseMessaging;
    }

    public f(ue.f fVar, ue.b bVar) {
        this.f37295a = 15;
        this.f37296b = fVar;
        this.f37297c = bVar;
    }
}
