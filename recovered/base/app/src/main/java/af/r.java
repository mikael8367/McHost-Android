package af;

import android.content.Context;
import android.content.SharedPreferences;
import cf.n5;
import cf.p4;
import cf.th;
import com.mcdroid.data.db.AppDatabase_Impl;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends cg.i implements kg.e {
    public int C;
    public final /* synthetic */ x D;
    public final /* synthetic */ xe.g E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe.g f785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p3 f787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f789f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(x xVar, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.D = xVar;
        this.E = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new r(this.D, this.E, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0293  */
    /* JADX WARN: Code duplicated, block: B:122:0x02be  */
    /* JADX WARN: Code duplicated, block: B:166:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0164  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x017e A[Catch: all -> 0x0186, Exception -> 0x018b, TryCatch #3 {Exception -> 0x018b, blocks: (B:67:0x0166, B:82:0x01e0, B:85:0x01e7, B:86:0x01ee, B:89:0x0222, B:70:0x017e, B:71:0x0185), top: B:165:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x019c  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e0 A[Catch: all -> 0x0186, Exception -> 0x018b, TRY_ENTER, TryCatch #3 {Exception -> 0x018b, blocks: (B:67:0x0166, B:82:0x01e0, B:85:0x01e7, B:86:0x01ee, B:89:0x0222, B:70:0x017e, B:71:0x0185), top: B:165:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0222 A[Catch: all -> 0x0186, Exception -> 0x018b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x018b, blocks: (B:67:0x0166, B:82:0x01e0, B:85:0x01e7, B:86:0x01ee, B:89:0x0222, B:70:0x017e, B:71:0x0185), top: B:165:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0230 A[Catch: all -> 0x0186, Exception -> 0x02ba, TRY_ENTER, TryCatch #4 {all -> 0x0186, blocks: (B:64:0x0156, B:67:0x0166, B:79:0x019e, B:80:0x01a9, B:82:0x01e0, B:85:0x01e7, B:86:0x01ee, B:87:0x01ef, B:89:0x0222, B:92:0x0233, B:94:0x0245, B:91:0x0230, B:70:0x017e, B:71:0x0185), top: B:166:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0245 A[Catch: all -> 0x0186, Exception -> 0x02ba, TRY_LEAVE, TryCatch #4 {all -> 0x0186, blocks: (B:64:0x0156, B:67:0x0166, B:79:0x019e, B:80:0x01a9, B:82:0x01e0, B:85:0x01e7, B:86:0x01ee, B:87:0x01ef, B:89:0x0222, B:92:0x0233, B:94:0x0245, B:91:0x0230, B:70:0x017e, B:71:0x0185), top: B:166:0x0156 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r13v0, types: [dh.b, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2, types: [af.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [af.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r15v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r15v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r15v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v0, types: [af.r, ag.c, cg.c] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v25, types: [af.r, ag.c] */
    /* JADX WARN: Type inference failed for: r2v29, types: [af.r, ag.c] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [af.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [af.x] */
    /* JADX WARN: Type inference failed for: r8v8 */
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
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex r15;
        Mutex r16;
        xe.g gVar;
        Mutex r17;
        x r13;
        int i4;
        Object objD;
        xe.g gVar2;
        x r14;
        int i10;
        int i11;
        p3 p3Var;
        y2 y2Var;
        String str;
        String str2;
        String str3;
        int i12;
        x r10;
        xe.g gVar3;
        p3 p3Var2;
        SharedPreferences sharedPreferences;
        InputStream inputStreamOpen;
        byte[] bArrN;
        String strA;
        File file;
        int i13;
        String str4;
        int i14;
        p3 p3Var3;
        r r7;
        bg.a r11;
        int r12;
        String strA2;
        File file2;
        File file3;
        File file4;
        y2 y2Var2;
        String str5;
        Mutex r18;
        Mutex r19;
        x r20;
        y2 y2Var3;
        String str6;
        String str7;
        String str8;
        Mutex r110;
        r r21 = this;
        String getBytesMessage = "getBytes(...)";
        String bridgeDirPrefix = "live-map-bridge/";
        int r22;
        bg.a aVar = bg.a.f2840a;
        int i15 = r21.C;
        try {
            try {
                if (i15 == 0) {
                    n5.y(obj);
                    x xVar = r21.D;
                    Mutex r111 = xVar.f918k;
                    r21.f784a = r111;
                    gVar = r21.E;
                    r21.f785b = gVar;
                    r21.f786c = xVar;
                    r21.f788e = 0;
                    r21.C = 1;
                    if (r111.I(r21) != aVar) {
                        r17 = r111;
                        r13 = xVar;
                        i4 = 0;
                    }
                    return aVar;
                }
                if (i15 == 1) {
                    i4 = r21.f788e;
                    x xVar2 = (x) r21.f786c;
                    gVar = r21.f785b;
                    Mutex mutex = r21.f784a;
                    n5.y(obj);
                    r13 = xVar2;
                    r17 = mutex;
                } else {
                    if (i15 == 2) {
                        i11 = r21.f789f;
                        int i16 = r21.f788e;
                        x xVar3 = (x) r21.f786c;
                        xe.g gVar4 = r21.f785b;
                        Mutex mutex2 = r21.f784a;
                        n5.y(obj);
                        gVar2 = gVar4;
                        r14 = xVar3;
                        i10 = i16;
                        objD = obj;
                        r16 = mutex2;
                        p3Var = (p3) objD;
                        y2Var = r14.f911c;
                        str = gVar2.f35954a;
                        str2 = gVar2.f35955b;
                        str3 = p3Var.f760e;
                        r21.f784a = r16;
                        r21.f785b = gVar2;
                        r21.f786c = r14;
                        r21.f787d = p3Var;
                        r21.f788e = i10;
                        r21.f789f = i11;
                        r21.C = 3;
                        try {
                            if (th.J(r21, (AppDatabase_Impl) y2Var.f943a, new v2(0, str2, "INSTALLING", str3, str), false, true) != aVar) {
                                i12 = i10;
                                r10 = r14;
                                gVar3 = gVar2;
                                r16 = r16;
                                Context context = r10.f909a;
                                sharedPreferences = r10.f913e;
                                p4 p4Var = r10.f910b;
                                inputStreamOpen = context.getAssets().open("live-map/McHostBridge.jar");
                                kotlin.jvm.internal.m.c(inputStreamOpen);
                                bArrN = s5.r.n(inputStreamOpen);
                                inputStreamOpen.close();
                                strA = c.A(bArrN);
                                p4Var.getClass();
                                File fileW = p4.w(context, gVar3);
                                i13 = i11;
                                str4 = gVar3.f35954a;
                                i14 = i12;
                                file = new File(fileW, "plugins/McHostBridge.jar");
                                File parentFile = file.getParentFile();
                                kotlin.jvm.internal.m.c(parentFile);
                                parentFile.mkdirs();
                                if (file.exists()) {
                                    strA2 = c.A(hg.l.y(file));
                                    if (kotlin.jvm.internal.m.a(strA2, strA)) {
                                        p3Var3 = p3Var;
                                    } else {
                                        p3Var3 = p3Var;
                                        if (!kotlin.jvm.internal.m.a(strA2, sharedPreferences.getString("installed:" + str4, null))) {
                                            throw new IllegalStateException("McHostBridge.jar is not managed by this installation.");
                                        }
                                    }
                                } else {
                                    p3Var3 = p3Var;
                                }
                                file2 = new File(p4.w(context, gVar3), "plugins/McHostBridge");
                                file2.mkdirs();
                                File filesDir = context.getFilesDir();
                                StringBuilder sb2 = new StringBuilder(bridgeDirPrefix);
                                Charset charset = sg.a.f32172a;
                                byte[] bytes = str4.getBytes(charset);
                                kotlin.jvm.internal.m.e(bytes, getBytesMessage);
                                sb2.append(c.A(bytes));
                                file3 = new File(filesDir, sb2.toString());
                                file3.mkdirs();
                                file4 = new File(file3, "spool");
                                if (file4.exists()) {
                                    throw new IllegalStateException("Could not reset the local map transport spool.");
                                }
                                File file5 = new File(file3, "connection.key");
                                byte[] bytes2 = x.a(r10, str4).getBytes(charset);
                                kotlin.jvm.internal.m.e(bytes2, getBytesMessage);
                                x.b(file5, bytes2);
                                File file6 = new File(file2, "private.path");
                                String canonicalPath = file3.getCanonicalPath();
                                kotlin.jvm.internal.m.e(canonicalPath, "getCanonicalPath(...)");
                                byte[] bytes3 = canonicalPath.getBytes(charset);
                                kotlin.jvm.internal.m.e(bytes3, getBytesMessage);
                                x.b(file6, bytes3);
                                if (file.exists()) {
                                    x.b(file, bArrN);
                                } else {
                                    x.b(file, bArrN);
                                }
                                if (!sharedPreferences.edit().putString("installed:".concat(str4), strA).commit()) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                new File(file2, "connection.key").delete();
                                new File(file3, "port").delete();
                                y2Var2 = r10.f911c;
                                str5 = gVar3.f35955b;
                                r21 = this;
                                r21.f784a = r16;
                                r21.f785b = gVar3;
                                r21.f786c = r10;
                                p3Var = p3Var3;
                                r21.f787d = p3Var;
                                i12 = i14;
                                r21.f788e = i12;
                                r22 = i13;
                                r21.f789f = r22;
                                r21.C = 4;
                                if (th.J(r21, (AppDatabase_Impl) y2Var2.f943a, new v2(0, str5, "READY", "1.0.3", str4), false, true) == aVar) {
                                    return aVar;
                                }
                                r18 = r16;
                                r110 = r18;
                                r110.Q(null);
                                return vf.r.f34459a;
                            }
                            return aVar;
                        } catch (Throwable th2) {
                            th = th2;
                            r15 = r16;
                            r15.Q(null);
                            throw th;
                        }
                    }
                    if (i15 == 3) {
                        i11 = r21.f789f;
                        i12 = r21.f788e;
                        p3Var = r21.f787d;
                        x xVar4 = (x) r21.f786c;
                        gVar3 = r21.f785b;
                        Mutex mutex3 = r21.f784a;
                        n5.y(obj);
                        r10 = xVar4;
                        r16 = mutex3;
                        try {
                            Context context2 = r10.f909a;
                            sharedPreferences = r10.f913e;
                            p4 p4Var2 = r10.f910b;
                            try {
                                inputStreamOpen = context2.getAssets().open("live-map/McHostBridge.jar");
                                try {
                                    kotlin.jvm.internal.m.c(inputStreamOpen);
                                    bArrN = s5.r.n(inputStreamOpen);
                                    inputStreamOpen.close();
                                    strA = c.A(bArrN);
                                    try {
                                        p4Var2.getClass();
                                        try {
                                            File fileW2 = p4.w(context2, gVar3);
                                            i13 = i11;
                                            try {
                                                str4 = gVar3.f35954a;
                                                i14 = i12;
                                                try {
                                                    file = new File(fileW2, "plugins/McHostBridge.jar");
                                                    File parentFile2 = file.getParentFile();
                                                    kotlin.jvm.internal.m.c(parentFile2);
                                                    parentFile2.mkdirs();
                                                    if (file.exists()) {
                                                        try {
                                                            try {
                                                                strA2 = c.A(hg.l.y(file));
                                                                if (kotlin.jvm.internal.m.a(strA2, strA)) {
                                                                    p3Var3 = p3Var;
                                                                    try {
                                                                        if (!kotlin.jvm.internal.m.a(strA2, sharedPreferences.getString("installed:" + str4, null))) {
                                                                            throw new IllegalStateException("McHostBridge.jar is not managed by this installation.");
                                                                        }
                                                                    } catch (Exception e10) {
                                                                        e = e10;
                                                                        r7 = this;
                                                                        r11 = aVar;
                                                                        r12 = i13;
                                                                        i12 = i14;
                                                                        p3Var2 = p3Var3;
                                                                        r20 = r10;
                                                                        r19 = r16;
                                                                        y2Var3 = r20.f911c;
                                                                        str6 = gVar3.f35954a;
                                                                        str7 = gVar3.f35955b;
                                                                        str8 = p3Var2.f760e;
                                                                        r7.f784a = r19;
                                                                        r7.f785b = null;
                                                                        r7.f786c = e;
                                                                        r7.f787d = null;
                                                                        r7.f788e = i12;
                                                                        r7.f789f = r12;
                                                                        r7.C = 5;
                                                                        if (th.J(r7, (AppDatabase_Impl) y2Var3.f943a, new v2(0, str7, "FAILED", str8, str6), false, true) == r11) {
                                                                            return r11;
                                                                        }
                                                                        throw e;
                                                                    }
                                                                } else {
                                                                    p3Var3 = p3Var;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                r15 = r16;
                                                                r15.Q(null);
                                                                throw th;
                                                            }
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            p3Var3 = p3Var;
                                                        }
                                                    } else {
                                                        p3Var3 = p3Var;
                                                    }
                                                    try {
                                                        file2 = new File(p4.w(context2, gVar3), "plugins/McHostBridge");
                                                        try {
                                                            file2.mkdirs();
                                                            File filesDir2 = context2.getFilesDir();
                                                            StringBuilder sb3 = new StringBuilder(bridgeDirPrefix);
                                                            Charset charset2 = sg.a.f32172a;
                                                            byte[] bytes4 = str4.getBytes(charset2);
                                                            kotlin.jvm.internal.m.e(bytes4, getBytesMessage);
                                                            sb3.append(c.A(bytes4));
                                                            file3 = new File(filesDir2, sb3.toString());
                                                            file3.mkdirs();
                                                            file4 = new File(file3, "spool");
                                                            if (file4.exists() && !hg.l.u(file4)) {
                                                                throw new IllegalStateException("Could not reset the local map transport spool.");
                                                            }
                                                            File file7 = new File(file3, "connection.key");
                                                            byte[] bytes5 = x.a(r10, str4).getBytes(charset2);
                                                            kotlin.jvm.internal.m.e(bytes5, getBytesMessage);
                                                            x.b(file7, bytes5);
                                                            File file8 = new File(file2, "private.path");
                                                            String canonicalPath2 = file3.getCanonicalPath();
                                                            kotlin.jvm.internal.m.e(canonicalPath2, "getCanonicalPath(...)");
                                                            byte[] bytes6 = canonicalPath2.getBytes(charset2);
                                                            kotlin.jvm.internal.m.e(bytes6, getBytesMessage);
                                                            x.b(file8, bytes6);
                                                            if (file.exists() || !kotlin.jvm.internal.m.a(c.A(hg.l.y(file)), strA)) {
                                                                x.b(file, bArrN);
                                                            }
                                                            if (!sharedPreferences.edit().putString("installed:".concat(str4), strA).commit()) {
                                                                throw new IllegalStateException("Check failed.");
                                                            }
                                                            new File(file2, "connection.key").delete();
                                                            new File(file3, "port").delete();
                                                            y2Var2 = r10.f911c;
                                                            str5 = gVar3.f35955b;
                                                            r21 = this;
                                                            try {
                                                                r21.f784a = r16;
                                                                r21.f785b = gVar3;
                                                                r21.f786c = r10;
                                                                p3Var = p3Var3;
                                                                try {
                                                                    r21.f787d = p3Var;
                                                                    i12 = i14;
                                                                    try {
                                                                        r21.f788e = i12;
                                                                        r22 = i13;
                                                                        try {
                                                                            r21.f789f = r22;
                                                                            r21.C = 4;
                                                                            if (th.J(r21, (AppDatabase_Impl) y2Var2.f943a, new v2(0, str5, "READY", "1.0.3", str4), false, true) == aVar) {
                                                                                return aVar;
                                                                            }
                                                                            r18 = r16;
                                                                            r110 = r18;
                                                                            r110.Q(null);
                                                                            return vf.r.f34459a;
                                                                        } catch (Exception e12) {
                                                                            e = e12;
                                                                            r11 = aVar;
                                                                        }
                                                                    } catch (Exception e13) {
                                                                        e = e13;
                                                                        r11 = aVar;
                                                                        r22 = i13;
                                                                    }
                                                                } catch (Exception e14) {
                                                                    e = e14;
                                                                    r11 = aVar;
                                                                    r22 = i13;
                                                                    i12 = i14;
                                                                }
                                                            } catch (Exception e15) {
                                                                e = e15;
                                                                r11 = aVar;
                                                                r22 = i13;
                                                                i12 = i14;
                                                                p3Var = p3Var3;
                                                            }
                                                        } catch (Exception e16) {
                                                            e = e16;
                                                            r21 = this;
                                                        }
                                                    } catch (Exception e17) {
                                                        e = e17;
                                                        r21 = this;
                                                    }
                                                } catch (Exception e18) {
                                                    e = e18;
                                                    r21 = r21;
                                                }
                                            } catch (Exception e19) {
                                                e = e19;
                                                r21 = r21;
                                            }
                                        } catch (Exception e20) {
                                            e = e20;
                                            r11 = aVar;
                                            r22 = i11;
                                        }
                                    } catch (Exception e21) {
                                        e = e21;
                                        r11 = aVar;
                                    }
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        v6.a.e(inputStreamOpen, th4);
                                        throw th5;
                                    }
                                }
                            } catch (Exception e22) {
                                e = e22;
                            }
                        } catch (Exception e23) {
                            e = e23;
                            r11 = aVar;
                        }
                    } else {
                        if (i15 != 4) {
                            if (i15 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            e = (Exception) r21.f786c;
                            Mutex mutex4 = r21.f784a;
                            try {
                                n5.y(obj);
                                throw e;
                            } catch (Throwable th6) {
                                th = th6;
                                r16 = mutex4;
                                r15 = r16;
                                r15.Q(null);
                                throw th;
                            }
                        }
                        int i17 = r21.f789f;
                        int i18 = r21.f788e;
                        p3Var2 = r21.f787d;
                        x xVar5 = (x) r21.f786c;
                        xe.g gVar5 = r21.f785b;
                        Mutex mutex5 = r21.f784a;
                        try {
                            n5.y(obj);
                            r18 = mutex5;
                            r110 = r18;
                            r110.Q(null);
                            return vf.r.f34459a;
                        } catch (Exception e24) {
                            e = e24;
                            gVar3 = gVar5;
                            r19 = mutex5;
                            i12 = i18;
                            r12 = i17;
                            r7 = r21;
                            r11 = aVar;
                            r20 = xVar5;
                        } catch (Throwable th7) {
                            th = th7;
                            r15 = mutex5;
                            r15.Q(null);
                            throw th;
                        }
                    }
                }
                if (c.x(gVar)) {
                    r21.f784a = r17;
                    r21.f785b = gVar;
                    r21.f786c = r13;
                    r21.f788e = i4;
                    r21.f789f = 0;
                    r21.C = 2;
                    objD = r13.d(gVar, r21);
                    if (objD != aVar) {
                        gVar2 = gVar;
                        r14 = r13;
                        i10 = i4;
                        i11 = 0;
                        r16 = r17;
                        p3Var = (p3) objD;
                        y2Var = r14.f911c;
                        str = gVar2.f35954a;
                        str2 = gVar2.f35955b;
                        str3 = p3Var.f760e;
                        r21.f784a = r16;
                        r21.f785b = gVar2;
                        r21.f786c = r14;
                        r21.f787d = p3Var;
                        r21.f788e = i10;
                        r21.f789f = i11;
                        r21.C = 3;
                        if (th.J(r21, (AppDatabase_Impl) y2Var.f943a, new v2(0, str2, "INSTALLING", str3, str), false, true) != aVar) {
                            i12 = i10;
                            r10 = r14;
                            gVar3 = gVar2;
                            r16 = r16;
                            Context context3 = r10.f909a;
                            sharedPreferences = r10.f913e;
                            p4 p4Var3 = r10.f910b;
                            inputStreamOpen = context3.getAssets().open("live-map/McHostBridge.jar");
                            kotlin.jvm.internal.m.c(inputStreamOpen);
                            bArrN = s5.r.n(inputStreamOpen);
                            inputStreamOpen.close();
                            strA = c.A(bArrN);
                            p4Var3.getClass();
                            File fileW3 = p4.w(context3, gVar3);
                            i13 = i11;
                            str4 = gVar3.f35954a;
                            i14 = i12;
                            file = new File(fileW3, "plugins/McHostBridge.jar");
                            File parentFile3 = file.getParentFile();
                            kotlin.jvm.internal.m.c(parentFile3);
                            parentFile3.mkdirs();
                            if (file.exists()) {
                                strA2 = c.A(hg.l.y(file));
                                if (kotlin.jvm.internal.m.a(strA2, strA)) {
                                    p3Var3 = p3Var;
                                    if (!kotlin.jvm.internal.m.a(strA2, sharedPreferences.getString("installed:" + str4, null))) {
                                        throw new IllegalStateException("McHostBridge.jar is not managed by this installation.");
                                    }
                                } else {
                                    p3Var3 = p3Var;
                                }
                            } else {
                                p3Var3 = p3Var;
                            }
                            file2 = new File(p4.w(context3, gVar3), "plugins/McHostBridge");
                            file2.mkdirs();
                            File filesDir3 = context3.getFilesDir();
                            StringBuilder sb4 = new StringBuilder(bridgeDirPrefix);
                            Charset charset3 = sg.a.f32172a;
                            byte[] bytes7 = str4.getBytes(charset3);
                            kotlin.jvm.internal.m.e(bytes7, getBytesMessage);
                            sb4.append(c.A(bytes7));
                            file3 = new File(filesDir3, sb4.toString());
                            file3.mkdirs();
                            file4 = new File(file3, "spool");
                            if (file4.exists()) {
                                throw new IllegalStateException("Could not reset the local map transport spool.");
                            }
                            File file9 = new File(file3, "connection.key");
                            byte[] bytes8 = x.a(r10, str4).getBytes(charset3);
                            kotlin.jvm.internal.m.e(bytes8, getBytesMessage);
                            x.b(file9, bytes8);
                            File file10 = new File(file2, "private.path");
                            String canonicalPath3 = file3.getCanonicalPath();
                            kotlin.jvm.internal.m.e(canonicalPath3, "getCanonicalPath(...)");
                            byte[] bytes9 = canonicalPath3.getBytes(charset3);
                            kotlin.jvm.internal.m.e(bytes9, getBytesMessage);
                            x.b(file10, bytes9);
                            if (file.exists()) {
                                x.b(file, bArrN);
                            } else {
                                x.b(file, bArrN);
                            }
                            if (!sharedPreferences.edit().putString("installed:".concat(str4), strA).commit()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            new File(file2, "connection.key").delete();
                            new File(file3, "port").delete();
                            y2Var2 = r10.f911c;
                            str5 = gVar3.f35955b;
                            r21 = this;
                            r21.f784a = r16;
                            r21.f785b = gVar3;
                            r21.f786c = r10;
                            p3Var = p3Var3;
                            r21.f787d = p3Var;
                            i12 = i14;
                            r21.f788e = i12;
                            r22 = i13;
                            r21.f789f = r22;
                            r21.C = 4;
                            if (th.J(r21, (AppDatabase_Impl) y2Var2.f943a, new v2(0, str5, "READY", "1.0.3", str4), false, true) == aVar) {
                                return aVar;
                            }
                            r18 = r16;
                            r110 = r18;
                            r11 = aVar;
                            r22 = i13;
                            i12 = i14;
                            p3Var = p3Var3;
                            p3Var2 = p3Var;
                            r11 = aVar;
                            r7 = r21;
                            r12 = r22;
                            r20 = r10;
                            r19 = r16;
                            y2Var3 = r20.f911c;
                            str6 = gVar3.f35954a;
                            str7 = gVar3.f35955b;
                            str8 = p3Var2.f760e;
                            r7.f784a = r19;
                            r7.f785b = null;
                            r7.f786c = e;
                            r7.f787d = null;
                            r7.f788e = i12;
                            r7.f789f = r12;
                            r7.C = 5;
                            if (th.J(r7, (AppDatabase_Impl) y2Var3.f943a, new v2(0, str7, "FAILED", str8, str6), false, true) == r11) {
                                return r11;
                            }
                            throw e;
                        }
                    }
                    return aVar;
                }
                r110 = r17;
                r110.Q(null);
                return vf.r.f34459a;
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }
}
