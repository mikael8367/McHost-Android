package cf;

import android.content.Context;
import android.util.Log;
import com.mcdroid.data.db.AppDatabase;
import com.mcdroid.service.ServerProcess;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.sync.Mutex;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class wa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p4 f5176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppDatabase f5177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kj f5178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f5179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final af.x f5180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final df.l4 f5181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final vf.k f5182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vf.k f5183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dh.h f5184i;
    public final vf.k j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final vf.k f5185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final OkHttpClient f5186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final OkHttpClient f5187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap f5188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ConcurrentHashMap f5189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final fe f5190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final vf.k f5191q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [vf.h] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public wa(p4 files, OkHttpClient http, AppDatabase db2, kj servers, Context context, af.x xVar, df.l4 l4Var) {
        ?? I;
        kotlin.jvm.internal.m.f(files, "files");
        kotlin.jvm.internal.m.f(http, "http");
        kotlin.jvm.internal.m.f(db2, "db");
        kotlin.jvm.internal.m.f(servers, "servers");
        kotlin.jvm.internal.m.f(context, "context");
        this.f5176a = files;
        this.f5177b = db2;
        this.f5178c = servers;
        this.f5179d = context;
        this.f5180e = xVar;
        this.f5181f = l4Var;
        Map map = yd.f5360a;
        if (yd.f5360a.isEmpty()) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("plugin-compatibility/client-files.json");
                kotlin.jvm.internal.m.e(inputStreamOpen, "open(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, sg.a.f32172a), 8192);
                try {
                    JSONObject jSONObject = new JSONObject(androidx.room.p0.n(bufferedReader));
                    bufferedReader.close();
                    JSONObject jSONObject2 = jSONObject.getJSONObject("projects");
                    Iterator<String> itKeys = jSONObject2.keys();
                    kotlin.jvm.internal.m.e(itKeys, "keys(...)");
                    rg.j jVarB = rg.l.B(itKeys);
                    I = new LinkedHashMap();
                    for (Object obj : (rg.a) jVarB) {
                        I.put(obj, jSONObject2.getString((String) obj));
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                I = n5.i(th4);
            }
            yd.f5360a = (Map) (I instanceof vf.h ? wf.u.f35061a : I);
        }
        final int i4 = 0;
        this.f5182g = j5.z(new kg.a(this) { // from class: cf.j9

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ wa f4050b;

            {
                this.f4050b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:72:0x00cc A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:74:0x0068 A[SYNTHETIC] */
            @Override // kg.a
            public final Object invoke() throws IOException {
                Object objI;
                Object objI2;
                vf.g gVar;
                int i10 = i4;
                wa waVar = this.f4050b;
                switch (i10) {
                    case 0:
                        return z7.e0.m(waVar.f5179d);
                    case 1:
                        ei eiVar = gi.f3821b;
                        Context context2 = waVar.f5179d;
                        kotlin.jvm.internal.m.f(context2, "context");
                        return new gi(new JSONObject(new String(x0.f5228a.b(context2, "runtime-evidence.json"), sg.a.f32172a)));
                    case 2:
                        try {
                            objI = new JSONObject(new String(x0.f5228a.b(waVar.f5179d, "runtime-evidence.json"), sg.a.f32172a));
                            break;
                        } catch (Throwable th5) {
                            objI = n5.i(th5);
                        }
                        return (JSONObject) (objI instanceof vf.h ? null : objI);
                    case 3:
                        List<String> listF = th.F("libjavaexec.so", "libmcdroid_shim.so", "libjvm.so", "libjre_java.so", "libsqlitejdbc.so", "libzstd-jni-1.5.7-15.so", "libmchost-jna-5.19.1.so");
                        ArrayList arrayList = new ArrayList();
                        for (String str : listF) {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                FileInputStream fileInputStream = new FileInputStream(new File(waVar.f5179d.getApplicationInfo().nativeLibraryDir, str));
                                try {
                                    byte[] bArr = new byte[65536];
                                    while (true) {
                                        int i11 = fileInputStream.read(bArr);
                                        if (i11 >= 0) {
                                            messageDigest.update(bArr, 0, i11);
                                        } else {
                                            fileInputStream.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                            objI2 = new vf.g(str, wf.l.N(bArrDigest, "", new c5(25), 30));
                                            if (objI2 instanceof vf.h) {
                                                objI2 = null;
                                            }
                                            gVar = (vf.g) objI2;
                                            if (gVar != null) {
                                                arrayList.add(gVar);
                                            }
                                        }
                                        objI2 = n5.i(th);
                                        if (objI2 instanceof vf.h) {
                                            objI2 = null;
                                        }
                                        gVar = (vf.g) objI2;
                                        if (gVar != null) {
                                            arrayList.add(gVar);
                                        }
                                    }
                                } catch (Throwable th6) {
                                    try {
                                        throw th6;
                                    } catch (Throwable th7) {
                                        v6.a.e(fileInputStream, th6);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th8) {
                                objI2 = n5.i(th8);
                            }
                        }
                        return wf.z.x0(arrayList);
                    default:
                        InputStream inputStreamOpen2 = waVar.f5179d.getAssets().open("live-map/McHostBridge.jar");
                        try {
                            kotlin.jvm.internal.m.c(inputStreamOpen2);
                            byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(s5.r.n(inputStreamOpen2));
                            kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                            String strN = wf.l.N(bArrDigest2, "", new af.l(9), 30);
                            inputStreamOpen2.close();
                            return strN;
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                v6.a.e(inputStreamOpen2, th9);
                                throw th10;
                            }
                        }
                }
            }
        });
        final int i10 = 1;
        this.f5183h = j5.z(new kg.a(this) { // from class: cf.j9

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ wa f4050b;

            {
                this.f4050b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:72:0x00cc A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:74:0x0068 A[SYNTHETIC] */
            @Override // kg.a
            public final Object invoke() throws IOException {
                Object objI;
                Object objI2;
                vf.g gVar;
                int i11 = i10;
                wa waVar = this.f4050b;
                switch (i11) {
                    case 0:
                        return z7.e0.m(waVar.f5179d);
                    case 1:
                        ei eiVar = gi.f3821b;
                        Context context2 = waVar.f5179d;
                        kotlin.jvm.internal.m.f(context2, "context");
                        return new gi(new JSONObject(new String(x0.f5228a.b(context2, "runtime-evidence.json"), sg.a.f32172a)));
                    case 2:
                        try {
                            objI = new JSONObject(new String(x0.f5228a.b(waVar.f5179d, "runtime-evidence.json"), sg.a.f32172a));
                            break;
                        } catch (Throwable th5) {
                            objI = n5.i(th5);
                        }
                        return (JSONObject) (objI instanceof vf.h ? null : objI);
                    case 3:
                        List<String> listF = th.F("libjavaexec.so", "libmcdroid_shim.so", "libjvm.so", "libjre_java.so", "libsqlitejdbc.so", "libzstd-jni-1.5.7-15.so", "libmchost-jna-5.19.1.so");
                        ArrayList arrayList = new ArrayList();
                        for (String str : listF) {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                FileInputStream fileInputStream = new FileInputStream(new File(waVar.f5179d.getApplicationInfo().nativeLibraryDir, str));
                                try {
                                    byte[] bArr = new byte[65536];
                                    while (true) {
                                        int i12 = fileInputStream.read(bArr);
                                        if (i12 >= 0) {
                                            messageDigest.update(bArr, 0, i12);
                                        } else {
                                            fileInputStream.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                            objI2 = new vf.g(str, wf.l.N(bArrDigest, "", new c5(25), 30));
                                            if (objI2 instanceof vf.h) {
                                                objI2 = null;
                                            }
                                            gVar = (vf.g) objI2;
                                            if (gVar != null) {
                                                arrayList.add(gVar);
                                            }
                                        }
                                        objI2 = n5.i(th8);
                                        if (objI2 instanceof vf.h) {
                                            objI2 = null;
                                        }
                                        gVar = (vf.g) objI2;
                                        if (gVar != null) {
                                            arrayList.add(gVar);
                                        }
                                    }
                                } catch (Throwable th6) {
                                    try {
                                        throw th6;
                                    } catch (Throwable th7) {
                                        v6.a.e(fileInputStream, th6);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th8) {
                                objI2 = n5.i(th8);
                            }
                        }
                        return wf.z.x0(arrayList);
                    default:
                        InputStream inputStreamOpen2 = waVar.f5179d.getAssets().open("live-map/McHostBridge.jar");
                        try {
                            kotlin.jvm.internal.m.c(inputStreamOpen2);
                            byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(s5.r.n(inputStreamOpen2));
                            kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                            String strN = wf.l.N(bArrDigest2, "", new af.l(9), 30);
                            inputStreamOpen2.close();
                            return strN;
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                v6.a.e(inputStreamOpen2, th9);
                                throw th10;
                            }
                        }
                }
            }
        });
        int i11 = dh.i.f20326a;
        final int i12 = 4;
        this.f5184i = new dh.h(4);
        final int i13 = 2;
        this.j = j5.z(new kg.a(this) { // from class: cf.j9

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ wa f4050b;

            {
                this.f4050b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:72:0x00cc A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:74:0x0068 A[SYNTHETIC] */
            @Override // kg.a
            public final Object invoke() throws IOException {
                Object objI;
                Object objI2;
                vf.g gVar;
                int i14 = i13;
                wa waVar = this.f4050b;
                switch (i14) {
                    case 0:
                        return z7.e0.m(waVar.f5179d);
                    case 1:
                        ei eiVar = gi.f3821b;
                        Context context2 = waVar.f5179d;
                        kotlin.jvm.internal.m.f(context2, "context");
                        return new gi(new JSONObject(new String(x0.f5228a.b(context2, "runtime-evidence.json"), sg.a.f32172a)));
                    case 2:
                        try {
                            objI = new JSONObject(new String(x0.f5228a.b(waVar.f5179d, "runtime-evidence.json"), sg.a.f32172a));
                            break;
                        } catch (Throwable th5) {
                            objI = n5.i(th5);
                        }
                        return (JSONObject) (objI instanceof vf.h ? null : objI);
                    case 3:
                        List<String> listF = th.F("libjavaexec.so", "libmcdroid_shim.so", "libjvm.so", "libjre_java.so", "libsqlitejdbc.so", "libzstd-jni-1.5.7-15.so", "libmchost-jna-5.19.1.so");
                        ArrayList arrayList = new ArrayList();
                        for (String str : listF) {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                FileInputStream fileInputStream = new FileInputStream(new File(waVar.f5179d.getApplicationInfo().nativeLibraryDir, str));
                                try {
                                    byte[] bArr = new byte[65536];
                                    while (true) {
                                        int i15 = fileInputStream.read(bArr);
                                        if (i15 >= 0) {
                                            messageDigest.update(bArr, 0, i15);
                                        } else {
                                            fileInputStream.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                            objI2 = new vf.g(str, wf.l.N(bArrDigest, "", new c5(25), 30));
                                            if (objI2 instanceof vf.h) {
                                                objI2 = null;
                                            }
                                            gVar = (vf.g) objI2;
                                            if (gVar != null) {
                                                arrayList.add(gVar);
                                            }
                                        }
                                        objI2 = n5.i(th8);
                                        if (objI2 instanceof vf.h) {
                                            objI2 = null;
                                        }
                                        gVar = (vf.g) objI2;
                                        if (gVar != null) {
                                            arrayList.add(gVar);
                                        }
                                    }
                                } catch (Throwable th6) {
                                    try {
                                        throw th6;
                                    } catch (Throwable th7) {
                                        v6.a.e(fileInputStream, th6);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th8) {
                                objI2 = n5.i(th8);
                            }
                        }
                        return wf.z.x0(arrayList);
                    default:
                        InputStream inputStreamOpen2 = waVar.f5179d.getAssets().open("live-map/McHostBridge.jar");
                        try {
                            kotlin.jvm.internal.m.c(inputStreamOpen2);
                            byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(s5.r.n(inputStreamOpen2));
                            kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                            String strN = wf.l.N(bArrDigest2, "", new af.l(9), 30);
                            inputStreamOpen2.close();
                            return strN;
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                v6.a.e(inputStreamOpen2, th9);
                                throw th10;
                            }
                        }
                }
            }
        });
        final int i14 = 3;
        this.f5185k = j5.z(new kg.a(this) { // from class: cf.j9

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ wa f4050b;

            {
                this.f4050b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:72:0x00cc A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:74:0x0068 A[SYNTHETIC] */
            @Override // kg.a
            public final Object invoke() throws IOException {
                Object objI;
                Object objI2;
                vf.g gVar;
                int i15 = i14;
                wa waVar = this.f4050b;
                switch (i15) {
                    case 0:
                        return z7.e0.m(waVar.f5179d);
                    case 1:
                        ei eiVar = gi.f3821b;
                        Context context2 = waVar.f5179d;
                        kotlin.jvm.internal.m.f(context2, "context");
                        return new gi(new JSONObject(new String(x0.f5228a.b(context2, "runtime-evidence.json"), sg.a.f32172a)));
                    case 2:
                        try {
                            objI = new JSONObject(new String(x0.f5228a.b(waVar.f5179d, "runtime-evidence.json"), sg.a.f32172a));
                            break;
                        } catch (Throwable th5) {
                            objI = n5.i(th5);
                        }
                        return (JSONObject) (objI instanceof vf.h ? null : objI);
                    case 3:
                        List<String> listF = th.F("libjavaexec.so", "libmcdroid_shim.so", "libjvm.so", "libjre_java.so", "libsqlitejdbc.so", "libzstd-jni-1.5.7-15.so", "libmchost-jna-5.19.1.so");
                        ArrayList arrayList = new ArrayList();
                        for (String str : listF) {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                FileInputStream fileInputStream = new FileInputStream(new File(waVar.f5179d.getApplicationInfo().nativeLibraryDir, str));
                                try {
                                    byte[] bArr = new byte[65536];
                                    while (true) {
                                        int i16 = fileInputStream.read(bArr);
                                        if (i16 >= 0) {
                                            messageDigest.update(bArr, 0, i16);
                                        } else {
                                            fileInputStream.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                            objI2 = new vf.g(str, wf.l.N(bArrDigest, "", new c5(25), 30));
                                            if (objI2 instanceof vf.h) {
                                                objI2 = null;
                                            }
                                            gVar = (vf.g) objI2;
                                            if (gVar != null) {
                                                arrayList.add(gVar);
                                            }
                                        }
                                        objI2 = n5.i(th8);
                                        if (objI2 instanceof vf.h) {
                                            objI2 = null;
                                        }
                                        gVar = (vf.g) objI2;
                                        if (gVar != null) {
                                            arrayList.add(gVar);
                                        }
                                    }
                                } catch (Throwable th6) {
                                    try {
                                        throw th6;
                                    } catch (Throwable th7) {
                                        v6.a.e(fileInputStream, th6);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th8) {
                                objI2 = n5.i(th8);
                            }
                        }
                        return wf.z.x0(arrayList);
                    default:
                        InputStream inputStreamOpen2 = waVar.f5179d.getAssets().open("live-map/McHostBridge.jar");
                        try {
                            kotlin.jvm.internal.m.c(inputStreamOpen2);
                            byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(s5.r.n(inputStreamOpen2));
                            kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                            String strN = wf.l.N(bArrDigest2, "", new af.l(9), 30);
                            inputStreamOpen2.close();
                            return strN;
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                v6.a.e(inputStreamOpen2, th9);
                                throw th10;
                            }
                        }
                }
            }
        });
        OkHttpClient.Builder builderC = http.c();
        builderC.f28991h = false;
        builderC.f28992i = false;
        this.f5186l = new OkHttpClient(builderC);
        this.f5187m = http;
        this.f5188n = new ConcurrentHashMap();
        this.f5189o = new ConcurrentHashMap();
        this.f5190p = new fe(this.f5177b);
        this.f5191q = j5.z(new kg.a(this) { // from class: cf.j9

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ wa f4050b;

            {
                this.f4050b = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:72:0x00cc A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:74:0x0068 A[SYNTHETIC] */
            @Override // kg.a
            public final Object invoke() throws IOException {
                Object objI;
                Object objI2;
                vf.g gVar;
                int i15 = i12;
                wa waVar = this.f4050b;
                switch (i15) {
                    case 0:
                        return z7.e0.m(waVar.f5179d);
                    case 1:
                        ei eiVar = gi.f3821b;
                        Context context2 = waVar.f5179d;
                        kotlin.jvm.internal.m.f(context2, "context");
                        return new gi(new JSONObject(new String(x0.f5228a.b(context2, "runtime-evidence.json"), sg.a.f32172a)));
                    case 2:
                        try {
                            objI = new JSONObject(new String(x0.f5228a.b(waVar.f5179d, "runtime-evidence.json"), sg.a.f32172a));
                            break;
                        } catch (Throwable th5) {
                            objI = n5.i(th5);
                        }
                        return (JSONObject) (objI instanceof vf.h ? null : objI);
                    case 3:
                        List<String> listF = th.F("libjavaexec.so", "libmcdroid_shim.so", "libjvm.so", "libjre_java.so", "libsqlitejdbc.so", "libzstd-jni-1.5.7-15.so", "libmchost-jna-5.19.1.so");
                        ArrayList arrayList = new ArrayList();
                        for (String str : listF) {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                FileInputStream fileInputStream = new FileInputStream(new File(waVar.f5179d.getApplicationInfo().nativeLibraryDir, str));
                                try {
                                    byte[] bArr = new byte[65536];
                                    while (true) {
                                        int i16 = fileInputStream.read(bArr);
                                        if (i16 >= 0) {
                                            messageDigest.update(bArr, 0, i16);
                                        } else {
                                            fileInputStream.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                            objI2 = new vf.g(str, wf.l.N(bArrDigest, "", new c5(25), 30));
                                            if (objI2 instanceof vf.h) {
                                                objI2 = null;
                                            }
                                            gVar = (vf.g) objI2;
                                            if (gVar != null) {
                                                arrayList.add(gVar);
                                            }
                                        }
                                        objI2 = n5.i(th8);
                                        if (objI2 instanceof vf.h) {
                                            objI2 = null;
                                        }
                                        gVar = (vf.g) objI2;
                                        if (gVar != null) {
                                            arrayList.add(gVar);
                                        }
                                    }
                                } catch (Throwable th6) {
                                    try {
                                        throw th6;
                                    } catch (Throwable th7) {
                                        v6.a.e(fileInputStream, th6);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th8) {
                                objI2 = n5.i(th8);
                            }
                        }
                        return wf.z.x0(arrayList);
                    default:
                        InputStream inputStreamOpen2 = waVar.f5179d.getAssets().open("live-map/McHostBridge.jar");
                        try {
                            kotlin.jvm.internal.m.c(inputStreamOpen2);
                            byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(s5.r.n(inputStreamOpen2));
                            kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                            String strN = wf.l.N(bArrDigest2, "", new af.l(9), 30);
                            inputStreamOpen2.close();
                            return strN;
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                v6.a.e(inputStreamOpen2, th9);
                                throw th10;
                            }
                        }
                }
            }
        });
    }

    public static final String E(String str) throws IOException {
        Locale locale = Locale.ROOT;
        String strC = x8.b.c(locale, "ROOT", str, locale, "toLowerCase(...)");
        StringBuilder sb2 = new StringBuilder();
        int length = strC.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = strC.charAt(i4);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    public static void G(String str) {
        ServerProcess serverProcessB = rk.b();
        if (serverProcessB == null || !kotlin.jvm.internal.m.a(serverProcessB.f18728a.f35954a, str)) {
            return;
        }
        if (serverProcessB.o0() || serverProcessB.W.f36175a.getValue() == xe.i.f35981b) {
            throw new be("Stop the server before creating a checkpoint or updating plugins.", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0180  */
    /* JADX WARN: Code duplicated, block: B:53:0x0186  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e6 A[Catch: all -> 0x01f4, LOOP:0: B:63:0x01e0->B:65:0x01e6, LOOP_END, TryCatch #0 {all -> 0x01f4, blocks: (B:62:0x01b9, B:63:0x01e0, B:65:0x01e6, B:68:0x01f6, B:70:0x0229, B:77:0x023b, B:78:0x023e, B:69:0x0214, B:75:0x0239), top: B:89:0x01b9, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0243  */
    /* JADX WARN: Code duplicated, block: B:83:0x0249  */
    /* JADX WARN: Code duplicated, block: B:85:0x0251  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final Object a(wa waVar, xe.g gVar, cg.c cVar) {
        u9 u9Var;
        xe.g config;
        ag.h hVar;
        File source;
        File target;
        File file;
        d dVar;
        List plugins;
        z3 z3Var;
        vk vkVarR;
        File parentFile;
        File file2;
        ArrayList arrayList;
        Iterator it;
        FileOutputStream fileOutputStream;
        xe.g gVar2 = gVar;
        waVar.getClass();
        if (cVar instanceof u9) {
            u9Var = (u9) cVar;
            int i4 = u9Var.F;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                u9Var.F = i4 - Integer.MIN_VALUE;
            } else {
                u9Var = new u9(waVar, cVar);
            }
        } else {
            u9Var = new u9(waVar, cVar);
        }
        Object objP = u9Var.D;
        bg.a aVar = bg.a.f2840a;
        int i10 = u9Var.F;
        if (i10 == 0) {
            n5.y(objP);
            String str = gVar2.f35954a;
            G(str);
            File fileO = waVar.o(str);
            File[] fileArrListFiles = fileO.listFiles();
            int i11 = 0;
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            ArrayList arrayList2 = new ArrayList();
            int length = fileArrListFiles.length;
            int i12 = 0;
            while (i12 < length) {
                File file3 = fileArrListFiles[i12];
                String name = file3.getName();
                File file4 = fileO;
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (sg.r.Y(name, ".", false) && a4.a.z(file3, "getName(...)", ".part", false)) {
                    arrayList2.add(file3);
                }
                i12++;
                fileO = file4;
            }
            File file5 = fileO;
            int size = arrayList2.size();
            while (i11 < size) {
                Object obj = arrayList2.get(i11);
                i11++;
                File file6 = (File) obj;
                if (Files.isSymbolicLink(file6.toPath()) || !kotlin.jvm.internal.m.a(file6.getCanonicalFile().getParentFile(), file5.getCanonicalFile())) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!hg.l.u(file6)) {
                    throw new IllegalStateException("Could not clean an interrupted checkpoint");
                }
            }
            u9Var.f4995a = gVar2;
            u9Var.F = 1;
            bh.e eVar = ug.p0.f33590a;
            objP = ug.e0.P(bh.d.f2868b, new af.w(waVar, str, (ag.c) null, 5), u9Var);
            if (objP != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            gVar2 = u9Var.f4995a;
            n5.y(objP);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            target = u9Var.C;
            source = u9Var.f5000f;
            config = u9Var.f4999e;
            dVar = u9Var.f4998d;
            file = u9Var.f4997c;
            hVar = u9Var.f4996b;
            n5.y(objP);
        }
        plugins = (List) objP;
        z3Var = new z3(7, hVar);
        dVar.getClass();
        kotlin.jvm.internal.m.f(config, "config");
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(target, "target");
        kotlin.jvm.internal.m.f(plugins, "plugins");
        vkVarR = d.R(config);
        if (!target.exists()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        parentFile = target.getParentFile();
        if (parentFile != null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (parentFile.isDirectory() && !parentFile.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        file2 = new File(parentFile, "." + UUID.randomUUID() + ".part");
        if (file2.mkdir()) {
            throw new IllegalStateException("Check failed.");
        }
        try {
            sg.i iVar = yk.f5393a;
            yk.b(source, new File(file2, "server"), vkVarR, z3Var);
            JSONObject jSONObjectPut = new JSONObject().put("format", 1);
            arrayList = new ArrayList(wf.n.T(plugins, 10));
            it = plugins.iterator();
            while (it.hasNext()) {
                arrayList.add(d.n((we.b) it.next()));
            }
            String string = jSONObjectPut.put("plugins", new JSONArray((Collection) arrayList)).toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            fileOutputStream = new FileOutputStream(new File(file2, "plugins.json"));
            try {
                byte[] bytes = string.getBytes(sg.a.f32172a);
                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                fileOutputStream.write(bytes);
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                yk.b(file2, target, null, z3Var);
                d.F0(config, target, z3Var);
                hg.l.u(file2);
                return file;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            hg.l.u(file2);
            throw th4;
        }
        if (((List) objP).size() >= 10) {
            throw new IllegalStateException("Ten checkpoints are stored. Remove an older checkpoint before continuing.");
        }
        ag.h context = u9Var.getContext();
        File fileO2 = waVar.o(gVar2.f35954a);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.currentTimeMillis());
        sb2.append('-');
        sb2.append(UUID.randomUUID());
        File file7 = new File(fileO2, sb2.toString());
        d dVar2 = d.f3464m;
        p4 p4Var = waVar.f5176a;
        Context context2 = waVar.f5179d;
        p4Var.getClass();
        File fileW = p4.w(context2, gVar2);
        we.d dVarC = waVar.f5177b.c();
        String str2 = gVar2.f35954a;
        u9Var.f4995a = null;
        u9Var.f4996b = context;
        u9Var.f4997c = file7;
        u9Var.f4998d = dVar2;
        u9Var.f4999e = gVar2;
        u9Var.f5000f = fileW;
        u9Var.C = file7;
        u9Var.F = 2;
        Object objO = dVarC.o(str2, u9Var);
        if (objO != aVar) {
            config = gVar2;
            hVar = context;
            source = fileW;
            objP = objO;
            target = file7;
            file = target;
            dVar = dVar2;
            plugins = (List) objP;
            z3Var = new z3(7, hVar);
            dVar.getClass();
            kotlin.jvm.internal.m.f(config, "config");
            kotlin.jvm.internal.m.f(source, "source");
            kotlin.jvm.internal.m.f(target, "target");
            kotlin.jvm.internal.m.f(plugins, "plugins");
            vkVarR = d.R(config);
            if (!target.exists()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            parentFile = target.getParentFile();
            if (parentFile != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (parentFile.isDirectory()) {
            }
            file2 = new File(parentFile, "." + UUID.randomUUID() + ".part");
            if (file2.mkdir()) {
                throw new IllegalStateException("Check failed.");
            }
            sg.i iVar2 = yk.f5393a;
            yk.b(source, new File(file2, "server"), vkVarR, z3Var);
            JSONObject jSONObjectPut2 = new JSONObject().put("format", 1);
            arrayList = new ArrayList(wf.n.T(plugins, 10));
            it = plugins.iterator();
            while (it.hasNext()) {
                arrayList.add(d.n((we.b) it.next()));
            }
            String string2 = jSONObjectPut2.put("plugins", new JSONArray((Collection) arrayList)).toString();
            kotlin.jvm.internal.m.e(string2, "toString(...)");
            fileOutputStream = new FileOutputStream(new File(file2, "plugins.json"));
            byte[] bytes2 = string2.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
            fileOutputStream.write(bytes2);
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            yk.b(file2, target, null, z3Var);
            d.F0(config, target, z3Var);
            hg.l.u(file2);
            return file;
        }
        return aVar;
    }

    public static final boolean d() {
        ServerProcess serverProcessB = rk.b();
        if (serverProcessB != null) {
            return serverProcessB.o0() || serverProcessB.W.f36175a.getValue() == xe.i.f35981b;
        }
        return false;
    }

    public static final Object f(wa waVar, String str, bf.g0 g0Var, t9 t9Var) {
        waVar.getClass();
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new ha(null, waVar, str, g0Var), t9Var);
    }

    public static void s(String id2) throws be {
        kotlin.jvm.internal.m.f(id2, "id");
        ServerProcess serverProcessB = rk.b();
        if (serverProcessB != null && kotlin.jvm.internal.m.a(serverProcessB.f18728a.f35954a, id2) && serverProcessB.W.f36175a.getValue() == xe.i.f35981b) {
            throw new be("Wait for the server to finish starting before changing plugins.", null);
        }
    }

    public final void A(long j, String id2) {
        kotlin.jvm.internal.m.f(id2, "id");
        df.u0 u0Var = df.u0.f20196a;
        Context context = this.f5179d;
        af.l3 l3Var = new af.l3(this, id2, null);
        ea eaVar = ea.f3599a;
        kotlin.jvm.internal.m.f(context, "context");
        if (((Boolean) eaVar.invoke()).booleanValue()) {
            return;
        }
        File fileF = df.u0.f(context, id2);
        fileF.mkdirs();
        if (df.u0.q(context, fileF)) {
            df.u0.c();
            df.u0.f20199d = ug.e0.D(df.u0.f20198c, null, null, new df.o0(j, context, id2, l3Var, fileF, null), 3);
        }
    }

    public final Object C(String str, df.g3 g3Var, df.h3 h3Var) {
        Object objY = y(str, new af.l3(this, str, g3Var, null, 7), h3Var);
        return objY == bg.a.f2840a ? objY : vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Serializable D(String str, String str2, cg.c cVar) throws Throwable {
        fa faVar;
        Serializable serializableI;
        String str3;
        Object obj;
        String string;
        String strOptString;
        if (cVar instanceof fa) {
            faVar = (fa) cVar;
            int i4 = faVar.f3691d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                faVar.f3691d = i4 - Integer.MIN_VALUE;
            } else {
                faVar = new fa(this, cVar);
            }
        } else {
            faVar = new fa(this, cVar);
        }
        Object obj2 = faVar.f3689b;
        bg.a aVar = bg.a.f2840a;
        int i10 = faVar.f3691d;
        try {
            if (i10 == 0) {
                n5.y(obj2);
                String strE = E(str);
                if (strE.length() < 2) {
                    strE = null;
                }
                if (strE == null) {
                    return null;
                }
                vf.g gVar = new vf.g("query", str);
                za zaVar = za.f5422a;
                Map mapP0 = wf.z.p0(gVar, new vf.g("facets", za.d(str2)), new vf.g("limit", "10"), new vf.g("index", "relevance"));
                faVar.f3688a = strE;
                faVar.f3691d = 1;
                Object objW = w("search", mapP0, faVar);
                if (objW == aVar) {
                    return aVar;
                }
                String str4 = strE;
                obj2 = objW;
                str3 = str4;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = faVar.f3688a;
                n5.y(obj2);
            }
            JSONObject jSONObject = new JSONObject((String) obj2);
            za zaVar2 = za.f5422a;
            JSONArray jSONArray = jSONObject.getJSONArray("hits");
            kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
            ArrayList arrayListJ = za.j(jSONArray);
            int size = arrayListJ.size();
            int i11 = 0;
            do {
                if (i11 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayListJ.get(i11);
                i11++;
                JSONObject jSONObject2 = (JSONObject) obj;
                String strOptString2 = jSONObject2.optString("slug");
                kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                if (kotlin.jvm.internal.m.a(E(strOptString2), str3)) {
                    break;
                }
                strOptString = jSONObject2.optString("title");
                kotlin.jvm.internal.m.e(strOptString, "optString(...)");
            } while (!kotlin.jvm.internal.m.a(E(strOptString), str3));
            JSONObject jSONObject3 = (JSONObject) obj;
            if (jSONObject3 == null || (string = jSONObject3.getString("project_id")) == null) {
                serializableI = null;
            } else {
                za zaVar3 = za.f5422a;
                serializableI = za.i(string);
            }
        } catch (Throwable th2) {
            serializableI = n5.i(th2);
        }
        Throwable thB = vf.i.b(serializableI);
        if (thB == null) {
            return serializableI;
        }
        if (thB instanceof CancellationException) {
            throw thB;
        }
        return null;
    }

    public final File F(xe.g c10) {
        kotlin.jvm.internal.m.f(c10, "c");
        za zaVar = za.f5422a;
        String str = c10.f35954a;
        za.i(str);
        Context context = this.f5179d;
        File file = new File(context.getExternalFilesDir(null), "servers");
        p4 p4Var = this.f5176a;
        p4Var.getClass();
        File fileE = p4.E(context, c10);
        if (!kotlin.jvm.internal.m.a(fileE.getName(), str)) {
            p4Var.getClass();
            fileE = p4.w(context, c10);
        }
        return androidx.room.p0.o(file, fileE, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(String str, String str2, cg.c cVar) {
        ja jaVar;
        if (cVar instanceof ja) {
            jaVar = (ja) cVar;
            int i4 = jaVar.f4055e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jaVar.f4055e = i4 - Integer.MIN_VALUE;
            } else {
                jaVar = new ja(this, cVar);
            }
        } else {
            jaVar = new ja(this, cVar);
        }
        Object objW = jaVar.f4053c;
        Object obj = bg.a.f2840a;
        int i10 = jaVar.f4055e;
        if (i10 == 0) {
            n5.y(objW);
            StringBuilder sb2 = new StringBuilder("project/");
            za zaVar = za.f5422a;
            sb2.append(za.i(str));
            sb2.append("/version");
            String string = sb2.toString();
            Map mapP0 = wf.z.p0(new vf.g("game_versions", new JSONArray((Collection) th.E(str2)).toString()), new vf.g("loaders", new JSONArray((Collection) wf.m.N0(za.f5423b)).toString()));
            jaVar.f4051a = str;
            jaVar.f4052b = str2;
            jaVar.f4055e = 1;
            objW = w(string, mapP0, jaVar);
            if (objW == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = jaVar.f4052b;
            str = jaVar.f4051a;
            n5.y(objW);
        }
        return p(str, str2, new JSONArray((String) objW));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(String str, String str2, cg.c cVar) {
        la laVar;
        if (cVar instanceof la) {
            laVar = (la) cVar;
            int i4 = laVar.f4244d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                laVar.f4244d = i4 - Integer.MIN_VALUE;
            } else {
                laVar = new la(this, cVar);
            }
        } else {
            laVar = new la(this, cVar);
        }
        Object objM = laVar.f4242b;
        Object obj = bg.a.f2840a;
        int i10 = laVar.f4244d;
        if (i10 == 0) {
            n5.y(objM);
            laVar.f4241a = str2;
            laVar.f4244d = 1;
            objM = this.f5178c.f4173a.m(str, laVar);
            if (objM != obj) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objM);
            return objM;
        }
        str2 = laVar.f4241a;
        n5.y(objM);
        xe.g gVar = (xe.g) objM;
        if (gVar == null) {
            return null;
        }
        laVar.f4241a = null;
        laVar.f4244d = 2;
        Object objJ = J(gVar, str2, laVar);
        return objJ == obj ? obj : objJ;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a4 A[Catch: CancellationException -> 0x0037, Exception -> 0x0115, TryCatch #0 {CancellationException -> 0x0037, blocks: (B:12:0x0032, B:33:0x008a, B:35:0x00a4, B:39:0x00bb, B:41:0x00bf, B:44:0x00ca, B:46:0x00d6, B:48:0x00dc, B:51:0x00f6, B:52:0x0108, B:29:0x006d), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[Catch: CancellationException -> 0x0037, Exception -> 0x0115, TryCatch #0 {CancellationException -> 0x0037, blocks: (B:12:0x0032, B:33:0x008a, B:35:0x00a4, B:39:0x00bb, B:41:0x00bf, B:44:0x00ca, B:46:0x00d6, B:48:0x00dc, B:51:0x00f6, B:52:0x0108, B:29:0x006d), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca A[Catch: CancellationException -> 0x0037, Exception -> 0x0115, TryCatch #0 {CancellationException -> 0x0037, blocks: (B:12:0x0032, B:33:0x008a, B:35:0x00a4, B:39:0x00bb, B:41:0x00bf, B:44:0x00ca, B:46:0x00d6, B:48:0x00dc, B:51:0x00f6, B:52:0x0108, B:29:0x006d), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6 A[Catch: CancellationException -> 0x0037, Exception -> 0x0115, TryCatch #0 {CancellationException -> 0x0037, blocks: (B:12:0x0032, B:33:0x008a, B:35:0x00a4, B:39:0x00bb, B:41:0x00bf, B:44:0x00ca, B:46:0x00d6, B:48:0x00dc, B:51:0x00f6, B:52:0x0108, B:29:0x006d), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0108 A[Catch: CancellationException -> 0x0037, Exception -> 0x0115, TryCatch #0 {CancellationException -> 0x0037, blocks: (B:12:0x0032, B:33:0x008a, B:35:0x00a4, B:39:0x00bb, B:41:0x00bf, B:44:0x00ca, B:46:0x00d6, B:48:0x00dc, B:51:0x00f6, B:52:0x0108, B:29:0x006d), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00f6, please report this as an issue */
    public final Object J(xe.g gVar, String str, cg.c cVar) throws Throwable {
        ma maVar;
        ServerProcess serverProcessB;
        ServerProcess serverProcess;
        String str2;
        xe.g gVar2;
        JSONObject jSONObject;
        ArrayList arrayListJ;
        int size;
        int i4;
        Object obj;
        JSONObject jSONObject2;
        String strD;
        if (cVar instanceof ma) {
            maVar = (ma) cVar;
            int i10 = maVar.f4329f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                maVar.f4329f = i10 - Integer.MIN_VALUE;
            } else {
                maVar = new ma(this, cVar);
            }
        } else {
            maVar = new ma(this, cVar);
        }
        Object objP = maVar.f4327d;
        bg.a aVar = bg.a.f2840a;
        int i11 = maVar.f4329f;
        String str3 = "Runtime status unavailable";
        int i12 = 1;
        ag.c cVar2 = null;
        try {
            if (i11 == 0) {
                n5.y(objP);
                af.x xVar = this.f5180e;
                if (xVar == null || (serverProcessB = rk.b()) == null || !kotlin.jvm.internal.m.a(serverProcessB.f18728a.f35954a, gVar.f35954a) || serverProcessB.W.f36175a.getValue() != xe.i.f35982c) {
                    return null;
                }
                try {
                    maVar.f4324a = gVar;
                    maVar.f4325b = str;
                    maVar.f4326c = serverProcessB;
                    maVar.f4329f = 1;
                    bh.e eVar = ug.p0.f33590a;
                    objP = ug.e0.P(bh.d.f2868b, new a0.k(gVar, xVar, cVar2, i12), maVar);
                    if (objP == aVar) {
                        return aVar;
                    }
                    str2 = str;
                    gVar2 = gVar;
                    serverProcess = serverProcessB;
                    jSONObject = (JSONObject) objP;
                    za zaVar = za.f5422a;
                    JSONArray jSONArray = jSONObject.getJSONArray("plugins");
                    kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
                    arrayListJ = za.j(jSONArray);
                    size = arrayListJ.size();
                    i4 = 0;
                    do {
                        if (i4 < size) {
                            obj = null;
                            break;
                        }
                        obj = arrayListJ.get(i4);
                        i4++;
                    } while (!sg.r.R(((JSONObject) obj).getString(MediationMetaData.KEY_NAME), str2));
                    jSONObject2 = (JSONObject) obj;
                    if (jSONObject2 != null) {
                        if (jSONObject2.getBoolean("enabled")) {
                            str3 = "Enabled on the running server";
                        } else {
                            strD = a.a.d(str2, ServerProcess.g0(serverProcess).f19860k);
                            if (strD != null) {
                                ze.i.a(gVar2, "LOAD_CONTENT", "PLUGIN_LOAD_FAILED", null, null, 0, null, 0, null, null, null, 2040);
                            }
                            if (strD == null) {
                                str3 = "Disabled by Paper · Check the server console.";
                            } else {
                                str3 = "Disabled · " + strD;
                            }
                        }
                    } else if (jSONObject.optBoolean("truncated")) {
                        str3 = "Not loaded by Paper";
                    }
                } catch (Exception unused) {
                    serverProcess = serverProcessB;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                serverProcess = maVar.f4326c;
                str2 = maVar.f4325b;
                xe.g gVar3 = maVar.f4324a;
                try {
                    n5.y(objP);
                    gVar2 = gVar3;
                    jSONObject = (JSONObject) objP;
                    za zaVar2 = za.f5422a;
                    JSONArray jSONArray2 = jSONObject.getJSONArray("plugins");
                    kotlin.jvm.internal.m.e(jSONArray2, "getJSONArray(...)");
                    arrayListJ = za.j(jSONArray2);
                    size = arrayListJ.size();
                    i4 = 0;
                    do {
                        if (i4 < size) {
                            obj = null;
                            break;
                        }
                        obj = arrayListJ.get(i4);
                        i4++;
                    } while (!sg.r.R(((JSONObject) obj).getString(MediationMetaData.KEY_NAME), str2));
                    jSONObject2 = (JSONObject) obj;
                    if (jSONObject2 != null) {
                        if (jSONObject2.getBoolean("enabled")) {
                            str3 = "Enabled on the running server";
                        } else {
                            strD = a.a.d(str2, ServerProcess.g0(serverProcess).f19860k);
                            if (strD != null && rk.b() == serverProcess) {
                                ze.i.a(gVar2, "LOAD_CONTENT", "PLUGIN_LOAD_FAILED", null, null, 0, null, 0, null, null, null, 2040);
                            }
                            if (strD == null) {
                                str3 = "Disabled by Paper · Check the server console.";
                            } else {
                                str3 = "Disabled · " + strD;
                            }
                        }
                    } else if (jSONObject.optBoolean("truncated")) {
                        str3 = "Not loaded by Paper";
                    }
                } catch (Exception unused2) {
                }
            }
            if (rk.b() == serverProcess && serverProcess.W.f36175a.getValue() == xe.i.f35982c) {
                return str3;
            }
            return null;
        } catch (CancellationException e10) {
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object K(String str, String str2, int i4, ke keVar, xd xdVar, cg.c cVar) {
        na naVar;
        wa waVar;
        if (cVar instanceof na) {
            naVar = (na) cVar;
            int i10 = naVar.D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                naVar.D = i10 - Integer.MIN_VALUE;
            } else {
                naVar = new na(this, cVar);
            }
        } else {
            naVar = new na(this, cVar);
        }
        na naVar2 = naVar;
        Object objO = naVar2.f4420f;
        bg.a aVar = bg.a.f2840a;
        int i11 = naVar2.D;
        if (i11 == 0) {
            n5.y(objO);
            naVar2.f4415a = str2;
            naVar2.f4416b = keVar;
            naVar2.f4417c = xdVar;
            naVar2.f4418d = this;
            naVar2.f4419e = i4;
            naVar2.D = 1;
            objO = O(str, false, naVar2);
            if (objO != aVar) {
                waVar = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objO);
            return objO;
        }
        i4 = naVar2.f4419e;
        wa waVar2 = naVar2.f4418d;
        xdVar = naVar2.f4417c;
        keVar = naVar2.f4416b;
        str2 = naVar2.f4415a;
        n5.y(objO);
        waVar = waVar2;
        String str3 = str2;
        int i12 = i4;
        ke keVar2 = keVar;
        xd xdVar2 = xdVar;
        String str4 = ((xe.g) objO).f35973u;
        kotlin.jvm.internal.m.c(str4);
        naVar2.f4415a = null;
        naVar2.f4416b = null;
        naVar2.f4417c = null;
        naVar2.f4418d = null;
        naVar2.f4419e = i12;
        naVar2.D = 2;
        Object objN = waVar.N(str4, str3, i12, keVar2, xdVar2, naVar2);
        return objN == aVar ? aVar : objN;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object L(String str, String str2, int i4, ke keVar, xd xdVar, cg.c cVar) {
        oa oaVar;
        wa waVar;
        if (cVar instanceof oa) {
            oaVar = (oa) cVar;
            int i10 = oaVar.D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oaVar.D = i10 - Integer.MIN_VALUE;
            } else {
                oaVar = new oa(this, cVar);
            }
        } else {
            oaVar = new oa(this, cVar);
        }
        oa oaVar2 = oaVar;
        Object objO = oaVar2.f4506f;
        bg.a aVar = bg.a.f2840a;
        int i11 = oaVar2.D;
        if (i11 == 0) {
            n5.y(objO);
            oaVar2.f4501a = str2;
            oaVar2.f4502b = keVar;
            oaVar2.f4503c = xdVar;
            oaVar2.f4504d = this;
            oaVar2.f4505e = i4;
            oaVar2.D = 1;
            objO = O(str, false, oaVar2);
            if (objO != aVar) {
                waVar = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objO);
            return objO;
        }
        i4 = oaVar2.f4505e;
        wa waVar2 = oaVar2.f4504d;
        xdVar = oaVar2.f4503c;
        keVar = oaVar2.f4502b;
        str2 = oaVar2.f4501a;
        n5.y(objO);
        waVar = waVar2;
        String str3 = str2;
        int i12 = i4;
        ke keVar2 = keVar;
        xd xdVar2 = xdVar;
        String str4 = ((xe.g) objO).f35973u;
        kotlin.jvm.internal.m.c(str4);
        oaVar2.f4501a = null;
        oaVar2.f4502b = null;
        oaVar2.f4503c = null;
        oaVar2.f4504d = null;
        oaVar2.f4505e = i12;
        oaVar2.D = 2;
        Object objM = waVar.M(str4, str3, i12, keVar2, xdVar2, oaVar2);
        return objM == aVar ? aVar : objM;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0261  */
    /* JADX WARN: Code duplicated, block: B:108:0x027d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0280  */
    /* JADX WARN: Code duplicated, block: B:112:0x0283  */
    /* JADX WARN: Code duplicated, block: B:114:0x0286  */
    /* JADX WARN: Code duplicated, block: B:115:0x0292  */
    /* JADX WARN: Code duplicated, block: B:116:0x029c  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e2 A[LOOP:5: B:120:0x02dc->B:122:0x02e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:127:0x0300  */
    /* JADX WARN: Code duplicated, block: B:129:0x031d A[LOOP:6: B:128:0x031b->B:129:0x031d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x0396  */
    /* JADX WARN: Code duplicated, block: B:137:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:151:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x026d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:? A[LOOP:4: B:99:0x025b->B:154:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[LOOP:8: B:55:0x0165->B:162:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0130  */
    /* JADX WARN: Code duplicated, block: B:51:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0161  */
    /* JADX WARN: Code duplicated, block: B:57:0x016b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0199  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0205  */
    /* JADX WARN: Code duplicated, block: B:88:0x0225 A[LOOP:3: B:86:0x0221->B:88:0x0225, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x0231  */
    /* JADX WARN: Code duplicated, block: B:91:0x0238  */
    /* JADX WARN: Code duplicated, block: B:98:0x0257  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x031d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r14v9 */
    public final Object M(String str, String str2, int i4, ke keVar, xd xdVar, cg.c cVar) throws JSONException {
        pa paVar;
        Object objI;
        List list;
        String str3;
        int i10;
        ke keVar2;
        List listH0;
        xd category;
        String str4;
        Object obj;
        String strC;
        ArrayList arrayList;
        Iterator it;
        Object next;
        JSONObject jSONObject;
        List listF;
        Iterator it2;
        String strOptString;
        Locale locale;
        pa paVar2;
        bg.a aVar;
        le leVar;
        ke keVar3;
        List list2;
        int iOrdinal;
        int i11;
        List listH1;
        ArrayList arrayList2;
        Iterator it3;
        ArrayList arrayList3;
        int size;
        int i12;
        wa waVar;
        Object objW;
        List list3;
        List list4;
        String str5;
        int i13;
        ArrayList arrayList4;
        Iterator it4;
        Object next2;
        JSONObject p10;
        ArrayList arrayList5;
        Iterator it5;
        Set setS0;
        Iterator it6;
        JSONArray jSONArrayOptJSONArray;
        ?? arrayList6;
        pg.f it7;
        List list5;
        List list6;
        if (cVar instanceof pa) {
            paVar = (pa) cVar;
            int i14 = paVar.G;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                paVar.G = i14 - Integer.MIN_VALUE;
            } else {
                paVar = new pa(this, cVar);
            }
        } else {
            paVar = new pa(this, cVar);
        }
        Object objH = paVar.E;
        bg.a aVar2 = bg.a.f2840a;
        int i15 = paVar.G;
        ConcurrentHashMap concurrentHashMap = this.f5188n;
        int i16 = 10;
        wf.t tVar = wf.t.f35060a;
        ag.c cVar2 = null;
        if (i15 != 0) {
            if (i15 == 1) {
                int i17 = paVar.D;
                list = paVar.f4589e;
                xd xdVar2 = paVar.f4588d;
                keVar2 = paVar.f4587c;
                str3 = paVar.f4586b;
                str4 = paVar.f4585a;
                n5.y(objH);
                obj = objH;
                category = xdVar2;
                i10 = i17;
            } else {
                if (i15 == 2) {
                    i13 = paVar.D;
                    List list7 = paVar.C;
                    list3 = paVar.f4590f;
                    str5 = paVar.f4585a;
                    n5.y(objH);
                    waVar = this;
                    list4 = list7;
                    JSONArray jSONArray = new JSONObject((String) objH).getJSONArray("hits");
                    kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
                    b0 b0Var = (b0) waVar.f5182g.getValue();
                    paVar.f4585a = null;
                    paVar.f4586b = null;
                    paVar.f4587c = null;
                    paVar.f4588d = null;
                    paVar.f4589e = null;
                    paVar.f4590f = list3;
                    paVar.C = list4;
                    paVar.D = i13;
                    paVar.G = 3;
                    objH = waVar.h(jSONArray, str5, b0Var, true, paVar);
                    if (objH != aVar2) {
                        list5 = list4;
                        list6 = list3;
                    }
                    return aVar2;
                }
                if (i15 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list5 = paVar.C;
                list6 = paVar.f4590f;
                n5.y(objH);
            }
            return new je(list6.size(), wf.m.H0((Iterable) objH, new s3(list5, 5)));
        }
        n5.y(objH);
        try {
            objI = ((gi) this.f5183h.getValue()).a(str);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = tVar;
        }
        list = (List) objI;
        if (list.isEmpty()) {
            return new je(0, tVar);
        }
        List list8 = (List) concurrentHashMap.get(str);
        if (list8 == null) {
            a0.j jVar = new a0.j(list, this, cVar2, i16);
            paVar.f4585a = str;
            str3 = str2;
            paVar.f4586b = str3;
            keVar2 = keVar;
            paVar.f4587c = keVar2;
            paVar.f4588d = xdVar;
            paVar.f4589e = list;
            i10 = i4;
            paVar.D = i10;
            paVar.G = 1;
            Object objM = ug.e0.m(jVar, paVar);
            if (objM != aVar2) {
                obj = objM;
                category = xdVar;
                str4 = str;
            }
        } else {
            str3 = str2;
            i10 = i4;
            keVar2 = keVar;
            listH0 = list8;
            category = xdVar;
            str4 = str;
            String string = sg.k.V0(str3).toString();
            Locale locale2 = Locale.ROOT;
            strC = x8.b.c(locale2, "ROOT", string, locale2, "toLowerCase(...)");
            if (strC.length() != 0) {
                arrayList = new ArrayList();
                it = listH0.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    Iterator it8 = it;
                    jSONObject = (JSONObject) next;
                    bg.a aVar3 = aVar2;
                    pa paVar3 = paVar;
                    listF = th.F("title", "slug", "description");
                    if (listF.isEmpty()) {
                        it2 = listF.iterator();
                        while (it2.hasNext()) {
                            strOptString = jSONObject.optString((String) it2.next());
                            kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                            locale = Locale.ROOT;
                            if (sg.k.e0(x8.b.c(locale, "ROOT", strOptString, locale, "toLowerCase(...)"), strC, false)) {
                                arrayList.add(next);
                                break;
                            }
                        }
                    }
                    it = it8;
                    aVar2 = aVar3;
                    paVar = paVar3;
                }
                listH0 = arrayList;
            }
            paVar2 = paVar;
            aVar = aVar2;
            leVar = le.f4258a;
            if (keVar2 == null) {
                if (sg.k.s0(str3)) {
                    keVar3 = ke.f4158b;
                } else {
                    keVar3 = ke.f4157a;
                }
                keVar2 = keVar3;
            } else {
                if (!v6.a.r(leVar, str3).contains(keVar2)) {
                    keVar2 = null;
                }
                if (keVar2 == null) {
                    if (sg.k.s0(str3)) {
                        keVar3 = ke.f4157a;
                    } else {
                        keVar3 = ke.f4158b;
                    }
                    keVar2 = keVar3;
                }
            }
            kotlin.jvm.internal.m.f(category, "category");
            list2 = category.f5288a;
            if (!list2.isEmpty()) {
                arrayList4 = new ArrayList();
                it4 = listH0.iterator();
                while (it4.hasNext()) {
                    next2 = it4.next();
                    p10 = (JSONObject) next2;
                    kotlin.jvm.internal.m.f(p10, "p");
                    List listF2 = th.F("categories", "additional_categories");
                    arrayList5 = new ArrayList();
                    it5 = listF2.iterator();
                    while (it5.hasNext()) {
                        jSONArrayOptJSONArray = p10.optJSONArray((String) it5.next());
                        if (jSONArrayOptJSONArray != null) {
                            pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
                            arrayList6 = new ArrayList(wf.n.T(gVarL, 10));
                            it7 = gVarL.iterator();
                            while (it7.f29952c) {
                                arrayList6.add(jSONArrayOptJSONArray.optString(it7.nextInt()));
                            }
                        } else {
                            arrayList6 = 0;
                        }
                        if (arrayList6 == 0) {
                            arrayList6 = tVar;
                        }
                        wf.r.Y(arrayList6, arrayList5);
                        it4 = it4;
                        p10 = p10;
                    }
                    Iterator it9 = it4;
                    setS0 = wf.m.S0(arrayList5);
                    if (!(setS0 instanceof Collection) || !setS0.isEmpty()) {
                        it6 = setS0.iterator();
                        while (it6.hasNext()) {
                            if (list2.contains((String) it6.next())) {
                                arrayList4.add(next2);
                                break;
                            }
                        }
                    }
                    it4 = it9;
                }
                listH0 = arrayList4;
            }
            iOrdinal = keVar2.ordinal();
            i11 = 20;
            if (iOrdinal != 0) {
                listH1 = wf.m.H0(listH0, new s3(new g5(str3, 1), 8));
            } else if (iOrdinal != 1) {
                listH1 = wf.m.H0(listH0, new b(18));
            } else if (iOrdinal != 3) {
                listH1 = wf.m.H0(listH0, new b(19));
            } else if (iOrdinal != 4) {
                listH1 = wf.m.H0(listH0, new b(21));
            } else {
                listH1 = wf.m.H0(listH0, new b(i11));
            }
            List listI0 = wf.m.I0(wf.m.g0(i10, listH1), 20);
            arrayList2 = new ArrayList(wf.n.T(listI0, 10));
            it3 = listI0.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((JSONObject) it3.next()).getString("id"));
            }
            if (arrayList2.isEmpty()) {
                return new je(listH1.size(), tVar);
            }
            za zaVar = za.f5422a;
            JSONArray jSONArray2 = new JSONArray(za.d(str4));
            arrayList3 = new ArrayList(wf.n.T(arrayList2, 10));
            size = arrayList2.size();
            i12 = 0;
            while (i12 < size) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                arrayList3.add("project_id:" + ((String) obj2));
            }
            String string2 = jSONArray2.put(new JSONArray((Collection) arrayList3)).toString();
            kotlin.jvm.internal.m.e(string2, "toString(...)");
            Map mapP0 = wf.z.p0(new vf.g("query", ""), new vf.g("facets", string2), new vf.g("limit", "20"), new vf.g("index", "downloads"));
            paVar = paVar2;
            paVar.f4585a = str4;
            paVar.f4586b = null;
            paVar.f4587c = null;
            paVar.f4588d = null;
            paVar.f4589e = null;
            paVar.f4590f = listH1;
            paVar.C = arrayList2;
            paVar.D = i10;
            paVar.G = 2;
            waVar = this;
            objW = waVar.w("search", mapP0, paVar);
            aVar2 = aVar;
            if (objW != aVar2) {
                list3 = listH1;
                objH = objW;
                list4 = arrayList2;
                str5 = str4;
                i13 = i10;
                JSONArray jSONArray3 = new JSONObject((String) objH).getJSONArray("hits");
                kotlin.jvm.internal.m.e(jSONArray3, "getJSONArray(...)");
                b0 b0Var2 = (b0) waVar.f5182g.getValue();
                paVar.f4585a = null;
                paVar.f4586b = null;
                paVar.f4587c = null;
                paVar.f4588d = null;
                paVar.f4589e = null;
                paVar.f4590f = list3;
                paVar.C = list4;
                paVar.D = i13;
                paVar.G = 3;
                objH = waVar.h(jSONArray3, str5, b0Var2, true, paVar);
                if (objH != aVar2) {
                    list5 = list4;
                    list6 = list3;
                    return new je(list6.size(), wf.m.H0((Iterable) objH, new s3(list5, 5)));
                }
            }
        }
        return aVar2;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : (Iterable) obj) {
            if (list.contains(((JSONObject) obj3).optString("id"))) {
                arrayList7.add(obj3);
            }
        }
        listH0 = wf.m.H0(arrayList7, new b(16));
        concurrentHashMap.put(str4, listH0);
        String string3 = sg.k.V0(str3).toString();
        Locale locale3 = Locale.ROOT;
        strC = x8.b.c(locale3, "ROOT", string3, locale3, "toLowerCase(...)");
        if (strC.length() != 0) {
            arrayList = new ArrayList();
            it = listH0.iterator();
            while (it.hasNext()) {
                next = it.next();
                Iterator it10 = it;
                jSONObject = (JSONObject) next;
                bg.a aVar4 = aVar2;
                pa paVar4 = paVar;
                listF = th.F("title", "slug", "description");
                if (listF.isEmpty()) {
                    it2 = listF.iterator();
                    while (it2.hasNext()) {
                        strOptString = jSONObject.optString((String) it2.next());
                        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                        locale = Locale.ROOT;
                        if (sg.k.e0(x8.b.c(locale, "ROOT", strOptString, locale, "toLowerCase(...)"), strC, false)) {
                            arrayList.add(next);
                            break;
                            break;
                        }
                    }
                }
                it = it10;
                aVar2 = aVar4;
                paVar = paVar4;
            }
            listH0 = arrayList;
        }
        paVar2 = paVar;
        aVar = aVar2;
        leVar = le.f4258a;
        if (keVar2 == null) {
            if (sg.k.s0(str3)) {
                keVar3 = ke.f4157a;
            } else {
                keVar3 = ke.f4158b;
            }
            keVar2 = keVar3;
        } else {
            if (!v6.a.r(leVar, str3).contains(keVar2)) {
                keVar2 = null;
            }
            if (keVar2 == null) {
                if (sg.k.s0(str3)) {
                    keVar3 = ke.f4157a;
                } else {
                    keVar3 = ke.f4158b;
                }
                keVar2 = keVar3;
            }
        }
        kotlin.jvm.internal.m.f(category, "category");
        list2 = category.f5288a;
        if (!list2.isEmpty()) {
            arrayList4 = new ArrayList();
            it4 = listH0.iterator();
            while (it4.hasNext()) {
                next2 = it4.next();
                p10 = (JSONObject) next2;
                kotlin.jvm.internal.m.f(p10, "p");
                List listF3 = th.F("categories", "additional_categories");
                arrayList5 = new ArrayList();
                it5 = listF3.iterator();
                while (it5.hasNext()) {
                    jSONArrayOptJSONArray = p10.optJSONArray((String) it5.next());
                    if (jSONArrayOptJSONArray != null) {
                        pg.g gVarL2 = l3.L(0, jSONArrayOptJSONArray.length());
                        arrayList6 = new ArrayList(wf.n.T(gVarL2, 10));
                        it7 = gVarL2.iterator();
                        while (it7.f29952c) {
                            arrayList6.add(jSONArrayOptJSONArray.optString(it7.nextInt()));
                        }
                    } else {
                        arrayList6 = 0;
                    }
                    if (arrayList6 == 0) {
                        arrayList6 = tVar;
                    }
                    wf.r.Y(arrayList6, arrayList5);
                    it4 = it4;
                    p10 = p10;
                }
                Iterator it11 = it4;
                setS0 = wf.m.S0(arrayList5);
                if (!(setS0 instanceof Collection)) {
                    it6 = setS0.iterator();
                    while (it6.hasNext()) {
                        if (list2.contains((String) it6.next())) {
                            arrayList4.add(next2);
                            break;
                            break;
                        }
                    }
                } else {
                    it6 = setS0.iterator();
                    while (it6.hasNext()) {
                        if (list2.contains((String) it6.next())) {
                            arrayList4.add(next2);
                            break;
                            break;
                        }
                    }
                }
                it4 = it11;
            }
            listH0 = arrayList4;
        }
        iOrdinal = keVar2.ordinal();
        i11 = 20;
        if (iOrdinal != 0) {
            listH1 = wf.m.H0(listH0, new s3(new g5(str3, 1), 8));
        } else if (iOrdinal != 1) {
            listH1 = wf.m.H0(listH0, new b(18));
        } else if (iOrdinal != 3) {
            listH1 = wf.m.H0(listH0, new b(19));
        } else if (iOrdinal != 4) {
            listH1 = wf.m.H0(listH0, new b(21));
        } else {
            listH1 = wf.m.H0(listH0, new b(i11));
        }
        List listI1 = wf.m.I0(wf.m.g0(i10, listH1), 20);
        arrayList2 = new ArrayList(wf.n.T(listI1, 10));
        it3 = listI1.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((JSONObject) it3.next()).getString("id"));
        }
        if (arrayList2.isEmpty()) {
            return new je(listH1.size(), tVar);
        }
        za zaVar2 = za.f5422a;
        JSONArray jSONArray4 = new JSONArray(za.d(str4));
        arrayList3 = new ArrayList(wf.n.T(arrayList2, 10));
        size = arrayList2.size();
        i12 = 0;
        while (i12 < size) {
            Object obj4 = arrayList2.get(i12);
            i12++;
            arrayList3.add("project_id:" + ((String) obj4));
        }
        String string4 = jSONArray4.put(new JSONArray((Collection) arrayList3)).toString();
        kotlin.jvm.internal.m.e(string4, "toString(...)");
        Map mapP1 = wf.z.p0(new vf.g("query", ""), new vf.g("facets", string4), new vf.g("limit", "20"), new vf.g("index", "downloads"));
        paVar = paVar2;
        paVar.f4585a = str4;
        paVar.f4586b = null;
        paVar.f4587c = null;
        paVar.f4588d = null;
        paVar.f4589e = null;
        paVar.f4590f = listH1;
        paVar.C = arrayList2;
        paVar.D = i10;
        paVar.G = 2;
        waVar = this;
        objW = waVar.w("search", mapP1, paVar);
        aVar2 = aVar;
        if (objW != aVar2) {
            list3 = listH1;
            objH = objW;
            list4 = arrayList2;
            str5 = str4;
            i13 = i10;
            JSONArray jSONArray5 = new JSONObject((String) objH).getJSONArray("hits");
            kotlin.jvm.internal.m.e(jSONArray5, "getJSONArray(...)");
            b0 b0Var3 = (b0) waVar.f5182g.getValue();
            paVar.f4585a = null;
            paVar.f4586b = null;
            paVar.f4587c = null;
            paVar.f4588d = null;
            paVar.f4589e = null;
            paVar.f4590f = list3;
            paVar.C = list4;
            paVar.D = i13;
            paVar.G = 3;
            objH = waVar.h(jSONArray5, str5, b0Var3, true, paVar);
            if (objH != aVar2) {
                list5 = list4;
                list6 = list3;
                return new je(list6.size(), wf.m.H0((Iterable) objH, new s3(list5, 5)));
            }
        }
        return aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0102  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX WARN: Code duplicated, block: B:37:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0221  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object N(String str, String str2, int i4, ke keVar, xd xdVar, cg.c cVar) throws JSONException, be {
        qa qaVar;
        za zaVar;
        String query;
        ke keVar2;
        xd category;
        int i10;
        String mc2;
        b0 b0Var;
        ke keVar3;
        String str3;
        b0 b0Var2;
        ke keVar4;
        int i11;
        String str4;
        JSONObject jSONObject;
        boolean z2;
        JSONObject jSONObject2;
        if (cVar instanceof qa) {
            qaVar = (qa) cVar;
            int i12 = qaVar.G;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                qaVar.G = i12 - Integer.MIN_VALUE;
            } else {
                qaVar = new qa(this, cVar);
            }
        } else {
            qaVar = new qa(this, cVar);
        }
        Object objW = qaVar.E;
        Object obj = bg.a.f2840a;
        int i13 = qaVar.G;
        if (i13 == 0) {
            n5.y(objW);
            b0 b0Var3 = (b0) this.f5182g.getValue();
            zaVar = za.f5422a;
            qaVar.f4690a = str;
            query = str2;
            qaVar.f4691b = query;
            keVar2 = keVar;
            qaVar.f4692c = keVar2;
            category = xdVar;
            qaVar.f4693d = category;
            qaVar.f4694e = b0Var3;
            qaVar.f4695f = zaVar;
            i10 = i4;
            qaVar.D = i10;
            qaVar.G = 1;
            Object objW2 = w("tag/loader", wf.u.f35061a, qaVar);
            if (objW2 != obj) {
                mc2 = str;
                b0Var = b0Var3;
                objW = objW2;
            }
            return obj;
        }
        if (i13 == 1) {
            int i14 = qaVar.D;
            zaVar = qaVar.f4695f;
            b0 b0Var4 = qaVar.f4694e;
            xd xdVar2 = qaVar.f4693d;
            ke keVar5 = qaVar.f4692c;
            String str5 = qaVar.f4691b;
            mc2 = qaVar.f4690a;
            n5.y(objW);
            i10 = i14;
            b0Var = b0Var4;
            query = str5;
            category = xdVar2;
            keVar2 = keVar5;
        } else {
            if (i13 == 2) {
                i11 = qaVar.D;
                b0Var2 = qaVar.f4694e;
                keVar4 = qaVar.f4692c;
                str4 = qaVar.f4690a;
                n5.y(objW);
                jSONObject = new JSONObject((String) objW);
                JSONArray jSONArray = jSONObject.getJSONArray("hits");
                kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
                if (keVar4 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qaVar.f4690a = null;
                qaVar.f4691b = null;
                qaVar.f4692c = null;
                qaVar.f4693d = null;
                qaVar.f4694e = null;
                qaVar.f4695f = null;
                qaVar.C = jSONObject;
                qaVar.D = i11;
                qaVar.G = 3;
                objW = h(jSONArray, str4, b0Var2, z2, qaVar);
                if (objW != obj) {
                    jSONObject2 = jSONObject;
                }
                return obj;
            }
            if (i13 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject2 = qaVar.C;
            n5.y(objW);
        }
        return new je(jSONObject2.getInt("total_hits"), (List) objW);
        JSONArray jSONArray2 = new JSONArray((String) objW);
        zaVar.getClass();
        ArrayList arrayListJ = za.j(jSONArray2);
        ArrayList arrayList = new ArrayList(wf.n.T(arrayListJ, 10));
        int size = arrayListJ.size();
        int i15 = 0;
        while (i15 < size) {
            Object obj2 = arrayListJ.get(i15);
            i15++;
            arrayList.add(((JSONObject) obj2).getString(MediationMetaData.KEY_NAME));
        }
        Set setS0 = wf.m.S0(arrayList);
        za zaVar2 = za.f5422a;
        if (!setS0.containsAll(za.f5423b)) {
            throw new be("Modrinth platform metadata changed. Plugin browsing is temporarily unavailable.", null);
        }
        le leVar = le.f4259b;
        kotlin.jvm.internal.m.f(query, "query");
        if (keVar2 != null) {
            keVar3 = v6.a.r(leVar, query).contains(keVar2) ? keVar2 : null;
            if (keVar3 == null) {
                if (sg.k.s0(query)) {
                    keVar3 = ke.f4158b;
                } else {
                    keVar3 = ke.f4157a;
                }
            }
        } else if (sg.k.s0(query)) {
            keVar3 = ke.f4157a;
        } else {
            keVar3 = ke.f4158b;
        }
        int iOrdinal = keVar3.ordinal();
        if (iOrdinal == 0) {
            str3 = "relevance";
        } else if (iOrdinal == 1) {
            str3 = "follows";
        } else if (iOrdinal == 2) {
            str3 = "downloads";
        } else if (iOrdinal == 3) {
            str3 = "newest";
        } else {
            if (iOrdinal != 4) {
                throw new bb.m(false);
            }
            str3 = "updated";
        }
        vf.g gVar = new vf.g("query", query);
        kotlin.jvm.internal.m.f(mc2, "mc");
        kotlin.jvm.internal.m.f(category, "category");
        JSONArray jSONArray3 = new JSONArray(za.d(mc2));
        List list = category.f5288a;
        if (!list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(wf.n.T(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add("categories:" + ((String) it.next()));
            }
            jSONArray3.put(new JSONArray((Collection) arrayList2));
        }
        String string = jSONArray3.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        Map mapP0 = wf.z.p0(gVar, new vf.g("facets", string), new vf.g("limit", "20"), new vf.g("offset", String.valueOf(i10)), new vf.g("index", str3));
        qaVar.f4690a = mc2;
        qaVar.f4691b = null;
        qaVar.f4692c = keVar2;
        qaVar.f4693d = null;
        qaVar.f4694e = b0Var;
        qaVar.f4695f = null;
        qaVar.D = i10;
        qaVar.G = 2;
        objW = w("search", mapP0, qaVar);
        if (objW != obj) {
            b0Var2 = b0Var;
            keVar4 = keVar2;
            i11 = i10;
            str4 = mc2;
            jSONObject = new JSONObject((String) objW);
            JSONArray jSONArray4 = jSONObject.getJSONArray("hits");
            kotlin.jvm.internal.m.e(jSONArray4, "getJSONArray(...)");
            if (keVar4 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            qaVar.f4690a = null;
            qaVar.f4691b = null;
            qaVar.f4692c = null;
            qaVar.f4693d = null;
            qaVar.f4694e = null;
            qaVar.f4695f = null;
            qaVar.C = jSONObject;
            qaVar.D = i11;
            qaVar.G = 3;
            objW = h(jSONArray4, str4, b0Var2, z2, qaVar);
            if (objW != obj) {
                jSONObject2 = jSONObject;
                return new je(jSONObject2.getInt("total_hits"), (List) objW);
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O(String str, boolean z2, cg.c cVar) {
        ra raVar;
        String str2;
        if (cVar instanceof ra) {
            raVar = (ra) cVar;
            int i4 = raVar.f4761d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                raVar.f4761d = i4 - Integer.MIN_VALUE;
            } else {
                raVar = new ra(this, cVar);
            }
        } else {
            raVar = new ra(this, cVar);
        }
        Object objM = raVar.f4759b;
        bg.a aVar = bg.a.f2840a;
        int i10 = raVar.f4761d;
        if (i10 == 0) {
            n5.y(objM);
            raVar.f4758a = z2;
            raVar.f4761d = 1;
            objM = this.f5178c.f4173a.m(str, raVar);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = raVar.f4758a;
            n5.y(objM);
        }
        xe.g gVar = (xe.g) objM;
        if (gVar == null) {
            throw new be("Server no longer exists.", null);
        }
        String str3 = gVar.f35978z;
        if (gVar.f35958e != xe.k.f35995a || (str2 = gVar.f35973u) == null || sg.k.s0(str2) || !(str3 == null || str3.equals("READY") || (z2 && str3.equals("VERIFYING")))) {
            throw new be("Plugins require an installed Paper server with a known Minecraft version.", null);
        }
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0107, code lost:
    
        if (u(r4, "P1OZGk5p", r2, r6) == r7) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P(java.lang.String r15, boolean r16, kf.y r17, cg.c r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.wa.P(java.lang.String, boolean, kf.y, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object Q(String str, List list, int i4, boolean z2, cg.c cVar) {
        ua uaVar;
        int iIntValue;
        Object objO;
        xe.g gVar;
        int i10 = i4;
        boolean z8 = z2;
        if (cVar instanceof ua) {
            uaVar = (ua) cVar;
            int i11 = uaVar.C;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                uaVar.C = i11 - Integer.MIN_VALUE;
            } else {
                uaVar = new ua(this, cVar);
            }
        } else {
            uaVar = new ua(this, cVar);
        }
        Object obj = uaVar.f5005e;
        Object obj2 = bg.a.f2840a;
        int i12 = uaVar.C;
        vf.r rVar = vf.r.f34459a;
        if (i12 == 0) {
            n5.y(obj);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Integer num = ((he) it.next()).f3903f;
                if (num != null) {
                    arrayList.add(num);
                }
            }
            Integer num2 = (Integer) wf.m.v0(arrayList);
            if (num2 != null && (iIntValue = num2.intValue()) > i10) {
                uaVar.f5002b = i10;
                uaVar.f5004d = z8;
                uaVar.f5003c = iIntValue;
                uaVar.C = 1;
                objO = O(str, z8, uaVar);
                if (objO != obj2) {
                }
                return obj2;
            }
            return rVar;
        }
        if (i12 == 1) {
            int i13 = uaVar.f5003c;
            z8 = uaVar.f5004d;
            int i14 = uaVar.f5002b;
            n5.y(obj);
            iIntValue = i13;
            i10 = i14;
            objO = obj;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = uaVar.f5002b;
            gVar = uaVar.f5001a;
            n5.y(obj);
        }
        StringBuilder sb2 = new StringBuilder("Server runtime switched to Java ");
        yc ycVar = yc.f5358a;
        String str2 = gVar.f35973u;
        kotlin.jvm.internal.m.c(str2);
        sb2.append(yc.d(i10, str2));
        sb2.append(" for a plugin");
        Log.i("McHostPlugins", sb2.toString());
        return rVar;
        xe.g gVar2 = (xe.g) objO;
        yc ycVar2 = yc.f5358a;
        String str3 = gVar2.f35973u;
        kotlin.jvm.internal.m.c(str3);
        xe.g gVarA = xe.g.a(gVar2, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, new Integer(yc.d(i10, str3)), null, null, null, null, null, null, null, -268435457, 63);
        uaVar.f5001a = gVar2;
        uaVar.f5002b = i10;
        uaVar.f5004d = z8;
        uaVar.f5003c = iIntValue;
        uaVar.C = 2;
        if (this.f5178c.e(gVarA, uaVar) != obj2) {
            gVar = gVar2;
            StringBuilder sb3 = new StringBuilder("Server runtime switched to Java ");
            yc ycVar3 = yc.f5358a;
            String str4 = gVar.f35973u;
            kotlin.jvm.internal.m.c(str4);
            sb3.append(yc.d(i10, str4));
            sb3.append(" for a plugin");
            Log.i("McHostPlugins", sb3.toString());
            return rVar;
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object R(String str, cg.c cVar) {
        va vaVar;
        if (cVar instanceof va) {
            vaVar = (va) cVar;
            int i4 = vaVar.f5094d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                vaVar.f5094d = i4 - Integer.MIN_VALUE;
            } else {
                vaVar = new va(this, cVar);
            }
        } else {
            vaVar = new va(this, cVar);
        }
        Object objW = vaVar.f5092b;
        Object obj = bg.a.f2840a;
        int i10 = vaVar.f5094d;
        try {
            if (i10 == 0) {
                n5.y(objW);
                Map mapK0 = wf.a0.k0(new vf.g("loaders", new JSONArray((Collection) wf.m.N0(za.f5423b)).toString()));
                vaVar.f5091a = str;
                vaVar.f5094d = 1;
                objW = w("project/P1OZGk5p/version", mapK0, vaVar);
                if (objW == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = vaVar.f5091a;
                n5.y(objW);
            }
            JSONArray jSONArray = new JSONArray((String) objW);
            sg.i iVar = ik.f4006a;
            za zaVar = za.f5422a;
            ArrayList arrayListJ = za.j(jSONArray);
            ArrayList arrayList = new ArrayList();
            int size = arrayListJ.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayListJ.get(i11);
                i11++;
                za zaVar2 = za.f5422a;
                JSONArray jSONArray2 = ((JSONObject) obj2).getJSONArray("game_versions");
                kotlin.jvm.internal.m.e(jSONArray2, "getJSONArray(...)");
                wf.r.Y(za.k(jSONArray2), arrayList);
            }
            return Boolean.valueOf(ik.a(str, arrayList));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, File file, String str2, cg.c cVar) throws Throwable {
        k9 k9Var;
        if (cVar instanceof k9) {
            k9Var = (k9) cVar;
            int i4 = k9Var.f4134c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k9Var.f4134c = i4 - Integer.MIN_VALUE;
            } else {
                k9Var = new k9(this, cVar);
            }
        } else {
            k9Var = new k9(this, cVar);
        }
        Object objP = k9Var.f4132a;
        bg.a aVar = bg.a.f2840a;
        int i10 = k9Var.f4134c;
        if (i10 == 0) {
            n5.y(objP);
            bh.e eVar = ug.p0.f33590a;
            bh.d dVar = bh.d.f2868b;
            af.u1 u1Var = new af.u1(this, str, file, str2, (ag.c) null, 3);
            k9Var.f4134c = 1;
            objP = ug.e0.P(dVar, u1Var, k9Var);
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objP);
        }
        kotlin.jvm.internal.m.e(objP, "withContext(...)");
        return objP;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0180 A[LOOP:4: B:60:0x017e->B:61:0x0180, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x019a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object h(JSONArray jSONArray, String str, b0 b0Var, boolean z2, cg.c cVar) throws JSONException {
        l9 l9Var;
        String minecraft;
        boolean z8;
        Iterator it;
        char c10;
        boolean z10;
        String str2;
        wd wdVar;
        ArrayList arrayList;
        int size;
        int i4;
        ArrayList arrayList2;
        int size2;
        int i10;
        String str3;
        Object obj;
        Iterator it2;
        boolean z11;
        wa waVar = this;
        if (cVar instanceof l9) {
            l9Var = (l9) cVar;
            int i11 = l9Var.f4240e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                l9Var.f4240e = i11 - Integer.MIN_VALUE;
            } else {
                l9Var = new l9(waVar, cVar);
            }
        } else {
            l9Var = new l9(waVar, cVar);
        }
        l9 l9Var2 = l9Var;
        Object objM = l9Var2.f4238c;
        bg.a aVar = bg.a.f2840a;
        int i12 = l9Var2.f4240e;
        boolean z12 = true;
        if (i12 == 0) {
            n5.y(objM);
            minecraft = str;
            af.u1 u1Var = new af.u1(jSONArray, waVar, minecraft, b0Var, (ag.c) null, 4);
            l9Var2.f4236a = minecraft;
            z8 = z2;
            l9Var2.f4237b = z8;
            l9Var2.f4240e = 1;
            objM = ug.e0.m(u1Var, l9Var2);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z8 = l9Var2.f4237b;
            minecraft = l9Var2.f4236a;
            n5.y(objM);
        }
        List list = (List) objM;
        char c11 = '\n';
        ArrayList arrayList3 = new ArrayList(wf.n.T(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            vf.l lVar = (vf.l) it3.next();
            JSONObject jSONObject = (JSONObject) lVar.f34455a;
            boolean zBooleanValue = ((Boolean) lVar.f34456b).booleanValue();
            ne neVar = (ne) lVar.f34457c;
            vf.k kVar = waVar.f5183h;
            boolean z13 = (neVar == null || ((gi) kVar.getValue()).b(neVar.f4434a, neVar.f4435b, neVar.f4442i, minecraft) != z12) ? false : z12;
            if (z13 || zBooleanValue) {
                it = it3;
                c10 = c11;
                z10 = z8;
                str2 = null;
            } else {
                gi giVar = (gi) kVar.getValue();
                String string = jSONObject.getString("project_id");
                kotlin.jvm.internal.m.e(string, "getString(...)");
                giVar.getClass();
                ei eiVar = gi.f3821b;
                kotlin.jvm.internal.m.f(minecraft, "minecraft");
                xf.g gVar = giVar.f3824a;
                ArrayList arrayList4 = new ArrayList();
                Object it4 = gVar.iterator();
                while (((c4.c) it4).hasNext()) {
                    Object next = ((xf.c) it4).next();
                    fi fiVar = (fi) next;
                    if (fiVar.f3724g) {
                        it2 = it3;
                        if (fiVar.f3725h.equals("arm64-v8a")) {
                            z11 = z8;
                            if (wf.l.W(new Long[]{4096L, 16384L}).contains(Long.valueOf(fiVar.f3726i)) && fiVar.j > 0) {
                                arrayList4.add(next);
                            }
                        }
                        it3 = it2;
                        z8 = z11;
                    } else {
                        it2 = it3;
                    }
                    z11 = z8;
                    it3 = it2;
                    z8 = z11;
                }
                it = it3;
                z10 = z8;
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj2 = arrayList4.get(i13);
                    i13++;
                    if (((fi) obj2).f3718a.equals(string)) {
                        arrayList5.add(obj2);
                    }
                }
                if (arrayList5.isEmpty()) {
                    c10 = '\n';
                    arrayList = new ArrayList(wf.n.T(arrayList5, 10));
                    size = arrayList5.size();
                    i4 = 0;
                    while (i4 < size) {
                        Object obj3 = arrayList5.get(i4);
                        i4++;
                        arrayList.add(((fi) obj3).f3721d);
                    }
                    arrayList2 = new ArrayList();
                    size2 = arrayList.size();
                    i10 = 0;
                    while (i10 < size2) {
                        obj = arrayList.get(i10);
                        i10++;
                        if (ei.a((String) obj, minecraft) < 0) {
                            arrayList2.add(obj);
                        }
                    }
                    str3 = (String) wf.m.x0(arrayList2, new j6(new androidx.room.i0(2, eiVar, ei.class, "compareMinecraft", "compareMinecraft$app_release(Ljava/lang/String;Ljava/lang/String;)I", 0, 4), 3));
                } else {
                    int size4 = arrayList5.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 < size4) {
                            Object obj4 = arrayList5.get(i14);
                            i14++;
                            if (((fi) obj4).f3721d.equals(minecraft)) {
                                str3 = null;
                                c10 = '\n';
                            }
                        } else {
                            c10 = '\n';
                            arrayList = new ArrayList(wf.n.T(arrayList5, 10));
                            size = arrayList5.size();
                            i4 = 0;
                            while (i4 < size) {
                                Object obj5 = arrayList5.get(i4);
                                i4++;
                                arrayList.add(((fi) obj5).f3721d);
                            }
                            arrayList2 = new ArrayList();
                            size2 = arrayList.size();
                            i10 = 0;
                            while (i10 < size2) {
                                obj = arrayList.get(i10);
                                i10++;
                                if (ei.a((String) obj, minecraft) < 0) {
                                    arrayList2.add(obj);
                                }
                            }
                            str3 = (String) wf.m.x0(arrayList2, new j6(new androidx.room.i0(2, eiVar, ei.class, "compareMinecraft", "compareMinecraft$app_release(Ljava/lang/String;Ljava/lang/String;)I", 0, 4), 3));
                        }
                    }
                }
                str2 = str3;
            }
            String string2 = jSONObject.getString("project_id");
            String strI = a4.a.i(string2, "getString(...)", jSONObject, "slug", "getString(...)");
            String string3 = jSONObject.getString("title");
            String strI2 = a4.a.i(string3, "getString(...)", jSONObject, "description", "getString(...)");
            String string4 = jSONObject.getString("author");
            kotlin.jvm.internal.m.e(string4, "getString(...)");
            String strOptString = jSONObject.optString("icon_url");
            kotlin.jvm.internal.m.c(strOptString);
            String str4 = sg.r.Y(strOptString, "https://cdn.modrinth.com/", false) ? strOptString : null;
            long j = jSONObject.getLong("downloads");
            String strOptString2 = jSONObject.optString("client_side", "unknown");
            kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
            if (z13) {
                wdVar = wd.f5198a;
            } else if (zBooleanValue) {
                wdVar = wd.f5199b;
            } else {
                wdVar = str2 != null ? wd.f5200c : wd.f5201d;
            }
            arrayList3.add(new ge(string2, strI, string3, strI2, string4, str4, j, strOptString2, wdVar, str2));
            it3 = it;
            z8 = z10;
            z12 = true;
            c11 = c10;
            waVar = this;
        }
        return z8 ? arrayList3 : wf.m.H0(arrayList3, new s3(new s3(new b(14), 3), 4));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, long j, cg.c cVar) {
        n9 n9Var;
        if (cVar instanceof n9) {
            n9Var = (n9) cVar;
            int i4 = n9Var.f4414c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n9Var.f4414c = i4 - Integer.MIN_VALUE;
            } else {
                n9Var = new n9(this, cVar);
            }
        } else {
            n9Var = new n9(this, cVar);
        }
        Object objR = n9Var.f4412a;
        bg.a aVar = bg.a.f2840a;
        int i10 = n9Var.f4414c;
        if (i10 == 0) {
            n5.y(objR);
            Mutex mutex = (Mutex) this.f5189o.get(str);
            if (mutex == null) {
                return Boolean.TRUE;
            }
            af.t3 t3Var = new af.t3(mutex, (ag.c) null, 3);
            n9Var.f4414c = 1;
            objR = ug.e0.R(j, t3Var, n9Var);
            if (objR == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objR);
        }
        Boolean bool = (Boolean) objR;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008a, code lost:
    
        if (r10 == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r9, cg.c r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof cf.o9
            if (r0 == 0) goto L13
            r0 = r10
            cf.o9 r0 = (cf.o9) r0
            int r1 = r0.f4500d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4500d = r1
            goto L18
        L13:
            cf.o9 r0 = new cf.o9
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f4498b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f4500d
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 == r6) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            cf.n5.y(r10)
            goto L8d
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.String r9 = r0.f4497a
            cf.n5.y(r10)
            goto L7a
        L3c:
            java.lang.String r9 = r0.f4497a
            cf.n5.y(r10)
            goto L56
        L42:
            cf.n5.y(r10)
            cf.q r10 = cf.q.f4643a
            r0.f4497a = r9
            r0.f4500d = r6
            cf.kj r10 = r8.f5178c
            we.m r10 = r10.f4173a
            java.lang.Object r10 = r10.m(r9, r0)
            if (r10 != r1) goto L56
            goto L8c
        L56:
            xe.g r10 = (xe.g) r10
            if (r10 != 0) goto L5d
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L5d:
            xe.k r2 = r10.f35958e
            xe.k r7 = xe.k.f35995a
            if (r2 == r7) goto L66
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L66:
            r0.f4497a = r9
            r0.f4500d = r4
            bh.e r2 = ug.p0.f33590a
            bh.d r2 = bh.d.f2868b
            af.s r4 = new af.s
            r4.<init>(r8, r10, r5, r3)
            java.lang.Object r10 = ug.e0.P(r2, r4, r0)
            if (r10 != r1) goto L7a
            goto L8c
        L7a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L96
            r0.f4497a = r5
            r0.f4500d = r3
            java.lang.Object r10 = r8.l(r9, r0)
            if (r10 != r1) goto L8d
        L8c:
            return r1
        L8d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 != 0) goto L96
            goto L97
        L96:
            r6 = 0
        L97:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.wa.k(java.lang.String, cg.c):java.lang.Object");
    }

    public final Object l(String str, cg.c cVar) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new p9(this, str, null, 0), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x00cb, please report this as an issue */
    public final Object m(String str, String str2, boolean z2, kg.c cVar, boolean z8, String str3, cg.c cVar2) throws Exception {
        q9 q9Var;
        String str4;
        boolean z10;
        String str5;
        Exception exc;
        boolean z11;
        String str6;
        String str7;
        Exception exc2;
        Object objI;
        String str8;
        String str9;
        xe.g gVar;
        String str10 = str;
        if (cVar2 instanceof q9) {
            q9Var = (q9) cVar2;
            int i4 = q9Var.E;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                q9Var.E = i4 - Integer.MIN_VALUE;
            } else {
                q9Var = new q9(this, cVar2);
            }
        } else {
            q9Var = new q9(this, cVar2);
        }
        q9 q9Var2 = q9Var;
        Object objO = q9Var2.C;
        Object obj = bg.a.f2840a;
        int i10 = q9Var2.E;
        Object obj2 = vf.r.f34459a;
        try {
            try {
                if (i10 == 0) {
                    n5.y(objO);
                    try {
                        q9Var2.f4684a = str10;
                        q9Var2.f4685b = str2;
                        q9Var2.f4686c = str3;
                        q9Var2.f4688e = z2;
                        q9Var2.f4689f = z8;
                        q9Var2.E = 1;
                        Object objY = y(str10, new t9(this, str10, z2, z8, cVar, str2, str3, null), q9Var2);
                        if (objY != obj) {
                            objY = obj2;
                        }
                        return objY == obj ? obj : obj2;
                    } catch (Exception e10) {
                        str4 = str2;
                        z10 = z2;
                        str5 = str3;
                        exc = e10;
                        z11 = z8;
                        q9Var2.f4684a = null;
                        q9Var2.f4685b = str4;
                        q9Var2.f4686c = str5;
                        q9Var2.f4687d = exc;
                        q9Var2.f4688e = z10;
                        q9Var2.f4689f = z11;
                        q9Var2.E = 2;
                        objO = O(str10, z11, q9Var2);
                        if (objO != obj) {
                            str6 = str5;
                            str7 = str4;
                            exc2 = exc;
                            objI = (xe.g) objO;
                            str8 = str6;
                            str9 = str7;
                            gVar = (xe.g) (objI instanceof vf.h ? null : objI);
                            if (gVar == null) {
                                throw exc2;
                            }
                            ze.i iVar = ze.i.f37320a;
                            String str11 = exc2.getClass().getSimpleName() + ": " + exc2.getMessage();
                            ze.m mVar = ze.m.f37368a;
                            ze.i.a(gVar, "INSTALL", "INSTALL_FAILED", str11, null, 0, ze.m.b(exc2), 0, str9, str8, null, 1200);
                            throw exc2;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        exc2 = q9Var2.f4687d;
                        str6 = q9Var2.f4686c;
                        str7 = q9Var2.f4685b;
                        try {
                            n5.y(objO);
                            objI = (xe.g) objO;
                        } catch (Throwable th2) {
                            th = th2;
                            objI = n5.i(th);
                        }
                        str8 = str6;
                        str9 = str7;
                        gVar = (xe.g) (objI instanceof vf.h ? null : objI);
                        if (gVar == null) {
                            throw exc2;
                        }
                        ze.i iVar2 = ze.i.f37320a;
                        String str12 = exc2.getClass().getSimpleName() + ": " + exc2.getMessage();
                        ze.m mVar2 = ze.m.f37368a;
                        ze.i.a(gVar, "INSTALL", "INSTALL_FAILED", str12, null, 0, ze.m.b(exc2), 0, str9, str8, null, 1200);
                        throw exc2;
                    }
                    boolean z12 = q9Var2.f4689f;
                    z10 = q9Var2.f4688e;
                    str5 = q9Var2.f4686c;
                    str4 = q9Var2.f4685b;
                    String str13 = q9Var2.f4684a;
                    try {
                        n5.y(objO);
                        return obj2;
                    } catch (Exception e11) {
                        exc = e11;
                        z11 = z12;
                        str10 = str13;
                    }
                }
                q9Var2.f4684a = null;
                q9Var2.f4685b = str4;
                q9Var2.f4686c = str5;
                q9Var2.f4687d = exc;
                q9Var2.f4688e = z10;
                q9Var2.f4689f = z11;
                q9Var2.E = 2;
                objO = O(str10, z11, q9Var2);
                if (objO != obj) {
                    str6 = str5;
                    str7 = str4;
                    exc2 = exc;
                    objI = (xe.g) objO;
                    str8 = str6;
                    str9 = str7;
                    gVar = (xe.g) (objI instanceof vf.h ? null : objI);
                    if (gVar == null) {
                        throw exc2;
                    }
                    ze.i iVar3 = ze.i.f37320a;
                    String str14 = exc2.getClass().getSimpleName() + ": " + exc2.getMessage();
                    ze.m mVar3 = ze.m.f37368a;
                    ze.i.a(gVar, "INSTALL", "INSTALL_FAILED", str14, null, 0, ze.m.b(exc2), 0, str9, str8, null, 1200);
                    throw exc2;
                }
            } catch (Throwable th3) {
                th = th3;
                str6 = str5;
                str7 = str4;
                exc2 = exc;
                objI = n5.i(th);
            }
        } catch (CancellationException e12) {
            throw e12;
        }
    }

    public final Object n(String str, we.b bVar, af.k2 k2Var) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new af.k2(bVar, str, this, (ag.c) null, 13), k2Var);
    }

    public final File o(String str) {
        if (kotlin.jvm.internal.m.a(UUID.fromString(str).toString(), str)) {
            return new File(this.f5179d.getFilesDir(), l.c.h("server-checkpoints/", str));
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final ne p(String project, String mc2, JSONArray jSONArray) {
        Object objI;
        Object objI2;
        Object obj;
        Object objI3;
        za zaVar = za.f5422a;
        kotlin.jvm.internal.m.f(mc2, "mc");
        ArrayList arrayListJ = za.j(jSONArray);
        ArrayList arrayList = new ArrayList();
        int size = arrayListJ.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayListJ.get(i10);
            i10++;
            if (za.a(mc2, (JSONObject) obj2)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = wf.m.H0(arrayList, new s3(new b(17), 6)).iterator();
        Object next = null;
        be e10 = null;
        while (it.hasNext()) {
            try {
                ne neVarN = za.n(mc2, (JSONObject) it.next());
                if (!neVarN.f4434a.equals(project)) {
                    throw new be("Unexpected plugin project.", null);
                }
                b0 b0Var = (b0) this.f5182g.getValue();
                b0Var.getClass();
                kotlin.jvm.internal.m.f(project, "project");
                za zaVar2 = za.f5422a;
                JSONArray jSONArrayOptJSONArray = b0Var.f3266a.optJSONArray("pluginRejections");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                ArrayList arrayListJ2 = za.j(jSONArrayOptJSONArray);
                if (!arrayListJ2.isEmpty()) {
                    int size2 = arrayListJ2.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj3 = arrayListJ2.get(i11);
                        i11++;
                        JSONObject jSONObject = (JSONObject) obj3;
                        if (kotlin.jvm.internal.m.a(jSONObject.optString("project"), project) && kotlin.jvm.internal.m.a(jSONObject.optString("version"), neVarN.f4435b) && sg.r.R(jSONObject.optString("hash"), neVarN.f4442i) && kotlin.jvm.internal.m.a(jSONObject.optString("minecraft"), mc2) && wf.l.W(new String[]{"JAVA_VERSION_REQUIRED", "PAPER_API_VERSION_REQUIRED", "INVALID_PLUGIN_DESCRIPTOR"}).contains(jSONObject.optString("reasonCode"))) {
                            za zaVar3 = za.f5422a;
                            ArrayList arrayListJ3 = za.j(jSONArray);
                            ArrayList arrayList2 = new ArrayList();
                            int size3 = arrayListJ3.size();
                            int i12 = 0;
                            while (i12 < size3) {
                                Object obj4 = arrayListJ3.get(i12);
                                i12++;
                                za zaVar4 = za.f5422a;
                                if (za.a(mc2, (JSONObject) obj4)) {
                                    arrayList2.add(obj4);
                                }
                            }
                            List<JSONObject> listH0 = wf.m.H0(arrayList2, new b(1));
                            ArrayList arrayList3 = new ArrayList();
                            for (JSONObject jSONObject2 : listH0) {
                                try {
                                    za zaVar5 = za.f5422a;
                                    objI3 = za.n(mc2, jSONObject2);
                                } catch (Throwable th2) {
                                    objI3 = n5.i(th2);
                                }
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                ne neVar = (ne) objI3;
                                if (neVar != null) {
                                    arrayList3.add(neVar);
                                }
                            }
                            int size4 = arrayList3.size();
                            int i13 = 0;
                            while (true) {
                                if (i13 >= size4) {
                                    obj = null;
                                    break;
                                }
                                obj = arrayList3.get(i13);
                                int i14 = i13 + 1;
                                ne neVar2 = (ne) obj;
                                if (neVar2.f4434a.equals(project) && Instant.parse(neVar2.f4437d).isBefore(Instant.parse(neVarN.f4437d)) && b0Var.a("plugin", project, neVar2.f4435b, neVar2.f4442i, mc2)) {
                                    break;
                                }
                                i13 = i14;
                            }
                            ne neVar3 = (ne) obj;
                            if (neVar3 == null) {
                                break;
                            }
                            neVarN = neVar3;
                            break;
                        }
                    }
                }
                try {
                    objI = (gi) this.f5183h.getValue();
                } catch (Throwable th3) {
                    objI = n5.i(th3);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                gi giVar = (gi) objI;
                if (giVar == null || giVar.b(neVarN.f4434a, neVarN.f4435b, neVarN.f4442i, mc2)) {
                    return neVarN;
                }
                xf.g gVar = giVar.f3824a;
                ArrayList arrayList4 = new ArrayList();
                Object it2 = gVar.iterator();
                while (((c4.c) it2).hasNext()) {
                    Object next2 = ((xf.c) it2).next();
                    fi fiVar = (fi) next2;
                    if (fiVar.f3718a.equals(project) && fiVar.f3721d.equals(mc2)) {
                        arrayList4.add(next2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(wf.n.T(arrayList4, 10));
                int size5 = arrayList4.size();
                int i15 = 0;
                while (i15 < size5) {
                    Object obj5 = arrayList4.get(i15);
                    i15++;
                    arrayList5.add(((fi) obj5).f3719b);
                }
                Set setS0 = wf.m.S0(arrayList5);
                if (setS0.isEmpty()) {
                    return neVarN;
                }
                za zaVar6 = za.f5422a;
                ArrayList arrayListJ4 = za.j(jSONArray);
                ArrayList arrayList6 = new ArrayList();
                int size6 = arrayListJ4.size();
                int i16 = 0;
                while (i16 < size6) {
                    Object obj6 = arrayListJ4.get(i16);
                    i16++;
                    JSONObject jSONObject3 = (JSONObject) obj6;
                    if (setS0.contains(jSONObject3.optString("id"))) {
                        za zaVar7 = za.f5422a;
                        if (za.a(mc2, jSONObject3)) {
                            arrayList6.add(obj6);
                        }
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                int size7 = arrayList6.size();
                int i17 = 0;
                while (i17 < size7) {
                    int i18 = i17 + 1;
                    JSONObject jSONObject4 = (JSONObject) arrayList6.get(i17);
                    try {
                        za zaVar8 = za.f5422a;
                        objI2 = za.n(mc2, jSONObject4);
                    } catch (Throwable th4) {
                        objI2 = n5.i(th4);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    ne neVar4 = (ne) objI2;
                    if (neVar4 != null) {
                        arrayList7.add(neVar4);
                    }
                    i17 = i18;
                }
                ArrayList arrayList8 = new ArrayList();
                int size8 = arrayList7.size();
                while (i4 < size8) {
                    Object obj7 = arrayList7.get(i4);
                    i4++;
                    ne neVar5 = (ne) obj7;
                    if (neVar5.f4434a.equals(project) && giVar.b(neVar5.f4434a, neVar5.f4435b, neVar5.f4442i, mc2)) {
                        arrayList8.add(obj7);
                    }
                }
                Iterator it3 = arrayList8.iterator();
                if (it3.hasNext()) {
                    next = it3.next();
                    if (it3.hasNext()) {
                        Instant instant = Instant.parse(((ne) next).f4437d);
                        do {
                            Object next3 = it3.next();
                            Instant instant2 = Instant.parse(((ne) next3).f4437d);
                            if (instant.compareTo(instant2) < 0) {
                                next = next3;
                                instant = instant2;
                            }
                        } while (it3.hasNext());
                    }
                }
                ne neVar6 = (ne) next;
                return neVar6 == null ? neVarN : neVar6;
            } catch (vd e11) {
                e10 = e11;
            }
        }
        ArrayList arrayListJ5 = za.j(jSONArray);
        ArrayList arrayList9 = new ArrayList();
        int size9 = arrayListJ5.size();
        int i19 = 0;
        while (i19 < size9) {
            Object obj8 = arrayListJ5.get(i19);
            i19++;
            JSONObject jSONObject5 = (JSONObject) obj8;
            JSONArray jSONArray2 = jSONObject5.getJSONArray("game_versions");
            kotlin.jvm.internal.m.e(jSONArray2, "getJSONArray(...)");
            if (za.k(jSONArray2).contains(mc2)) {
                JSONArray jSONArray3 = jSONObject5.getJSONArray("loaders");
                kotlin.jvm.internal.m.e(jSONArray3, "getJSONArray(...)");
                ArrayList arrayListK = za.k(jSONArray3);
                if (!arrayListK.isEmpty()) {
                    int size10 = arrayListK.size();
                    int i20 = 0;
                    while (i20 < size10) {
                        Object obj9 = arrayListK.get(i20);
                        i20++;
                        if (za.f5423b.contains((String) obj9)) {
                            if (!wf.l.W(new String[]{"alpha", "beta"}).contains(jSONObject5.optString("version_type")) || !wf.l.W(new String[]{"listed", "unlisted"}).contains(jSONObject5.optString("status", "listed"))) {
                                break;
                            }
                            arrayList9.add(obj8);
                            break;
                        }
                    }
                }
            }
        }
        if (e10 == null) {
            StringBuilder sb2 = new StringBuilder("No stable Paper-compatible release for Minecraft ");
            sb2.append(mc2);
            sb2.append('.');
            sb2.append(!arrayList9.isEmpty() ? " Only alpha/beta releases are published for this server version." : "");
            e10 = new be(sb2.toString(), null);
        }
        throw e10;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0315  */
    /* JADX WARN: Code duplicated, block: B:109:0x031a  */
    /* JADX WARN: Code duplicated, block: B:110:0x031d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0325  */
    /* JADX WARN: Code duplicated, block: B:114:0x0329  */
    /* JADX WARN: Code duplicated, block: B:121:0x033c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0341  */
    /* JADX WARN: Code duplicated, block: B:126:0x0346  */
    /* JADX WARN: Code duplicated, block: B:129:0x0350  */
    /* JADX WARN: Code duplicated, block: B:133:0x035c  */
    /* JADX WARN: Code duplicated, block: B:135:0x036b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0376  */
    /* JADX WARN: Code duplicated, block: B:148:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:34:0x0108  */
    /* JADX WARN: Code duplicated, block: B:40:0x0120  */
    /* JADX WARN: Code duplicated, block: B:41:0x0128  */
    /* JADX WARN: Code duplicated, block: B:43:0x012b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0140  */
    /* JADX WARN: Code duplicated, block: B:47:0x014f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0185 A[Catch: be -> 0x00a7, TRY_ENTER, TryCatch #1 {be -> 0x00a7, blocks: (B:17:0x00a2, B:56:0x01b0, B:52:0x0185, B:53:0x0191), top: B:145:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0191 A[Catch: be -> 0x00a7, TryCatch #1 {be -> 0x00a7, blocks: (B:17:0x00a2, B:56:0x01b0, B:52:0x0185, B:53:0x0191), top: B:145:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b0 A[Catch: be -> 0x00a7, PHI: r1 r3 r4 r5 r6 r9
      0x01b0: PHI (r1v52 java.lang.Object) = (r1v46 java.lang.Object), (r1v1 java.lang.Object) binds: [B:54:0x01ac, B:17:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r3v31 org.json.JSONObject) = (r3v39 org.json.JSONObject), (r3v40 org.json.JSONObject) binds: [B:54:0x01ac, B:17:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r4v25 we.b) = (r4v35 we.b), (r4v36 we.b) binds: [B:54:0x01ac, B:17:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r5v25 xe.g) = (r5v33 xe.g), (r5v34 xe.g) binds: [B:54:0x01ac, B:17:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r6v23 cf.ge) = (r6v32 cf.ge), (r6v33 cf.ge) binds: [B:54:0x01ac, B:17:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r9v24 java.lang.String) = (r9v19 java.lang.String), (r9v25 java.lang.String) binds: [B:54:0x01ac, B:17:0x00a2] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {be -> 0x00a7, blocks: (B:17:0x00a2, B:56:0x01b0, B:52:0x0185, B:53:0x0191), top: B:145:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0201  */
    /* JADX WARN: Code duplicated, block: B:67:0x020f  */
    /* JADX WARN: Code duplicated, block: B:71:0x023f  */
    /* JADX WARN: Code duplicated, block: B:75:0x027b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0292  */
    /* JADX WARN: Code duplicated, block: B:79:0x0299  */
    /* JADX WARN: Code duplicated, block: B:81:0x029c  */
    /* JADX WARN: Code duplicated, block: B:84:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:97:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:99:0x0302  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0170, code lost:
    
        if (r1 == r8) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x022f, code lost:
    
        if (r1 == r8) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x01c1: MOVE (r0 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:450), block:B:60:0x01bc */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [cf.ge] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2, types: [we.b] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [cf.ge] */
    /* JADX WARN: Type inference failed for: r15v0, types: [cf.ge] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2, types: [xe.g] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [cf.ge] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, we.b] */
    /* JADX WARN: Type inference failed for: r20v0, types: [cf.ge] */
    /* JADX WARN: Type inference failed for: r2v0, types: [cf.wa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [we.b] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [cf.wa] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, xe.g] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [xe.g] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.String r34, cf.ge r35, cg.c r36) {
        /*
            Method dump skipped, instruction units count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.wa.q(java.lang.String, cf.ge, cg.c):java.lang.Object");
    }

    public final File r(xe.g c10) {
        kotlin.jvm.internal.m.f(c10, "c");
        za zaVar = za.f5422a;
        String str = c10.f35954a;
        za.i(str);
        Context context = this.f5179d;
        File file = new File(context.getExternalFilesDir(null), "servers");
        this.f5176a.getClass();
        return androidx.room.p0.o(file, p4.w(context, c10), str, true);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1 A[PHI: r1 r2 r5 r8
      0x00f1: PHI (r1v6 xe.g) = (r1v4 xe.g), (r1v7 xe.g) binds: [B:40:0x00ed, B:17:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r2v16 java.lang.Object) = (r2v15 java.lang.Object), (r2v1 java.lang.Object) binds: [B:40:0x00ed, B:17:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r5v9 java.lang.String) = (r5v7 java.lang.String), (r5v10 java.lang.String) binds: [B:40:0x00ed, B:17:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r8v5 long) = (r8v3 long), (r8v6 long) binds: [B:40:0x00ed, B:17:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115 A[PHI: r1 r2 r5 r8
      0x0115: PHI (r1v8 xe.g) = (r1v6 xe.g), (r1v10 xe.g) binds: [B:46:0x0111, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r2v22 java.lang.Object) = (r2v21 java.lang.Object), (r2v1 java.lang.Object) binds: [B:46:0x0111, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r5v11 java.lang.String) = (r5v9 java.lang.String), (r5v13 java.lang.String) binds: [B:46:0x0111, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r8v7 long) = (r8v5 long), (r8v8 long) binds: [B:46:0x0111, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x013b  */
    /* JADX WARN: Code duplicated, block: B:54:0x014f  */
    /* JADX WARN: Code duplicated, block: B:60:0x016d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0172  */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    /* JADX WARN: Code duplicated, block: B:68:0x0196  */
    /* JADX WARN: Code duplicated, block: B:70:0x019b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bc, code lost:
    
        if (ug.e0.P(r2, r8, r3) == r4) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.String r21, long r22, cg.c r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.wa.t(java.lang.String, long, cg.c):java.lang.Object");
    }

    public final Object u(String str, String str2, kg.c cVar, cg.c cVar2) throws Exception {
        Object objM = m(str, str2, false, cVar, false, null, cVar2);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }

    public final Object v(String str, cg.c cVar) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new aa(this, str, null), cVar);
    }

    public final Object w(String str, Map map, cg.c cVar) {
        HttpUrl.f28952k.getClass();
        HttpUrl.Builder builderF = HttpUrl.Companion.c("https://api.modrinth.com/v2/" + str).f();
        for (Map.Entry entry : map.entrySet()) {
            builderF.a((String) entry.getKey(), (String) entry.getValue());
        }
        String str2 = builderF.b().f28962i;
        ba baVar = new ba(this, null, 0);
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new ha(null, this, str2, baVar), cVar);
    }

    public final Object y(String str, kg.c cVar, ag.c cVar2) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new af.k2(this, str, cVar, (ag.c) null), cVar2);
    }

    public final String z(String serverId, String pluginName) {
        ServerProcess serverProcessB;
        df.l4 l4Var;
        xg.s0 s0Var;
        df.b1 b1Var;
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(pluginName, "pluginName");
        if (pluginName.equalsIgnoreCase("voicechat") && (serverProcessB = rk.b()) != null && kotlin.jvm.internal.m.a(serverProcessB.f18728a.f35954a, serverId) && serverProcessB.W.f36175a.getValue() == xe.i.f35982c && (l4Var = this.f5181f) != null && (s0Var = l4Var.B) != null && (b1Var = (df.b1) s0Var.f36175a.getValue()) != null) {
            if (!kotlin.jvm.internal.m.a(b1Var.f19765a, serverId)) {
                b1Var = null;
            }
            if (b1Var != null) {
                int iOrdinal = b1Var.f19766b.ordinal();
                if (iOrdinal == 0) {
                    return "Internet voice relay unavailable";
                }
                if (iOrdinal == 1) {
                    return "Preparing voice relay";
                }
                if (iOrdinal == 2) {
                    return "Voice relay prepared";
                }
                if (iOrdinal == 3) {
                    return "UDP relay connected · Client mod required";
                }
                if (iOrdinal == 4) {
                    return "Voice relay interrupted · Reconnecting";
                }
                if (iOrdinal == 5) {
                    return "Voice relay expired · Restart server";
                }
                throw new bb.m(false);
            }
        }
        return null;
    }
}
