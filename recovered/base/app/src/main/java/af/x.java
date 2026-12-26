package af;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.AtomicFile;
import cf.n5;
import cf.p4;
import cf.rc;
import cf.th;
import com.mcdroid.data.db.AppDatabase;
import com.mcdroid.data.db.AppDatabase_Impl;
import java.io.File;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p4 f910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y2 f911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b5.l f912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final oc.b f914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final xg.h1 f915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xg.s0 f916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xg.h1 f917i;
    public final dh.b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dh.b f918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ug.b2 f919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f920m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f921n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f922o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ConcurrentHashMap f923p;

    public x(Context context, AppDatabase db2, p4 files) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(db2, "db");
        kotlin.jvm.internal.m.f(files, "files");
        this.f909a = context;
        this.f910b = files;
        y2 y2VarD = db2.d();
        this.f911c = y2VarD;
        this.f912d = rc.i((AppDatabase_Impl) y2VarD.f943a, new String[]{"map_sources"}, new l(10));
        this.f913e = context.getSharedPreferences("live_map_private", 0);
        this.f914f = new oc.b(2);
        xg.h1 h1VarC = xg.k.c(wf.u.f35061a);
        this.f915g = h1VarC;
        this.f916h = new xg.s0(h1VarC);
        this.f917i = xg.k.c(0L);
        this.j = new dh.b();
        this.f918k = new dh.b();
        this.f921n = ConcurrentHashMap.newKeySet();
        File file = new File(context.getFilesDir(), "live-map");
        file.mkdirs();
        this.f922o = file;
        this.f923p = new ConcurrentHashMap();
    }

    public static final String a(x xVar, String str) {
        SharedPreferences sharedPreferences = xVar.f913e;
        String string = sharedPreferences.getString("bridge:" + str, null);
        if (string != null) {
            return string;
        }
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        String strN = wf.l.N(bArr, "", new l(0), 30);
        if (sharedPreferences.edit().putString("bridge:" + str, strN).commit()) {
            return strN;
        }
        throw new IllegalStateException("Check failed.");
    }

    public static void b(File file, byte[] bArr) throws Exception {
        File parentFile = file.getParentFile();
        kotlin.jvm.internal.m.c(parentFile);
        parentFile.mkdirs();
        AtomicFile atomicFile = new AtomicFile(file);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            fileOutputStreamStartWrite.write(bArr);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e10) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        if (cf.th.J(r0, (com.mcdroid.data.db.AppDatabase_Impl) r5.f943a, new af.p2(r11, r8), false, true) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r11, cg.c r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.x.c(java.lang.String, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ab, code lost:
    
        if (r2 == r4) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(xe.g r23, cg.c r24) throws java.lang.Throwable {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            boolean r3 = r2 instanceof af.p
            if (r3 == 0) goto L19
            r3 = r2
            af.p r3 = (af.p) r3
            int r4 = r3.f741d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f741d = r4
            goto L1e
        L19:
            af.p r3 = new af.p
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.f739b
            bg.a r4 = bg.a.f2840a
            int r5 = r3.f741d
            r6 = 0
            r7 = 3
            r8 = 2
            af.y2 r9 = r0.f911c
            r10 = 1
            if (r5 == 0) goto L4b
            if (r5 == r10) goto L45
            if (r5 == r8) goto L3f
            if (r5 != r7) goto L37
            cf.n5.y(r2)
            goto Lae
        L37:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3f:
            xe.g r1 = r3.f738a
            cf.n5.y(r2)
            goto L96
        L45:
            xe.g r1 = r3.f738a
            cf.n5.y(r2)
            goto L65
        L4b:
            cf.n5.y(r2)
            java.lang.String r2 = r1.f35954a
            r3.f738a = r1
            r3.f741d = r10
            java.lang.Object r5 = r9.f943a
            com.mcdroid.data.db.AppDatabase_Impl r5 = (com.mcdroid.data.db.AppDatabase_Impl) r5
            af.p2 r11 = new af.p2
            r12 = 0
            r11.<init>(r2, r12)
            java.lang.Object r2 = cf.th.J(r3, r5, r11, r10, r6)
            if (r2 != r4) goto L65
            goto Lad
        L65:
            af.p3 r2 = (af.p3) r2
            if (r2 == 0) goto L6a
            return r2
        L6a:
            af.p3 r11 = new af.p3
            java.lang.String r12 = r1.f35954a
            java.lang.String r13 = r1.f35955b
            r18 = 0
            r20 = 0
            r14 = 1
            java.lang.String r15 = ""
            java.lang.String r17 = "NOT_INSTALLED"
            r16 = r15
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r20)
            r3.f738a = r1
            r3.f741d = r8
            r9.getClass()
            java.lang.Object r2 = r9.f943a
            com.mcdroid.data.db.AppDatabase_Impl r2 = (com.mcdroid.data.db.AppDatabase_Impl) r2
            af.t2 r5 = new af.t2
            r8 = 1
            r5.<init>(r8, r9, r11)
            java.lang.Object r2 = cf.th.J(r3, r2, r5, r6, r10)
            if (r2 != r4) goto L96
            goto Lad
        L96:
            java.lang.String r1 = r1.f35954a
            r2 = 0
            r3.f738a = r2
            r3.f741d = r7
            java.lang.Object r2 = r9.f943a
            com.mcdroid.data.db.AppDatabase_Impl r2 = (com.mcdroid.data.db.AppDatabase_Impl) r2
            af.p2 r5 = new af.p2
            r7 = 0
            r5.<init>(r1, r7)
            java.lang.Object r2 = cf.th.J(r3, r2, r5, r10, r6)
            if (r2 != r4) goto Lae
        Lad:
            return r4
        Lae:
            if (r2 == 0) goto Lb1
            return r2
        Lb1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Required value was null."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: af.x.d(xe.g, cg.c):java.lang.Object");
    }

    public final File e(r3 r3Var) {
        File fileI = i(r3Var.f802a);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(r3Var.f803b);
        sb2.append('/');
        sb2.append(r3Var.f804c);
        sb2.append('_');
        return new File(fileI, l.c.f(r3Var.f805d, ".mcm", sb2));
    }

    public final xg.h1 f() {
        return this.f917i;
    }

    public final xg.s0 g() {
        return this.f916h;
    }

    public final xg.g h(String id2) {
        kotlin.jvm.internal.m.f(id2, "id");
        xg.g fVar = new xg.f(new d6.f(new q(this, id2, null)), new l(2));
        bh.e eVar = ug.p0.f33590a;
        bh.d dVar = bh.d.f2868b;
        if (dVar.get(ug.h1.f33558a) == null) {
            if (dVar.equals(ag.i.f965a)) {
                return fVar;
            }
            return fVar instanceof yg.p ? yg.c.b((yg.p) fVar, dVar, 0, null, 6) : new yg.g(fVar, dVar, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + dVar).toString());
    }

    public final File i(String str) {
        byte[] bytes = str.getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
        return new File(this.f922o, wf.l.N(bArrDigest, "", new l(9), 30));
    }

    public final void j(p3 source, o2 camera) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(camera, "camera");
        StringBuilder sb2 = new StringBuilder("camera:");
        sb2.append(source.f756a);
        sb2.append(':');
        String strM = l.c.m(sb2, source.f759d, ':');
        this.f913e.edit().putString(strM + 'x', String.valueOf(camera.f727a)).putString(strM + 'z', String.valueOf(camera.f728b)).putFloat(l.c.y(strM, "zoom"), camera.f729c).putBoolean(l.c.y(strM, "biomes"), camera.f730d).apply();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object k(String str, String str2, int i4, int i10, byte[] bArr, cg.c cVar) throws Throwable {
        t tVar;
        byte[] bArr2;
        int i11;
        Mutex mutex;
        int i12;
        String str3;
        String value;
        int i13;
        Mutex mutex2;
        xg.h1 h1Var;
        Object value2;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i14 = tVar.F;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                tVar.F = i14 - Integer.MIN_VALUE;
            } else {
                tVar = new t(this, cVar);
            }
        } else {
            tVar = new t(this, cVar);
        }
        Object obj = tVar.D;
        bg.a aVar = bg.a.f2840a;
        int i15 = tVar.F;
        try {
            if (i15 == 0) {
                n5.y(obj);
                tVar.f831a = str;
                tVar.f832b = str2;
                tVar.f833c = bArr;
                dh.b bVar = this.j;
                tVar.f834d = bVar;
                tVar.f835e = i4;
                tVar.f836f = i10;
                tVar.C = 0;
                tVar.F = 1;
                if (bVar.I(tVar) != aVar) {
                    bArr2 = bArr;
                    i11 = i10;
                    mutex = bVar;
                    i12 = i4;
                    str3 = str;
                    value = str2;
                    i13 = 0;
                }
                return aVar;
            }
            if (i15 != 1) {
                if (i15 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = tVar.f834d;
                try {
                    n5.y(obj);
                    h1Var = this.f917i;
                    do {
                        value2 = h1Var.getValue();
                    } while (!h1Var.i(value2, new Long(((Number) value2).longValue() + 1)));
                    vf.r rVar = vf.r.f34459a;
                    mutex2.Q(null);
                    return rVar;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.Q(null);
                    throw th;
                }
            }
            i13 = tVar.C;
            i11 = tVar.f836f;
            i12 = tVar.f835e;
            mutex = tVar.f834d;
            bArr2 = tVar.f833c;
            value = tVar.f832b;
            String str4 = tVar.f831a;
            n5.y(obj);
            str3 = str4;
            c.z(bArr2);
            if (-1875000 > i12 || i12 >= 1875001) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (-1875000 > i11 || i11 >= 1875001) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            kotlin.jvm.internal.m.f(value, "value");
            Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (!patternCompile.matcher(value).matches()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            UUID.fromString(value);
            int i16 = i11;
            int i17 = i12;
            r3 r3Var = new r3(str3, value, i17, i16, c.A(bArr2), System.currentTimeMillis());
            File fileE = e(r3Var);
            if ((o(str3) - fileE.length()) + ((long) bArr2.length) > 134217728) {
                throw new IllegalStateException("Map storage limit reached");
            }
            long length = fileE.length();
            long jO = o(str3);
            b(fileE, bArr2);
            this.f923p.put(str3, new Long((jO + ((long) bArr2.length)) - length));
            y2 y2Var = this.f911c;
            tVar.f831a = null;
            tVar.f832b = null;
            tVar.f833c = null;
            tVar.f834d = mutex;
            tVar.f835e = i17;
            tVar.f836f = i16;
            tVar.C = i13;
            tVar.F = 2;
            y2Var.getClass();
            if (th.J(tVar, (AppDatabase_Impl) y2Var.f943a, new t2(2, y2Var, r3Var), false, true) != aVar) {
                mutex2 = mutex;
                h1Var = this.f917i;
                do {
                    value2 = h1Var.getValue();
                } while (!h1Var.i(value2, new Long(((Number) value2).longValue() + 1)));
                vf.r rVar2 = vf.r.f34459a;
                mutex2.Q(null);
                return rVar2;
            }
            return aVar;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.Q(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(xe.g gVar, boolean z2, cg.c cVar) throws Throwable {
        u uVar;
        xe.g gVar2;
        boolean z8;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i4 = uVar.f856e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                uVar.f856e = i4 - Integer.MIN_VALUE;
            } else {
                uVar = new u(this, cVar);
            }
        } else {
            uVar = new u(this, cVar);
        }
        Object objD = uVar.f854c;
        Object obj = bg.a.f2840a;
        int i10 = uVar.f856e;
        if (i10 == 0) {
            n5.y(objD);
            uVar.f852a = gVar;
            uVar.f853b = z2;
            uVar.f856e = 1;
            objD = d(gVar, uVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i10 == 1) {
            z2 = uVar.f853b;
            gVar = uVar.f852a;
            n5.y(objD);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z8 = uVar.f853b;
            gVar2 = uVar.f852a;
            n5.y(objD);
        }
        if (!z8) {
            m(gVar2.f35954a, new b3(q3.f778a, null, 0L, 0, null, 0, 0, 254));
        } else if (kotlin.jvm.internal.m.a(this.f920m, gVar2.f35954a)) {
            m(gVar2.f35954a, new b3(q3.f779b, null, 0L, 0, null, 0, 0, 254));
        }
        return vf.r.f34459a;
        String str = gVar.f35954a;
        uVar.f852a = gVar;
        uVar.f853b = z2;
        uVar.f856e = 2;
        if (th.J(uVar, (AppDatabase_Impl) this.f911c.f943a, new w2(str, z2, 0), false, true) != obj) {
            boolean z10 = z2;
            gVar2 = gVar;
            z8 = z10;
            if (!z8) {
                m(gVar2.f35954a, new b3(q3.f778a, null, 0L, 0, null, 0, 0, 254));
            } else if (kotlin.jvm.internal.m.a(this.f920m, gVar2.f35954a)) {
                m(gVar2.f35954a, new b3(q3.f779b, null, 0L, 0, null, 0, 0, 254));
            }
            return vf.r.f34459a;
        }
        return obj;
    }

    public final void m(String str, b3 b3Var) {
        xg.h1 h1Var;
        Object value;
        do {
            h1Var = this.f915g;
            value = h1Var.getValue();
        } while (!h1Var.i(value, wf.z.u0((Map) value, new vf.g(str, b3Var))));
    }

    public final void n() {
        ug.b2 b2Var = this.f919l;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        this.f919l = null;
        String str = this.f920m;
        if (str != null) {
            m(str, new b3(q3.f782e, null, 0L, 0, null, 0, 0, 254));
        }
        this.f920m = null;
    }

    public final long o(String str) {
        ConcurrentHashMap concurrentHashMap = this.f923p;
        Object objValueOf = concurrentHashMap.get(str);
        if (objValueOf == null) {
            rg.g gVar = new rg.g(rg.l.C(hg.l.F(i(str)), new l(1)));
            long length = 0;
            while (gVar.hasNext()) {
                length += ((File) gVar.next()).length();
            }
            objValueOf = Long.valueOf(length);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, objValueOf);
            if (objPutIfAbsent != null) {
                objValueOf = objPutIfAbsent;
            }
        }
        return ((Number) objValueOf).longValue();
    }
}
