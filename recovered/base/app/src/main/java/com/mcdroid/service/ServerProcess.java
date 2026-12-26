package com.mcdroid.service;

import af.t3;
import android.content.Context;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.AtomicFile;
import bi.c;
import cf.a5;
import cf.ab;
import cf.aj;
import cf.b6;
import cf.c6;
import cf.dj;
import cf.e6;
import cf.ii;
import cf.j5;
import cf.jc;
import cf.ki;
import cf.kk;
import cf.l5;
import cf.n5;
import cf.ni;
import cf.oi;
import cf.oj;
import cf.p4;
import cf.pc;
import cf.pi;
import cf.pj;
import cf.q;
import cf.r8;
import cf.s;
import cf.t;
import cf.te;
import cf.th;
import cf.ui;
import cf.v;
import cf.vi;
import cf.w;
import cf.wi;
import cf.xk;
import cf.yc;
import cf.yk;
import cf.z6;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.measurement.hc;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.services.UnityAdsConstants;
import df.a2;
import df.c2;
import df.d1;
import df.d2;
import df.e2;
import df.f2;
import df.g0;
import df.g1;
import df.h0;
import df.i0;
import df.i1;
import df.j0;
import df.j1;
import df.k1;
import df.l1;
import df.m1;
import df.n0;
import df.n4;
import df.o1;
import df.o4;
import df.p1;
import df.q1;
import df.q3;
import df.r1;
import df.t1;
import df.u1;
import df.v0;
import df.v2;
import df.w1;
import df.y;
import df.y1;
import df.z1;
import dh.b;
import hg.l;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.sync.Mutex;
import n6.d;
import okhttp3.OkHttpClient;
import qf.b0;
import qf.n1;
import qf.t0;
import qf.u0;
import qf.x3;
import s.f0;
import s5.r;
import sg.e;
import sg.f;
import ug.b2;
import ug.c0;
import ug.e0;
import ug.p0;
import vf.k;
import wf.z;
import wg.a;
import wg.h;
import wg.n;
import xe.g;
import xe.i;
import xe.j;
import xg.h1;
import xg.r0;
import xg.s0;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ServerProcess {
    public boolean A;
    public long B;
    public volatile boolean C;
    public volatile q3 D;
    public volatile boolean E;
    public volatile long F;
    public volatile Integer G;
    public volatile String H;
    public volatile long I;
    public volatile b2 J;
    public volatile b2 K;
    public volatile boolean L;
    public volatile boolean M;
    public volatile boolean N;
    public volatile boolean O;
    public volatile n0 P;
    public volatile boolean Q;
    public volatile n0 R;
    public volatile j1 S;
    public final w0 T;
    public final r0 U;
    public final h1 V;
    public final s0 W;
    public final h1 X;
    public final d Y;
    public volatile long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f18728a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final s0 f18729a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f18730b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final h1 f18731b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f18732c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final s0 f18733c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f18734d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final h1 f18735d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f18736e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final s0 f18737e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile g f18738f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final h f18739f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile String f18740g;
    public final h g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f18741h;
    public int h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile v2 f18742i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f18743i0;
    public int j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f18744j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ze.n0 f18745k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final LinkedHashSet f18746k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f18747l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final o4 f18748l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile int f18749m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final k f18750m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f18751n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final List f18752n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile int f18753o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final hc f18754o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f18755p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final v0 f18756p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile c f18757q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public x3 f18758q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FileOutputStream f18759r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final xc.c f18760r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public FileInputStream f18761s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final u0 f18762s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public FileInputStream f18763t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final b0 f18764t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ParcelFileDescriptor f18765u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public volatile long f18766u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ParcelFileDescriptor f18767v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public volatile boolean f18768v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ParcelFileDescriptor f18769w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final b f18770w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayDeque f18771x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public long f18772x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayDeque f18773y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public long f18774y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ArrayList f18775z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final k f18776z0;

    public ServerProcess(g serverConfig, File serverDir, Context context, zg.d scope, Map map) {
        m.f(serverConfig, "serverConfig");
        m.f(serverDir, "serverDir");
        m.f(context, "context");
        m.f(scope, "scope");
        this.f18728a = serverConfig;
        this.f18730b = serverDir;
        this.f18732c = context;
        this.f18734d = scope;
        this.f18736e = map;
        this.f18738f = serverConfig;
        this.f18740g = serverConfig.I;
        this.f18741h = serverConfig.f35972t;
        this.f18745k = new ze.n0();
        String string = UUID.randomUUID().toString();
        m.e(string, "toString(...)");
        this.f18747l = string;
        this.f18751n = ConcurrentHashMap.newKeySet();
        this.f18753o = -1;
        this.f18755p = new Object();
        this.f18771x = new ArrayDeque();
        this.f18773y = new ArrayDeque();
        this.f18775z = new ArrayList();
        new df.b2(this);
        w0 w0VarA = xg.k.a(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 1000, a.f35066b);
        this.T = w0VarA;
        this.U = new r0(w0VarA);
        h1 h1VarC = xg.k.c(i.f35980a);
        this.V = h1VarC;
        this.W = new s0(h1VarC);
        h1 h1VarC2 = xg.k.c(new j());
        this.X = h1VarC2;
        this.Y = new d(19);
        this.f18729a0 = new s0(h1VarC2);
        h1 h1VarC3 = xg.k.c(Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        this.f18731b0 = h1VarC3;
        this.f18733c0 = new s0(h1VarC3);
        h1 h1VarC4 = xg.k.c("Preparing...");
        this.f18735d0 = h1VarC4;
        this.f18737e0 = new s0(h1VarC4);
        ag.c cVar = null;
        this.f18739f0 = pj.c(Integer.MAX_VALUE, 6, null);
        this.g0 = pj.c(-2, 6, null);
        this.f18746k0 = new LinkedHashSet();
        this.f18748l0 = serverConfig.f35958e == xe.k.f35995a ? new o4(serverDir) : null;
        this.f18750m0 = j5.z(new o1(this, 0));
        this.f18752n0 = th.F("[oshi.software.os.linux.linuxoperatingsystem] did not find udev library", "[oshi.software.os.linux.linuxoperatingsystem] did not jna classes", "failed retrieving info for group processor", "failed retrieving info for group memory", "could not initialize class com.sun.jna.native", "could not find jna native support");
        try {
            System.loadLibrary("javaexec");
        } catch (Exception e10) {
            s0("Native launcher unavailable: " + e10.getMessage(), xe.a.f35935d);
        }
        e0.D(this.f18734d, p0.f33590a, null, new a0.k(this, cVar, 25), 2);
        this.f18754o0 = new hc();
        this.f18756p0 = new v0();
        this.f18760r0 = new xc.c(7);
        this.f18762s0 = new u0();
        b0 b0Var = new b0();
        b0Var.f30526b = -1L;
        this.f18764t0 = b0Var;
        this.f18770w0 = new b();
        this.f18776z0 = j5.z(new com.unity3d.services.core.di.k(2));
    }

    public static final File A(ServerProcess serverProcess) {
        Context context = serverProcess.f18732c;
        File file = new File(context.getFilesDir(), "glibc_compat");
        file.mkdirs();
        List<vf.g> listF = th.F(new vf.g("libc.so", "libc.so.6"), new vf.g("libm.so", "libm.so.6"), new vf.g("libdl.so", "libdl.so.2"), new vf.g("libc.so", "librt.so.1"), new vf.g("libc.so", "libpthread.so.0"), new vf.g("libutil.so", "libutil.so.1"), new vf.g("libcrypt.so", "libcrypt.so.1"));
        String str = new File("/system/lib64/libc.so").exists() ? "/system/lib64" : "/system/lib";
        for (vf.g gVar : listF) {
            String str2 = (String) gVar.f34445a;
            String str3 = (String) gVar.f34446b;
            File file2 = new File(str, str2);
            File file3 = new File(file, str3);
            if (file2.exists() && (!file3.exists() || file3.length() == 0)) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        try {
                            r.g(fileInputStream, fileOutputStream, 8192);
                            fileOutputStream.close();
                            fileInputStream.close();
                            file3.setReadable(true, true);
                            file3.setExecutable(true, true);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                v6.a.e(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            v6.a.e(fileInputStream, th4);
                            throw th5;
                        }
                    }
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        try {
            File file4 = new File(context.getApplicationInfo().nativeLibraryDir, "libc++_shared.so");
            if (file4.exists()) {
                File file5 = new File(file, "libc++_shared.so");
                if (!file5.exists() || file5.length() == 0) {
                    FileInputStream fileInputStream2 = new FileInputStream(file4);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file5);
                        try {
                            r.g(fileInputStream2, fileOutputStream2, 8192);
                            fileOutputStream2.close();
                            fileInputStream2.close();
                            file5.setReadable(true, true);
                            file5.setExecutable(true, true);
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                v6.a.e(fileOutputStream2, th6);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        try {
                            throw th8;
                        } catch (Throwable th9) {
                            v6.a.e(fileInputStream2, th8);
                            throw th9;
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return file;
    }

    public static String A0(String str, sg.i iVar, String literal) {
        if (iVar.a(str)) {
            m.f(literal, "literal");
            String strQuoteReplacement = Matcher.quoteReplacement(literal);
            m.e(strQuoteReplacement, "quoteReplacement(...)");
            return iVar.f(str, strQuoteReplacement);
        }
        return sg.k.X0(str).toString() + '\n' + literal + '\n';
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00df  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x014d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0172  */
    /* JADX WARN: Code duplicated, block: B:57:0x0181  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x0208  */
    /* JADX WARN: Code duplicated, block: B:87:0x020e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0213  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0235  */
    /* JADX WARN: Code duplicated, block: B:95:0x0259  */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x0235, please report this as an issue */
    public static final Object B(ServerProcess serverProcess, w wVar, cg.c cVar) {
        z1 z1Var;
        l5 l5Var;
        w wVar2;
        l5 l5Var2;
        int i4;
        String str;
        File fileI0;
        File file;
        String str2;
        File file2;
        File fileE;
        String name;
        File fileG;
        File[] fileArrListFiles;
        File file3;
        File file4;
        File file5;
        File parentFile;
        boolean zA;
        ArrayList arrayList;
        int length;
        int i10;
        int size;
        int i11;
        File file6;
        ArrayList arrayListG;
        int size2;
        int i12;
        File file7;
        File file8;
        int i13;
        boolean zA2;
        File file9;
        String name2;
        String str3;
        String name3;
        String lowerCase;
        Context context = serverProcess.f18732c;
        if (cVar instanceof z1) {
            z1Var = (z1) cVar;
            int i14 = z1Var.f20305e;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                z1Var.f20305e = i14 - Integer.MIN_VALUE;
            } else {
                z1Var = new z1(serverProcess, cVar);
            }
        } else {
            z1Var = new z1(serverProcess, cVar);
        }
        z1 z1Var2 = z1Var;
        Object obj = z1Var2.f20303c;
        bg.a aVar = bg.a.f2840a;
        int i15 = z1Var2.f20305e;
        if (i15 == 0) {
            n5.y(obj);
            l5Var = new l5();
            if (l5.g(context, wVar)) {
                wVar2 = wVar;
            } else {
                t0(serverProcess, "Extracting Java " + wVar.f5133a + " runtime...");
                Context context2 = serverProcess.f18732c;
                ab abVar = new ab(12);
                af.i iVar = new af.i(serverProcess, 19);
                z1Var2.f20301a = wVar;
                z1Var2.f20302b = l5Var;
                z1Var2.f20305e = 1;
                if (l5Var.d(context2, abVar, iVar, wVar, z1Var2) == aVar) {
                    return aVar;
                }
                wVar2 = wVar;
                l5Var2 = l5Var;
            }
            l5Var.getClass();
            l5.c(context, wVar2);
            i4 = wVar2.f5133a;
            str = context.getApplicationInfo().nativeLibraryDir;
            fileI0 = serverProcess.i0(wVar2);
            str2 = "lib";
            file = new File(fileI0, "lib");
            file.mkdirs();
            file2 = new File(file, "server");
            file2.mkdirs();
            if (wVar2 == w.JRE25) {
                fileArrListFiles = new File(str).listFiles();
                if (fileArrListFiles != null) {
                    arrayList = new ArrayList();
                    length = fileArrListFiles.length;
                    i10 = 0;
                    while (i10 < length) {
                        file9 = fileArrListFiles[i10];
                        name2 = file9.getName();
                        File[] fileArr = fileArrListFiles;
                        m.e(name2, "getName(...)");
                        int i16 = length;
                        if (sg.r.Y(name2, str2, false)) {
                            name3 = file9.getName();
                            m.e(name3, "getName(...)");
                            str3 = str2;
                            if (sg.k.e0(name3, ".so", false)) {
                                String name4 = file9.getName();
                                m.e(name4, "getName(...)");
                                lowerCase = name4.toLowerCase(Locale.ROOT);
                                m.e(lowerCase, "toLowerCase(...)");
                                if (lowerCase.equals("liblightmc.so") && !lowerCase.equals("libpumpkin.so") && !lowerCase.equals("libcuberite.so")) {
                                    if (!sg.k.e0(lowerCase, "lightmc", false) && !sg.k.e0(lowerCase, "pumpkin", false) && !sg.k.e0(lowerCase, "cuberite", false)) {
                                        arrayList.add(file9);
                                    }
                                }
                            }
                        } else {
                            str3 = str2;
                        }
                        i10++;
                        fileArrListFiles = fileArr;
                        length = i16;
                        str2 = str3;
                    }
                    size = arrayList.size();
                    i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList.get(i11);
                        i11++;
                        file6 = (File) obj2;
                        arrayListG = th.G(new File(file, file6.getName()));
                        if (m.a(file6.getName(), "libjvm.so")) {
                            arrayListG.add(new File(file2, "libjvm.so"));
                        }
                        size2 = arrayListG.size();
                        i12 = 0;
                        while (i12 < size2) {
                            Object obj3 = arrayListG.get(i12);
                            i12++;
                            file7 = (File) obj3;
                            try {
                                file8 = file;
                                try {
                                    i13 = size;
                                    try {
                                        zA2 = m.a(Os.readlink(file7.getAbsolutePath()), file6.getAbsolutePath());
                                    } catch (Exception unused) {
                                        zA2 = false;
                                    }
                                } catch (Exception unused2) {
                                    i13 = size;
                                    zA2 = false;
                                    if (!zA2) {
                                        try {
                                            file7.delete();
                                            Os.symlink(file6.getAbsolutePath(), file7.getAbsolutePath());
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    size = i13;
                                    file = file8;
                                }
                            } catch (Exception unused4) {
                                file8 = file;
                            }
                            if (!zA2) {
                                file7.delete();
                                Os.symlink(file6.getAbsolutePath(), file7.getAbsolutePath());
                            }
                            size = i13;
                            file = file8;
                        }
                    }
                }
                l5.c(context, wVar2);
                file3 = new File(str, w.JRE25.b());
                if (file3.exists()) {
                    file4 = file3;
                } else {
                    file4 = null;
                }
                if (file4 != null) {
                    file5 = new File(fileI0, "bin/java");
                    parentFile = file5.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    try {
                        zA = m.a(Os.readlink(file5.getAbsolutePath()), file4.getAbsolutePath());
                    } catch (Exception unused5) {
                        zA = false;
                    }
                    if (!zA) {
                        try {
                            file5.delete();
                            Os.symlink(file4.getAbsolutePath(), file5.getAbsolutePath());
                        } catch (Exception unused6) {
                        }
                    }
                }
            } else {
                fileE = l5.e(context, wVar2);
                if (fileE != null) {
                    name = fileE.getName();
                } else {
                    name = null;
                }
                if (!m.a(name, wVar2.b())) {
                    serverProcess.s0(f0.n("Java ", i4, " native launcher is not packaged; this device may reject the extracted launcher."), xe.a.f35933b);
                }
            }
            LinkedHashMap linkedHashMap = l5.f4208a;
            fileG = n5.g(fileI0, wVar2);
            if (fileG.exists()) {
                StringBuilder sbD = x8.b.d("Java ", i4, " runtime integrity verified (");
                sbD.append(fileG.getName());
                sbD.append(" found).");
                serverProcess.u0(sbD.toString());
            } else {
                serverProcess.s0("ERROR: " + fileG.getName() + " not found in " + fileI0.getAbsolutePath(), xe.a.f35935d);
            }
            return vf.r.f34459a;
        }
        if (i15 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l5Var2 = z1Var2.f20302b;
        wVar2 = z1Var2.f20301a;
        n5.y(obj);
        l5Var = l5Var2;
        l5Var.getClass();
        l5.c(context, wVar2);
        i4 = wVar2.f5133a;
        str = context.getApplicationInfo().nativeLibraryDir;
        fileI0 = serverProcess.i0(wVar2);
        str2 = "lib";
        file = new File(fileI0, "lib");
        file.mkdirs();
        file2 = new File(file, "server");
        file2.mkdirs();
        if (wVar2 == w.JRE25) {
            fileArrListFiles = new File(str).listFiles();
            if (fileArrListFiles != null) {
                arrayList = new ArrayList();
                length = fileArrListFiles.length;
                i10 = 0;
                while (i10 < length) {
                    file9 = fileArrListFiles[i10];
                    name2 = file9.getName();
                    File[] fileArr2 = fileArrListFiles;
                    m.e(name2, "getName(...)");
                    int i17 = length;
                    if (sg.r.Y(name2, str2, false)) {
                        name3 = file9.getName();
                        m.e(name3, "getName(...)");
                        str3 = str2;
                        if (sg.k.e0(name3, ".so", false)) {
                            String name5 = file9.getName();
                            m.e(name5, "getName(...)");
                            lowerCase = name5.toLowerCase(Locale.ROOT);
                            m.e(lowerCase, "toLowerCase(...)");
                            if (lowerCase.equals("liblightmc.so")) {
                            }
                        }
                    } else {
                        str3 = str2;
                    }
                    i10++;
                    fileArrListFiles = fileArr2;
                    length = i17;
                    str2 = str3;
                }
                size = arrayList.size();
                i11 = 0;
                while (i11 < size) {
                    Object obj4 = arrayList.get(i11);
                    i11++;
                    file6 = (File) obj4;
                    arrayListG = th.G(new File(file, file6.getName()));
                    if (m.a(file6.getName(), "libjvm.so")) {
                        arrayListG.add(new File(file2, "libjvm.so"));
                    }
                    size2 = arrayListG.size();
                    i12 = 0;
                    while (i12 < size2) {
                        Object obj5 = arrayListG.get(i12);
                        i12++;
                        file7 = (File) obj5;
                        file8 = file;
                        i13 = size;
                        zA2 = m.a(Os.readlink(file7.getAbsolutePath()), file6.getAbsolutePath());
                        if (!zA2) {
                            file7.delete();
                            Os.symlink(file6.getAbsolutePath(), file7.getAbsolutePath());
                        }
                        size = i13;
                        file = file8;
                    }
                }
            }
            l5.c(context, wVar2);
            file3 = new File(str, w.JRE25.b());
            if (file3.exists()) {
                file4 = file3;
            } else {
                file4 = null;
            }
            if (file4 != null) {
                file5 = new File(fileI0, "bin/java");
                parentFile = file5.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                zA = m.a(Os.readlink(file5.getAbsolutePath()), file4.getAbsolutePath());
                if (!zA) {
                    file5.delete();
                    Os.symlink(file4.getAbsolutePath(), file5.getAbsolutePath());
                }
            }
        } else {
            fileE = l5.e(context, wVar2);
            if (fileE != null) {
                name = fileE.getName();
            } else {
                name = null;
            }
            if (!m.a(name, wVar2.b())) {
                serverProcess.s0(f0.n("Java ", i4, " native launcher is not packaged; this device may reject the extracted launcher."), xe.a.f35933b);
            }
        }
        LinkedHashMap linkedHashMap2 = l5.f4208a;
        fileG = n5.g(fileI0, wVar2);
        if (fileG.exists()) {
            serverProcess.s0("ERROR: " + fileG.getName() + " not found in " + fileI0.getAbsolutePath(), xe.a.f35935d);
        } else {
            StringBuilder sbD2 = x8.b.d("Java ", i4, " runtime integrity verified (");
            sbD2.append(fileG.getName());
            sbD2.append(" found).");
            serverProcess.u0(sbD2.toString());
        }
        return vf.r.f34459a;
    }

    public static List B0(ServerProcess serverProcess) {
        List listJ0;
        synchronized (serverProcess.f18771x) {
            listJ0 = wf.m.J0(120, wf.m.N0(serverProcess.f18773y));
        }
        return listJ0;
    }

    public static final void C(ServerProcess serverProcess) {
        File file = serverProcess.f18730b;
        serverProcess.z0(new File(file, "bukkit.yml"), th.F("spawn-limits:", "water-underground-creature-spawns: 400", "chunk-gc:", "period-in-ticks: 600"));
        serverProcess.z0(new File(file, "spigot.yml"), th.F("entity-activation-range:", "merge-radius:", "mob-spawn-range: 3", "tick-inactive-villagers: false"));
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00de  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object D(ServerProcess serverProcess, cg.c cVar) throws Throwable {
        a2 a2Var;
        List listN0;
        String str;
        String strA;
        oa0 oa0Var;
        e6 e6Var;
        if (cVar instanceof a2) {
            a2Var = (a2) cVar;
            int i4 = a2Var.f19745e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                a2Var.f19745e = i4 - Integer.MIN_VALUE;
            } else {
                a2Var = new a2(serverProcess, cVar);
            }
        } else {
            a2Var = new a2(serverProcess, cVar);
        }
        a2 a2Var2 = a2Var;
        Object objV = a2Var2.f19743c;
        bg.a aVar = bg.a.f2840a;
        int i10 = a2Var2.f19745e;
        if (i10 != 0) {
            if (i10 == 1) {
                oa0Var = a2Var2.f19741a;
                n5.y(objV);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e6Var = a2Var2.f19742b;
                try {
                    n5.y(objV);
                    return e6Var;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            n5.i(th);
            return e6Var;
        }
        n5.y(objV);
        ArrayList arrayList = b6.f3283a;
        File file = serverProcess.f18730b;
        String str2 = serverProcess.f18740g;
        if (str2 == null) {
            throw new IllegalStateException("Modpack launch profile missing");
        }
        pi piVarB = b6.b(file, str2);
        synchronized (serverProcess.f18771x) {
            listN0 = wf.m.N0(serverProcess.f18771x);
        }
        String strS0 = wf.m.s0(listN0, "\n", null, null, null, 62);
        File file2 = new File(serverProcess.f18730b, "logs/latest.log");
        if (!file2.isFile()) {
            file2 = null;
        }
        if (file2 != null) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
            try {
                long jMin = Math.min(randomAccessFile.length(), 400000L);
                randomAccessFile.seek(randomAccessFile.length() - jMin);
                byte[] bArr = new byte[(int) jMin];
                randomAccessFile.readFully(bArr);
                str = new String(bArr, sg.a.f32172a);
                randomAccessFile.close();
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    v6.a.e(randomAccessFile, th3);
                    throw th4;
                }
            }
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        File fileJ0 = serverProcess.j0();
        if (fileJ0 == null) {
            strA = null;
        } else {
            if (fileJ0.lastModified() < serverProcess.F - ((long) UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION) || fileJ0.length() >= 2000000) {
                fileJ0 = null;
            }
            if (fileJ0 != null) {
                strA = l.A(fileJ0);
            } else {
                strA = null;
            }
        }
        String str3 = strA;
        oa0Var = new oa0(new r8(serverProcess.f18732c, new z6((OkHttpClient) serverProcess.f18776z0.getValue(), new dj((OkHttpClient) serverProcess.f18776z0.getValue()))));
        a2Var2.f19741a = oa0Var;
        a2Var2.f19745e = 1;
        objV = oa0Var.v(serverProcess.f18730b, piVarB, str + '\n' + strS0, str3, a2Var2);
        if (objV != aVar) {
        }
        return aVar;
        e6 e6Var2 = (e6) objV;
        ArrayList arrayList2 = (ArrayList) oa0Var.f11259c;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            serverProcess.u0("Repair not possible: " + ((String) obj));
        }
        if (e6Var2.f3580b) {
            File root = serverProcess.f18730b;
            af.w0 w0Var = new af.w0(8);
            m.f(root, "root");
            c6 c6VarL = pc.l(root, false, w0Var, true);
            pi piVar = c6VarL.f3371e;
            if (piVar == null) {
                throw new IllegalStateException("No launch profile after the loader was reinstalled");
            }
            ArrayList arrayList3 = b6.f3283a;
            String str4 = c6VarL.f3370d;
            m.c(str4);
            b6.a(str4).a(serverProcess.f18730b, piVar);
            String strE = piVar.e();
            String str5 = piVar.f4629i;
            if (str5 == null) {
                str5 = "@" + piVar.f4624d;
            }
            serverProcess.f18740g = strE;
            serverProcess.f18741h = str5;
            try {
                v2 v2Var = serverProcess.f18742i;
                if (v2Var != null) {
                    a2Var2.f19741a = null;
                    a2Var2.f19742b = e6Var2;
                    a2Var2.f19745e = 2;
                    if (v2Var.invoke(strE, str5, a2Var2) == aVar) {
                        return aVar;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                e6Var = e6Var2;
            }
        }
        return e6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Iterable, java.lang.Object] */
    public static final p1 E(ServerProcess serverProcess, String str) {
        Object objI;
        boolean z2 = true;
        int i4 = 0;
        if (serverProcess.f18728a.E != null) {
            ArrayList arrayList = b6.f3283a;
            File file = serverProcess.f18730b;
            String str2 = serverProcess.f18740g;
            if (str2 == null) {
                throw new IllegalStateException("Modpack launch profile missing");
            }
            pi piVarB = b6.b(file, str2);
            File root = serverProcess.f18730b;
            String str3 = piVarB.f4626f;
            m.f(root, "root");
            xf.b bVarR = th.r();
            List tokens = piVarB.f4625e;
            m.f(tokens, "tokens");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : tokens) {
                String token = (String) obj;
                m.f(token, "token");
                if (!sg.r.Y(token, "-Djava.awt.headless=", false)) {
                    arrayList2.add(obj);
                }
            }
            bVarR.addAll(arrayList2);
            String str4 = piVarB.f4632m;
            te teVar = te.f4940a;
            if (m.a(str4, "prepared-forge-legacyjar-v1")) {
                if (tokens.isEmpty()) {
                    bVarR.add("-Dfml.queryResult=confirm");
                    break;
                }
                Iterator it = tokens.iterator();
                do {
                    if (!it.hasNext()) {
                        bVarR.add("-Dfml.queryResult=confirm");
                        break;
                    }
                } while (!sg.r.Y((String) it.next(), "-Dfml.queryResult=", false));
            }
            if (!piVarB.j.isEmpty()) {
                bVarR.add("-cp");
                List list = piVarB.j;
                String pathSeparator = File.pathSeparator;
                m.e(pathSeparator, "pathSeparator");
                bVarR.add(wf.m.s0(list, pathSeparator, null, null, new oi(root, 0), 30));
            }
            if (!piVarB.f4630k.isEmpty()) {
                bVarR.add("--module-path");
                List list2 = piVarB.f4630k;
                String pathSeparator2 = File.pathSeparator;
                m.e(pathSeparator2, "pathSeparator");
                bVarR.add(wf.m.s0(list2, pathSeparator2, null, null, new oi(root, 1), 30));
            }
            int iOrdinal = piVarB.f4628h.ordinal();
            if (iOrdinal == 0) {
                bVarR.add("-jar");
                String str5 = piVarB.f4629i;
                if (str5 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                bVarR.add(pi.a(root, str5));
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    throw new bb.m(false);
                }
                if (!x8.b.g("[A-Za-z_$][A-Za-z0-9_$.]*", "compile(...)", str3, "input", str3)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                bVarR.add(str3);
            }
            bVarR.addAll(piVarB.f4627g);
            return new p1(wf.m.B0(th.g(bVarR), "nogui"), piVarB.f4631l + ' ' + piVarB.f4622b + ", Minecraft " + piVarB.f4621a, true, piVarB);
        }
        if (!sg.r.Y(str, "@", false)) {
            File file2 = serverProcess.f18730b;
            File file3 = new File(file2, str);
            if (!file3.getCanonicalFile().toPath().startsWith(file2.getCanonicalFile().toPath())) {
                throw new SecurityException("Invalid server JAR path.");
            }
            Set set = t.f4874a;
            String name = file3.getName();
            m.e(name, "getName(...)");
            if (t.a(name)) {
                throw new IllegalStateException(t.b(cf.g.UNKNOWN));
            }
            if (!file3.isFile()) {
                throw new IllegalStateException("JAR not found: " + file3.getAbsolutePath());
            }
            if (!l.v(file3).equalsIgnoreCase("jar")) {
                throw new IllegalStateException("Java server launch target must be a .jar file: " + file3.getName());
            }
            String name2 = file3.getName();
            m.e(name2, "getName(...)");
            String lowerCase = name2.toLowerCase(Locale.ROOT);
            m.e(lowerCase, "toLowerCase(...)");
            if (!lowerCase.equals("fabric-server-launch.jar") && !sg.k.e0(lowerCase, "server-launch", false) && !sg.k.e0(lowerCase, "forge", false) && !sg.k.e0(lowerCase, "neoforge", false)) {
                z2 = false;
            }
            return new p1(th.F("-jar", file3.getAbsolutePath(), "nogui"), "JAR launch " + file3.getName(), z2, null);
        }
        new p4();
        File serverDir = serverProcess.f18730b;
        m.f(serverDir, "serverDir");
        List list3 = ui.f5034a;
        ki kiVarL = ui.l(serverDir, str);
        xf.b bVarR2 = th.r();
        ArrayList arrayList3 = kiVarL.f4172b;
        int size = arrayList3.size();
        while (i4 < size) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            File file4 = (File) obj2;
            try {
                List list4 = m1.f20039a;
                objI = m1.b(l.A(file4));
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            Throwable thB = vf.i.b(objI);
            if (thB != null) {
                serverProcess.s0("Could not read " + file4.getName() + ": " + thB.getMessage(), xe.a.f35933b);
                wf.t tVar = wf.t.f35060a;
                objI = new df.h1(tVar, tVar);
            }
            df.h1 h1Var = (df.h1) objI;
            if (!h1Var.f19900b.isEmpty()) {
                serverProcess.u0("Ignored app-managed JVM args from " + file4.getName() + ": " + wf.m.s0(h1Var.f19900b, ", ", null, null, null, 62));
            }
            bVarR2.addAll(h1Var.f19899a);
        }
        bVarR2.add("@" + kiVarL.f4171a.getAbsolutePath());
        bVarR2.add("nogui");
        return new p1(th.g(bVarR2), "argument-file launch @" + serverProcess.f18730b.toPath().relativize(kiVarL.f4171a.toPath()), true, null);
    }

    public static String E0(String str, String str2, String str3) {
        String strConcat = null;
        if (str2 != null) {
            if (sg.k.s0(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                strConcat = " ".concat(str2);
            }
        }
        if (strConcat == null) {
            strConcat = "";
        }
        return str + strConcat + " ServerPackCreator pack is not ready to run offline. McHost cannot download or install server code during launch. Prepare the server folder on a PC until it contains " + str3 + ", then upload the complete runnable folder or ZIP.";
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    public static final File F(ServerProcess serverProcess) {
        Object objI;
        String str;
        String string;
        File file = serverProcess.f18730b;
        File file2 = new File(file, "server.properties");
        if (file2.exists()) {
            try {
                Properties properties = new Properties();
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    properties.load(fileInputStream);
                    fileInputStream.close();
                    String property = properties.getProperty("level-name");
                    if (property == null || (string = sg.k.V0(property).toString()) == null) {
                        objI = null;
                    } else {
                        boolean zS0 = sg.k.s0(string);
                        objI = string;
                        if (zS0) {
                            objI = null;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(fileInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                objI = n5.i(th4);
            }
            boolean z2 = objI instanceof vf.h;
            Object obj = objI;
            if (z2) {
                obj = null;
            }
            str = (String) obj;
        } else {
            str = null;
        }
        File file3 = str != null ? new File(file, str) : null;
        if (file3 != null && file3.exists()) {
            return file3;
        }
        File file4 = new File(file, serverProcess.r0());
        if (file4.exists()) {
            return file4;
        }
        File file5 = new File(file, "world");
        file5.exists();
        return file5;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0133  */
    /* JADX WARN: Code duplicated, block: B:67:0x0157  */
    /* JADX WARN: Code duplicated, block: B:86:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final w G(ServerProcess serverProcess, String str) {
        File file;
        Object objI;
        String str2;
        w wVar;
        g gVar = serverProcess.f18728a;
        if (gVar.E != null) {
            ArrayList arrayList = b6.f3283a;
            File file2 = serverProcess.f18730b;
            String str3 = serverProcess.f18740g;
            if (str3 == null) {
                throw new IllegalStateException("Modpack launch profile missing");
            }
            pi piVarB = b6.b(file2, str3);
            Integer numT = ii.t(serverProcess.f18730b, piVarB);
            if (numT != null) {
                serverProcess.u0("Using Java " + numT.intValue() + " chosen by McHost's modpack repair (the pack names Java " + piVarB.f4623c + ").");
            }
            int iIntValue = numT != null ? numT.intValue() : piVarB.f4623c;
            if (iIntValue == 8) {
                return w.JRE8;
            }
            if (iIntValue == 17) {
                return w.JRE17;
            }
            if (iIntValue == 21) {
                return w.JRE21;
            }
            if (iIntValue == 25) {
                return w.JRE25;
            }
            throw new IllegalStateException(("Required Java " + piVarB.f4623c + " is not bundled. A newer runtime is not substituted.").toString());
        }
        if (gVar.f35958e == xe.k.f35995a && (str2 = gVar.f35973u) != null && !sg.k.s0(str2)) {
            yc ycVar = yc.f5358a;
            String str4 = serverProcess.f18728a.f35973u;
            m.c(str4);
            int iE = yc.e(str4, serverProcess.f18728a.C);
            if (iE <= 17) {
                wVar = w.JRE17;
            } else if (iE <= 21) {
                wVar = w.JRE21;
            } else {
                if (iE > 25) {
                    throw new IllegalStateException(("This Paper version requires Java " + iE + "; McHost bundles up to Java 25.").toString());
                }
                wVar = w.JRE25;
            }
            serverProcess.u0(xe.d.d(serverProcess.f18728a) + ' ' + serverProcess.f18728a.f35973u + " build " + serverProcess.f18728a.A + "; using Java " + wVar.f5133a + '.');
            return wVar;
        }
        if (sg.r.Y(str, "@", false)) {
            w wVarQ0 = q0(serverProcess.f18728a.f35973u, w.JRE25);
            StringBuilder sb2 = new StringBuilder("Argument-file server selected; using Java ");
            sb2.append(wVarQ0.f5133a);
            sb2.append(" for Minecraft ");
            String str5 = serverProcess.f18728a.f35973u;
            if (str5 == null) {
                str5 = "unknown";
            }
            sb2.append(str5);
            sb2.append('.');
            serverProcess.u0(sb2.toString());
            return wVarQ0;
        }
        String str6 = serverProcess.f18728a.f35973u;
        String str7 = null;
        if (str6 == null) {
            file = new File(serverProcess.f18730b, str);
            if (file.isFile()) {
                try {
                    new p4();
                    objI = p4.d(file).f4455c;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                str7 = (String) (objI instanceof vf.h ? null : objI);
            }
        } else {
            if (sg.k.s0(str6)) {
                str6 = null;
            }
            if (str6 != null) {
                str7 = str6;
            } else {
                file = new File(serverProcess.f18730b, str);
                if (file.isFile()) {
                    new p4();
                    objI = p4.d(file).f4455c;
                    str7 = (String) (objI instanceof vf.h ? null : objI);
                }
            }
        }
        w wVarQ1 = q0(str7, str.equalsIgnoreCase("fabric-server-launch.jar") ? w.JRE21 : w.JRE25);
        if (wVarQ1 != w.JRE25) {
            if (str7 == null && str.equalsIgnoreCase("fabric-server-launch.jar")) {
                serverProcess.u0("Fabric launcher has unknown Minecraft version; using Java " + wVarQ1.f5133a + " fallback.");
            } else {
                serverProcess.u0("Using Java " + wVarQ1.f5133a + " for Minecraft " + str7 + '.');
            }
        }
        return wVarQ1;
    }

    public static final boolean H(ServerProcess serverProcess, c cVar, String str) {
        boolean z2;
        synchronized (serverProcess.f18755p) {
            d1 d1VarA = cVar.a(serverProcess.f18757q, new y1(1, serverProcess, ServerProcess.class, "nativeWaitpid", "nativeWaitpid(I)I", 0, 2), new y1(1, serverProcess, ServerProcess.class, "isPidAlive", "isPidAlive(I)Z", 0, 3));
            z2 = false;
            if (d1VarA != null && serverProcess.f18753o == cVar.f2896a && !d1VarA.f19806a) {
                z2 = !(serverProcess.f18739f0.f(new j0(str, cVar)) instanceof n);
            }
        }
        return z2;
    }

    public static String H0(String input) {
        Pattern patternCompile = Pattern.compile("\u001b\\[[0-9;]*[a-zA-Z]");
        m.e(patternCompile, "compile(...)");
        m.f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        m.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public static final void J0(Properties properties, String str, String str2) {
        String property = properties.getProperty(str);
        if (property == null || sg.k.s0(property)) {
            properties.put(str, str2);
        }
    }

    public static final void W(ServerProcess serverProcess, c cVar, int i4) {
        synchronized (serverProcess.f18755p) {
            if (serverProcess.f18757q == cVar && serverProcess.f18753o == cVar.f2896a) {
                d1 d1VarA = cVar.a(serverProcess.f18757q, new y1(1, serverProcess, ServerProcess.class, "nativeWaitpid", "nativeWaitpid(I)I", 0, 4), new y1(1, serverProcess, ServerProcess.class, "isPidAlive", "isPidAlive(I)Z", 0, 5));
                if (d1VarA != null && !d1VarA.f19806a) {
                    try {
                        Os.kill(cVar.f2896a, i4);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static final void X(ServerProcess serverProcess, String str) {
        boolean zRemove;
        qf.t tVarA = qf.o1.a(str);
        if (tVarA == null) {
            return;
        }
        synchronized (serverProcess.f18746k0) {
            try {
                if (tVarA instanceof qf.m1) {
                    zRemove = serverProcess.f18746k0.add(((qf.m1) tVarA).f30821b);
                } else {
                    if (!(tVarA instanceof n1)) {
                        throw new bb.m(false);
                    }
                    zRemove = serverProcess.f18746k0.remove(((n1) tVarA).f30840b);
                }
                if (zRemove) {
                    j jVar = (j) serverProcess.X.getValue();
                    int size = serverProcess.f18746k0.size();
                    if (size < 0) {
                        size = 0;
                    }
                    serverProcess.y0(j.a(jVar, null, 0.0d, 0.0d, null, size, null, false, false, null, false, null, 8159));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void Y(ServerProcess serverProcess) {
        Object objI;
        int i4;
        String strM;
        String strM2;
        g gVar = serverProcess.f18728a;
        File file = serverProcess.f18730b;
        String str = gVar.E != null ? serverProcess.f18741h : gVar.f35972t;
        if (str == null) {
            str = "server.jar";
        }
        try {
            objI = new p4().e(file, str);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        ni niVar = (ni) objI;
        if (niVar == null) {
            return;
        }
        int iOrdinal = niVar.f4456d.ordinal();
        if (iOrdinal == 4) {
            File file2 = new File(file, "config.yml");
            String str2 = "0.0.0.0:" + gVar.f35959f;
            String strValueOf = String.valueOf(gVar.f35966n);
            int i10 = gVar.j;
            i4 = i10 >= 1 ? i10 : 1;
            if (file2.exists()) {
                strM = A0(A0(A0(l.A(file2), new sg.i("(?m)^(\\s*)host:\\s*.*$"), "  host: " + str2), new sg.i("(?m)^online_mode:\\s*.*$"), "online_mode: " + strValueOf), new sg.i("(?m)^player_limit:\\s*.*$"), "player_limit: " + i4);
            } else {
                String str3 = gVar.f35965m;
                String str4 = "'" + sg.k.T0(160, sg.r.V(sg.r.V(sg.r.V(sg.k.s0(str3) ? "A Minecraft Server" : str3, "'", "''"), "\r", " "), "\n", " ")) + '\'';
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sbD = x8.b.d("\n            groups:\n              md_5:\n              - admin\n            disabled_commands: []\n            player_limit: ", i4, "\n            stats: \"\"\n            permissions:\n              default: []\n              admin:\n              - bungeecord.command.alert\n              - bungeecord.command.end\n              - bungeecord.command.ip\n              - bungeecord.command.reload\n            listeners:\n            - query_port: ");
                l.c.u(sbD, gVar.f35959f, "\n              motd: ", str4, "\n              tab_list: GLOBAL_PING\n              query_enabled: false\n              proxy_protocol: false\n              forced_hosts: {}\n              ping_passthrough: false\n              priorities:\n              - lobby\n              bind_local_address: true\n              host: ");
                sbD.append(str2);
                sbD.append("\n              max_players: ");
                sbD.append(i4);
                sbD.append("\n              tab_size: 60\n              force_default_server: false\n            remote_ping_cache: -1\n            network_compression_threshold: 256\n            log_pings: false\n            connection_throttle_limit: 3\n            timeout: 30000\n            connection_throttle: 4000\n            servers:\n              lobby:\n                motd: ");
                sbD.append(str4);
                sbD.append("\n                address: 127.0.0.1:30066\n                restricted: false\n            ip_forward: false\n            online_mode: ");
                sbD.append(strValueOf);
                sbD.append("\n            prevent_proxy_connections: false\n            forge_support: false\n            ");
                strM = l.c.m(sb2, sg.l.I(sbD.toString()), '\n');
            }
            l.H(file2, strM);
            return;
        }
        if (iOrdinal != 5) {
            return;
        }
        File file3 = new File(file, "velocity.toml");
        StringBuilder sb3 = new StringBuilder("0.0.0.0:");
        int i11 = gVar.f35959f;
        boolean z2 = gVar.f35966n;
        sb3.append(i11);
        String string = sb3.toString();
        String str5 = gVar.f35965m;
        String str6 = "\"" + sg.k.T0(160, sg.r.V(sg.r.V(sg.r.V(sg.r.V(sg.k.s0(str5) ? "A Minecraft Server" : str5, "\\", "\\\\"), "\"", "\\\""), "\r", " "), "\n", " ")) + '\"';
        String strValueOf2 = String.valueOf(z2);
        String strValueOf3 = String.valueOf(z2);
        int i12 = gVar.j;
        i4 = i12 >= 1 ? i12 : 1;
        int i13 = gVar.f35959f;
        if (file3.exists()) {
            strM2 = A0(A0(A0(A0(A0(A0(A0(l.A(file3), new sg.i("(?m)^bind\\s*=.*$"), "bind = \"" + string + '\"'), new sg.i("(?m)^motd\\s*=.*$"), "motd = " + str6), new sg.i("(?m)^show-max-players\\s*=.*$"), "show-max-players = " + i4), new sg.i("(?m)^online-mode\\s*=.*$"), "online-mode = " + strValueOf2), new sg.i("(?m)^force-key-authentication\\s*=.*$"), "force-key-authentication = " + strValueOf3), new sg.i("(?m)^player-info-forwarding-mode\\s*=.*$"), "player-info-forwarding-mode = \"NONE\""), new sg.i("(?m)^port\\s*=\\s*\\d+\\s*$"), "port = " + i13);
        } else {
            StringBuilder sb4 = new StringBuilder();
            StringBuilder sbL = a4.a.l("\n            config-version = \"2.7\"\n            bind = \"", string, "\"\n            motd = ", str6, "\n            show-max-players = ");
            l.c.u(sbL, i4, "\n            online-mode = ", strValueOf2, "\n            force-key-authentication = ");
            sbL.append(strValueOf3);
            sbL.append("\n            prevent-client-proxy-connections = false\n            player-info-forwarding-mode = \"NONE\"\n            forwarding-secret-file = \"forwarding.secret\"\n            announce-forge = false\n            kick-existing-players = false\n            ping-passthrough = \"DISABLED\"\n            sample-players-in-ping = false\n            enable-player-address-logging = false\n\n            [servers]\n            lobby = \"127.0.0.1:30066\"\n            try = [ \"lobby\" ]\n\n            [forced-hosts]\n\n            [advanced]\n            compression-threshold = 256\n            compression-level = -1\n            login-ratelimit = 3000\n            connection-timeout = 5000\n            read-timeout = 30000\n            haproxy-protocol = false\n            tcp-fast-open = false\n            bungee-plugin-message-channel = true\n            show-ping-requests = false\n            failover-on-unexpected-server-disconnect = true\n            announce-proxy-commands = true\n            log-command-executions = false\n            log-player-connections = true\n            accepts-transfers = false\n            enable-reuse-port = false\n            command-rate-limit = 50\n            forward-commands-if-rate-limited = true\n            kick-after-rate-limited-commands = 0\n            tab-complete-rate-limit = 10\n            kick-after-rate-limited-tab-completes = 0\n\n            [query]\n            enabled = false\n            port = ");
            sbL.append(i13);
            sbL.append("\n            map = \"McHost\"\n            show-plugins = false\n            ");
            strM2 = l.c.m(sb4, sg.l.I(sbL.toString()), '\n');
        }
        l.H(file3, strM2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[Catch: Exception -> 0x020b, TryCatch #2 {Exception -> 0x020b, blocks: (B:3:0x0018, B:5:0x0023, B:7:0x002b, B:13:0x0033, B:14:0x0036, B:15:0x0037, B:17:0x003d, B:19:0x0047, B:29:0x0068, B:31:0x0082, B:32:0x0090, B:42:0x00e7, B:44:0x0147, B:46:0x015d, B:48:0x0168, B:55:0x0182, B:59:0x018b, B:63:0x01a8, B:66:0x01b2, B:67:0x01b5, B:87:0x01f8, B:89:0x01fe, B:86:0x01f4, B:92:0x0207, B:93:0x020a, B:60:0x0198, B:35:0x00d4, B:38:0x00dd, B:25:0x0052, B:27:0x0061, B:11:0x0031, B:83:0x01ed, B:71:0x01c3, B:73:0x01c9, B:78:0x01e1, B:77:0x01d3, B:6:0x0028), top: B:101:0x0018, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[Catch: Exception -> 0x020b, TryCatch #2 {Exception -> 0x020b, blocks: (B:3:0x0018, B:5:0x0023, B:7:0x002b, B:13:0x0033, B:14:0x0036, B:15:0x0037, B:17:0x003d, B:19:0x0047, B:29:0x0068, B:31:0x0082, B:32:0x0090, B:42:0x00e7, B:44:0x0147, B:46:0x015d, B:48:0x0168, B:55:0x0182, B:59:0x018b, B:63:0x01a8, B:66:0x01b2, B:67:0x01b5, B:87:0x01f8, B:89:0x01fe, B:86:0x01f4, B:92:0x0207, B:93:0x020a, B:60:0x0198, B:35:0x00d4, B:38:0x00dd, B:25:0x0052, B:27:0x0061, B:11:0x0031, B:83:0x01ed, B:71:0x01c3, B:73:0x01c9, B:78:0x01e1, B:77:0x01d3, B:6:0x0028), top: B:101:0x0018, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    public static final void Z(ServerProcess serverProcess) throws IOException {
        String strR0;
        boolean zA;
        String str;
        Object objI;
        File file = serverProcess.f18730b;
        g gVar = serverProcess.f18728a;
        n5.d(file, gVar);
        File file2 = new File(file, "server.properties");
        try {
            Properties properties = new Properties();
            if (file2.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    properties.load(fileInputStream);
                    fileInputStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(fileInputStream, th2);
                        throw th3;
                    }
                }
            }
            String property = properties.getProperty("level-name");
            if (property != null && (strR0 = sg.k.V0(property).toString()) != null) {
                if (sg.k.s0(strR0)) {
                    strR0 = null;
                }
                if (strR0 == null) {
                    if (new File(file, serverProcess.r0()).exists()) {
                        strR0 = serverProcess.r0();
                    } else {
                        strR0 = "world";
                    }
                }
            } else if (new File(file, serverProcess.r0()).exists()) {
                strR0 = serverProcess.r0();
            } else {
                strR0 = "world";
            }
            properties.put("online-mode", String.valueOf(gVar.f35966n));
            properties.put("server-port", String.valueOf(gVar.f35959f));
            if (gVar.E == null) {
                properties.put("gamemode", gVar.f35963k);
                properties.put("difficulty", gVar.f35964l);
            }
            properties.put("hardcore", String.valueOf(gVar.f35969q));
            properties.put("level-name", strR0);
            properties.put("max-players", String.valueOf(gVar.j));
            properties.put("view-distance", String.valueOf(gVar.f35961h));
            properties.put("simulation-distance", String.valueOf(gVar.f35962i));
            String str2 = "A Minecraft Server";
            String string = sg.k.V0(gVar.f35965m).toString();
            if (!sg.k.s0(string) && !string.equalsIgnoreCase("Install McHost on Google Play") && !string.equalsIgnoreCase("My Phone Server")) {
                str2 = string;
            }
            properties.put("motd", str2);
            properties.put("server-ip", "");
            properties.put("max-tick-time", "-1");
            J0(properties, "broadcast-rcon-to-ops", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
            J0(properties, "enable-status", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
            J0(properties, "hide-online-players", "false");
            J0(properties, "enable-query", "false");
            J0(properties, "enable-rcon", "false");
            J0(properties, "prevent-proxy-connections", "false");
            J0(properties, "network-compression-threshold", "256");
            properties.put("white-list", String.valueOf(gVar.f35967o));
            properties.put("enforce-whitelist", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
            J0(properties, "pvp", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
            J0(properties, "allow-flight", "false");
            String strA = s.a(file);
            String property2 = properties.getProperty("enforce-secure-profile");
            boolean z2 = false;
            if (gVar.f35958e == xe.k.f35995a) {
                File file3 = new File(file, "plugins");
                if (new File(file3, ".mchost-bedrock.properties").isFile() && (new File(file3, "Geyser-Spigot.jar").isFile() || new File(new File(file3, ".mchost-bedrock-standalone"), "Geyser-Spigot.jar").isFile())) {
                    z2 = true;
                }
            }
            if (property2 == null || sg.k.s0(property2)) {
                zA = true;
            } else {
                zA = strA != null ? m.a(sg.k.V0(property2).toString(), strA) : m.a(sg.k.V0(property2).toString(), AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
            }
            String strValueOf = zA ? String.valueOf(!z2) : null;
            if (strValueOf != null) {
                properties.put("enforce-secure-profile", strValueOf);
            }
            AtomicFile atomicFile = new AtomicFile(file2);
            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
            String str3 = strValueOf == null ? strA : strValueOf;
            try {
                if (m.a(str3, AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE) || m.a(str3, "false")) {
                    str = "Minecraft server properties; mchost-secure-profile=" + str3;
                } else {
                    str = "Minecraft server properties";
                }
                properties.store(fileOutputStreamStartWrite, str);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
                if (strValueOf != null) {
                    strA = strValueOf;
                }
                if (strA != null) {
                    try {
                        s.b(file, strA);
                        objI = vf.r.f34459a;
                    } catch (Throwable th4) {
                        objI = n5.i(th4);
                    }
                    if (vf.i.b(objI) != null) {
                        serverProcess.s0("[McHost] Could not save which enforce-secure-profile value McHost set. The setting may stop following the Bedrock switch; check it in server.properties.", xe.a.f35933b);
                    }
                }
            } catch (Exception e10) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
                throw e10;
            }
        } catch (Exception e11) {
            throw new IOException("Cannot safely write server settings", e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0061 -> B:23:0x0064). Please report as a decompilation issue!!! */
    public static final Object a(ServerProcess serverProcess, c cVar, long j, cg.c cVar2) {
        r1 r1Var;
        d1 d1VarW0;
        c cVar3;
        long j10;
        long j11;
        Integer num;
        int iIntValue = Integer.MIN_VALUE;
        if (cVar2 instanceof r1) {
            r1Var = (r1) cVar2;
            int i4 = r1Var.f20151f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r1Var.f20151f = i4 - Integer.MIN_VALUE;
            } else {
                r1Var = new r1(serverProcess, cVar2);
            }
        } else {
            r1Var = new r1(serverProcess, cVar2);
        }
        Object obj = r1Var.f20149d;
        bg.a aVar = bg.a.f2840a;
        int i10 = r1Var.f20151f;
        if (i10 == 0) {
            n5.y(obj);
            long jCurrentTimeMillis = System.currentTimeMillis() + j;
            d1VarW0 = serverProcess.w0(cVar);
            cVar3 = cVar;
            j10 = jCurrentTimeMillis;
            j11 = j;
            if (d1VarW0 != null || d1VarW0.f19806a || System.currentTimeMillis() >= j10) {
                if (d1VarW0 != null && (num = d1VarW0.f19807b) != null) {
                    iIntValue = num.intValue();
                }
                return new Integer(iIntValue);
            }
            r1Var.f20146a = cVar3;
            r1Var.f20147b = j11;
            r1Var.f20148c = j10;
            r1Var.f20151f = 1;
            if (e0.n(250L, r1Var) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = r1Var.f20148c;
            j11 = r1Var.f20147b;
            cVar3 = r1Var.f20146a;
            n5.y(obj);
        }
        d1VarW0 = serverProcess.w0(cVar3);
        if (d1VarW0 != null) {
        }
        if (d1VarW0 != null) {
            iIntValue = num.intValue();
        }
        return new Integer(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    public static final ArrayList b(ServerProcess serverProcess, File file) {
        String str;
        vf.g gVar;
        g gVar2 = serverProcess.f18728a;
        if (gVar2.f35958e == xe.k.f35995a && (str = gVar2.f35973u) != null) {
            int i4 = 1;
            if (sg.r.Y(str, "1.", false)) {
                sg.i iVar = yk.f5393a;
                File serverDir = serverProcess.f18730b;
                m.f(serverDir, "serverDir");
                Map mapP0 = z.p0(new vf.g(file.getName(), "world"), new vf.g(file.getName() + "_nether", "world_nether"), new vf.g(file.getName() + "_the_end", "world_the_end"));
                File[] fileArrListFiles = serverDir.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (!m.a(file2.getName(), file.getName()) && file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && new File(file2, "level.dat").isFile()) {
                        arrayList.add(file2);
                    }
                }
                List<File> listH0 = wf.m.H0(arrayList, new xk(i4));
                ArrayList arrayList2 = new ArrayList();
                for (File file3 : listH0) {
                    String name = (String) mapP0.get(file3.getName());
                    if (name == null) {
                        name = file3.getName();
                        if (mapP0.values().contains(name)) {
                            name = null;
                        }
                    }
                    if (name != null) {
                        sg.i iVar2 = yk.f5393a;
                        if (!yk.i(name)) {
                            name = null;
                        }
                        if (name != null) {
                            gVar = new vf.g(name, file3);
                        } else {
                            gVar = null;
                        }
                    } else {
                        gVar = null;
                    }
                    if (gVar != null) {
                        arrayList2.add(gVar);
                    }
                }
                return wf.m.A0(arrayList2, th.E(new vf.g("world", file)));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public static final void c(ServerProcess serverProcess, String str) {
        aj ajVar;
        String str2;
        String strO;
        String strH;
        vi viVar;
        new p4();
        File serverDir = serverProcess.f18730b;
        m.f(serverDir, "serverDir");
        wi wiVarG = p4.g(serverDir);
        File file = null;
        if (wiVarG == null) {
            ajVar = null;
        } else {
            if (!wiVarG.f5217a) {
                wiVarG = null;
            }
            if (wiVarG == null || (viVar = wiVarG.f5218b) == null) {
                ajVar = null;
            } else {
                ajVar = viVar.f5116b;
            }
        }
        if (ajVar == null) {
            return;
        }
        String str3 = ajVar.f3250a;
        int iOrdinal = ajVar.f3251b.ordinal();
        if (iOrdinal == 0) {
            if (sg.r.R(str, "fabric-server-launch.jar") && !new File(serverDir, "fabric-server-launch.jar").isFile()) {
                throw new IllegalStateException(E0("Fabric", str3, "fabric-server-launch.jar"));
            }
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3 && iOrdinal != 4) {
                    throw new bb.m(false);
                }
                return;
            }
            if (str3 != null && (str2 = ajVar.f3252c) != null && p0(str3) && p0(str2)) {
                if (str3.equals("1.20") || str3.equals("1.20.1")) {
                    strO = "libraries/net/neoforged/forge/" + str3 + '-' + str2 + "/unix_args.txt";
                } else {
                    strO = f0.o("libraries/net/neoforged/neoforge/", str2, "/unix_args.txt");
                }
                strH = l.c.h("@", strO);
            } else {
                strH = null;
            }
            if (strH != null && sg.r.R(str, strH)) {
                if (sg.r.Y(strH, "@", false)) {
                    String strU = sg.r.U(sg.k.B0(strH, "@"), '/', File.separatorChar);
                    Path path = serverDir.getCanonicalFile().toPath();
                    Path path2 = new File(serverDir, strU).getCanonicalFile().toPath();
                    if (path2.startsWith(path)) {
                        file = path2.toFile();
                    }
                }
                if (file == null) {
                    return;
                }
                if (!file.isFile() || file.length() <= 0) {
                    throw new IllegalStateException(E0("NeoForge", str3, sg.k.B0(strH, "@")));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0391 A[Catch: all -> 0x03f3, TRY_ENTER, TryCatch #0 {all -> 0x03f3, blocks: (B:112:0x0364, B:113:0x0389, B:116:0x0391, B:118:0x039d, B:120:0x03ab, B:121:0x03b5, B:123:0x03bb, B:125:0x03cd, B:127:0x03db, B:129:0x03e1, B:131:0x03ef, B:136:0x03ff, B:137:0x0404, B:139:0x0407, B:140:0x040c, B:141:0x040d, B:145:0x0419, B:147:0x0439, B:148:0x044d, B:150:0x0454, B:152:0x0461, B:156:0x046d, B:158:0x047f, B:160:0x0492, B:161:0x04b0, B:162:0x04b5, B:163:0x04b6, B:164:0x04bb, B:165:0x04bc, B:166:0x04c1), top: B:303:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x03ab A[Catch: all -> 0x03f3, TryCatch #0 {all -> 0x03f3, blocks: (B:112:0x0364, B:113:0x0389, B:116:0x0391, B:118:0x039d, B:120:0x03ab, B:121:0x03b5, B:123:0x03bb, B:125:0x03cd, B:127:0x03db, B:129:0x03e1, B:131:0x03ef, B:136:0x03ff, B:137:0x0404, B:139:0x0407, B:140:0x040c, B:141:0x040d, B:145:0x0419, B:147:0x0439, B:148:0x044d, B:150:0x0454, B:152:0x0461, B:156:0x046d, B:158:0x047f, B:160:0x0492, B:161:0x04b0, B:162:0x04b5, B:163:0x04b6, B:164:0x04bb, B:165:0x04bc, B:166:0x04c1), top: B:303:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x03bb A[Catch: all -> 0x03f3, TryCatch #0 {all -> 0x03f3, blocks: (B:112:0x0364, B:113:0x0389, B:116:0x0391, B:118:0x039d, B:120:0x03ab, B:121:0x03b5, B:123:0x03bb, B:125:0x03cd, B:127:0x03db, B:129:0x03e1, B:131:0x03ef, B:136:0x03ff, B:137:0x0404, B:139:0x0407, B:140:0x040c, B:141:0x040d, B:145:0x0419, B:147:0x0439, B:148:0x044d, B:150:0x0454, B:152:0x0461, B:156:0x046d, B:158:0x047f, B:160:0x0492, B:161:0x04b0, B:162:0x04b5, B:163:0x04b6, B:164:0x04bb, B:165:0x04bc, B:166:0x04c1), top: B:303:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0543 A[EDGE_INSN: B:187:0x0543->B:236:0x0628 BREAK  A[LOOP:8: B:192:0x0550->B:213:0x059f]] */
    /* JADX WARN: Code duplicated, block: B:238:0x062c  */
    /* JADX WARN: Code duplicated, block: B:255:0x0693 A[EDGE_INSN: B:255:0x0693->B:295:0x0740 BREAK  A[LOOP:7: B:260:0x06a0->B:278:0x06de]] */
    /* JADX WARN: Code duplicated, block: B:297:0x0744  */
    /* JADX WARN: Code duplicated, block: B:298:0x0747  */
    /* JADX WARN: Code duplicated, block: B:309:0x0515 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0665 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0407 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0222  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v11 */
    /* JADX WARN: Type inference failed for: r29v12 */
    /* JADX WARN: Type inference failed for: r29v13 */
    /* JADX WARN: Type inference failed for: r29v14 */
    /* JADX WARN: Type inference failed for: r29v15 */
    /* JADX WARN: Type inference failed for: r29v16 */
    /* JADX WARN: Type inference failed for: r29v17 */
    /* JADX WARN: Type inference failed for: r29v18 */
    /* JADX WARN: Type inference failed for: r29v19 */
    /* JADX WARN: Type inference failed for: r29v2, types: [long] */
    /* JADX WARN: Type inference failed for: r29v20 */
    /* JADX WARN: Type inference failed for: r29v21 */
    /* JADX WARN: Type inference failed for: r29v22 */
    /* JADX WARN: Type inference failed for: r29v23 */
    /* JADX WARN: Type inference failed for: r29v24 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object, java.util.Map] */
    public static final String[] d(ServerProcess serverProcess, String str, File file, w wVar, File file2, int i4, int i10, String[] strArr, p1 p1Var) {
        ?? r29;
        wf.t tVar;
        List list;
        Object objI;
        List list2;
        File file3;
        File[] fileArrListFiles;
        Object objI2;
        Object obj;
        List list3;
        File file4;
        File[] fileArrListFiles2;
        int i11;
        Object objI3;
        Path path;
        Iterator it;
        int size;
        File file5;
        hg.h hVar;
        int i12;
        Path path2;
        Object objI4;
        ?? r210;
        List listF;
        boolean z2;
        int i13;
        ?? r211;
        ?? r212;
        g gVar = serverProcess.f18728a;
        File file6 = new File(file2, "mcdroid_tmp");
        file6.mkdirs();
        xf.b bVarR = th.r();
        bVarR.add("-Xmx" + i4 + 'm');
        bVarR.add("-Xms" + i10 + 'm');
        StringBuilder sb2 = new StringBuilder("-Djava.home=");
        sb2.append(file.getAbsolutePath());
        bVarR.add(sb2.toString());
        StringBuilder sb3 = new StringBuilder("-Duser.home=");
        File file7 = serverProcess.f18730b;
        sb3.append(file7.getAbsolutePath());
        bVarR.add(sb3.toString());
        bVarR.add("-Djava.io.tmpdir=" + file6.getAbsolutePath());
        if (wVar == w.JRE8) {
            bVarR.add("-Dsun.boot.library.path=" + file.getAbsolutePath() + "/lib/aarch64");
            StringBuilder sb4 = new StringBuilder("-Djava.library.path=");
            LinkedHashMap linkedHashMap = l5.f4208a;
            List listU = n5.u(file, wVar);
            ArrayList arrayList = new ArrayList(wf.n.T(listU, 10));
            Iterator it2 = listU.iterator();
            while (it2.hasNext()) {
                arrayList.add(((File) it2.next()).getAbsolutePath());
            }
            sb4.append(wf.m.s0(wf.m.B0(arrayList, str), ":", null, null, null, 62));
            bVarR.add(sb4.toString());
        } else {
            bVarR.add("-Dsun.boot.library.path=" + str + ':' + file.getAbsolutePath() + "/lib");
            bVarR.add("-Djava.library.path=" + file.getAbsolutePath() + "/lib/server:" + file.getAbsolutePath() + "/lib:" + str);
        }
        bVarR.add("-Dorg.sqlite.lib.path=" + str);
        bVarR.addAll(y.f20285a);
        q qVar = q.f4643a;
        File file8 = new File(file7, "plugins");
        File file9 = new File(str);
        boolean zI = q.i(file8, file9);
        wf.t tVar2 = wf.t.f35060a;
        bVarR.addAll(zI ? th.F("-Dlibdatachannel.libc=glibc", "-Dlibdatachannel.native.datachannel-java.path=" + new File(file9, "libmchost_datachannel.so").getAbsolutePath()) : tVar2);
        for (Map.Entry entry : serverProcess.f18736e.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!x8.b.g("geyser[A-Za-z]{1,40}", "compile(...)", str2, "input", str2) || !x8.b.g("[0-9A-Za-z.:,\\[\\]-]{1,200}", "compile(...)", str3, "input", str3)) {
                throw new IllegalArgumentException("Unsafe Geyser setting");
            }
            bVarR.add("-D" + str2 + '=' + str3);
        }
        int i14 = 1;
        if (gVar.f35958e == xe.k.f35995a && gVar.E == null) {
            String str4 = gVar.f35972t;
            if (str4 == null) {
                str4 = "server.jar";
            }
            File file10 = new File(file7, str4);
            File file11 = new File(str);
            if (new File(file11, "libmchost-jna-5.19.1.so").isFile()) {
                try {
                    try {
                        ZipFile zipFile = new ZipFile(file10);
                        try {
                            ZipEntry entry2 = zipFile.getEntry("META-INF/libraries.list");
                            if (entry2 == null) {
                                file = 1;
                                z2 = false;
                                r211 = file;
                                break;
                            }
                            long size2 = entry2.getSize();
                            if (1 > size2 || size2 >= 262145) {
                                file = 1;
                            } else {
                                try {
                                    InputStream inputStream = zipFile.getInputStream(entry2);
                                    try {
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        file = 1;
                                        try {
                                            byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                            while (byteArrayOutputStream.size() <= 262144 && (i13 = inputStream.read(bArr)) >= 0) {
                                                byteArrayOutputStream.write(bArr, 0, i13);
                                            }
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            v6.a.e(inputStream, null);
                                            if (byteArray.length <= 262144) {
                                                Iterator it3 = sg.k.w0(new String(byteArray, sg.a.f32172a)).iterator();
                                                while (true) {
                                                    e eVar = (e) it3;
                                                    if (eVar.hasNext()) {
                                                        List listG0 = sg.k.G0((String) eVar.next(), new char[]{'\t'}, 6);
                                                        if (listG0.size() == 3 && m.a(listG0.get(0), "4fb141dd8ef6b0585ffceea4bc49602fbc6312fa977e2c488794ea3e6aafecae") && m.a(listG0.get(1), "net.java.dev.jna:jna:5.19.1") && m.a(listG0.get(2), "net/java/dev/jna/jna/5.19.1/jna-5.19.1.jar")) {
                                                            z2 = true;
                                                            r211 = file;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Throwable th3 = th;
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                v6.a.e(inputStream, th3);
                                                throw th4;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        file = 1;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    Throwable th7 = th;
                                    try {
                                        throw th7;
                                    } catch (Throwable th8) {
                                        v6.a.e(zipFile, th7);
                                        throw th8;
                                    }
                                }
                            }
                            z2 = false;
                            r211 = file;
                            break;
                            zipFile.close();
                            objI4 = Boolean.valueOf(z2);
                            r210 = r211;
                        } catch (Throwable th9) {
                            th = th9;
                            file = 1;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        objI4 = n5.i(th);
                        r210 = file;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    file = 1;
                    objI4 = n5.i(th);
                    r210 = file;
                }
                Object obj2 = Boolean.FALSE;
                if (objI4 instanceof vf.h) {
                    objI4 = obj2;
                }
                if (((Boolean) objI4).booleanValue()) {
                    listF = th.F("-Djna.boot.library.path=" + file11.getAbsolutePath(), "-Djna.boot.library.name=mchost-jna-5.19.1");
                    r212 = r210;
                } else {
                    listF = tVar2;
                    r212 = r210;
                }
            } else {
                listF = tVar2;
                r212 = 1;
            }
            bVarR.addAll(listF);
            r29 = r212;
        } else {
            r29 = 1;
        }
        pi piVar = p1Var.f20110d;
        if (piVar != null) {
            List list4 = piVar.f4625e;
            Set set = df.e0.f19824a;
            File file12 = new File(str);
            ArrayList arrayListA0 = wf.m.A0(wf.l.U(strArr), list4);
            if (arrayListA0.isEmpty()) {
                tVar = tVar2;
                i11 = i14;
                try {
                    path = file7.getCanonicalFile().toPath();
                    ArrayList arrayList2 = new ArrayList();
                    it = th.F(new File(file7, "mods"), new File(file7, "libraries")).iterator();
                    while (it.hasNext()) {
                        file5 = (File) it.next();
                        if (!file5.exists()) {
                            if (file5.getCanonicalFile().toPath().startsWith(path)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            hVar = new hg.h(l.F(file5));
                            i12 = 0;
                            while (hVar.hasNext()) {
                                Iterator it4 = it;
                                File file13 = (File) hVar.next();
                                i12++;
                                hg.h hVar2 = hVar;
                                if (i12 <= 8192 || !file13.getCanonicalFile().toPath().startsWith(path)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (file13.isFile()) {
                                    path2 = path;
                                    if (l.v(file13).equalsIgnoreCase("jar")) {
                                        arrayList2.add(file13);
                                    }
                                } else {
                                    path2 = path;
                                }
                                hVar = hVar2;
                                it = it4;
                                path = path2;
                            }
                        }
                    }
                    size = arrayList2.size();
                    if (i11 <= size || size >= 1025) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    a0 a0Var = new a0();
                    kotlin.jvm.internal.b0 b0Var = new kotlin.jvm.internal.b0();
                    a0 a0Var2 = new a0();
                    kotlin.jvm.internal.b0 b0Var2 = new kotlin.jvm.internal.b0();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int size3 = arrayList2.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj3 = arrayList2.get(i15);
                        i15++;
                        df.e0.d(a0Var, a0Var2, linkedHashSet, b0Var, b0Var2, (File) obj3, 0);
                        a0Var2 = a0Var2;
                    }
                    if (a0Var2.f26120a != 1) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    File file14 = new File(file12, "libmchost-sqlite-jdbc-3.36.0.3.so");
                    if (file14.isFile()) {
                        long length = file14.length();
                        if (r29 <= length && length < 4194305 && m.a(file14.getCanonicalFile().getParentFile(), file12.getCanonicalFile()) && m.a(cf.d.m(file14, "SHA-256", new af.w0(8)), "53c84f197ed8a84edbce8c458428222f0f28dcc36a363565e94ba1a8be57d122")) {
                            objI3 = th.F("-Dorg.sqlite.lib.path=" + file12.getAbsolutePath(), "-Dorg.sqlite.lib.name=libmchost-sqlite-jdbc-3.36.0.3.so");
                            if (objI3 instanceof vf.h) {
                                objI3 = tVar;
                            }
                            list = (List) objI3;
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                } catch (Throwable th12) {
                    objI3 = n5.i(th12);
                }
            } else {
                int size4 = arrayListA0.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size4) {
                        tVar = tVar2;
                        i11 = i14;
                        path = file7.getCanonicalFile().toPath();
                        ArrayList arrayList3 = new ArrayList();
                        it = th.F(new File(file7, "mods"), new File(file7, "libraries")).iterator();
                        while (it.hasNext()) {
                            file5 = (File) it.next();
                            if (!file5.exists()) {
                                if (file5.getCanonicalFile().toPath().startsWith(path)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                hVar = new hg.h(l.F(file5));
                                i12 = 0;
                                while (hVar.hasNext()) {
                                    Iterator it5 = it;
                                    File file15 = (File) hVar.next();
                                    i12++;
                                    hg.h hVar3 = hVar;
                                    if (i12 <= 8192) {
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                            }
                        }
                        size = arrayList3.size();
                        if (i11 <= size) {
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    Object obj4 = arrayListA0.get(i16);
                    i16++;
                    int i17 = i14;
                    String str5 = (String) obj4;
                    tVar = tVar2;
                    if (sg.r.Y(str5, "-Dorg.sqlite.", false)) {
                        list = tVar;
                    } else {
                        i14 = i17;
                        tVar2 = tVar;
                    }
                }
            }
            bVarR.addAll(list);
            bVarR.addAll(androidx.room.p0.l(file7, piVar, new File(str), wf.l.U(strArr)));
            Object obj5 = g1.f19878a;
            File file16 = new File(str);
            ArrayList arrayListA1 = wf.m.A0(wf.l.U(strArr), list4);
            if (arrayListA1.isEmpty()) {
                try {
                    Path path3 = file7.getCanonicalFile().toPath();
                    file3 = new File(file7, "mods");
                    if (!file3.isDirectory() || !file3.getCanonicalFile().toPath().startsWith(path3) || (fileArrListFiles = file3.listFiles(new jc(3))) == null || fileArrListFiles.length > 1024) {
                        objI = tVar;
                        break;
                    }
                    int length2 = fileArrListFiles.length;
                    int i18 = 0;
                    boolean z8 = false;
                    boolean z10 = false;
                    boolean z11 = false;
                    while (true) {
                        if (i18 < length2) {
                            File file17 = fileArrListFiles[i18];
                            File[] fileArr = fileArrListFiles;
                            File file18 = file3;
                            if (file17.getCanonicalFile().toPath().startsWith(file3.getCanonicalFile().toPath())) {
                                int iOrdinal = g1.a(file17).ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal != 1) {
                                        if (iOrdinal != 2) {
                                            throw new bb.m(false);
                                        }
                                        if (!z11 && i0.a(file17, "dh_sqlite/", i0.f19915a) == h0.f19896b) {
                                            z8 = true;
                                            z10 = true;
                                        }
                                    } else if (!z10) {
                                        z8 = true;
                                        z11 = true;
                                    }
                                }
                                i18++;
                                fileArrListFiles = fileArr;
                                file3 = file18;
                            }
                        } else if (z8) {
                            String str6 = z10 ? "libsqlitejdbc_dh-3.53.2.1.so" : "libsqlitejdbc_dh-3.47.2.0.so";
                            String str7 = z10 ? "b76077f544afb5a94f2972441a1db85f7a0a6a1e1c35d5149b06943a0c0ea8dd" : "2a06afe7c92b2e2f6a9090d0713072a201bc57f1d3176d10b56f508e543e4c9f";
                            File file19 = new File(file16, str6);
                            if (file19.isFile()) {
                                long length3 = file19.length();
                                if (r29 <= length3 && length3 < 4194305 && m.a(file19.getCanonicalFile().getParentFile(), file16.getCanonicalFile()) && m.a(cf.d.m(file19, "SHA-256", new af.w0(8)), str7)) {
                                    objI = th.F("-Ddh_sqlite.lib.path=" + file16.getAbsolutePath(), "-Ddh_sqlite.lib.name=" + str6);
                                    break;
                                }
                                break;
                            }
                        }
                        objI = tVar;
                        break;
                    }
                } catch (Throwable th13) {
                    objI = n5.i(th13);
                }
                if (objI instanceof vf.h) {
                    objI = tVar;
                }
                list2 = (List) objI;
            } else {
                int size5 = arrayListA1.size();
                int i19 = 0;
                while (true) {
                    if (i19 < size5) {
                        Object obj6 = arrayListA1.get(i19);
                        i19++;
                        if (sg.r.Y((String) obj6, "-Ddh_sqlite.", false)) {
                            list2 = tVar;
                        }
                    } else {
                        Path path4 = file7.getCanonicalFile().toPath();
                        file3 = new File(file7, "mods");
                        if (!file3.isDirectory()) {
                            objI = tVar;
                            break;
                        }
                        objI = tVar;
                        break;
                        if (objI instanceof vf.h) {
                            objI = tVar;
                        }
                        list2 = (List) objI;
                    }
                }
            }
            bVarR.addAll(list2);
            Object obj7 = i0.f19915a;
            File file20 = new File(str);
            ArrayList arrayListA2 = wf.m.A0(wf.l.U(strArr), list4);
            if (arrayListA2.isEmpty()) {
                try {
                    file4 = new File(file7, "mods");
                    if (!file4.isDirectory() || !file4.getCanonicalFile().toPath().startsWith(file7.getCanonicalFile().toPath()) || (fileArrListFiles2 = file4.listFiles(new jc(2))) == null || fileArrListFiles2.length > 1024) {
                        objI2 = tVar;
                        break;
                    }
                    int length4 = fileArrListFiles2.length;
                    boolean z12 = false;
                    int i20 = 0;
                    while (true) {
                        if (i20 < length4) {
                            File file21 = fileArrListFiles2[i20];
                            if (file21.getCanonicalFile().toPath().startsWith(file4.getCanonicalFile().toPath())) {
                                int iOrdinal2 = i0.a(file21, "dhcomgithubluben/zstd/", i0.f19916b).ordinal();
                                if (iOrdinal2 != 0) {
                                    if (iOrdinal2 == 1) {
                                        z12 = true;
                                    } else if (iOrdinal2 != 2) {
                                        throw new bb.m(false);
                                    }
                                }
                                i20++;
                            }
                        } else if (z12) {
                            File file22 = new File(file20, "libzstd-jni_dh-1.5.7-12.so");
                            if (file22.isFile()) {
                                long length5 = file22.length();
                                if (r29 <= length5 && length5 < 4194305 && m.a(file22.getCanonicalFile().getParentFile(), file20.getCanonicalFile()) && m.a(cf.d.m(file22, "SHA-256", new af.w0(8)), "6de31e830667634577b8e6d4133f70b595d49f32a7a203bc045fc100ad0b51ae")) {
                                    objI2 = th.E("-DZstdNativePath=" + file22.getAbsolutePath());
                                    break;
                                }
                                break;
                            }
                        }
                        objI2 = tVar;
                        break;
                    }
                } catch (Throwable th14) {
                    objI2 = n5.i(th14);
                }
                if (objI2 instanceof vf.h) {
                    obj = tVar;
                } else {
                    obj = objI2;
                }
                list3 = (List) obj;
            } else {
                int size6 = arrayListA2.size();
                int i21 = 0;
                while (true) {
                    if (i21 < size6) {
                        Object obj8 = arrayListA2.get(i21);
                        i21++;
                        if (sg.r.Y((String) obj8, "-DZstdNativePath=", false)) {
                            list3 = tVar;
                        }
                    } else {
                        file4 = new File(file7, "mods");
                        if (!file4.isDirectory()) {
                            objI2 = tVar;
                            break;
                        }
                        objI2 = tVar;
                        break;
                        if (objI2 instanceof vf.h) {
                            obj = tVar;
                        } else {
                            obj = objI2;
                        }
                        list3 = (List) obj;
                    }
                }
            }
            bVarR.addAll(list3);
        }
        wf.r.Z(bVarR, strArr);
        bVarR.addAll(p1Var.f20107a);
        return (String[]) th.g(bVarR).toArray(new String[0]);
    }

    public static final String[] e(ServerProcess serverProcess, String str, File file, File file2, String str2, w wVar) throws NoSuchAlgorithmException, IOException {
        String absolutePath = new File(file, "bin/java").getAbsolutePath();
        String absolutePath2 = new File(str, wVar.b()).getAbsolutePath();
        File file3 = new File(str, "libmcdroid_shim.so");
        xf.b bVarR = th.r();
        StringBuilder sb2 = new StringBuilder("HOME=");
        File file4 = serverProcess.f18730b;
        sb2.append(file4.getAbsolutePath());
        bVarR.add(sb2.toString());
        bVarR.add("JAVA_HOME=" + file.getAbsolutePath());
        bVarR.add("MCDROID_JRE_HOME=" + file.getAbsolutePath());
        bVarR.add("MCDROID_APP_FILES_DIR=" + file2.getAbsolutePath());
        bVarR.add("MCDROID_INTERNAL_TMP_DIR=" + new File(file2, "mcdroid_tmp").getAbsolutePath());
        bVarR.add("MCDROID_NATIVE_LIB_DIR=" + str);
        bVarR.add("MCDROID_LOGICAL_EXE=" + absolutePath);
        bVarR.add("MCDROID_NATIVE_JAVA_LAUNCHER=" + absolutePath2);
        StringBuilder sb3 = new StringBuilder("MOD_ANDROID_RUNTIME=");
        File filesDir = serverProcess.f18732c.getFilesDir();
        m.e(filesDir, "getFilesDir(...)");
        int i4 = wVar.f5133a;
        if (i4 < 8) {
            throw new IllegalArgumentException("Invalid Java runtime");
        }
        if (!filesDir.isDirectory()) {
            throw new IllegalArgumentException("App-private files directory unavailable");
        }
        File file5 = filesDir.toPath().toRealPath(new LinkOption[0]).toFile();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        String canonicalPath = file4.getCanonicalPath();
        m.e(canonicalPath, "getCanonicalPath(...)");
        byte[] bytes = canonicalPath.getBytes(sg.a.f32172a);
        m.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        m.e(bArrDigest, "digest(...)");
        Iterator it = th.F("mod-native-runtime", wf.l.N(bArrDigest, "", new oj(22), 30), l.c.e(i4, "java-")).iterator();
        while (it.hasNext()) {
            File file6 = new File(file5, (String) it.next());
            if (!m.a(file6.getCanonicalFile(), file6.getAbsoluteFile())) {
                throw new IllegalArgumentException("Unsafe native-mod directory");
            }
            if (file6.exists() && !m.a(file6.toPath().toRealPath(new LinkOption[0]), file6.toPath())) {
                throw new IllegalArgumentException("Unsafe native-mod directory");
            }
            if (!file6.isDirectory() && !file6.mkdirs() && !file6.isDirectory()) {
                throw new IllegalStateException("Cannot prepare native-mod directory");
            }
            if (!m.a(file6.getCanonicalFile(), file6.getAbsoluteFile()) || !file6.isDirectory() || !m.a(file6.toPath().toRealPath(new LinkOption[0]), file6.toPath())) {
                throw new IllegalArgumentException("Unsafe native-mod directory");
            }
            file5 = file6;
        }
        m.c(file5);
        sb3.append(file5.getAbsolutePath());
        bVarR.add(sb3.toString());
        bVarR.add("MALLOC_TAGGING_CONTROL=none");
        bVarR.add("SCUDO_OPTIONS=MemtagCheckLevel=none");
        bVarR.add("JAVA_TOOL_OPTIONS=-Djava.home=" + file.getAbsolutePath());
        bVarR.add("LD_LIBRARY_PATH=" + str2);
        bVarR.add("PATH=/system/bin:/system/xbin");
        if (file3.exists()) {
            bVarR.add("LD_PRELOAD=" + file3.getAbsolutePath());
        }
        return (String[]) th.g(bVarR).toArray(new String[0]);
    }

    public static final String f(ServerProcess serverProcess, File file, String str, File file2, w wVar) {
        xf.b bVarR = th.r();
        bVarR.add(file.getAbsolutePath());
        LinkedHashMap linkedHashMap = l5.f4208a;
        Iterator it = n5.u(file2, wVar).iterator();
        while (it.hasNext()) {
            bVarR.add(((File) it.next()).getAbsolutePath());
        }
        bVarR.add(str);
        return wf.m.s0(th.g(bVarR), ":", null, null, null, 62);
    }

    public static final xe.a g(ServerProcess serverProcess, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        m.e(lowerCase, "toLowerCase(...)");
        String string = sg.k.Z0(str).toString();
        if (sg.k.e0(lowerCase, "a fatal error has been detected", false) || sg.k.e0(lowerCase, "failed setting boot class path", false) || sg.k.e0(lowerCase, "error occurred during initialization of vm", false) || sg.k.e0(lowerCase, "could not create the java virtual machine", false) || sg.k.e0(lowerCase, "sigsegv", false) || sg.k.e0(lowerCase, "sigabrt", false)) {
            return xe.a.f35935d;
        }
        if (sg.k.e0(lowerCase, "/fatal]", false) || sg.k.e0(lowerCase, " fatal]:", false)) {
            return xe.a.f35935d;
        }
        if (sg.k.e0(lowerCase, "/error]", false) || sg.k.e0(lowerCase, " error]:", false) || sg.k.e0(lowerCase, "exception in thread", false)) {
            return xe.a.f35934c;
        }
        if (sg.k.e0(lowerCase, "could not find or load main class", false) || sg.k.e0(lowerCase, "could not find main class", false)) {
            return xe.a.f35934c;
        }
        if (sg.k.e0(lowerCase, "/warn]", false) || sg.k.e0(lowerCase, " warn]:", false)) {
            return xe.a.f35933b;
        }
        return (sg.r.Y(string, "at ", false) || sg.r.Y(string, "caused by:", false) || sg.r.Y(string, "... ", false)) ? xe.a.f35933b : xe.a.f35932a;
    }

    public static f2 g0(ServerProcess serverProcess) {
        List listJ0;
        String str;
        synchronized (serverProcess.f18771x) {
            listJ0 = wf.m.J0(80, wf.m.N0(serverProcess.f18771x));
        }
        i iVar = (i) serverProcess.V.getValue();
        int i4 = serverProcess.f18753o;
        boolean zO0 = serverProcess.o0();
        String str2 = (String) serverProcess.f18735d0.getValue();
        float fFloatValue = ((Number) serverProcess.f18731b0.getValue()).floatValue();
        long j = serverProcess.F;
        Integer num = serverProcess.G;
        String str3 = serverProcess.H;
        long j10 = serverProcess.I;
        j1 j1Var = serverProcess.S;
        if (j1Var == null || (str = j1Var.f19943b) == null) {
            sg.i iVar2 = i1.f19917a;
            j1 j1VarB = i1.b(serverProcess.f18728a.f35973u, listJ0);
            str = j1VarB != null ? j1VarB.f19943b : null;
        }
        return new f2(iVar, i4, zO0, str2, fFloatValue, j, num, str3, j10, str, listJ0);
    }

    public static final String[] h(ServerProcess serverProcess, String[] strArr, w wVar) {
        if (wVar == w.JRE25) {
            g gVar = serverProcess.f18728a;
            if (gVar.f35958e != xe.k.f35995a || gVar.E != null) {
                return strArr;
            }
            m.f(strArr, "<this>");
            int length = strArr.length;
            Object[] objArrCopyOf = Arrays.copyOf(strArr, length + 1);
            objArrCopyOf[length] = "-XX:+UseCompactObjectHeaders";
            return (String[]) objArrCopyOf;
        }
        if (wVar != w.JRE8) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (!sg.r.Y(str, "--sun-misc-unsafe-memory-access=", false)) {
                    arrayList.add(str);
                }
            }
            return (String[]) arrayList.toArray(new String[0]);
        }
        List listE = th.E("-XX:+IgnoreUnrecognizedVMOptions");
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : strArr) {
            if (!sg.r.Y(str2, "--", false)) {
                arrayList2.add(str2);
            }
        }
        return (String[]) wf.m.A0(arrayList2, listE).toArray(new String[0]);
    }

    public static final String m(ServerProcess serverProcess) {
        g gVar = serverProcess.f18728a;
        String str = gVar.E != null ? serverProcess.f18741h : gVar.f35972t;
        return str == null ? "server.jar" : str;
    }

    public static boolean n0(int i4) {
        if (i4 <= 0) {
            return false;
        }
        try {
            Os.kill(i4, 0);
            return true;
        } catch (ErrnoException e10) {
            return e10.errno != OsConstants.ESRCH;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean p0(String str) {
        if (!sg.k.s0(str) && str.length() <= 64) {
            for (int i4 = 0; i4 < str.length(); i4++) {
                char cCharAt = str.charAt(i4);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '.' || cCharAt == '_' || cCharAt == '-' || cCharAt == '+') {
                }
            }
            return true;
        }
        return false;
    }

    public static w q0(String str, w wVar) {
        String str2;
        Integer numA0;
        Integer numA1;
        Integer numA2;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("^(\\d+)\\.(\\d+)(?:\\.(\\d+))?");
            m.e(patternCompile, "compile(...)");
            String input = sg.k.V0(str).toString();
            m.f(input, "input");
            Matcher matcher = patternCompile.matcher(input);
            m.e(matcher, "matcher(...)");
            int iIntValue = 0;
            sg.g gVarB = a5.b(matcher, 0, input);
            if (gVarB != null && (str2 = (String) wf.m.n0(1, gVarB.a())) != null && (numA0 = sg.r.a0(str2)) != null) {
                int iIntValue2 = numA0.intValue();
                String str3 = (String) wf.m.n0(2, gVarB.a());
                if (str3 != null && (numA1 = sg.r.a0(str3)) != null) {
                    int iIntValue3 = numA1.intValue();
                    String str4 = (String) wf.m.n0(3, gVarB.a());
                    if (str4 != null && (numA2 = sg.r.a0(str4)) != null) {
                        iIntValue = numA2.intValue();
                    }
                    if (iIntValue2 > 1) {
                        return w.JRE25;
                    }
                    if (iIntValue3 >= 21) {
                        return w.JRE21;
                    }
                    return (iIntValue3 != 20 || iIntValue < 5) ? w.JRE17 : w.JRE21;
                }
            }
        }
        return wVar;
    }

    public static /* synthetic */ void t0(ServerProcess serverProcess, String str) {
        serverProcess.s0(str, xe.a.f35932a);
    }

    /* JADX WARN: Code duplicated, block: B:159:0x02d8 A[Catch: all -> 0x0096, TryCatch #4 {all -> 0x0096, blocks: (B:4:0x0011, B:6:0x0017, B:9:0x001d, B:10:0x0044, B:18:0x0054, B:34:0x006a, B:36:0x006f, B:38:0x0073, B:40:0x0077, B:44:0x009b, B:52:0x00bf, B:53:0x00c1, B:54:0x00ce, B:56:0x00d2, B:57:0x00d5, B:58:0x00d7, B:60:0x00db, B:61:0x00de, B:62:0x00e0, B:64:0x00e4, B:65:0x00e7, B:66:0x00e9, B:68:0x00ed, B:69:0x00f0, B:70:0x00f2, B:72:0x00f6, B:73:0x00f9, B:74:0x00fb, B:76:0x00ff, B:77:0x0102, B:78:0x0104, B:80:0x0108, B:81:0x010b, B:83:0x0121, B:84:0x0123, B:100:0x014e, B:101:0x014f, B:103:0x0175, B:105:0x017d, B:109:0x0190, B:113:0x0199, B:115:0x01ab, B:117:0x01b4, B:120:0x01d0, B:121:0x01d1, B:122:0x01d2, B:125:0x01e3, B:127:0x01e7, B:129:0x01f1, B:130:0x0229, B:133:0x022f, B:135:0x0239, B:136:0x0255, B:139:0x025c, B:141:0x026a, B:142:0x0294, B:143:0x02a9, B:146:0x02b3, B:148:0x02bd, B:150:0x02c1, B:154:0x02c8, B:156:0x02ce, B:158:0x02d3, B:159:0x02d8, B:161:0x02dc, B:181:0x0322, B:184:0x032e, B:186:0x0332, B:187:0x035d, B:188:0x0371, B:179:0x031c, B:164:0x02e2, B:166:0x02e6, B:167:0x02e8, B:169:0x02ef, B:170:0x02f0, B:172:0x02fc, B:174:0x030a, B:175:0x030b, B:176:0x030c, B:47:0x00b2, B:49:0x00b8, B:51:0x00bc, B:43:0x0099, B:22:0x005b, B:25:0x005f, B:30:0x0064, B:29:0x0063, B:13:0x0049, B:16:0x004e, B:20:0x0057, B:24:0x005d, B:168:0x02e9), top: B:207:0x0011, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x02e6 A[Catch: all -> 0x0096, TryCatch #4 {all -> 0x0096, blocks: (B:4:0x0011, B:6:0x0017, B:9:0x001d, B:10:0x0044, B:18:0x0054, B:34:0x006a, B:36:0x006f, B:38:0x0073, B:40:0x0077, B:44:0x009b, B:52:0x00bf, B:53:0x00c1, B:54:0x00ce, B:56:0x00d2, B:57:0x00d5, B:58:0x00d7, B:60:0x00db, B:61:0x00de, B:62:0x00e0, B:64:0x00e4, B:65:0x00e7, B:66:0x00e9, B:68:0x00ed, B:69:0x00f0, B:70:0x00f2, B:72:0x00f6, B:73:0x00f9, B:74:0x00fb, B:76:0x00ff, B:77:0x0102, B:78:0x0104, B:80:0x0108, B:81:0x010b, B:83:0x0121, B:84:0x0123, B:100:0x014e, B:101:0x014f, B:103:0x0175, B:105:0x017d, B:109:0x0190, B:113:0x0199, B:115:0x01ab, B:117:0x01b4, B:120:0x01d0, B:121:0x01d1, B:122:0x01d2, B:125:0x01e3, B:127:0x01e7, B:129:0x01f1, B:130:0x0229, B:133:0x022f, B:135:0x0239, B:136:0x0255, B:139:0x025c, B:141:0x026a, B:142:0x0294, B:143:0x02a9, B:146:0x02b3, B:148:0x02bd, B:150:0x02c1, B:154:0x02c8, B:156:0x02ce, B:158:0x02d3, B:159:0x02d8, B:161:0x02dc, B:181:0x0322, B:184:0x032e, B:186:0x0332, B:187:0x035d, B:188:0x0371, B:179:0x031c, B:164:0x02e2, B:166:0x02e6, B:167:0x02e8, B:169:0x02ef, B:170:0x02f0, B:172:0x02fc, B:174:0x030a, B:175:0x030b, B:176:0x030c, B:47:0x00b2, B:49:0x00b8, B:51:0x00bc, B:43:0x0099, B:22:0x005b, B:25:0x005f, B:30:0x0064, B:29:0x0063, B:13:0x0049, B:16:0x004e, B:20:0x0057, B:24:0x005d, B:168:0x02e9), top: B:207:0x0011, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x02fc A[Catch: all -> 0x0096, TryCatch #4 {all -> 0x0096, blocks: (B:4:0x0011, B:6:0x0017, B:9:0x001d, B:10:0x0044, B:18:0x0054, B:34:0x006a, B:36:0x006f, B:38:0x0073, B:40:0x0077, B:44:0x009b, B:52:0x00bf, B:53:0x00c1, B:54:0x00ce, B:56:0x00d2, B:57:0x00d5, B:58:0x00d7, B:60:0x00db, B:61:0x00de, B:62:0x00e0, B:64:0x00e4, B:65:0x00e7, B:66:0x00e9, B:68:0x00ed, B:69:0x00f0, B:70:0x00f2, B:72:0x00f6, B:73:0x00f9, B:74:0x00fb, B:76:0x00ff, B:77:0x0102, B:78:0x0104, B:80:0x0108, B:81:0x010b, B:83:0x0121, B:84:0x0123, B:100:0x014e, B:101:0x014f, B:103:0x0175, B:105:0x017d, B:109:0x0190, B:113:0x0199, B:115:0x01ab, B:117:0x01b4, B:120:0x01d0, B:121:0x01d1, B:122:0x01d2, B:125:0x01e3, B:127:0x01e7, B:129:0x01f1, B:130:0x0229, B:133:0x022f, B:135:0x0239, B:136:0x0255, B:139:0x025c, B:141:0x026a, B:142:0x0294, B:143:0x02a9, B:146:0x02b3, B:148:0x02bd, B:150:0x02c1, B:154:0x02c8, B:156:0x02ce, B:158:0x02d3, B:159:0x02d8, B:161:0x02dc, B:181:0x0322, B:184:0x032e, B:186:0x0332, B:187:0x035d, B:188:0x0371, B:179:0x031c, B:164:0x02e2, B:166:0x02e6, B:167:0x02e8, B:169:0x02ef, B:170:0x02f0, B:172:0x02fc, B:174:0x030a, B:175:0x030b, B:176:0x030c, B:47:0x00b2, B:49:0x00b8, B:51:0x00bc, B:43:0x0099, B:22:0x005b, B:25:0x005f, B:30:0x0064, B:29:0x0063, B:13:0x0049, B:16:0x004e, B:20:0x0057, B:24:0x005d, B:168:0x02e9), top: B:207:0x0011, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0371 A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #4 {all -> 0x0096, blocks: (B:4:0x0011, B:6:0x0017, B:9:0x001d, B:10:0x0044, B:18:0x0054, B:34:0x006a, B:36:0x006f, B:38:0x0073, B:40:0x0077, B:44:0x009b, B:52:0x00bf, B:53:0x00c1, B:54:0x00ce, B:56:0x00d2, B:57:0x00d5, B:58:0x00d7, B:60:0x00db, B:61:0x00de, B:62:0x00e0, B:64:0x00e4, B:65:0x00e7, B:66:0x00e9, B:68:0x00ed, B:69:0x00f0, B:70:0x00f2, B:72:0x00f6, B:73:0x00f9, B:74:0x00fb, B:76:0x00ff, B:77:0x0102, B:78:0x0104, B:80:0x0108, B:81:0x010b, B:83:0x0121, B:84:0x0123, B:100:0x014e, B:101:0x014f, B:103:0x0175, B:105:0x017d, B:109:0x0190, B:113:0x0199, B:115:0x01ab, B:117:0x01b4, B:120:0x01d0, B:121:0x01d1, B:122:0x01d2, B:125:0x01e3, B:127:0x01e7, B:129:0x01f1, B:130:0x0229, B:133:0x022f, B:135:0x0239, B:136:0x0255, B:139:0x025c, B:141:0x026a, B:142:0x0294, B:143:0x02a9, B:146:0x02b3, B:148:0x02bd, B:150:0x02c1, B:154:0x02c8, B:156:0x02ce, B:158:0x02d3, B:159:0x02d8, B:161:0x02dc, B:181:0x0322, B:184:0x032e, B:186:0x0332, B:187:0x035d, B:188:0x0371, B:179:0x031c, B:164:0x02e2, B:166:0x02e6, B:167:0x02e8, B:169:0x02ef, B:170:0x02f0, B:172:0x02fc, B:174:0x030a, B:175:0x030b, B:176:0x030c, B:47:0x00b2, B:49:0x00b8, B:51:0x00bc, B:43:0x0099, B:22:0x005b, B:25:0x005f, B:30:0x0064, B:29:0x0063, B:13:0x0049, B:16:0x004e, B:20:0x0057, B:24:0x005d, B:168:0x02e9), top: B:207:0x0011, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x02e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final void v(ServerProcess serverProcess, c cVar) {
        d1 d1VarA;
        Integer num;
        j1 j1VarB;
        ArrayDeque arrayDeque;
        synchronized (serverProcess.f18755p) {
            try {
                int i4 = cVar.f2896a;
                if (serverProcess.f18757q == cVar && serverProcess.f18753o == i4) {
                    c cVar2 = serverProcess.f18757q;
                    androidx.room.h hVar = new androidx.room.h(1, serverProcess, ServerProcess.class, "nativeWaitpid", "nativeWaitpid(I)I", 0, 28);
                    androidx.room.h hVar2 = new androidx.room.h(1, serverProcess, ServerProcess.class, "isPidAlive", "isPidAlive(I)Z", 0, 29);
                    synchronized (cVar) {
                        if (cVar2 != cVar) {
                            d1VarA = null;
                        } else if (cVar.f2897b) {
                            d1VarA = null;
                        } else {
                            d1VarA = cVar.a(cVar2, hVar, hVar2);
                            if (d1VarA != null && d1VarA.f19806a) {
                                cVar.f2897b = true;
                            } else {
                                d1VarA = null;
                            }
                        }
                    }
                    if (d1VarA != null) {
                        boolean z2 = serverProcess.C;
                        if (z2 && serverProcess.E && d1VarA.f19807b != null) {
                            serverProcess.u0("Stopped after saving (process exit " + d1VarA.f19807b.intValue() + ").");
                            num = 0;
                        } else {
                            num = d1VarA.f19807b;
                        }
                        serverProcess.E = false;
                        serverProcess.D = null;
                        k1 k1VarI = v.i(num, (i) serverProcess.V.getValue(), z2, serverProcess.L);
                        String str = k1VarI.f19971c;
                        serverProcess.s0(str, (num == null || num.intValue() != 0 || k1VarI.f19969a) ? xe.a.f35934c : xe.a.f35932a);
                        serverProcess.G = num;
                        serverProcess.H = str;
                        serverProcess.I = System.currentTimeMillis();
                        try {
                            FileOutputStream fileOutputStream = serverProcess.f18759r;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            serverProcess.f18759r = null;
                        } catch (Exception unused) {
                        }
                        try {
                            FileInputStream fileInputStream = serverProcess.f18761s;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            serverProcess.f18761s = null;
                        } catch (Exception unused2) {
                        }
                        try {
                            FileInputStream fileInputStream2 = serverProcess.f18763t;
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            serverProcess.f18763t = null;
                        } catch (Exception unused3) {
                        }
                        try {
                            ParcelFileDescriptor parcelFileDescriptor = serverProcess.f18765u;
                            if (parcelFileDescriptor != null) {
                                parcelFileDescriptor.close();
                            }
                            serverProcess.f18765u = null;
                        } catch (Exception unused4) {
                        }
                        try {
                            ParcelFileDescriptor parcelFileDescriptor2 = serverProcess.f18767v;
                            if (parcelFileDescriptor2 != null) {
                                parcelFileDescriptor2.close();
                            }
                            serverProcess.f18767v = null;
                        } catch (Exception unused5) {
                        }
                        try {
                            ParcelFileDescriptor parcelFileDescriptor3 = serverProcess.f18769w;
                            if (parcelFileDescriptor3 != null) {
                                parcelFileDescriptor3.close();
                            }
                            serverProcess.f18769w = null;
                        } catch (Exception unused6) {
                        }
                        b2 b2Var = serverProcess.K;
                        if (b2Var != null) {
                            b2Var.cancel(null);
                        }
                        serverProcess.K = null;
                        serverProcess.f18753o = -1;
                        h1 h1Var = serverProcess.X;
                        j jVar = new j();
                        h1Var.getClass();
                        h1Var.k(null, jVar);
                        if (k1VarI.f19970b) {
                            ArrayDeque arrayDeque2 = serverProcess.f18771x;
                            synchronized (arrayDeque2) {
                                try {
                                    arrayDeque = arrayDeque2;
                                    try {
                                        boolean z8 = SystemClock.elapsedRealtime() - serverProcess.B < 600000;
                                        List listN0 = wf.m.N0(serverProcess.f18775z);
                                        if (!z8) {
                                            listN0 = null;
                                        }
                                        if (listN0 == null) {
                                            listN0 = wf.t.f35060a;
                                        }
                                        serverProcess.f18775z.clear();
                                        ArrayList arrayListA0 = wf.m.A0(B0(serverProcess), listN0);
                                        ze.m mVar = ze.m.f37368a;
                                        if (!ze.m.c(wf.m.s0(arrayListA0, "\n", null, null, null, 62), "PROCESS_EXIT_UNEXPECTED").equals("PROCESS_EXIT_UNEXPECTED") || serverProcess.f18751n.isEmpty()) {
                                            ze.i iVar = ze.i.f37320a;
                                            ze.i.a(serverProcess.f18728a, serverProcess.V.getValue() == i.f35982c ? "RUNNING" : "START_JVM", k1VarI.f19969a ? "STARTUP_EXIT_BEFORE_READY" : "PROCESS_EXIT_UNEXPECTED", wf.m.s0(arrayListA0, "\n", null, null, null, 62), serverProcess.f18747l, num != null ? num.intValue() : -1, arrayListA0, serverProcess.f18749m, null, null, null, 1792);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    arrayDeque = arrayDeque2;
                                }
                            }
                        }
                        ze.i.f37320a.c(serverProcess.f18728a, serverProcess.f18747l, false, 0);
                        serverProcess.C = false;
                        if (!serverProcess.M || z2 || serverProcess.O || serverProcess.V.getValue() == i.f35982c) {
                            if (serverProcess.M && !z2 && serverProcess.V.getValue() != i.f35982c) {
                                df.u0 u0Var = df.u0.f20196a;
                                df.u0.k(serverProcess.f18732c, serverProcess.f18728a.f35954a, "JVM exit " + num + " during a start with the cache");
                            }
                            if (!serverProcess.f18768v0 || z2) {
                                serverProcess.f18768v0 = false;
                                if (serverProcess.f18728a.E == null || z2 || serverProcess.V.getValue() == i.f35982c || !(serverProcess.L || k1VarI.f19969a || num == null || num.intValue() != 0)) {
                                    if ((!serverProcess.L || k1VarI.f19969a) && !z2) {
                                        if (serverProcess.S == null) {
                                            synchronized (serverProcess.f18771x) {
                                                List listN1 = wf.m.N0(serverProcess.f18771x);
                                            }
                                            sg.i iVar2 = i1.f19917a;
                                            j1VarB = i1.b(serverProcess.f18728a.f35973u, listN1);
                                            if (j1VarB != null) {
                                                serverProcess.S = j1VarB;
                                                h1 h1Var2 = serverProcess.f18735d0;
                                                String str2 = j1VarB.f19942a;
                                                h1Var2.getClass();
                                                h1Var2.k(null, str2);
                                            }
                                        }
                                        h1 h1Var3 = serverProcess.V;
                                        i iVar3 = i.f35983d;
                                        h1Var3.getClass();
                                        h1Var3.k(null, iVar3);
                                        serverProcess.J = null;
                                    } else if (num != null && num.intValue() == 0) {
                                        serverProcess.h0 = 0;
                                        h1 h1Var4 = serverProcess.V;
                                        i iVar4 = i.f35980a;
                                        h1Var4.getClass();
                                        h1Var4.k(null, iVar4);
                                        serverProcess.J = null;
                                    } else if (serverProcess.V.getValue() == i.f35980a || z2) {
                                        serverProcess.h0 = 0;
                                        h1 h1Var5 = serverProcess.V;
                                        i iVar5 = i.f35980a;
                                        h1Var5.getClass();
                                        h1Var5.k(null, iVar5);
                                        serverProcess.J = null;
                                    } else {
                                        int i10 = serverProcess.h0;
                                        if (i10 < 3) {
                                            serverProcess.h0 = i10 + 1;
                                            serverProcess.s0("Auto-restart (attempt " + serverProcess.h0 + "/3)...", xe.a.f35933b);
                                            h1 h1Var6 = serverProcess.V;
                                            i iVar6 = i.f35981b;
                                            h1Var6.getClass();
                                            h1Var6.k(null, iVar6);
                                            serverProcess.h0();
                                        } else {
                                            serverProcess.s0("Too many crashes. Server stopped.", xe.a.f35935d);
                                            h1 h1Var7 = serverProcess.V;
                                            i iVar7 = i.f35983d;
                                            h1Var7.getClass();
                                            h1Var7.k(null, iVar7);
                                            serverProcess.J = null;
                                        }
                                    }
                                } else if (serverProcess.j < 4) {
                                    serverProcess.F0();
                                } else if (serverProcess.L) {
                                    if (serverProcess.S == null) {
                                        synchronized (serverProcess.f18771x) {
                                            List listN2 = wf.m.N0(serverProcess.f18771x);
                                            sg.i iVar8 = i1.f19917a;
                                            j1VarB = i1.b(serverProcess.f18728a.f35973u, listN2);
                                            if (j1VarB != null) {
                                                serverProcess.S = j1VarB;
                                                h1 h1Var8 = serverProcess.f18735d0;
                                                String str3 = j1VarB.f19942a;
                                                h1Var8.getClass();
                                                h1Var8.k(null, str3);
                                            }
                                        }
                                    }
                                    h1 h1Var9 = serverProcess.V;
                                    i iVar9 = i.f35983d;
                                    h1Var9.getClass();
                                    h1Var9.k(null, iVar9);
                                    serverProcess.J = null;
                                } else {
                                    if (serverProcess.S == null) {
                                        synchronized (serverProcess.f18771x) {
                                            List listN3 = wf.m.N0(serverProcess.f18771x);
                                            sg.i iVar10 = i1.f19917a;
                                            j1VarB = i1.b(serverProcess.f18728a.f35973u, listN3);
                                            if (j1VarB != null) {
                                                serverProcess.S = j1VarB;
                                                h1 h1Var10 = serverProcess.f18735d0;
                                                String str4 = j1VarB.f19942a;
                                                h1Var10.getClass();
                                                h1Var10.k(null, str4);
                                            }
                                        }
                                    }
                                    h1 h1Var11 = serverProcess.V;
                                    i iVar11 = i.f35983d;
                                    h1Var11.getClass();
                                    h1Var11.k(null, iVar11);
                                    serverProcess.J = null;
                                }
                            } else {
                                serverProcess.f18768v0 = false;
                                b0 b0Var = serverProcess.f18764t0;
                                b0Var.f30525a = 0L;
                                b0Var.f30527c = 0L;
                                int i11 = serverProcess.h0;
                                if (i11 < 3) {
                                    serverProcess.h0 = i11 + 1;
                                    serverProcess.s0("Watchdog restart (attempt " + serverProcess.h0 + "/3)...", xe.a.f35933b);
                                    h1 h1Var12 = serverProcess.V;
                                    i iVar12 = i.f35981b;
                                    h1Var12.getClass();
                                    h1Var12.k(null, iVar12);
                                    serverProcess.h0();
                                } else {
                                    serverProcess.s0("Too many restarts. Server stopped.", xe.a.f35935d);
                                    h1 h1Var13 = serverProcess.V;
                                    i iVar13 = i.f35983d;
                                    h1Var13.getClass();
                                    h1Var13.k(null, iVar13);
                                    serverProcess.J = null;
                                }
                            }
                        } else {
                            serverProcess.M = false;
                            serverProcess.N = true;
                            df.u0 u0Var2 = df.u0.f20196a;
                            df.u0.k(serverProcess.f18732c, serverProcess.f18728a.f35954a, "JVM exit " + num + " before Paper started");
                            serverProcess.s0("[McHost] The Java start cache could not be used; starting without it.", xe.a.f35933b);
                            serverProcess.L = false;
                            h1 h1Var14 = serverProcess.V;
                            i iVar14 = i.f35981b;
                            h1Var14.getClass();
                            h1Var14.k(null, iVar14);
                            serverProcess.h0();
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static final boolean y(ServerProcess serverProcess, int i4) {
        Object objI;
        Object objI2;
        serverProcess.getClass();
        try {
            File[] fileArrListFiles = new File("/proc/" + i4 + "/task").listFiles();
            boolean z2 = true;
            if (fileArrListFiles == null) {
                return true;
            }
            int length = fileArrListFiles.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z2 = false;
                    break;
                }
                try {
                    objI2 = sg.k.V0(l.A(new File(fileArrListFiles[i10], "comm"))).toString();
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = "";
                }
                if (m.a(objI2, "Server thread")) {
                    break;
                }
                i10++;
            }
            objI = Boolean.valueOf(z2);
        } catch (Throwable th3) {
            objI = n5.i(th3);
        }
        Object obj = Boolean.TRUE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return ((Boolean) objI).booleanValue();
    }

    public static final void z(ServerProcess serverProcess, String str) {
        t0 t0VarB;
        Double dN;
        Pattern patternCompile = Pattern.compile("\\u001B\\[[;\\d]*m|§.");
        m.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        m.e(strReplaceAll, "replaceAll(...)");
        Double d10 = null;
        if (sg.k.e0(strReplaceAll, "TPS from last", false) && (dN = sg.q.N(sg.k.a1(sg.k.V0(sg.k.P0(sg.k.M0(':', strReplaceAll, strReplaceAll), ',')).toString(), '*'))) != null) {
            double dDoubleValue = dN.doubleValue();
            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE && 0.0d <= dDoubleValue && dDoubleValue <= 20.0d) {
                d10 = dN;
            }
        }
        if (d10 != null) {
            double dDoubleValue2 = d10.doubleValue();
            serverProcess.Z = SystemClock.elapsedRealtime();
            serverProcess.y0(j.a((j) serverProcess.X.getValue(), Double.valueOf(dDoubleValue2), 0.0d, 0.0d, null, 0, null, false, false, null, false, null, 8190));
            if (serverProcess.V.getValue() == i.f35982c) {
                u0 u0Var = serverProcess.f18762s0;
                long j = serverProcess.Z;
                synchronized (u0Var) {
                    try {
                        if (dDoubleValue2 < 17.0d) {
                            t0VarB = u0Var.a(j);
                        } else {
                            t0VarB = dDoubleValue2 >= 18.0d ? u0Var.b(j) : t0.f31013a;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                serverProcess.x0(t0VarB);
            }
        }
    }

    public final void C0(String cmd) {
        m.f(cmd, "cmd");
        String strA1 = sg.k.a1(sg.k.V0(cmd).toString(), '/');
        s0("[USER] > ".concat(cmd), xe.a.f35932a);
        if (strA1.length() == 0) {
            return;
        }
        D0(strA1);
    }

    public final void D0(String str) {
        String strA1 = sg.k.a1(sg.k.V0(str).toString(), '/');
        if (strA1.length() == 0) {
            return;
        }
        e0.D(this.f18734d, null, null, new a0.k(this, strA1, null, 27), 3);
    }

    public final void F0() {
        this.j++;
        h1 h1Var = this.V;
        i iVar = i.f35981b;
        h1Var.getClass();
        ag.c cVar = null;
        h1Var.k(null, iVar);
        h1 h1Var2 = this.f18731b0;
        Float fValueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        h1Var2.getClass();
        h1Var2.k(null, fValueOf);
        h1 h1Var3 = this.f18735d0;
        h1Var3.getClass();
        h1Var3.k(null, "Repairing the modpack...");
        u0("The modpack stopped before it finished starting. McHost is looking for the cause (repair " + this.j + " of 4)...");
        b2 b2Var = this.J;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        c0 c0Var = this.f18734d;
        bh.e eVar = p0.f33590a;
        this.J = e0.D(c0Var, bh.d.f2868b, null, new c2(this, cVar, 0), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G0(cg.c cVar) throws Throwable {
        d2 d2Var;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        Throwable th2;
        if (cVar instanceof d2) {
            d2Var = (d2) cVar;
            int i10 = d2Var.f19812e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d2Var.f19812e = i10 - Integer.MIN_VALUE;
            } else {
                d2Var = new d2(this, cVar);
            }
        } else {
            d2Var = new d2(this, cVar);
        }
        Object obj = d2Var.f19810c;
        bg.a aVar = bg.a.f2840a;
        int i11 = d2Var.f19812e;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mutex = this.f18770w0;
                d2Var.f19808a = mutex;
                i4 = 0;
                d2Var.f19809b = 0;
                d2Var.f19812e = 1;
                if (mutex.I(d2Var) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = d2Var.f19808a;
                try {
                    n5.y(obj);
                    vf.r rVar = vf.r.f34459a;
                    mutex2.Q(null);
                    return rVar;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = d2Var.f19809b;
            Mutex mutex3 = d2Var.f19808a;
            n5.y(obj);
            mutex = mutex3;
            bh.e eVar = p0.f33590a;
            bh.d dVar = bh.d.f2868b;
            e2 e2Var = new e2(this, null);
            d2Var.f19808a = mutex;
            d2Var.f19809b = i4;
            d2Var.f19812e = 2;
            if (e0.P(dVar, e2Var, d2Var) != aVar) {
                mutex2 = mutex;
                vf.r rVar2 = vf.r.f34459a;
                mutex2.Q(null);
                return rVar2;
            }
            return aVar;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    public final void I0(String str) {
        boolean z2;
        boolean z8;
        j1 j1VarC;
        boolean z10;
        List listI0;
        boolean z11;
        ArrayList arrayListB0;
        Float fValueOf = Float.valueOf(0.45f);
        Float fValueOf2 = Float.valueOf(0.5f);
        Float fValueOf3 = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        String strH0 = H0(str);
        if (this.L) {
            return;
        }
        if (this.f18728a.f35958e == xe.k.f35995a) {
            v0 v0Var = this.f18756p0;
            v0Var.getClass();
            if (sg.k.e0(strH0, "Preparing level ", false) || sg.k.e0(strH0, "Preparing spawn area", false)) {
                v0Var.f20231a = true;
            }
            if (v0Var.f20231a && v0.f20230b.a(strH0) && o0()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (this.f18728a.E != null) {
            hc hcVar = this.f18754o0;
            hcVar.getClass();
            if (sg.k.e0(strH0, "Preparing level", true) || sg.k.e0(strH0, "Preparing start region", true)) {
                hcVar.f17281a = true;
            }
            if (hcVar.f17281a) {
                Pattern patternCompile = Pattern.compile("Done \\([0-9.,]+s\\)!");
                m.e(patternCompile, "compile(...)");
                if (patternCompile.matcher(strH0).find() && sg.k.e0(strH0, "For help, type", true) && o0()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        Object value = this.V.getValue();
        i iVar = i.f35982c;
        if (value != iVar && !this.f18728a.f35977y && sg.k.e0(strH0, "Downloading mojang", true)) {
            v0("External download blocked: Paperclip tried to download Mojang/server dependencies during launch. Upload complete runnable server files instead.");
            return;
        }
        ag.c cVar = null;
        if (this.f18728a.E == null || this.C || this.V.getValue() == iVar || !sg.k.e0(strH0, "at toni.missingmodschecker.", false)) {
            j1VarC = null;
        } else {
            synchronized (this.f18771x) {
                arrayListB0 = wf.m.B0(wf.m.N0(this.f18771x), strH0);
            }
            sg.i iVar2 = i1.f19917a;
            List listJ0 = wf.m.J0(200, arrayListB0);
            ArrayList arrayList = new ArrayList(wf.n.T(listJ0, 10));
            Iterator it = listJ0.iterator();
            while (it.hasNext()) {
                arrayList.add(i1.a((String) it.next()));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                if (!sg.k.s0((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            j1VarC = i1.c(arrayList2);
        }
        if (j1VarC != null) {
            this.L = true;
            this.S = j1VarC;
            h1 h1Var = this.f18731b0;
            h1Var.getClass();
            h1Var.k(null, fValueOf3);
            h1 h1Var2 = this.f18735d0;
            String str2 = j1VarC.f19942a;
            h1Var2.getClass();
            h1Var2.k(null, str2);
            return;
        }
        sg.i iVar3 = l1.f19994a;
        if ((!(this.f18728a.E != null) || this.C || strH0.length() > 2048 || sg.k.f0(strH0, '\n') || sg.k.f0(strH0, '\r')) ? false : l1.f19994a.e(sg.k.V0(strH0).toString())) {
            this.L = true;
            h1 h1Var3 = this.f18731b0;
            h1Var3.getClass();
            h1Var3.k(null, fValueOf3);
            h1 h1Var4 = this.f18735d0;
            h1Var4.getClass();
            h1Var4.k(null, "Server failed");
            return;
        }
        sg.i iVar4 = g0.f19876a;
        boolean z12 = this.f18728a.E != null;
        Object value2 = this.V.getValue();
        i iVar5 = i.f35982c;
        boolean z13 = value2 == iVar5;
        boolean z14 = this.C;
        if (!z12 || z13 || z14 || strH0.length() > 2048 || sg.k.f0(strH0, '\n') || sg.k.f0(strH0, '\r')) {
            z10 = false;
        } else {
            String string = sg.k.V0(strH0).toString();
            if (g0.f19876a.e(string) || g0.f19877b.e(string)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            this.L = true;
            h1 h1Var5 = this.f18731b0;
            h1Var5.getClass();
            h1Var5.k(null, fValueOf3);
            h1 h1Var6 = this.f18735d0;
            h1Var6.getClass();
            h1Var6.k(null, "Incompatible mods");
        }
        if (this.V.getValue() != iVar5) {
            String lowerCase = strH0.toLowerCase(Locale.ROOT);
            m.e(lowerCase, "toLowerCase(...)");
            sg.i iVar6 = n4.f20071a;
            if (n4.f20071a.e(sg.k.V0(strH0).toString()) || sg.k.e0(lowerCase, "failed to start the minecraft server", false) || sg.k.e0(lowerCase, "loadingfailedexception: loading errors encountered", false) || sg.k.e0(lowerCase, "failed to initialize server", false) || sg.k.e0(lowerCase, "failed to bind to port", false) || sg.k.e0(lowerCase, "this crash report has been saved to", false) || sg.k.e0(lowerCase, "crash report saved to", false) || sg.k.e0(lowerCase, "encountered an unexpected exception", false)) {
                v0(strH0);
                return;
            }
        }
        if (!z2 && !z8) {
            g gVar = this.f18728a;
            if (gVar.E != null || gVar.f35958e == xe.k.f35995a || (!sg.k.e0(strH0, "Done (", false) && !sg.k.e0(strH0, "Done!", false) && ((this.f18728a.f35958e != xe.k.f36000f || !sg.k.e0(strH0, "Server is now running", false)) && !sg.k.e0(strH0, "Done preparando nivel", false) && !sg.k.e0(strH0, "Done preparing level", false) && !sg.k.e0(strH0, "For help, type \"help\"", false) && !sg.k.e0(strH0, "help for help", false) && !sg.k.e0(strH0, "Listening on", false) && !sg.k.e0(strH0, "Server Running On Port:", false) && !sg.k.e0(strH0, "Startup complete", false) && !sg.k.e0(strH0, "Started server; took", false) && !sg.k.e0(strH0, "Server is now running.", false)))) {
                if (sg.k.e0(strH0, "Starting Minecraft server on", false)) {
                    h1 h1Var7 = this.f18731b0;
                    Float fValueOf4 = Float.valueOf(0.75f);
                    h1Var7.getClass();
                    h1Var7.k(null, fValueOf4);
                    h1 h1Var8 = this.f18735d0;
                    h1Var8.getClass();
                    h1Var8.k(null, "Opening port...");
                    return;
                }
                if (sg.k.e0(strH0, "Preparing level", false)) {
                    h1 h1Var9 = this.f18731b0;
                    Float fValueOf5 = Float.valueOf(0.85f);
                    h1Var9.getClass();
                    h1Var9.k(null, fValueOf5);
                    h1 h1Var10 = this.f18735d0;
                    h1Var10.getClass();
                    h1Var10.k(null, "Preparing world...");
                    return;
                }
                if (this.f18728a.E != null && (sg.k.e0(strH0, "Loading mods", true) || sg.k.e0(strH0, "Mod List", true) || sg.k.e0(strH0, "with Fabric Loader", true))) {
                    h1 h1Var11 = this.f18731b0;
                    h1Var11.getClass();
                    h1Var11.k(null, fValueOf2);
                    h1 h1Var12 = this.f18735d0;
                    h1Var12.getClass();
                    h1Var12.k(null, "Loading mods...");
                    return;
                }
                if (sg.k.e0(strH0, "Starting Minecraft server", false)) {
                    h1 h1Var13 = this.f18731b0;
                    Float fValueOf6 = Float.valueOf(0.7f);
                    h1Var13.getClass();
                    h1Var13.k(null, fValueOf6);
                    h1 h1Var14 = this.f18735d0;
                    h1Var14.getClass();
                    h1Var14.k(null, "Starting Minecraft...");
                    return;
                }
                if (this.M) {
                    z11 = false;
                    if (sg.k.e0(strH0, "[warning][aot]", false)) {
                        this.Q = true;
                        return;
                    }
                } else {
                    z11 = false;
                }
                if (sg.k.e0(strH0, "Loading Paper", z11) || sg.k.e0(strH0, "Starting org.bukkit.craftbukkit.Main", z11)) {
                    this.O = true;
                    h1 h1Var15 = this.f18731b0;
                    h1Var15.getClass();
                    h1Var15.k(null, fValueOf2);
                    h1 h1Var16 = this.f18735d0;
                    h1Var16.getClass();
                    h1Var16.k(null, "Paper Bootstrap...");
                    return;
                }
                if (sg.k.e0(strH0, "Downloading mojang", true)) {
                    h1 h1Var17 = this.f18731b0;
                    h1Var17.getClass();
                    h1Var17.k(null, fValueOf);
                    h1 h1Var18 = this.f18735d0;
                    h1Var18.getClass();
                    h1Var18.k(null, "Downloading Paper setup files...");
                    return;
                }
                if (sg.k.e0(strH0, "Remapping server", false)) {
                    h1 h1Var19 = this.f18731b0;
                    h1Var19.getClass();
                    h1Var19.k(null, fValueOf);
                    h1 h1Var20 = this.f18735d0;
                    h1Var20.getClass();
                    h1Var20.k(null, "Remapping...");
                    return;
                }
                if (sg.k.e0(strH0, "Native process fork-exec complete", false)) {
                    h1 h1Var21 = this.f18731b0;
                    Float fValueOf7 = Float.valueOf(0.35f);
                    h1Var21.getClass();
                    h1Var21.k(null, fValueOf7);
                    h1 h1Var22 = this.f18735d0;
                    h1Var22.getClass();
                    h1Var22.k(null, "Starting JRE...");
                    return;
                }
                if (sg.k.e0(strH0, "JRE integrity verified", false)) {
                    h1 h1Var23 = this.f18731b0;
                    Float fValueOf8 = Float.valueOf(0.15f);
                    h1Var23.getClass();
                    h1Var23.k(null, fValueOf8);
                    h1 h1Var24 = this.f18735d0;
                    h1Var24.getClass();
                    h1Var24.k(null, "Preparing JRE...");
                    return;
                }
                return;
            }
        }
        ze.n0 n0Var = this.f18745k;
        synchronized (n0Var) {
            try {
                if (n0Var.f37400c) {
                    listI0 = null;
                } else {
                    n0Var.f37400c = true;
                    LinkedHashSet linkedHashSet = n0Var.f37398a;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : linkedHashSet) {
                        String str3 = (String) obj2;
                        HashSet hashSet = n0Var.f37399b;
                        if (hashSet == null || !hashSet.isEmpty()) {
                            Iterator it2 = hashSet.iterator();
                            do {
                                if (it2.hasNext()) {
                                }
                            } while (!sg.r.R((String) it2.next(), str3));
                        }
                        arrayList3.add(obj2);
                    }
                    listI0 = wf.m.I0(arrayList3, 16);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (listI0 != null) {
            ze.i iVar7 = ze.i.f37320a;
            g gVar2 = this.f18728a;
            String str4 = this.f18747l;
            int i10 = this.f18749m;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.F;
            ze.i.b(iVar7, gVar2, "SERVER_START_OBSERVED", str4, i10, null, jCurrentTimeMillis < 0 ? 0L : jCurrentTimeMillis, 16);
            if (this.f18728a.f35958e == xe.k.f35995a) {
                Iterator it3 = listI0.iterator();
                while (it3.hasNext()) {
                    ze.i.b(ze.i.f37320a, this.f18728a, "PLUGIN_ENABLE_OBSERVED", this.f18747l, this.f18749m, (String) it3.next(), 0L, 32);
                }
            }
            e0.D(this.f18734d, null, null, new t3(this, cVar, 8), 3);
        }
        h1 h1Var25 = this.V;
        i iVar8 = i.f35982c;
        h1Var25.getClass();
        h1Var25.k(null, iVar8);
        h1 h1Var26 = this.f18731b0;
        Float fValueOf9 = Float.valueOf(1.0f);
        h1Var26.getClass();
        h1Var26.k(null, fValueOf9);
        h1 h1Var27 = this.f18735d0;
        h1Var27.getClass();
        h1Var27.k(null, "Running");
        n0 n0Var2 = this.P;
        if (n0Var2 != null) {
            df.u0 u0Var = df.u0.f20196a;
            df.u0.f20201f.put(n0Var2.f20052a, n0Var2);
        }
        if (this.Q) {
            df.u0 u0Var2 = df.u0.f20196a;
            df.u0.k(this.f18732c, this.f18728a.f35954a, "the JVM did not use it");
            n0 n0Var3 = this.R;
            if (n0Var3 != null) {
                df.u0.f20201f.put(n0Var3.f20052a, n0Var3);
            }
        }
    }

    public final void a0(String text) {
        m.f(text, "text");
        Pattern patternCompile = Pattern.compile("[\\r\\n]");
        m.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(text).replaceAll(" ");
        m.e(strReplaceAll, "replaceAll(...)");
        String string = sg.k.V0(strReplaceAll).toString();
        if (string.length() > 0) {
            D0("say " + string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b0(g gVar, cg.c cVar) {
        q1 q1Var;
        vf.r rVar = vf.r.f34459a;
        if (cVar instanceof q1) {
            q1Var = (q1) cVar;
            int i4 = q1Var.f20128d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                q1Var.f20128d = i4 - Integer.MIN_VALUE;
            } else {
                q1Var = new q1(this, cVar);
            }
        } else {
            q1Var = new q1(this, cVar);
        }
        Object obj = q1Var.f20126b;
        Object obj2 = bg.a.f2840a;
        int i10 = q1Var.f20128d;
        if (i10 == 0) {
            n5.y(obj);
            if (this.W.f36175a.getValue() != i.f35982c || this.C) {
                throw new IllegalStateException("Server is not ready for commands.");
            }
            kg.c n1Var = new df.n1(0);
            q1Var.f20125a = gVar;
            q1Var.f20128d = 1;
            if (f0("whitelist reload", n1Var, q1Var) != obj2) {
            }
            return obj2;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                n5.y(obj);
                return rVar;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return rVar;
        }
        gVar = q1Var.f20125a;
        n5.y(obj);
        if (gVar.f35967o) {
            kg.c n1Var2 = new df.n1(1);
            q1Var.f20125a = null;
            q1Var.f20128d = 2;
            if (f0("whitelist on", n1Var2, q1Var) == obj2) {
                return obj2;
            }
            return rVar;
        }
        kg.c n1Var3 = new df.n1(2);
        q1Var.f20125a = null;
        q1Var.f20128d = 3;
        if (f0("whitelist off", n1Var3, q1Var) == obj2) {
            return obj2;
        }
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    /* JADX WARN: Code duplicated, block: B:22:0x009e  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:39:0x0108  */
    /* JADX WARN: Code duplicated, block: B:40:0x010b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0120  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137  */
    /* JADX WARN: Code duplicated, block: B:48:0x013d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x0155  */
    /* JADX WARN: Code duplicated, block: B:58:0x0161  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:61:0x016c  */
    /* JADX WARN: Code duplicated, block: B:67:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x018c  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x018c -> B:69:0x018d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c0(java.util.List r23, long r24, long r26, cg.c r28) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mcdroid.service.ServerProcess.c0(java.util.List, long, long, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e0(File file, cg.c cVar) throws Throwable {
        t1 t1Var;
        Mutex mutex;
        int i4;
        Throwable th2;
        Mutex mutex2;
        if (cVar instanceof t1) {
            t1Var = (t1) cVar;
            int i10 = t1Var.f20192f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                t1Var.f20192f = i10 - Integer.MIN_VALUE;
            } else {
                t1Var = new t1(this, cVar);
            }
        } else {
            t1Var = new t1(this, cVar);
        }
        Object obj = t1Var.f20190d;
        bg.a aVar = bg.a.f2840a;
        int i11 = t1Var.f20192f;
        try {
            if (i11 == 0) {
                n5.y(obj);
                t1Var.f20187a = file;
                mutex = this.f18770w0;
                t1Var.f20188b = mutex;
                i4 = 0;
                t1Var.f20189c = 0;
                t1Var.f20192f = 1;
                if (mutex.I(t1Var) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = t1Var.f20188b;
                try {
                    n5.y(obj);
                    Boolean bool = (Boolean) obj;
                    bool.getClass();
                    mutex2.Q(null);
                    return bool;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            int i12 = t1Var.f20189c;
            Mutex mutex3 = t1Var.f20188b;
            File file2 = t1Var.f20187a;
            n5.y(obj);
            mutex = mutex3;
            i4 = i12;
            file = file2;
            bh.e eVar = p0.f33590a;
            bh.d dVar = bh.d.f2868b;
            u1 u1Var = new u1(this, file, null);
            t1Var.f20187a = null;
            t1Var.f20188b = mutex;
            t1Var.f20189c = i4;
            t1Var.f20192f = 2;
            Object objP = e0.P(dVar, u1Var, t1Var);
            if (objP != aVar) {
                Mutex mutex4 = mutex;
                obj = objP;
                mutex2 = mutex4;
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                mutex2.Q(null);
                return bool2;
            }
            return aVar;
        } catch (Throwable th4) {
            Mutex mutex5 = mutex;
            th2 = th4;
            mutex2 = mutex5;
            mutex2.Q(null);
            throw th2;
        }
    }

    public final Object f0(String str, kg.c cVar, cg.c cVar2) {
        Object objM = e0.m(new w1(this, str, cVar, null), cVar2);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }

    public final void h0() {
        synchronized (this.f18771x) {
            this.f18773y.clear();
        }
        b2 b2Var = this.J;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        c0 c0Var = this.f18734d;
        bh.e eVar = p0.f33590a;
        this.J = e0.D(c0Var, bh.d.f2868b, null, new kk(this, null), 2);
    }

    public final File i0(w wVar) {
        Object obj;
        File parentFile;
        File parentFile2;
        File fileH = l5.h(this.f18732c, wVar);
        if (!n5.g(fileH, wVar).exists()) {
            hg.h hVar = new hg.h(l.F(fileH).c(3));
            while (true) {
                obj = null;
                if (!hVar.hasNext()) {
                    break;
                }
                Object next = hVar.next();
                File file = (File) next;
                if (file.isFile() && m.a(file.getName(), "modules")) {
                    File parentFile3 = file.getParentFile();
                    if (m.a(parentFile3 != null ? parentFile3.getName() : null, "lib")) {
                        obj = next;
                        break;
                    }
                }
            }
            File file2 = (File) obj;
            if (file2 != null && (parentFile = file2.getParentFile()) != null && (parentFile2 = parentFile.getParentFile()) != null) {
                return parentFile2;
            }
        }
        return fileH;
    }

    public final File j0() {
        File[] fileArrListFiles = new File(this.f18730b, "crash-reports").listFiles(new jc(4));
        File file = null;
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length != 0) {
                file = fileArrListFiles[0];
                int i4 = 1;
                int length = fileArrListFiles.length - 1;
                if (length != 0) {
                    long jLastModified = file.lastModified();
                    if (1 <= length) {
                        while (true) {
                            File file2 = fileArrListFiles[i4];
                            long jLastModified2 = file2.lastModified();
                            if (jLastModified < jLastModified2) {
                                file = file2;
                                jLastModified = jLastModified2;
                            }
                            if (i4 == length) {
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    return file;
                }
            } else {
                return null;
            }
        }
        return file;
    }

    public final g k0() {
        return this.f18728a;
    }

    public final File l0() {
        return this.f18730b;
    }

    public final s0 m0() {
        return this.W;
    }

    public final boolean o0() {
        return this.f18753o > 0 && n0(this.f18753o);
    }

    public final String r0() {
        return "world_".concat(sg.k.T0(12, sg.r.V(this.f18728a.f35954a, "-", "")));
    }

    public final void s0(String str, xe.a aVar) {
        boolean zJ;
        String strC;
        String str2;
        q3 q3Var;
        String strH0 = H0(str);
        String string = sg.k.V0(strH0).toString();
        String lowerCase = string.toLowerCase(Locale.ROOT);
        m.e(lowerCase, "toLowerCase(...)");
        if (sg.k.e0(lowerCase, "[mcdroidshim] [mcdroid] mte/heaptagging disabled", false) || sg.k.e0(lowerCase, "[mcdroidshim] [mcdroid] preloaded glibc compat:", false)) {
            return;
        }
        if ((sg.k.e0(lowerCase, "[mcdroidshim] [mcdroid]", false) && !sg.k.e0(lowerCase, "error", false) && !sg.k.e0(lowerCase, "failed", false) && !sg.k.e0(lowerCase, "warning", false)) || sg.k.e0(lowerCase, "[mcdroid] shim found and primed:", false) || sg.k.e0(lowerCase, "[mcdroid] jre integrity check: lib/modules found", false) || sg.k.e0(lowerCase, "[mcdroid] child pid", false) || sg.k.e0(lowerCase, "[mchost] jre integrity verified", false) || sg.k.e0(lowerCase, "[mchost] native process fork-exec complete", false) || sg.k.e0(lowerCase, "[mchost] opening stdin/stdout/stderr pipes", false) || sg.r.Y(lowerCase, "picked up java_tool_options:", false) || sg.k.e0(lowerCase, "unsupported java detected", false) || sg.k.e0(lowerCase, "sun.misc.unsafe::objectfieldoffset", false) || sg.k.e0(lowerCase, "a terminally deprecated method in sun.misc.unsafe has been called", false) || sg.k.e0(lowerCase, "please consider reporting this to the maintainers of class org.joml.memutil", false) || sg.k.e0(lowerCase, "will be removed in a future release", false) || sg.k.e0(lowerCase, "[io.netty.util.internal.macaddressutil] failed to find a usable hardware address", false) || sg.k.e0(lowerCase, "[io.netty.util.internal.nativelibraryloader]", false) || sg.k.e0(lowerCase, "[mcdroidshim] error: [mcdroid] failed to load redirected lib", false) || sg.k.e0(lowerCase, "warning: linker: library", false) || sg.k.e0(lowerCase, "[spark] starting background profiler", false) || sg.k.e0(lowerCase, "[spark] unable to initialise the async-profiler engine", false) || sg.k.e0(lowerCase, "https://spark.lucko.me/docs/misc/using-async-profiler", false)) {
            return;
        }
        List list = this.f18752n0;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (sg.k.e0(lowerCase, (CharSequence) it.next(), false)) {
                    this.f18743i0 = true;
                    return;
                }
            }
        }
        if (this.f18743i0) {
            if (sg.r.Y(string, "java.", false) || sg.r.Y(string, "at ", false) || sg.r.Y(lowerCase, "caused by:", false) || sg.r.Y(string, "... ", false) || sg.k.e0(lowerCase, "com.sun.jna.native", false) || sg.k.e0(lowerCase, "com.sun.jna.platform.linux.udev", false) || sg.k.e0(lowerCase, "oshi.software.os.linux", false) || sg.k.e0(lowerCase, "unsatisfiedlinkerror", false) || sg.k.e0(lowerCase, "noclassdeffounderror", false) || sg.k.e0(lowerCase, "exceptionininitializererror", false) || sg.k.e0(lowerCase, "com.google.gson.jsonsyntaxexception", false) || !sg.r.Y(string, "[", false)) {
                return;
            } else {
                this.f18743i0 = false;
            }
        }
        ag.c cVar = null;
        if (!this.C && this.f18753o > 0 && this.f18728a.f35958e == xe.k.f35995a) {
            ze.n0 n0Var = this.f18745k;
            synchronized (n0Var) {
                try {
                    if (!n0Var.f37400c) {
                        Pattern patternCompile = Pattern.compile("^\\[[0-9:]{8} (?:INFO|Server thread/INFO)\\]: \\[([A-Za-z0-9_.-]{1,128})\\] Enabling ");
                        m.e(patternCompile, "compile(...)");
                        String strT0 = sg.k.T0(CodedOutputStream.DEFAULT_BUFFER_SIZE, strH0);
                        Matcher matcher = patternCompile.matcher(strT0);
                        m.e(matcher, "matcher(...)");
                        sg.g gVarB = a5.b(matcher, 0, strT0);
                        String str3 = gVarB != null ? (String) ((f) gVarB.a()).get(1) : null;
                        if (str3 != null && n0Var.f37398a.size() < 64) {
                            n0Var.f37398a.add(str3);
                        }
                        ze.m mVar = ze.m.f37368a;
                        String strE = ze.m.e(strH0);
                        if (strE != null) {
                            n0Var.f37399b.add(strE);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.C && !sg.r.Y(strH0, "[McHost]", false) && (q3Var = this.D) != null) {
            synchronized (q3Var) {
                q3Var.a(SystemClock.elapsedRealtime(), strH0);
            }
        }
        ze.m mVar2 = ze.m.f37368a;
        String string2 = sg.k.V0(ze.m.f37385s.f(ze.m.f37384r.f(sg.k.T0(CodedOutputStream.DEFAULT_BUFFER_SIZE, strH0), ""), "")).toString();
        sg.g gVarB2 = ze.m.f37376i.b(string2);
        if (gVarB2 == null) {
            zJ = false;
        } else {
            String strSubstring = string2.substring(gVarB2.b().f29948b + 1);
            m.e(strSubstring, "substring(...)");
            String string3 = sg.k.V0(strSubstring).toString();
            String upperCase = ((String) ((f) gVarB2.a()).get(2)).toUpperCase(Locale.ROOT);
            m.e(upperCase, "toUpperCase(...)");
            zJ = ze.m.j(string3, upperCase);
        }
        synchronized (this.f18771x) {
            try {
                this.f18771x.addLast(strH0);
                if (!zJ) {
                    this.f18773y.addLast(strH0);
                }
                if (sg.k.e0(strH0, "Server thread dump", false)) {
                    this.f18775z.clear();
                    this.A = true;
                    this.B = SystemClock.elapsedRealtime();
                }
                if (this.A) {
                    this.f18775z.add(strH0);
                    if (this.f18775z.size() >= 70) {
                        this.A = false;
                    }
                }
                while (this.f18771x.size() > 200) {
                    this.f18771x.removeFirst();
                }
                while (this.f18773y.size() > 200) {
                    this.f18773y.removeFirst();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.g0.f(new xe.b(strH0, aVar));
        if (this.C || this.f18753o <= 0 || !wf.l.W(new xe.a[]{xe.a.f35934c, xe.a.f35935d}).contains(aVar) || sg.k.e0(strH0, ">", false)) {
            return;
        }
        if (sg.k.e0(strH0, "Error occurred while enabling", false)) {
            strC = "PLUGIN_LOAD_FAILED";
        } else if (sg.k.e0(strH0, "Could not load", false) && sg.k.e0(strH0, "plugin", true)) {
            strC = "PLUGIN_LOAD_FAILED";
        } else {
            if (!sg.k.e0(strH0, "Could not pass event", false) && !sg.k.e0(strH0, "generated an exception while executing", false)) {
                ze.m mVar3 = ze.m.f37368a;
                strC = ze.m.c(strH0, "INSTALL_FAILED");
                if (strC.equals("INSTALL_FAILED") || strC.equals("NATIVE_LOAD_FAILED")) {
                    str2 = null;
                }
                ze.m mVar4 = ze.m.f37368a;
                String strE2 = ze.m.e(strH0);
                if (str2 != null || this.f18751n.size() >= 64) {
                }
                if (this.f18751n.add(str2 + ':' + strE2)) {
                    c0 c0Var = this.f18734d;
                    bh.e eVar = p0.f33590a;
                    e0.D(c0Var, bh.d.f2868b, null, new a0.j(this, str2, strE2, cVar, 16), 2);
                    return;
                }
                return;
            }
            strC = "PLUGIN_RUNTIME_FAILED";
        }
        str2 = strC;
        ze.m mVar5 = ze.m.f37368a;
        String strE3 = ze.m.e(strH0);
        if (str2 != null) {
        }
    }

    public final void u0(String str) {
        String strH0 = H0(str);
        I0(strH0);
        s0("[McHost] ".concat(strH0), xe.a.f35932a);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x024a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be A[PHI: r8
      0x00be: PHI (r8v12 java.lang.String) = (r8v9 java.lang.String), (r8v16 java.lang.String) binds: [B:31:0x00ba, B:25:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    public final void v0(String str) {
        ArrayList arrayListB0;
        String str2;
        File fileJ0;
        j1 j1VarB;
        String strB0;
        if (this.L || this.C || this.V.getValue() == i.f35982c) {
            return;
        }
        this.L = true;
        ag.c cVar = null;
        if (this.f18728a.E == null || this.j >= 4) {
            h1 h1Var = this.V;
            i iVar = i.f35983d;
            h1Var.getClass();
            h1Var.k(null, iVar);
        } else {
            c cVar2 = this.f18757q;
            if (cVar2 != null) {
                c0 c0Var = this.f18734d;
                bh.e eVar = p0.f33590a;
                e0.D(c0Var, bh.d.f2868b, null, new a0.k(this, cVar2, cVar, 26), 2);
            }
        }
        h1 h1Var2 = this.f18731b0;
        Float fValueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        h1Var2.getClass();
        h1Var2.k(null, fValueOf);
        synchronized (this.f18771x) {
            arrayListB0 = wf.m.B0(wf.m.N0(this.f18771x), str);
        }
        File file = this.f18730b;
        List list = wf.t.f35060a;
        String strU = sg.r.U(str, '\\', '/');
        Pattern patternCompile = Pattern.compile("(/[^\\s'\"]*/crash-reports/[^\\s'\"]+?\\.txt)");
        m.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(strU);
        m.e(matcher, "matcher(...)");
        sg.g gVarB = a5.b(matcher, 0, strU);
        if (gVarB == null || (str2 = (String) wf.m.n0(1, gVarB.a())) == null) {
            Pattern patternCompile2 = Pattern.compile("(\\./crash-reports/[^\\s'\"]+?\\.txt|crash-reports/[^\\s'\"]+?\\.txt)");
            m.e(patternCompile2, "compile(...)");
            Matcher matcher2 = patternCompile2.matcher(strU);
            m.e(matcher2, "matcher(...)");
            sg.g gVarB2 = a5.b(matcher2, 0, strU);
            str2 = gVarB2 != null ? (String) wf.m.n0(1, gVarB2.a()) : null;
            if (str2 == null) {
                fileJ0 = null;
            } else {
                strB0 = sg.k.B0(str2, "./");
                fileJ0 = new File(strB0);
                if (!fileJ0.isAbsolute()) {
                    fileJ0 = new File(file, strB0);
                }
            }
        } else {
            strB0 = sg.k.B0(str2, "./");
            fileJ0 = new File(strB0);
            if (!fileJ0.isAbsolute()) {
                fileJ0 = new File(file, strB0);
            }
        }
        if (fileJ0 != null || (fileJ0 = j0()) != null) {
            try {
                if (fileJ0.getCanonicalFile().toPath().startsWith(file.getCanonicalFile().toPath()) && fileJ0.isFile()) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileJ0), sg.a.f32172a), 8192);
                    try {
                        List listK = rg.l.K(rg.l.J(androidx.room.p0.j(bufferedReader), UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE));
                        bufferedReader.close();
                        list = listK;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(bufferedReader, th2);
                            throw th3;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        ArrayList arrayListA0 = wf.m.A0(list, arrayListB0);
        if (this.f18728a.f35958e == xe.k.f35995a) {
            sg.i iVar2 = i1.f19917a;
            String lowerCase = wf.m.s0(arrayListA0, "\n", null, null, null, 62).toLowerCase(Locale.ROOT);
            m.e(lowerCase, "toLowerCase(...)");
            if (sg.k.e0(lowerCase, "unsupportedclassversionerror", false)) {
                j1VarB = new j1("Java version mismatch", "Paper needs a newer Java runtime. Check the installed Paper version and McHost runtime support.");
            } else if (sg.k.e0(lowerCase, "outofmemoryerror", false)) {
                j1VarB = new j1("Not enough memory", "Paper ran out of memory. Close other apps or reduce server view distance/player load.");
            } else if (sg.k.e0(lowerCase, "invalid or corrupt jarfile", false) || sg.k.e0(lowerCase, "error in opening zip file", false)) {
                j1VarB = new j1("Damaged server JAR", "The Paper JAR is missing or damaged. Preserve the world and reinstall the server binary.");
            } else if (sg.k.e0(lowerCase, "address already in use", false) || sg.k.e0(lowerCase, "bindexception", false)) {
                j1VarB = new j1("Server port already in use", "Another server is using this port. Stop it or choose a different server port.");
            } else if (sg.k.e0(lowerCase, "unrecognized vm option", false) || sg.k.e0(lowerCase, "unrecognized option:", false) || sg.k.e0(lowerCase, "invalid maximum heap size", false) || sg.k.e0(lowerCase, "could not create the java virtual machine", false)) {
                j1VarB = new j1("Invalid Java option", "Java rejected a launch option. Check custom JVM flags and memory settings.");
            } else if (sg.k.e0(lowerCase, "unknowndependencyexception", false) || sg.k.e0(lowerCase, "missing plugin dependency", false) || sg.k.e0(lowerCase, "unknown/missing dependency", false)) {
                j1VarB = new j1("Missing plugin dependency", "A plugin requires a dependency that is not installed. Check the original log for the plugin and dependency names.");
            } else if (sg.k.e0(lowerCase, "duplicate plugin", false) || sg.k.e0(lowerCase, "ambiguous plugin name", false)) {
                j1VarB = new j1("Duplicate plugin", "Two JARs provide the same plugin. Keep one compatible version in this server's plugins folder.");
            } else if (sg.k.e0(lowerCase, "unsupported api version", false)) {
                j1VarB = new j1("Incompatible plugin API", "A plugin targets a different server API. Install a release compatible with this exact Minecraft version.");
            } else if (sg.k.e0(lowerCase, "invalidpluginexception", false) || sg.k.e0(lowerCase, "invaliddescriptionexception", false) || sg.k.e0(lowerCase, "plugin failed to load", false)) {
                j1VarB = new j1("Plugin could not load", "A plugin is invalid or incompatible. Check the original log for its name and the precise cause.");
            } else {
                j1VarB = null;
            }
        } else {
            j1VarB = null;
        }
        if (j1VarB == null) {
            sg.i iVar3 = i1.f19917a;
            j1VarB = i1.b(this.f18728a.f35973u, arrayListA0);
        }
        this.S = j1VarB;
        h1 h1Var3 = this.f18735d0;
        String str3 = j1VarB != null ? j1VarB.f19942a : "Startup failed";
        h1Var3.getClass();
        h1Var3.k(null, str3);
        if (j1VarB != null) {
            s0("[McHost] " + j1VarB.f19943b, xe.a.f35935d);
        }
        s0("[McHost] Startup failure detected: ".concat(sg.k.T0(240, str)), xe.a.f35935d);
        int i4 = this.f18753o;
        if (i4 <= 0 || !n0(i4)) {
            return;
        }
        try {
            Os.kill(i4, OsConstants.SIGTERM);
        } catch (Exception unused2) {
        }
    }

    public final d1 w0(c cVar) {
        d1 d1VarA;
        synchronized (this.f18755p) {
            d1VarA = cVar.a(this.f18757q, new y1(1, this, ServerProcess.class, "nativeWaitpid", "nativeWaitpid(I)I", 0, 0), new y1(1, this, ServerProcess.class, "isPidAlive", "isPidAlive(I)Z", 0, 1));
        }
        return d1VarA;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    public final void x0(t0 t0Var) {
        String str;
        Object objI;
        int iOrdinal = t0Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new bb.m(false);
                }
                y0(j.a((j) this.X.getValue(), null, 0.0d, 0.0d, null, 0, null, false, false, null, false, null, 6143));
                return;
            }
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.overload_chat);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "[McHost] The server is overloaded, the game may slow down. Try lowering the view distance or the number of players.";
                }
            } else {
                str = "[McHost] The server is overloaded, the game may slow down. Try lowering the view distance or the number of players.";
            }
            u0("Phone overloaded: ".concat(str));
            sg.i iVar = u0.f31030f;
            D0("tellraw @a {\"text\":\"" + sg.r.V(sg.r.V(str, "\\", "\\\\"), "\"", "\\\"") + "\",\"color\":\"yellow\"}");
            y0(j.a((j) this.X.getValue(), null, 0.0d, 0.0d, null, 0, null, false, false, null, true, null, 6143));
        }
    }

    public final void y0(j jVar) {
        h1 h1Var = this.X;
        j jVar2 = (j) h1Var.getValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f18744j0 < 10000 && Math.abs(jVar.f35986b - jVar2.f35986b) < 8.0d && Math.abs(jVar.f35987c - jVar2.f35987c) < 1.0d) {
            Double d10 = jVar.f35985a;
            Double d11 = jVar2.f35985a;
            if (d10 != null ? !(d11 == null || d10.doubleValue() != d11.doubleValue()) : d11 == null) {
                if (jVar.f35991g == jVar2.f35991g && jVar.j == jVar2.j && m.a(jVar.f35994k, jVar2.f35994k) && m.a(jVar.f35993i, jVar2.f35993i) && m.a(jVar.f35988d, jVar2.f35988d) && jVar.f35989e == jVar2.f35989e) {
                    return;
                }
            }
        }
        this.f18744j0 = jCurrentTimeMillis;
        h1Var.getClass();
        h1Var.k(null, jVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x005a, please report this as an issue */
    public final void z0(File file, List list) {
        Object objI;
        Throwable thB;
        if (file.exists()) {
            try {
                String strA = l.A(file);
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (sg.k.e0(strA, (String) it.next(), false));
                    objI = vf.r.f34459a;
                    thB = vf.i.b(objI);
                    if (thB != null) {
                        s0("Could not inspect " + file.getName() + ": " + thB.getMessage(), xe.a.f35933b);
                    }
                }
                file.delete();
                u0("Removed legacy McHost " + file.getName() + "; Paper will regenerate default settings.");
                objI = vf.r.f34459a;
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            thB = vf.i.b(objI);
            if (thB != null) {
                s0("Could not inspect " + file.getName() + ": " + thB.getMessage(), xe.a.f35933b);
            }
        }
    }
}
