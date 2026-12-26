package cf;

import android.content.Context;
import android.net.ConnectivityManager;
import android.util.Log;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class hd extends cg.i implements kg.e {
    public boolean C;
    public int D;
    public int E;
    public final /* synthetic */ od F;
    public final /* synthetic */ xe.g G;
    public final /* synthetic */ Context H;
    public final /* synthetic */ a0.j I;
    public final /* synthetic */ boolean J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f3894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f3895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f3897f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(od odVar, xe.g gVar, Context context, a0.j jVar, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.F = odVar;
        this.G = gVar;
        this.H = context;
        this.I = jVar;
        this.J = z2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new hd(this.F, this.G, this.H, this.I, this.J, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((hd) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x026e A[Catch: all -> 0x0510, Exception -> 0x0514, CancellationException -> 0x051a, TRY_ENTER, TryCatch #32 {CancellationException -> 0x051a, Exception -> 0x0514, all -> 0x0510, blocks: (B:121:0x0298, B:117:0x026e, B:102:0x0210, B:104:0x0223), top: B:308:0x0210 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0291  */
    /* JADX WARN: Code duplicated, block: B:120:0x0293  */
    /* JADX WARN: Code duplicated, block: B:124:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:134:0x0323  */
    /* JADX WARN: Code duplicated, block: B:139:0x034f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0351  */
    /* JADX WARN: Code duplicated, block: B:151:0x0374  */
    /* JADX WARN: Code duplicated, block: B:160:0x0392  */
    /* JADX WARN: Code duplicated, block: B:164:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ae A[Catch: all -> 0x035c, Exception -> 0x0362, CancellationException -> 0x036a, TRY_ENTER, TRY_LEAVE, TryCatch #16 {Exception -> 0x0362, blocks: (B:141:0x0356, B:166:0x03ae, B:137:0x032d), top: B:287:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03ef A[Catch: all -> 0x035c, CancellationException -> 0x036a, Exception -> 0x03f6, TryCatch #6 {Exception -> 0x03f6, blocks: (B:171:0x03e4, B:173:0x03ef, B:178:0x0400), top: B:281:0x03e4 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:181:0x0429  */
    /* JADX WARN: Code duplicated, block: B:185:0x0436  */
    /* JADX WARN: Code duplicated, block: B:191:0x045f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0460  */
    /* JADX WARN: Code duplicated, block: B:196:0x048f  */
    /* JADX WARN: Code duplicated, block: B:199:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:296:0x03c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x024f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0317 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x019d  */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x026e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r15v43 */
    /* JADX WARN: Type inference failed for: r15v44 */
    /* JADX WARN: Type inference failed for: r15v45 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [bg.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [cf.od] */
    /* JADX WARN: Type inference failed for: r5v14 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Object obj2;
        xe.g gVar;
        boolean z2;
        String str2;
        File file;
        String str3;
        File file2;
        String str4;
        boolean z8;
        File file3;
        String str5;
        xc xcVarA;
        yc ycVar;
        Object objC;
        String str6;
        boolean z10;
        int iB;
        yc ycVar2;
        Object objC2;
        boolean z11;
        yc ycVar3;
        String str7;
        File filesDir;
        od odVar;
        String str8;
        ug.h0 h0Var;
        String str9;
        Object objR;
        boolean z12;
        File file4;
        String str10;
        File file5;
        boolean z13;
        xc xcVar;
        String str11;
        File file6;
        File fileB;
        cd cdVar;
        Long l10;
        long jLongValue;
        String str12;
        xc xcVar2;
        boolean z14;
        File file7;
        od odVar2;
        gd gdVar;
        ?? r15;
        ?? r16;
        ?? r17;
        cd cdVar2;
        ?? r7;
        File parentFile;
        String str13 = "Reusing stored ";
        String str14 = "Resolved ";
        hj.i();
        ?? r10 = bg.a.f2840a;
        ?? r11 = this.E;
        String str15 = " build ";
        a0.j jVar = this.I;
        String str16 = "McHostPaper";
        Context context = this.H;
        xe.g gVar2 = this.G;
        od odVar3 = this.F;
        ?? r18 = "https://fill.papermc.io/v3/projects/paper/versions/";
        try {
            try {
                try {
                    try {
                        switch (r11) {
                            case 0:
                                n5.y(obj);
                                String id2 = gVar2.c();
                                odVar3.getClass();
                                kotlin.jvm.internal.m.f(id2, "id");
                                if (!odVar3.f4519f.contains(id2)) {
                                    throw new IllegalStateException("Installation must be reserved before creating files");
                                }
                                if (!odVar3.f4516c.add(gVar2.c())) {
                                    throw new IllegalStateException("Paper installation is already executing");
                                }
                                try {
                                    String strD = gVar2.d();
                                    if (strD == null) {
                                        throw new ad(zc.NO_SUPPORTED_PAPER_VERSION);
                                    }
                                    yc ycVar4 = yc.f5358a;
                                    yc.c(strD);
                                    if (gVar2.f35958e == xe.k.f35995a && gVar2.E == null) {
                                        String str17 = gVar2.L;
                                        if (str17 == null || !str17.equals("purpur")) {
                                            str17 = null;
                                        }
                                        if (kotlin.jvm.internal.m.a(str17, "purpur")) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                    String str18 = z2 ? "Purpur" : "Paper";
                                    if (context.getExternalFilesDir(null) == null) {
                                        throw new ad(zc.FILESYSTEM_ERROR);
                                    }
                                    String input = gVar2.c();
                                    Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{1,100}");
                                    str2 = "McHostPaper";
                                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                    kotlin.jvm.internal.m.f(input, "input");
                                    if (!patternCompile.matcher(input).matches()) {
                                        throw new ad(zc.FILESYSTEM_ERROR);
                                    }
                                    odVar3.f4514a.getClass();
                                    File fileW = p4.w(context, gVar2);
                                    gVar = gVar2;
                                    try {
                                        if (!kotlin.jvm.internal.m.a(fileW.getCanonicalFile(), new File(new File(context.getExternalFilesDir(null), "servers").getCanonicalFile(), gVar.c()))) {
                                            throw new ad(zc.FILESYSTEM_ERROR);
                                        }
                                        file = new File(fileW, "server.jar.part");
                                        try {
                                            Object systemService = context.getSystemService("connectivity");
                                            kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                            if (((ConnectivityManager) systemService).getActiveNetwork() == null) {
                                                str = str2;
                                                try {
                                                    throw new ad(zc.NO_NETWORK);
                                                } catch (CancellationException e10) {
                                                    e = e10;
                                                    throw e;
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    ug.e0.o(getContext());
                                                    Log.w(str, "Paper installation failed", e);
                                                    odVar3.getClass();
                                                    throw od.f(e);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r10 = file;
                                                    r10.delete();
                                                    throw th;
                                                }
                                            }
                                            cd cdVar3 = new cd(bd.f3306b, 0L, null, null, 14);
                                            this.f3892a = strD;
                                            this.f3893b = str18;
                                            this.f3894c = fileW;
                                            this.f3895d = file;
                                            this.C = z2;
                                            this.E = 1;
                                            if (jVar.invoke(cdVar3, this) != r10) {
                                                str3 = str18;
                                                file2 = fileW;
                                                str4 = strD;
                                                z8 = z2;
                                                if (z8) {
                                                    try {
                                                        r18 = file;
                                                        file3 = file2;
                                                        str5 = str4;
                                                        xcVarA = df.a(str4, df.f3539a.b(context));
                                                        StringBuilder sb2 = new StringBuilder(str14);
                                                        sb2.append(str3);
                                                        sb2.append(' ');
                                                        sb2.append(str5);
                                                        str15 = str15;
                                                        sb2.append(str15);
                                                        sb2.append(xcVarA.f5277b);
                                                        sb2.append(", Java ");
                                                        sb2.append(xcVarA.b());
                                                        str7 = str2;
                                                        try {
                                                            Log.d(str7, sb2.toString());
                                                            filesDir = context.getFilesDir();
                                                            if (!z8) {
                                                                str8 = str7;
                                                                odVar = odVar3;
                                                                jVar = jVar;
                                                                str10 = str5;
                                                                file5 = filesDir;
                                                                r18 = r18;
                                                                z13 = z8;
                                                                xcVar = xcVarA;
                                                                str11 = str3;
                                                                file6 = file3;
                                                                zg.d dVar = tk.f4953a;
                                                                fileB = tk.b(context, xcVar);
                                                                if (!fileB.isFile()) {
                                                                    fileB = null;
                                                                }
                                                                if (fileB != null) {
                                                                    sg.i iVar = f.f3643a;
                                                                    kotlin.jvm.internal.m.c(file5);
                                                                    f.l(file5, xcVar, fileB);
                                                                    fileB.delete();
                                                                }
                                                                sg.i iVar2 = f.f3643a;
                                                                kotlin.jvm.internal.m.c(file5);
                                                                if (f.k(file5, xcVar, r18)) {
                                                                    str16 = str8;
                                                                    Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                                    bd bdVar = bd.f3307c;
                                                                    l10 = xcVar.f5281f;
                                                                    if (l10 != null) {
                                                                        jLongValue = l10.longValue();
                                                                    } else {
                                                                        jLongValue = 0;
                                                                    }
                                                                    cdVar = new cd(bdVar, jLongValue, xcVar.f5281f, null, 8);
                                                                    str12 = null;
                                                                    this.f3892a = null;
                                                                    this.f3893b = null;
                                                                    this.f3894c = file6;
                                                                    this.f3895d = r18;
                                                                    this.f3896e = xcVar;
                                                                    this.f3897f = file5;
                                                                    this.C = z13;
                                                                    this.E = 5;
                                                                    jVar = jVar;
                                                                    if (jVar.invoke(cdVar, this) != r10) {
                                                                        xcVar2 = xcVar;
                                                                        z14 = z13;
                                                                        file7 = file6;
                                                                        r17 = r18;
                                                                        z13 = z14;
                                                                        xcVar = xcVar2;
                                                                        str = str16;
                                                                        odVar3 = odVar;
                                                                        r18 = r17;
                                                                        Log.d(str, "Download complete; verifying checksum and archive");
                                                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                        this.f3892a = str12;
                                                                        this.f3893b = str12;
                                                                        this.f3894c = file7;
                                                                        this.f3895d = r18;
                                                                        this.f3896e = xcVar;
                                                                        this.f3897f = file5;
                                                                        this.C = z13;
                                                                        this.E = 7;
                                                                        if (jVar.invoke(cdVar2, this) != r10) {
                                                                            r7 = r18;
                                                                            ag.h context2 = getContext();
                                                                            yc ycVar5 = yc.f5358a;
                                                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context2));
                                                                            Log.d(str, "Verified Paper artifact installed");
                                                                            sg.i iVar3 = f.f3643a;
                                                                            kotlin.jvm.internal.m.c(file5);
                                                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                            parentFile = file7.getParentFile();
                                                                            if (parentFile == null) {
                                                                                parentFile = file7;
                                                                            }
                                                                            f.j(file5, parentFile, file7);
                                                                            r7.delete();
                                                                            odVar3.f4516c.remove(gVar.c());
                                                                            return xcVar;
                                                                        }
                                                                    }
                                                                } else {
                                                                    jVar = jVar;
                                                                    String str19 = str8;
                                                                    str12 = null;
                                                                    odVar2 = this.F;
                                                                    odVar3 = odVar;
                                                                    str = str8;
                                                                    gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                                    this.f3892a = null;
                                                                    this.f3893b = null;
                                                                    this.f3894c = file6;
                                                                    this.f3895d = r18;
                                                                    this.f3896e = xcVar;
                                                                    this.f3897f = file5;
                                                                    this.C = z13;
                                                                    this.E = 6;
                                                                    if (odVar2.h("download", gdVar, this) != r10) {
                                                                        file7 = file6;
                                                                        r18 = r18;
                                                                        Log.d(str, "Download complete; verifying checksum and archive");
                                                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                        this.f3892a = str12;
                                                                        this.f3893b = str12;
                                                                        this.f3894c = file7;
                                                                        this.f3895d = r18;
                                                                        this.f3896e = xcVar;
                                                                        this.f3897f = file5;
                                                                        this.C = z13;
                                                                        this.E = 7;
                                                                        if (jVar.invoke(cdVar2, this) != r10) {
                                                                            r7 = r18;
                                                                            ag.h context3 = getContext();
                                                                            yc ycVar6 = yc.f5358a;
                                                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context3));
                                                                            Log.d(str, "Verified Paper artifact installed");
                                                                            sg.i iVar4 = f.f3643a;
                                                                            kotlin.jvm.internal.m.c(file5);
                                                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                            parentFile = file7.getParentFile();
                                                                            if (parentFile == null) {
                                                                                parentFile = file7;
                                                                            }
                                                                            f.j(file5, parentFile, file7);
                                                                            r7.delete();
                                                                            odVar3.f4516c.remove(gVar.c());
                                                                            return xcVar;
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                try {
                                                                    h0Var = (ug.h0) odVar3.f4517d.get(str5);
                                                                    if (h0Var != null) {
                                                                        str8 = str7;
                                                                        odVar = odVar3;
                                                                        jVar = jVar;
                                                                        r15 = r18;
                                                                        str10 = str5;
                                                                        file5 = filesDir;
                                                                        r18 = r15;
                                                                        z13 = z8;
                                                                        xcVar = xcVarA;
                                                                        str11 = str3;
                                                                        file6 = file3;
                                                                        zg.d dVar2 = tk.f4953a;
                                                                        fileB = tk.b(context, xcVar);
                                                                        if (!fileB.isFile()) {
                                                                            fileB = null;
                                                                        }
                                                                        if (fileB != null) {
                                                                            sg.i iVar5 = f.f3643a;
                                                                            kotlin.jvm.internal.m.c(file5);
                                                                            f.l(file5, xcVar, fileB);
                                                                            fileB.delete();
                                                                        }
                                                                        sg.i iVar6 = f.f3643a;
                                                                        kotlin.jvm.internal.m.c(file5);
                                                                        if (f.k(file5, xcVar, r18)) {
                                                                            str16 = str8;
                                                                            Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                                            bd bdVar2 = bd.f3307c;
                                                                            l10 = xcVar.f5281f;
                                                                            if (l10 != null) {
                                                                                jLongValue = l10.longValue();
                                                                            } else {
                                                                                jLongValue = 0;
                                                                            }
                                                                            cdVar = new cd(bdVar2, jLongValue, xcVar.f5281f, null, 8);
                                                                            str12 = null;
                                                                            this.f3892a = null;
                                                                            this.f3893b = null;
                                                                            this.f3894c = file6;
                                                                            this.f3895d = r18;
                                                                            this.f3896e = xcVar;
                                                                            this.f3897f = file5;
                                                                            this.C = z13;
                                                                            this.E = 5;
                                                                            jVar = jVar;
                                                                            if (jVar.invoke(cdVar, this) != r10) {
                                                                                xcVar2 = xcVar;
                                                                                z14 = z13;
                                                                                file7 = file6;
                                                                                r17 = r18;
                                                                                z13 = z14;
                                                                                xcVar = xcVar2;
                                                                                str = str16;
                                                                                odVar3 = odVar;
                                                                                r18 = r17;
                                                                                Log.d(str, "Download complete; verifying checksum and archive");
                                                                                cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                this.f3892a = str12;
                                                                                this.f3893b = str12;
                                                                                this.f3894c = file7;
                                                                                this.f3895d = r18;
                                                                                this.f3896e = xcVar;
                                                                                this.f3897f = file5;
                                                                                this.C = z13;
                                                                                this.E = 7;
                                                                                if (jVar.invoke(cdVar2, this) != r10) {
                                                                                    r7 = r18;
                                                                                    ag.h context4 = getContext();
                                                                                    yc ycVar7 = yc.f5358a;
                                                                                    yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context4));
                                                                                    Log.d(str, "Verified Paper artifact installed");
                                                                                    sg.i iVar7 = f.f3643a;
                                                                                    kotlin.jvm.internal.m.c(file5);
                                                                                    f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                    parentFile = file7.getParentFile();
                                                                                    if (parentFile == null) {
                                                                                        parentFile = file7;
                                                                                    }
                                                                                    f.j(file5, parentFile, file7);
                                                                                    r7.delete();
                                                                                    odVar3.f4516c.remove(gVar.c());
                                                                                    return xcVar;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            jVar = jVar;
                                                                            String str110 = str8;
                                                                            str12 = null;
                                                                            odVar2 = this.F;
                                                                            odVar3 = odVar;
                                                                            str = str8;
                                                                            gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                                            this.f3892a = null;
                                                                            this.f3893b = null;
                                                                            this.f3894c = file6;
                                                                            this.f3895d = r18;
                                                                            this.f3896e = xcVar;
                                                                            this.f3897f = file5;
                                                                            this.C = z13;
                                                                            this.E = 6;
                                                                            if (odVar2.h("download", gdVar, this) != r10) {
                                                                                file7 = file6;
                                                                                r18 = r18;
                                                                                Log.d(str, "Download complete; verifying checksum and archive");
                                                                                cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                this.f3892a = str12;
                                                                                this.f3893b = str12;
                                                                                this.f3894c = file7;
                                                                                this.f3895d = r18;
                                                                                this.f3896e = xcVar;
                                                                                this.f3897f = file5;
                                                                                this.C = z13;
                                                                                this.E = 7;
                                                                                if (jVar.invoke(cdVar2, this) != r10) {
                                                                                    r7 = r18;
                                                                                    ag.h context5 = getContext();
                                                                                    yc ycVar8 = yc.f5358a;
                                                                                    yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context5));
                                                                                    Log.d(str, "Verified Paper artifact installed");
                                                                                    sg.i iVar8 = f.f3643a;
                                                                                    kotlin.jvm.internal.m.c(file5);
                                                                                    f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                    parentFile = file7.getParentFile();
                                                                                    if (parentFile == null) {
                                                                                        parentFile = file7;
                                                                                    }
                                                                                    f.j(file5, parentFile, file7);
                                                                                    r7.delete();
                                                                                    odVar3.f4516c.remove(gVar.c());
                                                                                    return xcVar;
                                                                                }
                                                                            }
                                                                        }
                                                                        break;
                                                                    } else {
                                                                        odVar = odVar3;
                                                                        try {
                                                                            try {
                                                                                str8 = str7;
                                                                                try {
                                                                                    af.t3 t3Var = new af.t3(h0Var, (ag.c) null, 4);
                                                                                    this.f3892a = str5;
                                                                                    this.f3893b = str3;
                                                                                    this.f3894c = file3;
                                                                                    this.f3895d = r18;
                                                                                    this.f3896e = xcVarA;
                                                                                    this.f3897f = filesDir;
                                                                                    this.C = z8;
                                                                                    this.D = 0;
                                                                                    this.E = 4;
                                                                                    str9 = str5;
                                                                                    objR = ug.e0.R(180000L, t3Var, this);
                                                                                    if (objR == r10) {
                                                                                        z12 = z8;
                                                                                        str5 = str9;
                                                                                        file4 = filesDir;
                                                                                        r16 = r18;
                                                                                        filesDir = file4;
                                                                                        z8 = z12;
                                                                                        r15 = r16;
                                                                                        str10 = str5;
                                                                                        file5 = filesDir;
                                                                                        r18 = r15;
                                                                                        z13 = z8;
                                                                                        xcVar = xcVarA;
                                                                                        str11 = str3;
                                                                                        file6 = file3;
                                                                                        try {
                                                                                            try {
                                                                                                zg.d dVar3 = tk.f4953a;
                                                                                                fileB = tk.b(context, xcVar);
                                                                                                if (!fileB.isFile()) {
                                                                                                    fileB = null;
                                                                                                }
                                                                                                if (fileB != null) {
                                                                                                    sg.i iVar9 = f.f3643a;
                                                                                                    kotlin.jvm.internal.m.c(file5);
                                                                                                    f.l(file5, xcVar, fileB);
                                                                                                    fileB.delete();
                                                                                                }
                                                                                                sg.i iVar10 = f.f3643a;
                                                                                                kotlin.jvm.internal.m.c(file5);
                                                                                                if (f.k(file5, xcVar, r18)) {
                                                                                                    try {
                                                                                                        str16 = str8;
                                                                                                        try {
                                                                                                            Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                                                                            bd bdVar3 = bd.f3307c;
                                                                                                            l10 = xcVar.f5281f;
                                                                                                            if (l10 != null) {
                                                                                                                jLongValue = l10.longValue();
                                                                                                            } else {
                                                                                                                jLongValue = 0;
                                                                                                            }
                                                                                                            cdVar = new cd(bdVar3, jLongValue, xcVar.f5281f, null, 8);
                                                                                                            str12 = null;
                                                                                                            this.f3892a = null;
                                                                                                            this.f3893b = null;
                                                                                                            this.f3894c = file6;
                                                                                                            this.f3895d = r18;
                                                                                                            this.f3896e = xcVar;
                                                                                                            this.f3897f = file5;
                                                                                                            this.C = z13;
                                                                                                            this.E = 5;
                                                                                                            jVar = jVar;
                                                                                                            if (jVar.invoke(cdVar, this) != r10) {
                                                                                                                xcVar2 = xcVar;
                                                                                                                z14 = z13;
                                                                                                                file7 = file6;
                                                                                                                r17 = r18;
                                                                                                                z13 = z14;
                                                                                                                xcVar = xcVar2;
                                                                                                                str = str16;
                                                                                                                odVar3 = odVar;
                                                                                                                r18 = r17;
                                                                                                                Log.d(str, "Download complete; verifying checksum and archive");
                                                                                                                cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                                                this.f3892a = str12;
                                                                                                                this.f3893b = str12;
                                                                                                                this.f3894c = file7;
                                                                                                                this.f3895d = r18;
                                                                                                                this.f3896e = xcVar;
                                                                                                                this.f3897f = file5;
                                                                                                                this.C = z13;
                                                                                                                this.E = 7;
                                                                                                                if (jVar.invoke(cdVar2, this) != r10) {
                                                                                                                    r7 = r18;
                                                                                                                    try {
                                                                                                                        ag.h context6 = getContext();
                                                                                                                        yc ycVar9 = yc.f5358a;
                                                                                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context6));
                                                                                                                        Log.d(str, "Verified Paper artifact installed");
                                                                                                                        sg.i iVar11 = f.f3643a;
                                                                                                                        kotlin.jvm.internal.m.c(file5);
                                                                                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                                                        parentFile = file7.getParentFile();
                                                                                                                        if (parentFile == null) {
                                                                                                                            parentFile = file7;
                                                                                                                        }
                                                                                                                        f.j(file5, parentFile, file7);
                                                                                                                        r7.delete();
                                                                                                                        odVar3.f4516c.remove(gVar.c());
                                                                                                                        return xcVar;
                                                                                                                    } catch (CancellationException e12) {
                                                                                                                        throw e12;
                                                                                                                    } catch (Exception e13) {
                                                                                                                        e = e13;
                                                                                                                        ug.e0.o(getContext());
                                                                                                                        Log.w(str, "Paper installation failed", e);
                                                                                                                        odVar3.getClass();
                                                                                                                        throw od.f(e);
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Exception e14) {
                                                                                                            e = e14;
                                                                                                            str = str16;
                                                                                                            odVar3 = odVar;
                                                                                                            ug.e0.o(getContext());
                                                                                                            Log.w(str, "Paper installation failed", e);
                                                                                                            odVar3.getClass();
                                                                                                            throw od.f(e);
                                                                                                        }
                                                                                                    } catch (Exception e15) {
                                                                                                        e = e15;
                                                                                                        str16 = str8;
                                                                                                    }
                                                                                                } else {
                                                                                                    jVar = jVar;
                                                                                                    String str111 = str8;
                                                                                                    str12 = null;
                                                                                                    try {
                                                                                                        odVar2 = this.F;
                                                                                                        odVar3 = odVar;
                                                                                                        str = str8;
                                                                                                        try {
                                                                                                            gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                                                                            this.f3892a = null;
                                                                                                            this.f3893b = null;
                                                                                                            this.f3894c = file6;
                                                                                                            this.f3895d = r18;
                                                                                                            this.f3896e = xcVar;
                                                                                                            this.f3897f = file5;
                                                                                                            this.C = z13;
                                                                                                            this.E = 6;
                                                                                                            if (odVar2.h("download", gdVar, this) != r10) {
                                                                                                                file7 = file6;
                                                                                                                r18 = r18;
                                                                                                                Log.d(str, "Download complete; verifying checksum and archive");
                                                                                                                cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                                                this.f3892a = str12;
                                                                                                                this.f3893b = str12;
                                                                                                                this.f3894c = file7;
                                                                                                                this.f3895d = r18;
                                                                                                                this.f3896e = xcVar;
                                                                                                                this.f3897f = file5;
                                                                                                                this.C = z13;
                                                                                                                this.E = 7;
                                                                                                                if (jVar.invoke(cdVar2, this) != r10) {
                                                                                                                    r7 = r18;
                                                                                                                    ag.h context7 = getContext();
                                                                                                                    yc ycVar10 = yc.f5358a;
                                                                                                                    yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context7));
                                                                                                                    Log.d(str, "Verified Paper artifact installed");
                                                                                                                    sg.i iVar12 = f.f3643a;
                                                                                                                    kotlin.jvm.internal.m.c(file5);
                                                                                                                    f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                                                    parentFile = file7.getParentFile();
                                                                                                                    if (parentFile == null) {
                                                                                                                        parentFile = file7;
                                                                                                                    }
                                                                                                                    f.j(file5, parentFile, file7);
                                                                                                                    r7.delete();
                                                                                                                    odVar3.f4516c.remove(gVar.c());
                                                                                                                    return xcVar;
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (CancellationException e16) {
                                                                                                            e = e16;
                                                                                                            throw e;
                                                                                                        } catch (Exception e17) {
                                                                                                            e = e17;
                                                                                                            ug.e0.o(getContext());
                                                                                                            Log.w(str, "Paper installation failed", e);
                                                                                                            odVar3.getClass();
                                                                                                            throw od.f(e);
                                                                                                        } catch (Throwable th3) {
                                                                                                            th = th3;
                                                                                                            r10 = r18;
                                                                                                            r10.delete();
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } catch (Exception e18) {
                                                                                                        e = e18;
                                                                                                        str = str111;
                                                                                                        odVar3 = odVar;
                                                                                                        ug.e0.o(getContext());
                                                                                                        Log.w(str, "Paper installation failed", e);
                                                                                                        odVar3.getClass();
                                                                                                        throw od.f(e);
                                                                                                    }
                                                                                                }
                                                                                            } catch (Exception e19) {
                                                                                                e = e19;
                                                                                                odVar3 = odVar;
                                                                                                str = str8;
                                                                                            }
                                                                                        } catch (CancellationException e20) {
                                                                                            e = e20;
                                                                                            throw e;
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            r10 = r18;
                                                                                            r10.delete();
                                                                                            throw th;
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                } catch (Exception e21) {
                                                                                    e = e21;
                                                                                    odVar3 = odVar;
                                                                                    str = str8;
                                                                                    ug.e0.o(getContext());
                                                                                    Log.w(str, "Paper installation failed", e);
                                                                                    odVar3.getClass();
                                                                                    throw od.f(e);
                                                                                }
                                                                            } catch (Exception e22) {
                                                                                e = e22;
                                                                                str8 = str7;
                                                                                odVar3 = odVar;
                                                                                str = str8;
                                                                                ug.e0.o(getContext());
                                                                                Log.w(str, "Paper installation failed", e);
                                                                                odVar3.getClass();
                                                                                throw od.f(e);
                                                                            }
                                                                        } catch (CancellationException e23) {
                                                                            e = e23;
                                                                            throw e;
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            r10 = r18;
                                                                            r10.delete();
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (CancellationException e24) {
                                                                    e = e24;
                                                                    odVar = odVar3;
                                                                    throw e;
                                                                } catch (Exception e25) {
                                                                    e = e25;
                                                                    str8 = str7;
                                                                    odVar = odVar3;
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    odVar = odVar3;
                                                                    r10 = r18;
                                                                    r10.delete();
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Exception e26) {
                                                            e = e26;
                                                            str = str7;
                                                            r18 = r18;
                                                            odVar3 = odVar3;
                                                            ug.e0.o(getContext());
                                                            Log.w(str, "Paper installation failed", e);
                                                            odVar3.getClass();
                                                            throw od.f(e);
                                                        }
                                                    } catch (CancellationException e27) {
                                                        e = e27;
                                                        throw e;
                                                    } catch (Exception e28) {
                                                        e = e28;
                                                        odVar3 = odVar3;
                                                        str = str2;
                                                        ug.e0.o(getContext());
                                                        Log.w(str, "Paper installation failed", e);
                                                        odVar3.getClass();
                                                        throw od.f(e);
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        r10 = file;
                                                        r10.delete();
                                                        throw th;
                                                    }
                                                } else {
                                                    ycVar = yc.f5358a;
                                                    this.f3892a = str4;
                                                    this.f3893b = str3;
                                                    this.f3894c = file2;
                                                    this.f3895d = file;
                                                    this.f3896e = ycVar;
                                                    this.C = z8;
                                                    this.E = 2;
                                                    objC = od.c(odVar3, "https://fill.papermc.io/v3/projects/paper/versions/" + str4, this);
                                                    if (objC == r10) {
                                                        boolean z15 = z8;
                                                        str6 = str4;
                                                        z10 = z15;
                                                        ycVar.getClass();
                                                        iB = yc.b((String) objC, str6);
                                                        ycVar2 = yc.f5358a;
                                                        this.f3892a = str6;
                                                        this.f3893b = str3;
                                                        this.f3894c = file2;
                                                        this.f3895d = file;
                                                        this.f3896e = ycVar2;
                                                        this.C = z10;
                                                        this.D = iB;
                                                        this.E = 3;
                                                        objC2 = od.c(odVar3, "https://fill.papermc.io/v3/projects/paper/versions/" + str6 + "/builds", this);
                                                        if (objC2 != r10) {
                                                            z11 = z10;
                                                            ycVar3 = ycVar2;
                                                            r18 = file;
                                                            try {
                                                                try {
                                                                    String str20 = (String) objC2;
                                                                    boolean z16 = this.J;
                                                                    try {
                                                                        ycVar3.getClass();
                                                                        xc xcVarF = yc.f(str20, iB, str6, z16);
                                                                        str5 = str6;
                                                                        z8 = z11;
                                                                        file3 = file2;
                                                                        xcVarA = xcVarF;
                                                                        r18 = r18;
                                                                        StringBuilder sb3 = new StringBuilder(str14);
                                                                        sb3.append(str3);
                                                                        sb3.append(' ');
                                                                        sb3.append(str5);
                                                                        str15 = str15;
                                                                        sb3.append(str15);
                                                                        sb3.append(xcVarA.f5277b);
                                                                        sb3.append(", Java ");
                                                                        sb3.append(xcVarA.b());
                                                                        str7 = str2;
                                                                        Log.d(str7, sb3.toString());
                                                                        filesDir = context.getFilesDir();
                                                                        if (!z8) {
                                                                            str8 = str7;
                                                                            odVar = odVar3;
                                                                            jVar = jVar;
                                                                            str10 = str5;
                                                                            file5 = filesDir;
                                                                            r18 = r18;
                                                                            z13 = z8;
                                                                            xcVar = xcVarA;
                                                                            str11 = str3;
                                                                            file6 = file3;
                                                                            zg.d dVar4 = tk.f4953a;
                                                                            fileB = tk.b(context, xcVar);
                                                                            if (!fileB.isFile()) {
                                                                                fileB = null;
                                                                            }
                                                                            if (fileB != null) {
                                                                                sg.i iVar13 = f.f3643a;
                                                                                kotlin.jvm.internal.m.c(file5);
                                                                                f.l(file5, xcVar, fileB);
                                                                                fileB.delete();
                                                                            }
                                                                            sg.i iVar14 = f.f3643a;
                                                                            kotlin.jvm.internal.m.c(file5);
                                                                            if (f.k(file5, xcVar, r18)) {
                                                                                str16 = str8;
                                                                                Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                                                bd bdVar4 = bd.f3307c;
                                                                                l10 = xcVar.f5281f;
                                                                                if (l10 != null) {
                                                                                    jLongValue = l10.longValue();
                                                                                } else {
                                                                                    jLongValue = 0;
                                                                                }
                                                                                cdVar = new cd(bdVar4, jLongValue, xcVar.f5281f, null, 8);
                                                                                str12 = null;
                                                                                this.f3892a = null;
                                                                                this.f3893b = null;
                                                                                this.f3894c = file6;
                                                                                this.f3895d = r18;
                                                                                this.f3896e = xcVar;
                                                                                this.f3897f = file5;
                                                                                this.C = z13;
                                                                                this.E = 5;
                                                                                jVar = jVar;
                                                                                if (jVar.invoke(cdVar, this) != r10) {
                                                                                    xcVar2 = xcVar;
                                                                                    z14 = z13;
                                                                                    file7 = file6;
                                                                                    r17 = r18;
                                                                                    z13 = z14;
                                                                                    xcVar = xcVar2;
                                                                                    str = str16;
                                                                                    odVar3 = odVar;
                                                                                    r18 = r17;
                                                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                    this.f3892a = str12;
                                                                                    this.f3893b = str12;
                                                                                    this.f3894c = file7;
                                                                                    this.f3895d = r18;
                                                                                    this.f3896e = xcVar;
                                                                                    this.f3897f = file5;
                                                                                    this.C = z13;
                                                                                    this.E = 7;
                                                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                                                        r7 = r18;
                                                                                        ag.h context8 = getContext();
                                                                                        yc ycVar11 = yc.f5358a;
                                                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context8));
                                                                                        Log.d(str, "Verified Paper artifact installed");
                                                                                        sg.i iVar15 = f.f3643a;
                                                                                        kotlin.jvm.internal.m.c(file5);
                                                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                        parentFile = file7.getParentFile();
                                                                                        if (parentFile == null) {
                                                                                            parentFile = file7;
                                                                                        }
                                                                                        f.j(file5, parentFile, file7);
                                                                                        r7.delete();
                                                                                        odVar3.f4516c.remove(gVar.c());
                                                                                        return xcVar;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                jVar = jVar;
                                                                                String str112 = str8;
                                                                                str12 = null;
                                                                                odVar2 = this.F;
                                                                                odVar3 = odVar;
                                                                                str = str8;
                                                                                gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                                                this.f3892a = null;
                                                                                this.f3893b = null;
                                                                                this.f3894c = file6;
                                                                                this.f3895d = r18;
                                                                                this.f3896e = xcVar;
                                                                                this.f3897f = file5;
                                                                                this.C = z13;
                                                                                this.E = 6;
                                                                                if (odVar2.h("download", gdVar, this) != r10) {
                                                                                    file7 = file6;
                                                                                    r18 = r18;
                                                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                    this.f3892a = str12;
                                                                                    this.f3893b = str12;
                                                                                    this.f3894c = file7;
                                                                                    this.f3895d = r18;
                                                                                    this.f3896e = xcVar;
                                                                                    this.f3897f = file5;
                                                                                    this.C = z13;
                                                                                    this.E = 7;
                                                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                                                        r7 = r18;
                                                                                        ag.h context9 = getContext();
                                                                                        yc ycVar12 = yc.f5358a;
                                                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context9));
                                                                                        Log.d(str, "Verified Paper artifact installed");
                                                                                        sg.i iVar16 = f.f3643a;
                                                                                        kotlin.jvm.internal.m.c(file5);
                                                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                        parentFile = file7.getParentFile();
                                                                                        if (parentFile == null) {
                                                                                            parentFile = file7;
                                                                                        }
                                                                                        f.j(file5, parentFile, file7);
                                                                                        r7.delete();
                                                                                        odVar3.f4516c.remove(gVar.c());
                                                                                        return xcVar;
                                                                                    }
                                                                                }
                                                                            }
                                                                            break;
                                                                        } else {
                                                                            h0Var = (ug.h0) odVar3.f4517d.get(str5);
                                                                            if (h0Var != null) {
                                                                                str8 = str7;
                                                                                odVar = odVar3;
                                                                                jVar = jVar;
                                                                                r15 = r18;
                                                                                str10 = str5;
                                                                                file5 = filesDir;
                                                                                r18 = r15;
                                                                                z13 = z8;
                                                                                xcVar = xcVarA;
                                                                                str11 = str3;
                                                                                file6 = file3;
                                                                                zg.d dVar5 = tk.f4953a;
                                                                                fileB = tk.b(context, xcVar);
                                                                                if (!fileB.isFile()) {
                                                                                    fileB = null;
                                                                                }
                                                                                if (fileB != null) {
                                                                                    sg.i iVar17 = f.f3643a;
                                                                                    kotlin.jvm.internal.m.c(file5);
                                                                                    f.l(file5, xcVar, fileB);
                                                                                    fileB.delete();
                                                                                }
                                                                                sg.i iVar18 = f.f3643a;
                                                                                kotlin.jvm.internal.m.c(file5);
                                                                                if (f.k(file5, xcVar, r18)) {
                                                                                    str16 = str8;
                                                                                    Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                                                    bd bdVar5 = bd.f3307c;
                                                                                    l10 = xcVar.f5281f;
                                                                                    if (l10 != null) {
                                                                                        jLongValue = l10.longValue();
                                                                                    } else {
                                                                                        jLongValue = 0;
                                                                                    }
                                                                                    cdVar = new cd(bdVar5, jLongValue, xcVar.f5281f, null, 8);
                                                                                    str12 = null;
                                                                                    this.f3892a = null;
                                                                                    this.f3893b = null;
                                                                                    this.f3894c = file6;
                                                                                    this.f3895d = r18;
                                                                                    this.f3896e = xcVar;
                                                                                    this.f3897f = file5;
                                                                                    this.C = z13;
                                                                                    this.E = 5;
                                                                                    jVar = jVar;
                                                                                    if (jVar.invoke(cdVar, this) != r10) {
                                                                                        xcVar2 = xcVar;
                                                                                        z14 = z13;
                                                                                        file7 = file6;
                                                                                        r17 = r18;
                                                                                        z13 = z14;
                                                                                        xcVar = xcVar2;
                                                                                        str = str16;
                                                                                        odVar3 = odVar;
                                                                                        r18 = r17;
                                                                                        Log.d(str, "Download complete; verifying checksum and archive");
                                                                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                        this.f3892a = str12;
                                                                                        this.f3893b = str12;
                                                                                        this.f3894c = file7;
                                                                                        this.f3895d = r18;
                                                                                        this.f3896e = xcVar;
                                                                                        this.f3897f = file5;
                                                                                        this.C = z13;
                                                                                        this.E = 7;
                                                                                        if (jVar.invoke(cdVar2, this) != r10) {
                                                                                            r7 = r18;
                                                                                            ag.h context10 = getContext();
                                                                                            yc ycVar13 = yc.f5358a;
                                                                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context10));
                                                                                            Log.d(str, "Verified Paper artifact installed");
                                                                                            sg.i iVar19 = f.f3643a;
                                                                                            kotlin.jvm.internal.m.c(file5);
                                                                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                            parentFile = file7.getParentFile();
                                                                                            if (parentFile == null) {
                                                                                                parentFile = file7;
                                                                                            }
                                                                                            f.j(file5, parentFile, file7);
                                                                                            r7.delete();
                                                                                            odVar3.f4516c.remove(gVar.c());
                                                                                            return xcVar;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    jVar = jVar;
                                                                                    String str113 = str8;
                                                                                    str12 = null;
                                                                                    odVar2 = this.F;
                                                                                    odVar3 = odVar;
                                                                                    str = str8;
                                                                                    gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                                                    this.f3892a = null;
                                                                                    this.f3893b = null;
                                                                                    this.f3894c = file6;
                                                                                    this.f3895d = r18;
                                                                                    this.f3896e = xcVar;
                                                                                    this.f3897f = file5;
                                                                                    this.C = z13;
                                                                                    this.E = 6;
                                                                                    if (odVar2.h("download", gdVar, this) != r10) {
                                                                                        file7 = file6;
                                                                                        r18 = r18;
                                                                                        Log.d(str, "Download complete; verifying checksum and archive");
                                                                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                        this.f3892a = str12;
                                                                                        this.f3893b = str12;
                                                                                        this.f3894c = file7;
                                                                                        this.f3895d = r18;
                                                                                        this.f3896e = xcVar;
                                                                                        this.f3897f = file5;
                                                                                        this.C = z13;
                                                                                        this.E = 7;
                                                                                        if (jVar.invoke(cdVar2, this) != r10) {
                                                                                            r7 = r18;
                                                                                            ag.h context11 = getContext();
                                                                                            yc ycVar14 = yc.f5358a;
                                                                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context11));
                                                                                            Log.d(str, "Verified Paper artifact installed");
                                                                                            sg.i iVar110 = f.f3643a;
                                                                                            kotlin.jvm.internal.m.c(file5);
                                                                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                            parentFile = file7.getParentFile();
                                                                                            if (parentFile == null) {
                                                                                                parentFile = file7;
                                                                                            }
                                                                                            f.j(file5, parentFile, file7);
                                                                                            r7.delete();
                                                                                            odVar3.f4516c.remove(gVar.c());
                                                                                            return xcVar;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            } else {
                                                                                odVar = odVar3;
                                                                                str8 = str7;
                                                                                af.t3 t3Var2 = new af.t3(h0Var, (ag.c) null, 4);
                                                                                this.f3892a = str5;
                                                                                this.f3893b = str3;
                                                                                this.f3894c = file3;
                                                                                this.f3895d = r18;
                                                                                this.f3896e = xcVarA;
                                                                                this.f3897f = filesDir;
                                                                                this.C = z8;
                                                                                this.D = 0;
                                                                                this.E = 4;
                                                                                str9 = str5;
                                                                                objR = ug.e0.R(180000L, t3Var2, this);
                                                                                if (objR == r10) {
                                                                                    z12 = z8;
                                                                                    str5 = str9;
                                                                                    file4 = filesDir;
                                                                                    r16 = r18;
                                                                                    filesDir = file4;
                                                                                    z8 = z12;
                                                                                    r15 = r16;
                                                                                    str10 = str5;
                                                                                    file5 = filesDir;
                                                                                    r18 = r15;
                                                                                    z13 = z8;
                                                                                    xcVar = xcVarA;
                                                                                    str11 = str3;
                                                                                    file6 = file3;
                                                                                    zg.d dVar6 = tk.f4953a;
                                                                                    fileB = tk.b(context, xcVar);
                                                                                    if (!fileB.isFile()) {
                                                                                        fileB = null;
                                                                                    }
                                                                                    if (fileB != null) {
                                                                                        sg.i iVar111 = f.f3643a;
                                                                                        kotlin.jvm.internal.m.c(file5);
                                                                                        f.l(file5, xcVar, fileB);
                                                                                        fileB.delete();
                                                                                    }
                                                                                    sg.i iVar112 = f.f3643a;
                                                                                    kotlin.jvm.internal.m.c(file5);
                                                                                    if (f.k(file5, xcVar, r18)) {
                                                                                        str16 = str8;
                                                                                        Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                                                        bd bdVar6 = bd.f3307c;
                                                                                        l10 = xcVar.f5281f;
                                                                                        if (l10 != null) {
                                                                                            jLongValue = l10.longValue();
                                                                                        } else {
                                                                                            jLongValue = 0;
                                                                                        }
                                                                                        cdVar = new cd(bdVar6, jLongValue, xcVar.f5281f, null, 8);
                                                                                        str12 = null;
                                                                                        this.f3892a = null;
                                                                                        this.f3893b = null;
                                                                                        this.f3894c = file6;
                                                                                        this.f3895d = r18;
                                                                                        this.f3896e = xcVar;
                                                                                        this.f3897f = file5;
                                                                                        this.C = z13;
                                                                                        this.E = 5;
                                                                                        jVar = jVar;
                                                                                        if (jVar.invoke(cdVar, this) != r10) {
                                                                                            xcVar2 = xcVar;
                                                                                            z14 = z13;
                                                                                            file7 = file6;
                                                                                            r17 = r18;
                                                                                            z13 = z14;
                                                                                            xcVar = xcVar2;
                                                                                            str = str16;
                                                                                            odVar3 = odVar;
                                                                                            r18 = r17;
                                                                                            Log.d(str, "Download complete; verifying checksum and archive");
                                                                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                            this.f3892a = str12;
                                                                                            this.f3893b = str12;
                                                                                            this.f3894c = file7;
                                                                                            this.f3895d = r18;
                                                                                            this.f3896e = xcVar;
                                                                                            this.f3897f = file5;
                                                                                            this.C = z13;
                                                                                            this.E = 7;
                                                                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                                                                r7 = r18;
                                                                                                ag.h context12 = getContext();
                                                                                                yc ycVar15 = yc.f5358a;
                                                                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context12));
                                                                                                Log.d(str, "Verified Paper artifact installed");
                                                                                                sg.i iVar113 = f.f3643a;
                                                                                                kotlin.jvm.internal.m.c(file5);
                                                                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                                parentFile = file7.getParentFile();
                                                                                                if (parentFile == null) {
                                                                                                    parentFile = file7;
                                                                                                }
                                                                                                f.j(file5, parentFile, file7);
                                                                                                r7.delete();
                                                                                                odVar3.f4516c.remove(gVar.c());
                                                                                                return xcVar;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        jVar = jVar;
                                                                                        String str114 = str8;
                                                                                        str12 = null;
                                                                                        odVar2 = this.F;
                                                                                        odVar3 = odVar;
                                                                                        str = str8;
                                                                                        gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                                                        this.f3892a = null;
                                                                                        this.f3893b = null;
                                                                                        this.f3894c = file6;
                                                                                        this.f3895d = r18;
                                                                                        this.f3896e = xcVar;
                                                                                        this.f3897f = file5;
                                                                                        this.C = z13;
                                                                                        this.E = 6;
                                                                                        if (odVar2.h("download", gdVar, this) != r10) {
                                                                                            file7 = file6;
                                                                                            r18 = r18;
                                                                                            Log.d(str, "Download complete; verifying checksum and archive");
                                                                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                                            this.f3892a = str12;
                                                                                            this.f3893b = str12;
                                                                                            this.f3894c = file7;
                                                                                            this.f3895d = r18;
                                                                                            this.f3896e = xcVar;
                                                                                            this.f3897f = file5;
                                                                                            this.C = z13;
                                                                                            this.E = 7;
                                                                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                                                                r7 = r18;
                                                                                                ag.h context13 = getContext();
                                                                                                yc ycVar16 = yc.f5358a;
                                                                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context13));
                                                                                                Log.d(str, "Verified Paper artifact installed");
                                                                                                sg.i iVar114 = f.f3643a;
                                                                                                kotlin.jvm.internal.m.c(file5);
                                                                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                                                parentFile = file7.getParentFile();
                                                                                                if (parentFile == null) {
                                                                                                    parentFile = file7;
                                                                                                }
                                                                                                f.j(file5, parentFile, file7);
                                                                                                r7.delete();
                                                                                                odVar3.f4516c.remove(gVar.c());
                                                                                                return xcVar;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (CancellationException e29) {
                                                                        e = e29;
                                                                        throw e;
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        r10 = r18;
                                                                        r10.delete();
                                                                        throw th;
                                                                    }
                                                                } catch (Exception e30) {
                                                                    e = e30;
                                                                    odVar3 = odVar3;
                                                                    str = str2;
                                                                    ug.e0.o(getContext());
                                                                    Log.w(str, "Paper installation failed", e);
                                                                    odVar3.getClass();
                                                                    throw od.f(e);
                                                                }
                                                            } catch (CancellationException e31) {
                                                                e = e31;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            return r10;
                                        } catch (CancellationException e32) {
                                            e = e32;
                                        } catch (Exception e33) {
                                            e = e33;
                                            str = str2;
                                        } catch (Throwable th9) {
                                            th = th9;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    gVar = gVar2;
                                }
                                r11 = odVar3;
                                r11.f4516c.remove(gVar.c());
                                throw th;
                            case 1:
                                boolean z17 = this.C;
                                File file8 = this.f3895d;
                                file2 = this.f3894c;
                                str3 = this.f3893b;
                                String str21 = this.f3892a;
                                try {
                                    n5.y(obj);
                                    str4 = str21;
                                    file = file8;
                                    gVar = gVar2;
                                    z8 = z17;
                                    str2 = "McHostPaper";
                                    if (z8) {
                                        r18 = file;
                                        file3 = file2;
                                        str5 = str4;
                                        xcVarA = df.a(str4, df.f3539a.b(context));
                                        StringBuilder sb4 = new StringBuilder(str14);
                                        sb4.append(str3);
                                        sb4.append(' ');
                                        sb4.append(str5);
                                        str15 = str15;
                                        sb4.append(str15);
                                        sb4.append(xcVarA.f5277b);
                                        sb4.append(", Java ");
                                        sb4.append(xcVarA.b());
                                        str7 = str2;
                                        Log.d(str7, sb4.toString());
                                        filesDir = context.getFilesDir();
                                        if (!z8) {
                                            str8 = str7;
                                            odVar = odVar3;
                                            jVar = jVar;
                                            str10 = str5;
                                            file5 = filesDir;
                                            r18 = r18;
                                            z13 = z8;
                                            xcVar = xcVarA;
                                            str11 = str3;
                                            file6 = file3;
                                            zg.d dVar7 = tk.f4953a;
                                            fileB = tk.b(context, xcVar);
                                            if (!fileB.isFile()) {
                                                fileB = null;
                                            }
                                            if (fileB != null) {
                                                sg.i iVar115 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, fileB);
                                                fileB.delete();
                                                break;
                                            }
                                            sg.i iVar116 = f.f3643a;
                                            kotlin.jvm.internal.m.c(file5);
                                            if (f.k(file5, xcVar, r18)) {
                                                str16 = str8;
                                                Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                bd bdVar7 = bd.f3307c;
                                                l10 = xcVar.f5281f;
                                                if (l10 != null) {
                                                    jLongValue = l10.longValue();
                                                } else {
                                                    jLongValue = 0;
                                                }
                                                cdVar = new cd(bdVar7, jLongValue, xcVar.f5281f, null, 8);
                                                str12 = null;
                                                this.f3892a = null;
                                                this.f3893b = null;
                                                this.f3894c = file6;
                                                this.f3895d = r18;
                                                this.f3896e = xcVar;
                                                this.f3897f = file5;
                                                this.C = z13;
                                                this.E = 5;
                                                jVar = jVar;
                                                if (jVar.invoke(cdVar, this) != r10) {
                                                    xcVar2 = xcVar;
                                                    z14 = z13;
                                                    file7 = file6;
                                                    r17 = r18;
                                                    z13 = z14;
                                                    xcVar = xcVar2;
                                                    str = str16;
                                                    odVar3 = odVar;
                                                    r18 = r17;
                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                    this.f3892a = str12;
                                                    this.f3893b = str12;
                                                    this.f3894c = file7;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 7;
                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                        r7 = r18;
                                                        ag.h context14 = getContext();
                                                        yc ycVar17 = yc.f5358a;
                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context14));
                                                        Log.d(str, "Verified Paper artifact installed");
                                                        sg.i iVar117 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                        parentFile = file7.getParentFile();
                                                        if (parentFile == null) {
                                                            parentFile = file7;
                                                        }
                                                        f.j(file5, parentFile, file7);
                                                        r7.delete();
                                                        odVar3.f4516c.remove(gVar.c());
                                                        return xcVar;
                                                    }
                                                }
                                            } else {
                                                jVar = jVar;
                                                String str115 = str8;
                                                str12 = null;
                                                odVar2 = this.F;
                                                odVar3 = odVar;
                                                str = str8;
                                                gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                this.f3892a = null;
                                                this.f3893b = null;
                                                this.f3894c = file6;
                                                this.f3895d = r18;
                                                this.f3896e = xcVar;
                                                this.f3897f = file5;
                                                this.C = z13;
                                                this.E = 6;
                                                if (odVar2.h("download", gdVar, this) != r10) {
                                                    file7 = file6;
                                                    r18 = r18;
                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                    this.f3892a = str12;
                                                    this.f3893b = str12;
                                                    this.f3894c = file7;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 7;
                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                        r7 = r18;
                                                        ag.h context15 = getContext();
                                                        yc ycVar18 = yc.f5358a;
                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context15));
                                                        Log.d(str, "Verified Paper artifact installed");
                                                        sg.i iVar118 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                        parentFile = file7.getParentFile();
                                                        if (parentFile == null) {
                                                            parentFile = file7;
                                                        }
                                                        f.j(file5, parentFile, file7);
                                                        r7.delete();
                                                        odVar3.f4516c.remove(gVar.c());
                                                        return xcVar;
                                                    }
                                                }
                                            }
                                            return r10;
                                        }
                                        h0Var = (ug.h0) odVar3.f4517d.get(str5);
                                        if (h0Var != null) {
                                            str8 = str7;
                                            odVar = odVar3;
                                            jVar = jVar;
                                            r15 = r18;
                                            str10 = str5;
                                            file5 = filesDir;
                                            r18 = r15;
                                            z13 = z8;
                                            xcVar = xcVarA;
                                            str11 = str3;
                                            file6 = file3;
                                            zg.d dVar8 = tk.f4953a;
                                            fileB = tk.b(context, xcVar);
                                            if (!fileB.isFile()) {
                                                fileB = null;
                                            }
                                            if (fileB != null) {
                                                sg.i iVar119 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, fileB);
                                                fileB.delete();
                                                break;
                                            }
                                            sg.i iVar1110 = f.f3643a;
                                            kotlin.jvm.internal.m.c(file5);
                                            if (f.k(file5, xcVar, r18)) {
                                                str16 = str8;
                                                Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                bd bdVar8 = bd.f3307c;
                                                l10 = xcVar.f5281f;
                                                if (l10 != null) {
                                                    jLongValue = l10.longValue();
                                                } else {
                                                    jLongValue = 0;
                                                }
                                                cdVar = new cd(bdVar8, jLongValue, xcVar.f5281f, null, 8);
                                                str12 = null;
                                                this.f3892a = null;
                                                this.f3893b = null;
                                                this.f3894c = file6;
                                                this.f3895d = r18;
                                                this.f3896e = xcVar;
                                                this.f3897f = file5;
                                                this.C = z13;
                                                this.E = 5;
                                                jVar = jVar;
                                                if (jVar.invoke(cdVar, this) != r10) {
                                                    xcVar2 = xcVar;
                                                    z14 = z13;
                                                    file7 = file6;
                                                    r17 = r18;
                                                    z13 = z14;
                                                    xcVar = xcVar2;
                                                    str = str16;
                                                    odVar3 = odVar;
                                                    r18 = r17;
                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                    this.f3892a = str12;
                                                    this.f3893b = str12;
                                                    this.f3894c = file7;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 7;
                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                        r7 = r18;
                                                        ag.h context16 = getContext();
                                                        yc ycVar19 = yc.f5358a;
                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context16));
                                                        Log.d(str, "Verified Paper artifact installed");
                                                        sg.i iVar1111 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                        parentFile = file7.getParentFile();
                                                        if (parentFile == null) {
                                                            parentFile = file7;
                                                        }
                                                        f.j(file5, parentFile, file7);
                                                        r7.delete();
                                                        odVar3.f4516c.remove(gVar.c());
                                                        return xcVar;
                                                    }
                                                }
                                            } else {
                                                jVar = jVar;
                                                String str116 = str8;
                                                str12 = null;
                                                odVar2 = this.F;
                                                odVar3 = odVar;
                                                str = str8;
                                                gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                this.f3892a = null;
                                                this.f3893b = null;
                                                this.f3894c = file6;
                                                this.f3895d = r18;
                                                this.f3896e = xcVar;
                                                this.f3897f = file5;
                                                this.C = z13;
                                                this.E = 6;
                                                if (odVar2.h("download", gdVar, this) != r10) {
                                                    file7 = file6;
                                                    r18 = r18;
                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                    this.f3892a = str12;
                                                    this.f3893b = str12;
                                                    this.f3894c = file7;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 7;
                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                        r7 = r18;
                                                        ag.h context17 = getContext();
                                                        yc ycVar110 = yc.f5358a;
                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context17));
                                                        Log.d(str, "Verified Paper artifact installed");
                                                        sg.i iVar1112 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                        parentFile = file7.getParentFile();
                                                        if (parentFile == null) {
                                                            parentFile = file7;
                                                        }
                                                        f.j(file5, parentFile, file7);
                                                        r7.delete();
                                                        odVar3.f4516c.remove(gVar.c());
                                                        return xcVar;
                                                    }
                                                }
                                            }
                                            return r10;
                                        }
                                        odVar = odVar3;
                                        str8 = str7;
                                        af.t3 t3Var3 = new af.t3(h0Var, (ag.c) null, 4);
                                        this.f3892a = str5;
                                        this.f3893b = str3;
                                        this.f3894c = file3;
                                        this.f3895d = r18;
                                        this.f3896e = xcVarA;
                                        this.f3897f = filesDir;
                                        this.C = z8;
                                        this.D = 0;
                                        this.E = 4;
                                        str9 = str5;
                                        objR = ug.e0.R(180000L, t3Var3, this);
                                        if (objR == r10) {
                                            z12 = z8;
                                            str5 = str9;
                                            file4 = filesDir;
                                            r16 = r18;
                                            filesDir = file4;
                                            z8 = z12;
                                            r15 = r16;
                                            str10 = str5;
                                            file5 = filesDir;
                                            r18 = r15;
                                            z13 = z8;
                                            xcVar = xcVarA;
                                            str11 = str3;
                                            file6 = file3;
                                            zg.d dVar9 = tk.f4953a;
                                            fileB = tk.b(context, xcVar);
                                            if (!fileB.isFile()) {
                                                fileB = null;
                                            }
                                            if (fileB != null) {
                                                sg.i iVar1113 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, fileB);
                                                fileB.delete();
                                            }
                                            sg.i iVar1114 = f.f3643a;
                                            kotlin.jvm.internal.m.c(file5);
                                            if (f.k(file5, xcVar, r18)) {
                                                str16 = str8;
                                                Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                bd bdVar9 = bd.f3307c;
                                                l10 = xcVar.f5281f;
                                                if (l10 != null) {
                                                    jLongValue = l10.longValue();
                                                } else {
                                                    jLongValue = 0;
                                                }
                                                cdVar = new cd(bdVar9, jLongValue, xcVar.f5281f, null, 8);
                                                str12 = null;
                                                this.f3892a = null;
                                                this.f3893b = null;
                                                this.f3894c = file6;
                                                this.f3895d = r18;
                                                this.f3896e = xcVar;
                                                this.f3897f = file5;
                                                this.C = z13;
                                                this.E = 5;
                                                jVar = jVar;
                                                if (jVar.invoke(cdVar, this) != r10) {
                                                    xcVar2 = xcVar;
                                                    z14 = z13;
                                                    file7 = file6;
                                                    r17 = r18;
                                                    z13 = z14;
                                                    xcVar = xcVar2;
                                                    str = str16;
                                                    odVar3 = odVar;
                                                    r18 = r17;
                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                    this.f3892a = str12;
                                                    this.f3893b = str12;
                                                    this.f3894c = file7;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 7;
                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                        r7 = r18;
                                                        ag.h context18 = getContext();
                                                        yc ycVar111 = yc.f5358a;
                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context18));
                                                        Log.d(str, "Verified Paper artifact installed");
                                                        sg.i iVar1115 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                        parentFile = file7.getParentFile();
                                                        if (parentFile == null) {
                                                            parentFile = file7;
                                                        }
                                                        f.j(file5, parentFile, file7);
                                                        r7.delete();
                                                        odVar3.f4516c.remove(gVar.c());
                                                        return xcVar;
                                                    }
                                                }
                                            } else {
                                                jVar = jVar;
                                                String str117 = str8;
                                                str12 = null;
                                                odVar2 = this.F;
                                                odVar3 = odVar;
                                                str = str8;
                                                gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                this.f3892a = null;
                                                this.f3893b = null;
                                                this.f3894c = file6;
                                                this.f3895d = r18;
                                                this.f3896e = xcVar;
                                                this.f3897f = file5;
                                                this.C = z13;
                                                this.E = 6;
                                                if (odVar2.h("download", gdVar, this) != r10) {
                                                    file7 = file6;
                                                    r18 = r18;
                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                    this.f3892a = str12;
                                                    this.f3893b = str12;
                                                    this.f3894c = file7;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 7;
                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                        r7 = r18;
                                                        ag.h context19 = getContext();
                                                        yc ycVar112 = yc.f5358a;
                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context19));
                                                        Log.d(str, "Verified Paper artifact installed");
                                                        sg.i iVar1116 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                        parentFile = file7.getParentFile();
                                                        if (parentFile == null) {
                                                            parentFile = file7;
                                                        }
                                                        f.j(file5, parentFile, file7);
                                                        r7.delete();
                                                        odVar3.f4516c.remove(gVar.c());
                                                        return xcVar;
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        return r10;
                                    }
                                    ycVar = yc.f5358a;
                                    this.f3892a = str4;
                                    this.f3893b = str3;
                                    this.f3894c = file2;
                                    this.f3895d = file;
                                    this.f3896e = ycVar;
                                    this.C = z8;
                                    this.E = 2;
                                    objC = od.c(odVar3, "https://fill.papermc.io/v3/projects/paper/versions/" + str4, this);
                                    if (objC == r10) {
                                        boolean z18 = z8;
                                        str6 = str4;
                                        z10 = z18;
                                        ycVar.getClass();
                                        iB = yc.b((String) objC, str6);
                                        ycVar2 = yc.f5358a;
                                        this.f3892a = str6;
                                        this.f3893b = str3;
                                        this.f3894c = file2;
                                        this.f3895d = file;
                                        this.f3896e = ycVar2;
                                        this.C = z10;
                                        this.D = iB;
                                        this.E = 3;
                                        objC2 = od.c(odVar3, "https://fill.papermc.io/v3/projects/paper/versions/" + str6 + "/builds", this);
                                        if (objC2 != r10) {
                                            z11 = z10;
                                            ycVar3 = ycVar2;
                                            r18 = file;
                                            String str22 = (String) objC2;
                                            boolean z19 = this.J;
                                            ycVar3.getClass();
                                            xc xcVarF2 = yc.f(str22, iB, str6, z19);
                                            str5 = str6;
                                            z8 = z11;
                                            file3 = file2;
                                            xcVarA = xcVarF2;
                                            r18 = r18;
                                            StringBuilder sb5 = new StringBuilder(str14);
                                            sb5.append(str3);
                                            sb5.append(' ');
                                            sb5.append(str5);
                                            str15 = str15;
                                            sb5.append(str15);
                                            sb5.append(xcVarA.f5277b);
                                            sb5.append(", Java ");
                                            sb5.append(xcVarA.b());
                                            str7 = str2;
                                            Log.d(str7, sb5.toString());
                                            filesDir = context.getFilesDir();
                                            if (!z8) {
                                                str8 = str7;
                                                odVar = odVar3;
                                                jVar = jVar;
                                                str10 = str5;
                                                file5 = filesDir;
                                                r18 = r18;
                                                z13 = z8;
                                                xcVar = xcVarA;
                                                str11 = str3;
                                                file6 = file3;
                                                zg.d dVar10 = tk.f4953a;
                                                fileB = tk.b(context, xcVar);
                                                if (!fileB.isFile()) {
                                                    fileB = null;
                                                }
                                                if (fileB != null) {
                                                    sg.i iVar1117 = f.f3643a;
                                                    kotlin.jvm.internal.m.c(file5);
                                                    f.l(file5, xcVar, fileB);
                                                    fileB.delete();
                                                }
                                                sg.i iVar1118 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                if (f.k(file5, xcVar, r18)) {
                                                    str16 = str8;
                                                    Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                    bd bdVar10 = bd.f3307c;
                                                    l10 = xcVar.f5281f;
                                                    if (l10 != null) {
                                                        jLongValue = l10.longValue();
                                                    } else {
                                                        jLongValue = 0;
                                                    }
                                                    cdVar = new cd(bdVar10, jLongValue, xcVar.f5281f, null, 8);
                                                    str12 = null;
                                                    this.f3892a = null;
                                                    this.f3893b = null;
                                                    this.f3894c = file6;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 5;
                                                    jVar = jVar;
                                                    if (jVar.invoke(cdVar, this) != r10) {
                                                        xcVar2 = xcVar;
                                                        z14 = z13;
                                                        file7 = file6;
                                                        r17 = r18;
                                                        z13 = z14;
                                                        xcVar = xcVar2;
                                                        str = str16;
                                                        odVar3 = odVar;
                                                        r18 = r17;
                                                        Log.d(str, "Download complete; verifying checksum and archive");
                                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                        this.f3892a = str12;
                                                        this.f3893b = str12;
                                                        this.f3894c = file7;
                                                        this.f3895d = r18;
                                                        this.f3896e = xcVar;
                                                        this.f3897f = file5;
                                                        this.C = z13;
                                                        this.E = 7;
                                                        if (jVar.invoke(cdVar2, this) != r10) {
                                                            r7 = r18;
                                                            ag.h context110 = getContext();
                                                            yc ycVar113 = yc.f5358a;
                                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context110));
                                                            Log.d(str, "Verified Paper artifact installed");
                                                            sg.i iVar1119 = f.f3643a;
                                                            kotlin.jvm.internal.m.c(file5);
                                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                                            parentFile = file7.getParentFile();
                                                            if (parentFile == null) {
                                                                parentFile = file7;
                                                            }
                                                            f.j(file5, parentFile, file7);
                                                            r7.delete();
                                                            odVar3.f4516c.remove(gVar.c());
                                                            return xcVar;
                                                        }
                                                    }
                                                } else {
                                                    jVar = jVar;
                                                    String str118 = str8;
                                                    str12 = null;
                                                    odVar2 = this.F;
                                                    odVar3 = odVar;
                                                    str = str8;
                                                    gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                    this.f3892a = null;
                                                    this.f3893b = null;
                                                    this.f3894c = file6;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 6;
                                                    if (odVar2.h("download", gdVar, this) != r10) {
                                                        file7 = file6;
                                                        r18 = r18;
                                                        Log.d(str, "Download complete; verifying checksum and archive");
                                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                        this.f3892a = str12;
                                                        this.f3893b = str12;
                                                        this.f3894c = file7;
                                                        this.f3895d = r18;
                                                        this.f3896e = xcVar;
                                                        this.f3897f = file5;
                                                        this.C = z13;
                                                        this.E = 7;
                                                        if (jVar.invoke(cdVar2, this) != r10) {
                                                            r7 = r18;
                                                            ag.h context111 = getContext();
                                                            yc ycVar114 = yc.f5358a;
                                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context111));
                                                            Log.d(str, "Verified Paper artifact installed");
                                                            sg.i iVar11110 = f.f3643a;
                                                            kotlin.jvm.internal.m.c(file5);
                                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                                            parentFile = file7.getParentFile();
                                                            if (parentFile == null) {
                                                                parentFile = file7;
                                                            }
                                                            f.j(file5, parentFile, file7);
                                                            r7.delete();
                                                            odVar3.f4516c.remove(gVar.c());
                                                            return xcVar;
                                                        }
                                                    }
                                                }
                                                break;
                                            } else {
                                                h0Var = (ug.h0) odVar3.f4517d.get(str5);
                                                if (h0Var != null) {
                                                    str8 = str7;
                                                    odVar = odVar3;
                                                    jVar = jVar;
                                                    r15 = r18;
                                                    str10 = str5;
                                                    file5 = filesDir;
                                                    r18 = r15;
                                                    z13 = z8;
                                                    xcVar = xcVarA;
                                                    str11 = str3;
                                                    file6 = file3;
                                                    zg.d dVar11 = tk.f4953a;
                                                    fileB = tk.b(context, xcVar);
                                                    if (!fileB.isFile()) {
                                                        fileB = null;
                                                    }
                                                    if (fileB != null) {
                                                        sg.i iVar11111 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, fileB);
                                                        fileB.delete();
                                                    }
                                                    sg.i iVar11112 = f.f3643a;
                                                    kotlin.jvm.internal.m.c(file5);
                                                    if (f.k(file5, xcVar, r18)) {
                                                        str16 = str8;
                                                        Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                        bd bdVar11 = bd.f3307c;
                                                        l10 = xcVar.f5281f;
                                                        if (l10 != null) {
                                                            jLongValue = l10.longValue();
                                                        } else {
                                                            jLongValue = 0;
                                                        }
                                                        cdVar = new cd(bdVar11, jLongValue, xcVar.f5281f, null, 8);
                                                        str12 = null;
                                                        this.f3892a = null;
                                                        this.f3893b = null;
                                                        this.f3894c = file6;
                                                        this.f3895d = r18;
                                                        this.f3896e = xcVar;
                                                        this.f3897f = file5;
                                                        this.C = z13;
                                                        this.E = 5;
                                                        jVar = jVar;
                                                        if (jVar.invoke(cdVar, this) != r10) {
                                                            xcVar2 = xcVar;
                                                            z14 = z13;
                                                            file7 = file6;
                                                            r17 = r18;
                                                            z13 = z14;
                                                            xcVar = xcVar2;
                                                            str = str16;
                                                            odVar3 = odVar;
                                                            r18 = r17;
                                                            Log.d(str, "Download complete; verifying checksum and archive");
                                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                            this.f3892a = str12;
                                                            this.f3893b = str12;
                                                            this.f3894c = file7;
                                                            this.f3895d = r18;
                                                            this.f3896e = xcVar;
                                                            this.f3897f = file5;
                                                            this.C = z13;
                                                            this.E = 7;
                                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                                r7 = r18;
                                                                ag.h context112 = getContext();
                                                                yc ycVar115 = yc.f5358a;
                                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context112));
                                                                Log.d(str, "Verified Paper artifact installed");
                                                                sg.i iVar11113 = f.f3643a;
                                                                kotlin.jvm.internal.m.c(file5);
                                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                parentFile = file7.getParentFile();
                                                                if (parentFile == null) {
                                                                    parentFile = file7;
                                                                }
                                                                f.j(file5, parentFile, file7);
                                                                r7.delete();
                                                                odVar3.f4516c.remove(gVar.c());
                                                                return xcVar;
                                                            }
                                                        }
                                                    } else {
                                                        jVar = jVar;
                                                        String str119 = str8;
                                                        str12 = null;
                                                        odVar2 = this.F;
                                                        odVar3 = odVar;
                                                        str = str8;
                                                        gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                        this.f3892a = null;
                                                        this.f3893b = null;
                                                        this.f3894c = file6;
                                                        this.f3895d = r18;
                                                        this.f3896e = xcVar;
                                                        this.f3897f = file5;
                                                        this.C = z13;
                                                        this.E = 6;
                                                        if (odVar2.h("download", gdVar, this) != r10) {
                                                            file7 = file6;
                                                            r18 = r18;
                                                            Log.d(str, "Download complete; verifying checksum and archive");
                                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                            this.f3892a = str12;
                                                            this.f3893b = str12;
                                                            this.f3894c = file7;
                                                            this.f3895d = r18;
                                                            this.f3896e = xcVar;
                                                            this.f3897f = file5;
                                                            this.C = z13;
                                                            this.E = 7;
                                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                                r7 = r18;
                                                                ag.h context113 = getContext();
                                                                yc ycVar116 = yc.f5358a;
                                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context113));
                                                                Log.d(str, "Verified Paper artifact installed");
                                                                sg.i iVar11114 = f.f3643a;
                                                                kotlin.jvm.internal.m.c(file5);
                                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                parentFile = file7.getParentFile();
                                                                if (parentFile == null) {
                                                                    parentFile = file7;
                                                                }
                                                                f.j(file5, parentFile, file7);
                                                                r7.delete();
                                                                odVar3.f4516c.remove(gVar.c());
                                                                return xcVar;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                } else {
                                                    odVar = odVar3;
                                                    str8 = str7;
                                                    af.t3 t3Var4 = new af.t3(h0Var, (ag.c) null, 4);
                                                    this.f3892a = str5;
                                                    this.f3893b = str3;
                                                    this.f3894c = file3;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVarA;
                                                    this.f3897f = filesDir;
                                                    this.C = z8;
                                                    this.D = 0;
                                                    this.E = 4;
                                                    str9 = str5;
                                                    objR = ug.e0.R(180000L, t3Var4, this);
                                                    if (objR == r10) {
                                                        z12 = z8;
                                                        str5 = str9;
                                                        file4 = filesDir;
                                                        r16 = r18;
                                                        filesDir = file4;
                                                        z8 = z12;
                                                        r15 = r16;
                                                        str10 = str5;
                                                        file5 = filesDir;
                                                        r18 = r15;
                                                        z13 = z8;
                                                        xcVar = xcVarA;
                                                        str11 = str3;
                                                        file6 = file3;
                                                        zg.d dVar12 = tk.f4953a;
                                                        fileB = tk.b(context, xcVar);
                                                        if (!fileB.isFile()) {
                                                            fileB = null;
                                                        }
                                                        if (fileB != null) {
                                                            sg.i iVar11115 = f.f3643a;
                                                            kotlin.jvm.internal.m.c(file5);
                                                            f.l(file5, xcVar, fileB);
                                                            fileB.delete();
                                                        }
                                                        sg.i iVar11116 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        if (f.k(file5, xcVar, r18)) {
                                                            str16 = str8;
                                                            Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                            bd bdVar12 = bd.f3307c;
                                                            l10 = xcVar.f5281f;
                                                            if (l10 != null) {
                                                                jLongValue = l10.longValue();
                                                            } else {
                                                                jLongValue = 0;
                                                            }
                                                            cdVar = new cd(bdVar12, jLongValue, xcVar.f5281f, null, 8);
                                                            str12 = null;
                                                            this.f3892a = null;
                                                            this.f3893b = null;
                                                            this.f3894c = file6;
                                                            this.f3895d = r18;
                                                            this.f3896e = xcVar;
                                                            this.f3897f = file5;
                                                            this.C = z13;
                                                            this.E = 5;
                                                            jVar = jVar;
                                                            if (jVar.invoke(cdVar, this) != r10) {
                                                                xcVar2 = xcVar;
                                                                z14 = z13;
                                                                file7 = file6;
                                                                r17 = r18;
                                                                z13 = z14;
                                                                xcVar = xcVar2;
                                                                str = str16;
                                                                odVar3 = odVar;
                                                                r18 = r17;
                                                                Log.d(str, "Download complete; verifying checksum and archive");
                                                                cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                this.f3892a = str12;
                                                                this.f3893b = str12;
                                                                this.f3894c = file7;
                                                                this.f3895d = r18;
                                                                this.f3896e = xcVar;
                                                                this.f3897f = file5;
                                                                this.C = z13;
                                                                this.E = 7;
                                                                if (jVar.invoke(cdVar2, this) != r10) {
                                                                    r7 = r18;
                                                                    ag.h context114 = getContext();
                                                                    yc ycVar117 = yc.f5358a;
                                                                    yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context114));
                                                                    Log.d(str, "Verified Paper artifact installed");
                                                                    sg.i iVar11117 = f.f3643a;
                                                                    kotlin.jvm.internal.m.c(file5);
                                                                    f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                    parentFile = file7.getParentFile();
                                                                    if (parentFile == null) {
                                                                        parentFile = file7;
                                                                    }
                                                                    f.j(file5, parentFile, file7);
                                                                    r7.delete();
                                                                    odVar3.f4516c.remove(gVar.c());
                                                                    return xcVar;
                                                                }
                                                            }
                                                        } else {
                                                            jVar = jVar;
                                                            String str1110 = str8;
                                                            str12 = null;
                                                            odVar2 = this.F;
                                                            odVar3 = odVar;
                                                            str = str8;
                                                            gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                            this.f3892a = null;
                                                            this.f3893b = null;
                                                            this.f3894c = file6;
                                                            this.f3895d = r18;
                                                            this.f3896e = xcVar;
                                                            this.f3897f = file5;
                                                            this.C = z13;
                                                            this.E = 6;
                                                            if (odVar2.h("download", gdVar, this) != r10) {
                                                                file7 = file6;
                                                                r18 = r18;
                                                                Log.d(str, "Download complete; verifying checksum and archive");
                                                                cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                                this.f3892a = str12;
                                                                this.f3893b = str12;
                                                                this.f3894c = file7;
                                                                this.f3895d = r18;
                                                                this.f3896e = xcVar;
                                                                this.f3897f = file5;
                                                                this.C = z13;
                                                                this.E = 7;
                                                                if (jVar.invoke(cdVar2, this) != r10) {
                                                                    r7 = r18;
                                                                    ag.h context115 = getContext();
                                                                    yc ycVar118 = yc.f5358a;
                                                                    yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context115));
                                                                    Log.d(str, "Verified Paper artifact installed");
                                                                    sg.i iVar11118 = f.f3643a;
                                                                    kotlin.jvm.internal.m.c(file5);
                                                                    f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                    parentFile = file7.getParentFile();
                                                                    if (parentFile == null) {
                                                                        parentFile = file7;
                                                                    }
                                                                    f.j(file5, parentFile, file7);
                                                                    r7.delete();
                                                                    odVar3.f4516c.remove(gVar.c());
                                                                    return xcVar;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return r10;
                                } catch (CancellationException e34) {
                                    e = e34;
                                    throw e;
                                } catch (Exception e35) {
                                    e = e35;
                                    str = "McHostPaper";
                                    odVar3 = odVar3;
                                    ug.e0.o(getContext());
                                    Log.w(str, "Paper installation failed", e);
                                    odVar3.getClass();
                                    throw od.f(e);
                                } catch (Throwable th12) {
                                    th = th12;
                                    obj2 = file8;
                                    r10 = obj2;
                                    r10.delete();
                                    throw th;
                                }
                            case 2:
                                boolean z20 = this.C;
                                ycVar = (yc) this.f3896e;
                                File file9 = this.f3895d;
                                File file10 = this.f3894c;
                                String str23 = this.f3893b;
                                str6 = this.f3892a;
                                try {
                                    n5.y(obj);
                                    str14 = "Resolved ";
                                    str15 = " build ";
                                    file = file9;
                                    gVar = gVar2;
                                    file2 = file10;
                                    str3 = str23;
                                    objC = obj;
                                    str13 = "Reusing stored ";
                                    z10 = z20;
                                    str2 = "McHostPaper";
                                    ycVar.getClass();
                                    iB = yc.b((String) objC, str6);
                                    ycVar2 = yc.f5358a;
                                    this.f3892a = str6;
                                    this.f3893b = str3;
                                    this.f3894c = file2;
                                    this.f3895d = file;
                                    this.f3896e = ycVar2;
                                    this.C = z10;
                                    this.D = iB;
                                    this.E = 3;
                                    objC2 = od.c(odVar3, "https://fill.papermc.io/v3/projects/paper/versions/" + str6 + "/builds", this);
                                    if (objC2 != r10) {
                                        z11 = z10;
                                        ycVar3 = ycVar2;
                                        r18 = file;
                                        String str24 = (String) objC2;
                                        boolean z110 = this.J;
                                        ycVar3.getClass();
                                        xc xcVarF3 = yc.f(str24, iB, str6, z110);
                                        str5 = str6;
                                        z8 = z11;
                                        file3 = file2;
                                        xcVarA = xcVarF3;
                                        r18 = r18;
                                        StringBuilder sb6 = new StringBuilder(str14);
                                        sb6.append(str3);
                                        sb6.append(' ');
                                        sb6.append(str5);
                                        str15 = str15;
                                        sb6.append(str15);
                                        sb6.append(xcVarA.f5277b);
                                        sb6.append(", Java ");
                                        sb6.append(xcVarA.b());
                                        str7 = str2;
                                        Log.d(str7, sb6.toString());
                                        filesDir = context.getFilesDir();
                                        if (!z8) {
                                            str8 = str7;
                                            odVar = odVar3;
                                            jVar = jVar;
                                            str10 = str5;
                                            file5 = filesDir;
                                            r18 = r18;
                                            z13 = z8;
                                            xcVar = xcVarA;
                                            str11 = str3;
                                            file6 = file3;
                                            zg.d dVar13 = tk.f4953a;
                                            fileB = tk.b(context, xcVar);
                                            if (!fileB.isFile()) {
                                                fileB = null;
                                            }
                                            if (fileB != null) {
                                                sg.i iVar11119 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, fileB);
                                                fileB.delete();
                                            }
                                            sg.i iVar111110 = f.f3643a;
                                            kotlin.jvm.internal.m.c(file5);
                                            if (f.k(file5, xcVar, r18)) {
                                                str16 = str8;
                                                Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                bd bdVar13 = bd.f3307c;
                                                l10 = xcVar.f5281f;
                                                if (l10 != null) {
                                                    jLongValue = l10.longValue();
                                                } else {
                                                    jLongValue = 0;
                                                }
                                                cdVar = new cd(bdVar13, jLongValue, xcVar.f5281f, null, 8);
                                                str12 = null;
                                                this.f3892a = null;
                                                this.f3893b = null;
                                                this.f3894c = file6;
                                                this.f3895d = r18;
                                                this.f3896e = xcVar;
                                                this.f3897f = file5;
                                                this.C = z13;
                                                this.E = 5;
                                                jVar = jVar;
                                                if (jVar.invoke(cdVar, this) != r10) {
                                                    xcVar2 = xcVar;
                                                    z14 = z13;
                                                    file7 = file6;
                                                    r17 = r18;
                                                    z13 = z14;
                                                    xcVar = xcVar2;
                                                    str = str16;
                                                    odVar3 = odVar;
                                                    r18 = r17;
                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                    this.f3892a = str12;
                                                    this.f3893b = str12;
                                                    this.f3894c = file7;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 7;
                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                        r7 = r18;
                                                        ag.h context116 = getContext();
                                                        yc ycVar119 = yc.f5358a;
                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context116));
                                                        Log.d(str, "Verified Paper artifact installed");
                                                        sg.i iVar111111 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                        parentFile = file7.getParentFile();
                                                        if (parentFile == null) {
                                                            parentFile = file7;
                                                        }
                                                        f.j(file5, parentFile, file7);
                                                        r7.delete();
                                                        odVar3.f4516c.remove(gVar.c());
                                                        return xcVar;
                                                    }
                                                }
                                            } else {
                                                jVar = jVar;
                                                String str1111 = str8;
                                                str12 = null;
                                                odVar2 = this.F;
                                                odVar3 = odVar;
                                                str = str8;
                                                gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                this.f3892a = null;
                                                this.f3893b = null;
                                                this.f3894c = file6;
                                                this.f3895d = r18;
                                                this.f3896e = xcVar;
                                                this.f3897f = file5;
                                                this.C = z13;
                                                this.E = 6;
                                                if (odVar2.h("download", gdVar, this) != r10) {
                                                    file7 = file6;
                                                    r18 = r18;
                                                    Log.d(str, "Download complete; verifying checksum and archive");
                                                    cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                    this.f3892a = str12;
                                                    this.f3893b = str12;
                                                    this.f3894c = file7;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 7;
                                                    if (jVar.invoke(cdVar2, this) != r10) {
                                                        r7 = r18;
                                                        ag.h context117 = getContext();
                                                        yc ycVar1110 = yc.f5358a;
                                                        yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context117));
                                                        Log.d(str, "Verified Paper artifact installed");
                                                        sg.i iVar111112 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, new File(file7, "server.jar"));
                                                        parentFile = file7.getParentFile();
                                                        if (parentFile == null) {
                                                            parentFile = file7;
                                                        }
                                                        f.j(file5, parentFile, file7);
                                                        r7.delete();
                                                        odVar3.f4516c.remove(gVar.c());
                                                        return xcVar;
                                                    }
                                                }
                                            }
                                            break;
                                        } else {
                                            h0Var = (ug.h0) odVar3.f4517d.get(str5);
                                            if (h0Var != null) {
                                                str8 = str7;
                                                odVar = odVar3;
                                                jVar = jVar;
                                                r15 = r18;
                                                str10 = str5;
                                                file5 = filesDir;
                                                r18 = r15;
                                                z13 = z8;
                                                xcVar = xcVarA;
                                                str11 = str3;
                                                file6 = file3;
                                                zg.d dVar14 = tk.f4953a;
                                                fileB = tk.b(context, xcVar);
                                                if (!fileB.isFile()) {
                                                    fileB = null;
                                                }
                                                if (fileB != null) {
                                                    sg.i iVar111113 = f.f3643a;
                                                    kotlin.jvm.internal.m.c(file5);
                                                    f.l(file5, xcVar, fileB);
                                                    fileB.delete();
                                                }
                                                sg.i iVar111114 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                if (f.k(file5, xcVar, r18)) {
                                                    str16 = str8;
                                                    Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                    bd bdVar14 = bd.f3307c;
                                                    l10 = xcVar.f5281f;
                                                    if (l10 != null) {
                                                        jLongValue = l10.longValue();
                                                    } else {
                                                        jLongValue = 0;
                                                    }
                                                    cdVar = new cd(bdVar14, jLongValue, xcVar.f5281f, null, 8);
                                                    str12 = null;
                                                    this.f3892a = null;
                                                    this.f3893b = null;
                                                    this.f3894c = file6;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 5;
                                                    jVar = jVar;
                                                    if (jVar.invoke(cdVar, this) != r10) {
                                                        xcVar2 = xcVar;
                                                        z14 = z13;
                                                        file7 = file6;
                                                        r17 = r18;
                                                        z13 = z14;
                                                        xcVar = xcVar2;
                                                        str = str16;
                                                        odVar3 = odVar;
                                                        r18 = r17;
                                                        Log.d(str, "Download complete; verifying checksum and archive");
                                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                        this.f3892a = str12;
                                                        this.f3893b = str12;
                                                        this.f3894c = file7;
                                                        this.f3895d = r18;
                                                        this.f3896e = xcVar;
                                                        this.f3897f = file5;
                                                        this.C = z13;
                                                        this.E = 7;
                                                        if (jVar.invoke(cdVar2, this) != r10) {
                                                            r7 = r18;
                                                            ag.h context118 = getContext();
                                                            yc ycVar1111 = yc.f5358a;
                                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context118));
                                                            Log.d(str, "Verified Paper artifact installed");
                                                            sg.i iVar111115 = f.f3643a;
                                                            kotlin.jvm.internal.m.c(file5);
                                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                                            parentFile = file7.getParentFile();
                                                            if (parentFile == null) {
                                                                parentFile = file7;
                                                            }
                                                            f.j(file5, parentFile, file7);
                                                            r7.delete();
                                                            odVar3.f4516c.remove(gVar.c());
                                                            return xcVar;
                                                        }
                                                    }
                                                } else {
                                                    jVar = jVar;
                                                    String str1112 = str8;
                                                    str12 = null;
                                                    odVar2 = this.F;
                                                    odVar3 = odVar;
                                                    str = str8;
                                                    gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                    this.f3892a = null;
                                                    this.f3893b = null;
                                                    this.f3894c = file6;
                                                    this.f3895d = r18;
                                                    this.f3896e = xcVar;
                                                    this.f3897f = file5;
                                                    this.C = z13;
                                                    this.E = 6;
                                                    if (odVar2.h("download", gdVar, this) != r10) {
                                                        file7 = file6;
                                                        r18 = r18;
                                                        Log.d(str, "Download complete; verifying checksum and archive");
                                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                        this.f3892a = str12;
                                                        this.f3893b = str12;
                                                        this.f3894c = file7;
                                                        this.f3895d = r18;
                                                        this.f3896e = xcVar;
                                                        this.f3897f = file5;
                                                        this.C = z13;
                                                        this.E = 7;
                                                        if (jVar.invoke(cdVar2, this) != r10) {
                                                            r7 = r18;
                                                            ag.h context119 = getContext();
                                                            yc ycVar1112 = yc.f5358a;
                                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context119));
                                                            Log.d(str, "Verified Paper artifact installed");
                                                            sg.i iVar111116 = f.f3643a;
                                                            kotlin.jvm.internal.m.c(file5);
                                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                                            parentFile = file7.getParentFile();
                                                            if (parentFile == null) {
                                                                parentFile = file7;
                                                            }
                                                            f.j(file5, parentFile, file7);
                                                            r7.delete();
                                                            odVar3.f4516c.remove(gVar.c());
                                                            return xcVar;
                                                        }
                                                    }
                                                }
                                                break;
                                            } else {
                                                odVar = odVar3;
                                                str8 = str7;
                                                af.t3 t3Var5 = new af.t3(h0Var, (ag.c) null, 4);
                                                this.f3892a = str5;
                                                this.f3893b = str3;
                                                this.f3894c = file3;
                                                this.f3895d = r18;
                                                this.f3896e = xcVarA;
                                                this.f3897f = filesDir;
                                                this.C = z8;
                                                this.D = 0;
                                                this.E = 4;
                                                str9 = str5;
                                                objR = ug.e0.R(180000L, t3Var5, this);
                                                if (objR == r10) {
                                                    z12 = z8;
                                                    str5 = str9;
                                                    file4 = filesDir;
                                                    r16 = r18;
                                                    filesDir = file4;
                                                    z8 = z12;
                                                    r15 = r16;
                                                    str10 = str5;
                                                    file5 = filesDir;
                                                    r18 = r15;
                                                    z13 = z8;
                                                    xcVar = xcVarA;
                                                    str11 = str3;
                                                    file6 = file3;
                                                    zg.d dVar15 = tk.f4953a;
                                                    fileB = tk.b(context, xcVar);
                                                    if (!fileB.isFile()) {
                                                        fileB = null;
                                                    }
                                                    if (fileB != null) {
                                                        sg.i iVar111117 = f.f3643a;
                                                        kotlin.jvm.internal.m.c(file5);
                                                        f.l(file5, xcVar, fileB);
                                                        fileB.delete();
                                                    }
                                                    sg.i iVar111118 = f.f3643a;
                                                    kotlin.jvm.internal.m.c(file5);
                                                    if (f.k(file5, xcVar, r18)) {
                                                        str16 = str8;
                                                        Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                                        bd bdVar15 = bd.f3307c;
                                                        l10 = xcVar.f5281f;
                                                        if (l10 != null) {
                                                            jLongValue = l10.longValue();
                                                        } else {
                                                            jLongValue = 0;
                                                        }
                                                        cdVar = new cd(bdVar15, jLongValue, xcVar.f5281f, null, 8);
                                                        str12 = null;
                                                        this.f3892a = null;
                                                        this.f3893b = null;
                                                        this.f3894c = file6;
                                                        this.f3895d = r18;
                                                        this.f3896e = xcVar;
                                                        this.f3897f = file5;
                                                        this.C = z13;
                                                        this.E = 5;
                                                        jVar = jVar;
                                                        if (jVar.invoke(cdVar, this) != r10) {
                                                            xcVar2 = xcVar;
                                                            z14 = z13;
                                                            file7 = file6;
                                                            r17 = r18;
                                                            z13 = z14;
                                                            xcVar = xcVar2;
                                                            str = str16;
                                                            odVar3 = odVar;
                                                            r18 = r17;
                                                            Log.d(str, "Download complete; verifying checksum and archive");
                                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                            this.f3892a = str12;
                                                            this.f3893b = str12;
                                                            this.f3894c = file7;
                                                            this.f3895d = r18;
                                                            this.f3896e = xcVar;
                                                            this.f3897f = file5;
                                                            this.C = z13;
                                                            this.E = 7;
                                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                                r7 = r18;
                                                                ag.h context1110 = getContext();
                                                                yc ycVar1113 = yc.f5358a;
                                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1110));
                                                                Log.d(str, "Verified Paper artifact installed");
                                                                sg.i iVar111119 = f.f3643a;
                                                                kotlin.jvm.internal.m.c(file5);
                                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                parentFile = file7.getParentFile();
                                                                if (parentFile == null) {
                                                                    parentFile = file7;
                                                                }
                                                                f.j(file5, parentFile, file7);
                                                                r7.delete();
                                                                odVar3.f4516c.remove(gVar.c());
                                                                return xcVar;
                                                            }
                                                        }
                                                    } else {
                                                        jVar = jVar;
                                                        String str1113 = str8;
                                                        str12 = null;
                                                        odVar2 = this.F;
                                                        odVar3 = odVar;
                                                        str = str8;
                                                        gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                                        this.f3892a = null;
                                                        this.f3893b = null;
                                                        this.f3894c = file6;
                                                        this.f3895d = r18;
                                                        this.f3896e = xcVar;
                                                        this.f3897f = file5;
                                                        this.C = z13;
                                                        this.E = 6;
                                                        if (odVar2.h("download", gdVar, this) != r10) {
                                                            file7 = file6;
                                                            r18 = r18;
                                                            Log.d(str, "Download complete; verifying checksum and archive");
                                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                                            this.f3892a = str12;
                                                            this.f3893b = str12;
                                                            this.f3894c = file7;
                                                            this.f3895d = r18;
                                                            this.f3896e = xcVar;
                                                            this.f3897f = file5;
                                                            this.C = z13;
                                                            this.E = 7;
                                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                                r7 = r18;
                                                                ag.h context1111 = getContext();
                                                                yc ycVar1114 = yc.f5358a;
                                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1111));
                                                                Log.d(str, "Verified Paper artifact installed");
                                                                sg.i iVar1111110 = f.f3643a;
                                                                kotlin.jvm.internal.m.c(file5);
                                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                                parentFile = file7.getParentFile();
                                                                if (parentFile == null) {
                                                                    parentFile = file7;
                                                                }
                                                                f.j(file5, parentFile, file7);
                                                                r7.delete();
                                                                odVar3.f4516c.remove(gVar.c());
                                                                return xcVar;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    return r10;
                                } catch (CancellationException e36) {
                                    e = e36;
                                    throw e;
                                } catch (Exception e37) {
                                    e = e37;
                                    str = "McHostPaper";
                                    odVar3 = odVar3;
                                    ug.e0.o(getContext());
                                    Log.w(str, "Paper installation failed", e);
                                    odVar3.getClass();
                                    throw od.f(e);
                                } catch (Throwable th13) {
                                    th = th13;
                                    obj2 = file9;
                                    r10 = obj2;
                                    r10.delete();
                                    throw th;
                                }
                            case 3:
                                int i4 = this.D;
                                z11 = this.C;
                                yc ycVar20 = (yc) this.f3896e;
                                File file11 = this.f3895d;
                                file2 = this.f3894c;
                                String str25 = this.f3893b;
                                str6 = this.f3892a;
                                n5.y(obj);
                                str13 = "Reusing stored ";
                                ycVar3 = ycVar20;
                                str3 = str25;
                                str14 = "Resolved ";
                                str15 = " build ";
                                gVar = gVar2;
                                iB = i4;
                                str2 = "McHostPaper";
                                objC2 = obj;
                                r18 = file11;
                                String str26 = (String) objC2;
                                boolean z111 = this.J;
                                ycVar3.getClass();
                                xc xcVarF4 = yc.f(str26, iB, str6, z111);
                                str5 = str6;
                                z8 = z11;
                                file3 = file2;
                                xcVarA = xcVarF4;
                                r18 = r18;
                                StringBuilder sb7 = new StringBuilder(str14);
                                sb7.append(str3);
                                sb7.append(' ');
                                sb7.append(str5);
                                str15 = str15;
                                sb7.append(str15);
                                sb7.append(xcVarA.f5277b);
                                sb7.append(", Java ");
                                sb7.append(xcVarA.b());
                                str7 = str2;
                                Log.d(str7, sb7.toString());
                                filesDir = context.getFilesDir();
                                if (!z8) {
                                    str8 = str7;
                                    odVar = odVar3;
                                    jVar = jVar;
                                    str10 = str5;
                                    file5 = filesDir;
                                    r18 = r18;
                                    z13 = z8;
                                    xcVar = xcVarA;
                                    str11 = str3;
                                    file6 = file3;
                                    zg.d dVar16 = tk.f4953a;
                                    fileB = tk.b(context, xcVar);
                                    if (!fileB.isFile()) {
                                        fileB = null;
                                    }
                                    if (fileB != null) {
                                        sg.i iVar1111111 = f.f3643a;
                                        kotlin.jvm.internal.m.c(file5);
                                        f.l(file5, xcVar, fileB);
                                        fileB.delete();
                                        break;
                                    }
                                    sg.i iVar1111112 = f.f3643a;
                                    kotlin.jvm.internal.m.c(file5);
                                    if (f.k(file5, xcVar, r18)) {
                                        str16 = str8;
                                        Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                        bd bdVar16 = bd.f3307c;
                                        l10 = xcVar.f5281f;
                                        if (l10 != null) {
                                            jLongValue = l10.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        cdVar = new cd(bdVar16, jLongValue, xcVar.f5281f, null, 8);
                                        str12 = null;
                                        this.f3892a = null;
                                        this.f3893b = null;
                                        this.f3894c = file6;
                                        this.f3895d = r18;
                                        this.f3896e = xcVar;
                                        this.f3897f = file5;
                                        this.C = z13;
                                        this.E = 5;
                                        jVar = jVar;
                                        if (jVar.invoke(cdVar, this) != r10) {
                                            xcVar2 = xcVar;
                                            z14 = z13;
                                            file7 = file6;
                                            r17 = r18;
                                            z13 = z14;
                                            xcVar = xcVar2;
                                            str = str16;
                                            odVar3 = odVar;
                                            r18 = r17;
                                            Log.d(str, "Download complete; verifying checksum and archive");
                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                            this.f3892a = str12;
                                            this.f3893b = str12;
                                            this.f3894c = file7;
                                            this.f3895d = r18;
                                            this.f3896e = xcVar;
                                            this.f3897f = file5;
                                            this.C = z13;
                                            this.E = 7;
                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                r7 = r18;
                                                ag.h context1112 = getContext();
                                                yc ycVar1115 = yc.f5358a;
                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1112));
                                                Log.d(str, "Verified Paper artifact installed");
                                                sg.i iVar1111113 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                parentFile = file7.getParentFile();
                                                if (parentFile == null) {
                                                    parentFile = file7;
                                                }
                                                f.j(file5, parentFile, file7);
                                                r7.delete();
                                                odVar3.f4516c.remove(gVar.c());
                                                return xcVar;
                                            }
                                        }
                                    } else {
                                        jVar = jVar;
                                        String str1114 = str8;
                                        str12 = null;
                                        odVar2 = this.F;
                                        odVar3 = odVar;
                                        str = str8;
                                        gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                        this.f3892a = null;
                                        this.f3893b = null;
                                        this.f3894c = file6;
                                        this.f3895d = r18;
                                        this.f3896e = xcVar;
                                        this.f3897f = file5;
                                        this.C = z13;
                                        this.E = 6;
                                        if (odVar2.h("download", gdVar, this) != r10) {
                                            file7 = file6;
                                            r18 = r18;
                                            Log.d(str, "Download complete; verifying checksum and archive");
                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                            this.f3892a = str12;
                                            this.f3893b = str12;
                                            this.f3894c = file7;
                                            this.f3895d = r18;
                                            this.f3896e = xcVar;
                                            this.f3897f = file5;
                                            this.C = z13;
                                            this.E = 7;
                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                r7 = r18;
                                                ag.h context1113 = getContext();
                                                yc ycVar1116 = yc.f5358a;
                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1113));
                                                Log.d(str, "Verified Paper artifact installed");
                                                sg.i iVar1111114 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                parentFile = file7.getParentFile();
                                                if (parentFile == null) {
                                                    parentFile = file7;
                                                }
                                                f.j(file5, parentFile, file7);
                                                r7.delete();
                                                odVar3.f4516c.remove(gVar.c());
                                                return xcVar;
                                            }
                                        }
                                    }
                                    return r10;
                                }
                                h0Var = (ug.h0) odVar3.f4517d.get(str5);
                                if (h0Var != null) {
                                    str8 = str7;
                                    odVar = odVar3;
                                    jVar = jVar;
                                    r15 = r18;
                                    str10 = str5;
                                    file5 = filesDir;
                                    r18 = r15;
                                    z13 = z8;
                                    xcVar = xcVarA;
                                    str11 = str3;
                                    file6 = file3;
                                    zg.d dVar17 = tk.f4953a;
                                    fileB = tk.b(context, xcVar);
                                    if (!fileB.isFile()) {
                                        fileB = null;
                                    }
                                    if (fileB != null) {
                                        sg.i iVar1111115 = f.f3643a;
                                        kotlin.jvm.internal.m.c(file5);
                                        f.l(file5, xcVar, fileB);
                                        fileB.delete();
                                        break;
                                    }
                                    sg.i iVar1111116 = f.f3643a;
                                    kotlin.jvm.internal.m.c(file5);
                                    if (f.k(file5, xcVar, r18)) {
                                        str16 = str8;
                                        Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                        bd bdVar17 = bd.f3307c;
                                        l10 = xcVar.f5281f;
                                        if (l10 != null) {
                                            jLongValue = l10.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        cdVar = new cd(bdVar17, jLongValue, xcVar.f5281f, null, 8);
                                        str12 = null;
                                        this.f3892a = null;
                                        this.f3893b = null;
                                        this.f3894c = file6;
                                        this.f3895d = r18;
                                        this.f3896e = xcVar;
                                        this.f3897f = file5;
                                        this.C = z13;
                                        this.E = 5;
                                        jVar = jVar;
                                        if (jVar.invoke(cdVar, this) != r10) {
                                            xcVar2 = xcVar;
                                            z14 = z13;
                                            file7 = file6;
                                            r17 = r18;
                                            z13 = z14;
                                            xcVar = xcVar2;
                                            str = str16;
                                            odVar3 = odVar;
                                            r18 = r17;
                                            Log.d(str, "Download complete; verifying checksum and archive");
                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                            this.f3892a = str12;
                                            this.f3893b = str12;
                                            this.f3894c = file7;
                                            this.f3895d = r18;
                                            this.f3896e = xcVar;
                                            this.f3897f = file5;
                                            this.C = z13;
                                            this.E = 7;
                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                r7 = r18;
                                                ag.h context1114 = getContext();
                                                yc ycVar1117 = yc.f5358a;
                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1114));
                                                Log.d(str, "Verified Paper artifact installed");
                                                sg.i iVar1111117 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                parentFile = file7.getParentFile();
                                                if (parentFile == null) {
                                                    parentFile = file7;
                                                }
                                                f.j(file5, parentFile, file7);
                                                r7.delete();
                                                odVar3.f4516c.remove(gVar.c());
                                                return xcVar;
                                            }
                                        }
                                    } else {
                                        jVar = jVar;
                                        String str1115 = str8;
                                        str12 = null;
                                        odVar2 = this.F;
                                        odVar3 = odVar;
                                        str = str8;
                                        gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                        this.f3892a = null;
                                        this.f3893b = null;
                                        this.f3894c = file6;
                                        this.f3895d = r18;
                                        this.f3896e = xcVar;
                                        this.f3897f = file5;
                                        this.C = z13;
                                        this.E = 6;
                                        if (odVar2.h("download", gdVar, this) != r10) {
                                            file7 = file6;
                                            r18 = r18;
                                            Log.d(str, "Download complete; verifying checksum and archive");
                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                            this.f3892a = str12;
                                            this.f3893b = str12;
                                            this.f3894c = file7;
                                            this.f3895d = r18;
                                            this.f3896e = xcVar;
                                            this.f3897f = file5;
                                            this.C = z13;
                                            this.E = 7;
                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                r7 = r18;
                                                ag.h context1115 = getContext();
                                                yc ycVar1118 = yc.f5358a;
                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1115));
                                                Log.d(str, "Verified Paper artifact installed");
                                                sg.i iVar1111118 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                parentFile = file7.getParentFile();
                                                if (parentFile == null) {
                                                    parentFile = file7;
                                                }
                                                f.j(file5, parentFile, file7);
                                                r7.delete();
                                                odVar3.f4516c.remove(gVar.c());
                                                return xcVar;
                                            }
                                        }
                                    }
                                    return r10;
                                }
                                odVar = odVar3;
                                str8 = str7;
                                af.t3 t3Var6 = new af.t3(h0Var, (ag.c) null, 4);
                                this.f3892a = str5;
                                this.f3893b = str3;
                                this.f3894c = file3;
                                this.f3895d = r18;
                                this.f3896e = xcVarA;
                                this.f3897f = filesDir;
                                this.C = z8;
                                this.D = 0;
                                this.E = 4;
                                str9 = str5;
                                objR = ug.e0.R(180000L, t3Var6, this);
                                if (objR == r10) {
                                    z12 = z8;
                                    str5 = str9;
                                    file4 = filesDir;
                                    r16 = r18;
                                    filesDir = file4;
                                    z8 = z12;
                                    r15 = r16;
                                    str10 = str5;
                                    file5 = filesDir;
                                    r18 = r15;
                                    z13 = z8;
                                    xcVar = xcVarA;
                                    str11 = str3;
                                    file6 = file3;
                                    zg.d dVar18 = tk.f4953a;
                                    fileB = tk.b(context, xcVar);
                                    if (!fileB.isFile()) {
                                        fileB = null;
                                    }
                                    if (fileB != null) {
                                        sg.i iVar1111119 = f.f3643a;
                                        kotlin.jvm.internal.m.c(file5);
                                        f.l(file5, xcVar, fileB);
                                        fileB.delete();
                                    }
                                    sg.i iVar11111110 = f.f3643a;
                                    kotlin.jvm.internal.m.c(file5);
                                    if (f.k(file5, xcVar, r18)) {
                                        str16 = str8;
                                        Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                        bd bdVar18 = bd.f3307c;
                                        l10 = xcVar.f5281f;
                                        if (l10 != null) {
                                            jLongValue = l10.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        cdVar = new cd(bdVar18, jLongValue, xcVar.f5281f, null, 8);
                                        str12 = null;
                                        this.f3892a = null;
                                        this.f3893b = null;
                                        this.f3894c = file6;
                                        this.f3895d = r18;
                                        this.f3896e = xcVar;
                                        this.f3897f = file5;
                                        this.C = z13;
                                        this.E = 5;
                                        jVar = jVar;
                                        if (jVar.invoke(cdVar, this) != r10) {
                                            xcVar2 = xcVar;
                                            z14 = z13;
                                            file7 = file6;
                                            r17 = r18;
                                            z13 = z14;
                                            xcVar = xcVar2;
                                            str = str16;
                                            odVar3 = odVar;
                                            r18 = r17;
                                            Log.d(str, "Download complete; verifying checksum and archive");
                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                            this.f3892a = str12;
                                            this.f3893b = str12;
                                            this.f3894c = file7;
                                            this.f3895d = r18;
                                            this.f3896e = xcVar;
                                            this.f3897f = file5;
                                            this.C = z13;
                                            this.E = 7;
                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                r7 = r18;
                                                ag.h context1116 = getContext();
                                                yc ycVar1119 = yc.f5358a;
                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1116));
                                                Log.d(str, "Verified Paper artifact installed");
                                                sg.i iVar11111111 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                parentFile = file7.getParentFile();
                                                if (parentFile == null) {
                                                    parentFile = file7;
                                                }
                                                f.j(file5, parentFile, file7);
                                                r7.delete();
                                                odVar3.f4516c.remove(gVar.c());
                                                return xcVar;
                                            }
                                        }
                                    } else {
                                        jVar = jVar;
                                        String str1116 = str8;
                                        str12 = null;
                                        odVar2 = this.F;
                                        odVar3 = odVar;
                                        str = str8;
                                        gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                        this.f3892a = null;
                                        this.f3893b = null;
                                        this.f3894c = file6;
                                        this.f3895d = r18;
                                        this.f3896e = xcVar;
                                        this.f3897f = file5;
                                        this.C = z13;
                                        this.E = 6;
                                        if (odVar2.h("download", gdVar, this) != r10) {
                                            file7 = file6;
                                            r18 = r18;
                                            Log.d(str, "Download complete; verifying checksum and archive");
                                            cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                            this.f3892a = str12;
                                            this.f3893b = str12;
                                            this.f3894c = file7;
                                            this.f3895d = r18;
                                            this.f3896e = xcVar;
                                            this.f3897f = file5;
                                            this.C = z13;
                                            this.E = 7;
                                            if (jVar.invoke(cdVar2, this) != r10) {
                                                r7 = r18;
                                                ag.h context1117 = getContext();
                                                yc ycVar11110 = yc.f5358a;
                                                yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1117));
                                                Log.d(str, "Verified Paper artifact installed");
                                                sg.i iVar11111112 = f.f3643a;
                                                kotlin.jvm.internal.m.c(file5);
                                                f.l(file5, xcVar, new File(file7, "server.jar"));
                                                parentFile = file7.getParentFile();
                                                if (parentFile == null) {
                                                    parentFile = file7;
                                                }
                                                f.j(file5, parentFile, file7);
                                                r7.delete();
                                                odVar3.f4516c.remove(gVar.c());
                                                return xcVar;
                                            }
                                        }
                                    }
                                    break;
                                }
                                return r10;
                            case 4:
                                boolean z21 = this.C;
                                file4 = this.f3897f;
                                xcVarA = (xc) this.f3896e;
                                File file12 = this.f3895d;
                                file3 = this.f3894c;
                                str3 = this.f3893b;
                                z12 = z21;
                                str5 = this.f3892a;
                                n5.y(obj);
                                str13 = "Reusing stored ";
                                str8 = "McHostPaper";
                                gVar = gVar2;
                                odVar = odVar3;
                                objR = obj;
                                r16 = file12;
                                filesDir = file4;
                                z8 = z12;
                                r15 = r16;
                                str10 = str5;
                                file5 = filesDir;
                                r18 = r15;
                                z13 = z8;
                                xcVar = xcVarA;
                                str11 = str3;
                                file6 = file3;
                                zg.d dVar19 = tk.f4953a;
                                fileB = tk.b(context, xcVar);
                                if (!fileB.isFile()) {
                                    fileB = null;
                                }
                                if (fileB != null) {
                                    sg.i iVar11111113 = f.f3643a;
                                    kotlin.jvm.internal.m.c(file5);
                                    f.l(file5, xcVar, fileB);
                                    fileB.delete();
                                    break;
                                }
                                sg.i iVar11111114 = f.f3643a;
                                kotlin.jvm.internal.m.c(file5);
                                if (f.k(file5, xcVar, r18)) {
                                    str16 = str8;
                                    Log.d(str16, str13 + str11 + ' ' + str10 + str15 + xcVar.f5277b);
                                    bd bdVar19 = bd.f3307c;
                                    l10 = xcVar.f5281f;
                                    if (l10 != null) {
                                        jLongValue = l10.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    cdVar = new cd(bdVar19, jLongValue, xcVar.f5281f, null, 8);
                                    str12 = null;
                                    this.f3892a = null;
                                    this.f3893b = null;
                                    this.f3894c = file6;
                                    this.f3895d = r18;
                                    this.f3896e = xcVar;
                                    this.f3897f = file5;
                                    this.C = z13;
                                    this.E = 5;
                                    jVar = jVar;
                                    if (jVar.invoke(cdVar, this) != r10) {
                                        xcVar2 = xcVar;
                                        z14 = z13;
                                        file7 = file6;
                                        r17 = r18;
                                        z13 = z14;
                                        xcVar = xcVar2;
                                        str = str16;
                                        odVar3 = odVar;
                                        r18 = r17;
                                        Log.d(str, "Download complete; verifying checksum and archive");
                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                        this.f3892a = str12;
                                        this.f3893b = str12;
                                        this.f3894c = file7;
                                        this.f3895d = r18;
                                        this.f3896e = xcVar;
                                        this.f3897f = file5;
                                        this.C = z13;
                                        this.E = 7;
                                        if (jVar.invoke(cdVar2, this) != r10) {
                                            r7 = r18;
                                            ag.h context1118 = getContext();
                                            yc ycVar11111 = yc.f5358a;
                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1118));
                                            Log.d(str, "Verified Paper artifact installed");
                                            sg.i iVar11111115 = f.f3643a;
                                            kotlin.jvm.internal.m.c(file5);
                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                            parentFile = file7.getParentFile();
                                            if (parentFile == null) {
                                                parentFile = file7;
                                            }
                                            f.j(file5, parentFile, file7);
                                            r7.delete();
                                            odVar3.f4516c.remove(gVar.c());
                                            return xcVar;
                                        }
                                    }
                                } else {
                                    jVar = jVar;
                                    String str1117 = str8;
                                    str12 = null;
                                    odVar2 = this.F;
                                    odVar3 = odVar;
                                    str = str8;
                                    gdVar = new gd(odVar2, xcVar, z13, file6, jVar, r18, null);
                                    this.f3892a = null;
                                    this.f3893b = null;
                                    this.f3894c = file6;
                                    this.f3895d = r18;
                                    this.f3896e = xcVar;
                                    this.f3897f = file5;
                                    this.C = z13;
                                    this.E = 6;
                                    if (odVar2.h("download", gdVar, this) != r10) {
                                        file7 = file6;
                                        r18 = r18;
                                        Log.d(str, "Download complete; verifying checksum and archive");
                                        cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                        this.f3892a = str12;
                                        this.f3893b = str12;
                                        this.f3894c = file7;
                                        this.f3895d = r18;
                                        this.f3896e = xcVar;
                                        this.f3897f = file5;
                                        this.C = z13;
                                        this.E = 7;
                                        if (jVar.invoke(cdVar2, this) != r10) {
                                            r7 = r18;
                                            ag.h context1119 = getContext();
                                            yc ycVar11112 = yc.f5358a;
                                            yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context1119));
                                            Log.d(str, "Verified Paper artifact installed");
                                            sg.i iVar11111116 = f.f3643a;
                                            kotlin.jvm.internal.m.c(file5);
                                            f.l(file5, xcVar, new File(file7, "server.jar"));
                                            parentFile = file7.getParentFile();
                                            if (parentFile == null) {
                                                parentFile = file7;
                                            }
                                            f.j(file5, parentFile, file7);
                                            r7.delete();
                                            odVar3.f4516c.remove(gVar.c());
                                            return xcVar;
                                        }
                                    }
                                }
                                return r10;
                            case 5:
                                z14 = this.C;
                                file5 = this.f3897f;
                                xcVar2 = (xc) this.f3896e;
                                File file13 = this.f3895d;
                                file7 = this.f3894c;
                                n5.y(obj);
                                r17 = file13;
                                gVar = gVar2;
                                odVar = odVar3;
                                str12 = null;
                                z13 = z14;
                                xcVar = xcVar2;
                                str = str16;
                                odVar3 = odVar;
                                r18 = r17;
                                Log.d(str, "Download complete; verifying checksum and archive");
                                cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                this.f3892a = str12;
                                this.f3893b = str12;
                                this.f3894c = file7;
                                this.f3895d = r18;
                                this.f3896e = xcVar;
                                this.f3897f = file5;
                                this.C = z13;
                                this.E = 7;
                                if (jVar.invoke(cdVar2, this) != r10) {
                                    r7 = r18;
                                    ag.h context11110 = getContext();
                                    yc ycVar11113 = yc.f5358a;
                                    yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context11110));
                                    Log.d(str, "Verified Paper artifact installed");
                                    sg.i iVar11111117 = f.f3643a;
                                    kotlin.jvm.internal.m.c(file5);
                                    f.l(file5, xcVar, new File(file7, "server.jar"));
                                    parentFile = file7.getParentFile();
                                    if (parentFile == null) {
                                        parentFile = file7;
                                    }
                                    f.j(file5, parentFile, file7);
                                    r7.delete();
                                    odVar3.f4516c.remove(gVar.c());
                                    return xcVar;
                                }
                                return r10;
                            case 6:
                                boolean z22 = this.C;
                                file5 = this.f3897f;
                                xc xcVar3 = (xc) this.f3896e;
                                File file14 = this.f3895d;
                                file7 = this.f3894c;
                                n5.y(obj);
                                r18 = file14;
                                gVar = gVar2;
                                str12 = null;
                                xcVar = xcVar3;
                                odVar3 = odVar3;
                                z13 = z22;
                                str = "McHostPaper";
                                Log.d(str, "Download complete; verifying checksum and archive");
                                cdVar2 = new cd(bd.f3308d, 0L, null, null, 14);
                                this.f3892a = str12;
                                this.f3893b = str12;
                                this.f3894c = file7;
                                this.f3895d = r18;
                                this.f3896e = xcVar;
                                this.f3897f = file5;
                                this.C = z13;
                                this.E = 7;
                                if (jVar.invoke(cdVar2, this) != r10) {
                                    r7 = r18;
                                    ag.h context11111 = getContext();
                                    yc ycVar11114 = yc.f5358a;
                                    yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context11111));
                                    Log.d(str, "Verified Paper artifact installed");
                                    sg.i iVar11111118 = f.f3643a;
                                    kotlin.jvm.internal.m.c(file5);
                                    f.l(file5, xcVar, new File(file7, "server.jar"));
                                    parentFile = file7.getParentFile();
                                    if (parentFile == null) {
                                        parentFile = file7;
                                    }
                                    f.j(file5, parentFile, file7);
                                    r7.delete();
                                    odVar3.f4516c.remove(gVar.c());
                                    return xcVar;
                                }
                                return r10;
                            case 7:
                                File file15 = this.f3897f;
                                xc xcVar4 = (xc) this.f3896e;
                                obj2 = this.f3895d;
                                File file16 = this.f3894c;
                                try {
                                    n5.y(obj);
                                    file7 = file16;
                                    gVar = gVar2;
                                    odVar3 = odVar3;
                                    xcVar = xcVar4;
                                    file5 = file15;
                                    str = "McHostPaper";
                                    r7 = obj2;
                                    ag.h context11112 = getContext();
                                    yc ycVar11115 = yc.f5358a;
                                    yc.a(r7, new File(file7, "server.jar"), xcVar, new z3(12, context11112));
                                    Log.d(str, "Verified Paper artifact installed");
                                    sg.i iVar11111119 = f.f3643a;
                                    kotlin.jvm.internal.m.c(file5);
                                    f.l(file5, xcVar, new File(file7, "server.jar"));
                                    parentFile = file7.getParentFile();
                                    if (parentFile == null) {
                                        parentFile = file7;
                                    }
                                    f.j(file5, parentFile, file7);
                                    r7.delete();
                                    odVar3.f4516c.remove(gVar.c());
                                    return xcVar;
                                } catch (CancellationException e38) {
                                    e = e38;
                                    throw e;
                                } catch (Exception e39) {
                                    e = e39;
                                    str = "McHostPaper";
                                    odVar3 = odVar3;
                                    ug.e0.o(getContext());
                                    Log.w(str, "Paper installation failed", e);
                                    odVar3.getClass();
                                    throw od.f(e);
                                } catch (Throwable th14) {
                                    th = th14;
                                    r10 = obj2;
                                    r10.delete();
                                    throw th;
                                }
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th15) {
                        th = th15;
                    }
                } catch (Throwable th16) {
                    th = th16;
                }
            } catch (CancellationException e40) {
                e = e40;
            } catch (Exception e41) {
                e = e41;
            } catch (Throwable th17) {
                th = th17;
                obj2 = " build ";
            }
        } catch (CancellationException e42) {
            e = e42;
        } catch (Exception e43) {
            e = e43;
            str = "McHostPaper";
            r18 = r18;
        } catch (Throwable th18) {
            th = th18;
        }
    }
}
