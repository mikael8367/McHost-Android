package com.google.android.gms.internal.ads;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.internal.GenericIdpActivity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class zu implements a6.e, a6.x, OnCompleteListener, Continuation, g5.b, b4.q, h2, cb, w8.c, ny, c8.e, zi1, ja1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static tx f15776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static zu f15777d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f15778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f15779b;

    public /* synthetic */ zu(Object obj, Object obj2) {
        this.f15778a = obj;
        this.f15779b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static zu k(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new zu(channel, fileLockLock);
                } catch (IOException e10) {
                    e = e10;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e11) {
                    e = e11;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e12) {
                    e = e12;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e13) {
                e = e13;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e14) {
            e = e14;
            channel = null;
            fileLockLock = null;
        }
    }

    public static zu q(Context context, String str) {
        com.google.android.gms.internal.p000firebaseauthapi.i7 i7VarK;
        zu zuVar = f15777d;
        if (zuVar == null || !Objects.equals((String) zuVar.f15778a, str)) {
            zu zuVar2 = new zu();
            zuVar2.f15778a = str;
            try {
                com.google.android.gms.internal.p000firebaseauthapi.n6.a();
                c10 c10Var = new c10();
                String str2 = "com.google.firebase.auth.api.crypto." + str;
                if (context == null) {
                    throw new IllegalArgumentException("need an Android context");
                }
                c10Var.f6746b = context;
                c10Var.E = "GenericIdpKeyset";
                c10Var.f6747c = str2;
                c10Var.C = com.google.android.gms.internal.p000firebaseauthapi.o6.f16687a;
                String str3 = "android-keystore://firebear_master_key_id." + str;
                if (!str3.startsWith("android-keystore://")) {
                    throw new IllegalArgumentException("key URI must start with android-keystore://");
                }
                c10Var.f6748d = str3;
                i7VarK = c10Var.k();
                zuVar2.f15779b = i7VarK;
                f15777d = zuVar2;
            } catch (IOException e10) {
                e = e10;
                Log.e("FirebearCryptoHelper", "Exception encountered during crypto setup:\n" + e.getMessage());
                i7VarK = null;
            } catch (GeneralSecurityException e11) {
                e = e11;
                Log.e("FirebearCryptoHelper", "Exception encountered during crypto setup:\n" + e.getMessage());
                i7VarK = null;
            }
        }
        return f15777d;
    }

    public static tx r(Context context) {
        tx txVar;
        synchronized (zu.class) {
            try {
                if (f15776c == null) {
                    v7.n nVar = v7.p.f34156g.f34158b;
                    is isVar = new is();
                    nVar.getClass();
                    f15776c = (tx) new v7.e(nVar, context, isVar).d(context, false);
                }
                txVar = f15776c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return txVar;
    }

    public void A(int i4, int i10, int i11, int i12, float f10, int i13) {
        try {
            ((u00) this.f15778a).e("onScreenInfoChanged", new JSONObject().put("width", i4).put("height", i10).put("maxSizeWidth", i11).put("maxSizeHeight", i12).put("density", f10).put("rotation", i13));
        } catch (JSONException e10) {
            int i14 = z7.z.f37050b;
            a8.m.d("Error occurred while obtaining screen information.", e10);
        }
    }

    @Override // w8.c
    public void M(v8.b bVar) {
        synchronized (((b1.p) this.f15779b).f1848c) {
            ((lj) this.f15778a).c(new RuntimeException("Connection failed."));
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
    @Override // com.google.android.gms.internal.ads.h2
    public g2 a(q2 q2Var, long j) {
        int iD;
        long jZzn = q2Var.zzn();
        int iMin = (int) Math.min(20000L, q2Var.zzo() - jZzn);
        bn0 bn0Var = (bn0) this.f15779b;
        bn0Var.y(iMin);
        q2Var.i(bn0Var.f6617a, 0, iMin);
        int i4 = -1;
        int i10 = -1;
        long j10 = -9223372036854775807L;
        while (bn0Var.B() >= 4) {
            if (b4.d(bn0Var.f6618b, bn0Var.f6617a) != 442) {
                bn0Var.G(1);
            } else {
                bn0Var.G(4);
                long jA = x9.a(bn0Var);
                if (jA != -9223372036854775807L) {
                    long jC = ((xq0) this.f15778a).c(jA);
                    if (jC > j) {
                        return j10 == -9223372036854775807L ? new g2(-1, jC, jZzn) : new g2(0, -9223372036854775807L, jZzn + ((long) i10));
                    }
                    if (jC + 100000 > j) {
                        return new g2(0, -9223372036854775807L, jZzn + ((long) bn0Var.f6618b));
                    }
                    j10 = jC;
                    i10 = bn0Var.f6618b;
                }
                int i11 = bn0Var.f6619c;
                if (bn0Var.B() >= 10) {
                    bn0Var.G(9);
                    int iK = bn0Var.K() & 7;
                    if (bn0Var.B() >= iK) {
                        bn0Var.G(iK);
                        if (bn0Var.B() >= 4) {
                            if (b4.d(bn0Var.f6618b, bn0Var.f6617a) == 443) {
                                bn0Var.G(4);
                                int iL = bn0Var.L();
                                if (bn0Var.B() >= iL) {
                                    bn0Var.G(iL);
                                    while (bn0Var.B() >= 4) {
                                        iD = b4.d(bn0Var.f6618b, bn0Var.f6617a);
                                        if (iD == 442) {
                                            break;
                                        }
                                        break;
                                    }
                                }
                                bn0Var.E(i11);
                            } else {
                                while (bn0Var.B() >= 4) {
                                    iD = b4.d(bn0Var.f6618b, bn0Var.f6617a);
                                    if (iD == 442 || iD == 441 || (iD >>> 8) != 1) {
                                        break;
                                    }
                                    bn0Var.G(4);
                                    if (bn0Var.B() < 2) {
                                        bn0Var.E(i11);
                                        break;
                                    }
                                    bn0Var.E(Math.min(bn0Var.f6619c, bn0Var.f6618b + bn0Var.L()));
                                }
                            }
                        } else {
                            bn0Var.E(i11);
                        }
                    } else {
                        bn0Var.E(i11);
                    }
                } else {
                    bn0Var.E(i11);
                }
                i4 = bn0Var.f6618b;
            }
        }
        return j10 != -9223372036854775807L ? new g2(-2, j10, jZzn + ((long) i4)) : g2.f8155d;
    }

    @Override // b4.q
    public Object b() {
        return (b4.c0) this.f15778a;
    }

    @Override // b4.q
    public boolean c(CharSequence charSequence, int i4, int i10, b4.z zVar) {
        if ((zVar.f2012c & 4) > 0) {
            return true;
        }
        if (((b4.c0) this.f15778a) == null) {
            this.f15778a = new b4.c0(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((oc.b) this.f15779b).getClass();
        ((b4.c0) this.f15778a).setSpan(new b4.a0(zVar), i4, i10, 33);
        return true;
    }

    @Override // g5.b
    public g5.a d(String fileName) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        kotlin.jvm.internal.m.f(fileName, "fileName");
        androidx.room.b0 b0Var = (androidx.room.b0) this.f15779b;
        if (!fileName.equals(":memory:")) {
            fileName = b0Var.f1567c.f1537a.getDatabasePath(fileName).getAbsolutePath();
            kotlin.jvm.internal.m.c(fileName);
        }
        boolean z2 = true;
        a5.b bVar = new a5.b(fileName, (b0Var.f1565a || b0Var.f1566b || fileName.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = bVar.f184a;
        reentrantLock.lock();
        zu zuVar = bVar.f185b;
        if (zuVar != null) {
            try {
                zuVar.o();
            } catch (Throwable th2) {
                th = th2;
                z2 = false;
            }
        }
        try {
            try {
                if (b0Var.f1566b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                g5.a aVarD = ((g5.b) this.f15778a).d(fileName);
                if (b0Var.f1565a) {
                    androidx.room.b0.b(aVarD);
                    if (b0Var.f1567c.f1543g == androidx.room.f0.f1609c) {
                        cf.sj.f(aVarD, "PRAGMA synchronous = NORMAL");
                    } else {
                        cf.sj.f(aVarD, "PRAGMA synchronous = FULL");
                    }
                    b0Var.f1568d.d(aVarD);
                } else {
                    try {
                        b0Var.f1566b = true;
                        androidx.room.b0.a(b0Var, aVarD);
                        b0Var.f1566b = false;
                    } catch (Throwable th3) {
                        b0Var.f1566b = false;
                        throw th3;
                    }
                }
                if (zuVar != null && (fileChannel2 = (FileChannel) zuVar.f15779b) != null) {
                    try {
                        fileChannel2.close();
                        zuVar.f15779b = null;
                    } catch (Throwable th4) {
                        zuVar.f15779b = null;
                        throw th4;
                    }
                }
                reentrantLock.unlock();
                return aVarD;
            } catch (Throwable th5) {
                if (zuVar != null && (fileChannel = (FileChannel) zuVar.f15779b) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        zuVar.f15779b = null;
                    }
                }
                throw th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        th = th6;
        try {
            if (z2) {
                throw th;
            }
            throw new IllegalStateException("Unable to open database '" + fileName + "'. Was a proper path / name used in Room's database builder?", th);
        } catch (Throwable th7) {
            reentrantLock.unlock();
            throw th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:121:0x020a  */
    /* JADX WARN: Code duplicated, block: B:123:0x0210  */
    /* JADX WARN: Code duplicated, block: B:124:0x0213  */
    /* JADX WARN: Code duplicated, block: B:127:0x0222 A[LOOP:1: B:125:0x021c->B:127:0x0222, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x0233  */
    /* JADX WARN: Code duplicated, block: B:133:0x023a  */
    /* JADX WARN: Code duplicated, block: B:145:0x025b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0271 A[LOOP:0: B:160:0x0012->B:149:0x0271, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x02ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:149:0x0271, please report this as an issue */
    @Override // com.google.android.gms.internal.ads.cb
    public fb f(hb hbVar) throws Throwable {
        long j;
        bi.b bVar;
        byte[] bArr;
        int i4;
        Throwable ebVar;
        String str;
        List<bb> listUnmodifiableList;
        TreeMap treeMap;
        int i10;
        int i11;
        Map map;
        byte[] byteArray;
        byte[] bArrG;
        String str2 = hbVar.f8602c;
        q3 q3Var = hbVar.H;
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            try {
                ya yaVar = hbVar.F;
                if (yaVar == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    String str3 = yaVar.f14805b;
                    if (str3 != null) {
                        map2.put("If-None-Match", str3);
                    }
                    long j10 = yaVar.f14807d;
                    if (j10 > 0) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                        map2.put("If-Modified-Since", simpleDateFormat.format(new Date(j10)));
                    }
                    map = map2;
                }
                ((bc1) this.f15778a).getClass();
                bi.b bVarJ = bc1.j(hbVar, map);
                try {
                    int i12 = bVarJ.f2892b;
                    List listUnmodifiableList2 = Collections.unmodifiableList((ArrayList) bVarJ.f2894d);
                    if (i12 == 304) {
                        SystemClock.elapsedRealtime();
                        ya yaVar2 = hbVar.F;
                        if (yaVar2 != null) {
                            TreeSet treeSet = new TreeSet(comparator);
                            if (!listUnmodifiableList2.isEmpty()) {
                                Iterator it = listUnmodifiableList2.iterator();
                                while (it.hasNext()) {
                                    treeSet.add(((bb) it.next()).f6530a);
                                }
                            }
                            ArrayList arrayList = new ArrayList(listUnmodifiableList2);
                            List list = yaVar2.f14811h;
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    for (bb bbVar : yaVar2.f14811h) {
                                        if (!treeSet.contains(bbVar.f6530a)) {
                                            arrayList.add(bbVar);
                                        }
                                    }
                                }
                            } else if (!yaVar2.f14810g.isEmpty()) {
                                for (Map.Entry entry : yaVar2.f14810g.entrySet()) {
                                    if (!treeSet.contains(entry.getKey())) {
                                        long j11 = jElapsedRealtime;
                                        arrayList.add(new bb((String) entry.getKey(), (String) entry.getValue()));
                                        jElapsedRealtime = j11;
                                    }
                                }
                            }
                            return new fb(304, yaVar2.f14804a, true, (List) arrayList);
                        }
                        try {
                            return new fb(304, (byte[]) null, true, listUnmodifiableList2);
                        } catch (IOException e10) {
                            e = e10;
                            j = jElapsedRealtime;
                            bVar = bVarJ;
                            bArr = null;
                            if (e instanceof SocketTimeoutException) {
                                ebVar = new eb();
                                str = "socket";
                            } else {
                                if (e instanceof MalformedURLException) {
                                    throw new RuntimeException("Bad URL ".concat(String.valueOf(str2)), e);
                                }
                                if (bVar == null) {
                                    throw new gb(e);
                                }
                                i4 = bVar.f2892b;
                                nb.c("Unexpected response code %d for %s", Integer.valueOf(i4), str2);
                                if (bArr != null) {
                                    listUnmodifiableList = Collections.unmodifiableList((ArrayList) bVar.f2894d);
                                    SystemClock.elapsedRealtime();
                                    if (listUnmodifiableList != null) {
                                        if (listUnmodifiableList.isEmpty()) {
                                            Map map3 = Collections.EMPTY_MAP;
                                        } else {
                                            treeMap = new TreeMap(comparator);
                                            for (bb bbVar2 : listUnmodifiableList) {
                                                treeMap.put(bbVar2.f6530a, bbVar2.f6531b);
                                            }
                                        }
                                    }
                                    if (listUnmodifiableList != null) {
                                        Collections.unmodifiableList(listUnmodifiableList);
                                    }
                                    if (i4 == 401 && i4 != 403) {
                                        if (i4 < 400 || i4 > 499) {
                                            throw new eb();
                                        }
                                        throw new ab();
                                    }
                                    ebVar = new xa();
                                    str = "auth";
                                } else {
                                    ebVar = new eb();
                                    str = "network";
                                }
                            }
                            i10 = q3Var.f11887b;
                            try {
                                i11 = q3Var.f11888c + 1;
                                q3Var.f11888c = i11;
                                q3Var.f11887b = i10 + i10;
                                if (i11 > 1) {
                                    throw ebVar;
                                }
                                hbVar.a(str + "-retry [timeout=" + i10 + "]");
                                jElapsedRealtime = j;
                            } catch (kb e11) {
                                hbVar.a(str + "-timeout-giveup [timeout=" + i10 + "]");
                                throw e11;
                            }
                        }
                    } else {
                        try {
                            j = jElapsedRealtime;
                            InputStream inputStream = (InputStream) bVarJ.f2895e;
                            if (inputStream == null) {
                                inputStream = null;
                            }
                            if (inputStream != null) {
                                int i13 = bVarJ.f2893c;
                                ob obVar = (ob) this.f15779b;
                                ub ubVar = new ub(obVar, i13);
                                try {
                                    bArrG = obVar.g(1024);
                                    while (true) {
                                        try {
                                            int i14 = inputStream.read(bArrG);
                                            if (i14 == -1) {
                                                break;
                                            }
                                            ubVar.write(bArrG, 0, i14);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            try {
                                                inputStream.close();
                                            } catch (IOException unused) {
                                                nb.a("Error occurred when closing InputStream", new Object[0]);
                                            }
                                            obVar.l(bArrG);
                                            ubVar.close();
                                            throw th;
                                        }
                                    }
                                    byteArray = ubVar.toByteArray();
                                    try {
                                        inputStream.close();
                                    } catch (IOException unused2) {
                                        nb.a("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    obVar.l(bArrG);
                                    ubVar.close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    bArrG = null;
                                }
                            } else {
                                byteArray = new byte[0];
                            }
                            try {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
                                if (nb.f10833a || jElapsedRealtime2 > 3000) {
                                    nb.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", hbVar, Long.valueOf(jElapsedRealtime2), byteArray != null ? Integer.valueOf(byteArray.length) : "null", Integer.valueOf(i12), Integer.valueOf(q3Var.f11888c));
                                }
                                if (i12 < 200 || i12 > 299) {
                                    throw new IOException();
                                }
                                SystemClock.elapsedRealtime();
                                return new fb(i12, byteArray, false, listUnmodifiableList2);
                            } catch (IOException e12) {
                                e = e12;
                                bArr = byteArray;
                                bVar = bVarJ;
                                if (e instanceof SocketTimeoutException) {
                                    ebVar = new eb();
                                    str = "socket";
                                } else {
                                    if (e instanceof MalformedURLException) {
                                        throw new RuntimeException("Bad URL ".concat(String.valueOf(str2)), e);
                                    }
                                    if (bVar == null) {
                                        throw new gb(e);
                                    }
                                    i4 = bVar.f2892b;
                                    nb.c("Unexpected response code %d for %s", Integer.valueOf(i4), str2);
                                    if (bArr != null) {
                                        listUnmodifiableList = Collections.unmodifiableList((ArrayList) bVar.f2894d);
                                        SystemClock.elapsedRealtime();
                                        if (listUnmodifiableList != null) {
                                            if (listUnmodifiableList.isEmpty()) {
                                                Map map4 = Collections.EMPTY_MAP;
                                            } else {
                                                treeMap = new TreeMap(comparator);
                                                while (r9.hasNext()) {
                                                    treeMap.put(bbVar2.f6530a, bbVar2.f6531b);
                                                }
                                            }
                                        }
                                        if (listUnmodifiableList != null) {
                                            Collections.unmodifiableList(listUnmodifiableList);
                                        }
                                        if (i4 == 401) {
                                        }
                                        ebVar = new xa();
                                        str = "auth";
                                    } else {
                                        ebVar = new eb();
                                        str = "network";
                                    }
                                }
                                i10 = q3Var.f11887b;
                                i11 = q3Var.f11888c + 1;
                                q3Var.f11888c = i11;
                                q3Var.f11887b = i10 + i10;
                                if (i11 > 1) {
                                    throw ebVar;
                                }
                                hbVar.a(str + "-retry [timeout=" + i10 + "]");
                                jElapsedRealtime = j;
                            }
                        } catch (IOException e13) {
                            e = e13;
                            bVar = bVarJ;
                            bArr = null;
                            if (e instanceof SocketTimeoutException) {
                                ebVar = new eb();
                                str = "socket";
                            } else {
                                if (e instanceof MalformedURLException) {
                                    throw new RuntimeException("Bad URL ".concat(String.valueOf(str2)), e);
                                }
                                if (bVar == null) {
                                    throw new gb(e);
                                }
                                i4 = bVar.f2892b;
                                nb.c("Unexpected response code %d for %s", Integer.valueOf(i4), str2);
                                if (bArr != null) {
                                    listUnmodifiableList = Collections.unmodifiableList((ArrayList) bVar.f2894d);
                                    SystemClock.elapsedRealtime();
                                    if (listUnmodifiableList != null) {
                                        if (listUnmodifiableList.isEmpty()) {
                                            Map map5 = Collections.EMPTY_MAP;
                                        } else {
                                            treeMap = new TreeMap(comparator);
                                            while (r9.hasNext()) {
                                                treeMap.put(bbVar2.f6530a, bbVar2.f6531b);
                                            }
                                        }
                                    }
                                    if (listUnmodifiableList != null) {
                                        Collections.unmodifiableList(listUnmodifiableList);
                                    }
                                    if (i4 == 401) {
                                    }
                                    ebVar = new xa();
                                    str = "auth";
                                } else {
                                    ebVar = new eb();
                                    str = "network";
                                }
                            }
                            i10 = q3Var.f11887b;
                            i11 = q3Var.f11888c + 1;
                            q3Var.f11888c = i11;
                            q3Var.f11887b = i10 + i10;
                            if (i11 > 1) {
                                throw ebVar;
                            }
                            hbVar.a(str + "-retry [timeout=" + i10 + "]");
                            jElapsedRealtime = j;
                        }
                    }
                } catch (IOException e14) {
                    e = e14;
                }
            } catch (IOException e15) {
                e = e15;
                j = jElapsedRealtime;
                bVar = null;
            }
            hbVar.a(str + "-retry [timeout=" + i10 + "]");
            jElapsedRealtime = j;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        e40 e40Var = (e40) this.f15779b;
        e40Var.D.a(e40Var.C.a(e40Var.f7555e, e40Var.f7556f, false, (String) this.f15778a, null, e40Var.b(), e40Var.K, e40Var.O), null);
    }

    @Override // c8.e
    public void h(u8.m mVar) {
        try {
            ((ht) this.f15778a).b(mVar.p());
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
    }

    @Override // g5.b
    public boolean i() {
        return ((g5.b) this.f15778a).i();
    }

    public boolean j(String str) {
        return (((Set) this.f15779b).contains(str) || wf.l.W(new String[]{"minecraft", "neoforge", "java"}).contains(str)) ? false : true;
    }

    public Long l(String str) {
        androidx.room.v0 v0VarQ = androidx.room.v0.Q(1, "SELECT long_value FROM Preference where `key`=?");
        v0VarQ.o(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f15778a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = cf.th.K(workDatabase_Impl, v0VarQ, false);
        try {
            Long lValueOf = null;
            if (cursorK.moveToFirst() && !cursorK.isNull(0)) {
                lValueOf = Long.valueOf(cursorK.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorK.close();
            v0VarQ.X();
        }
    }

    public ArrayList m(String str) {
        androidx.room.v0 v0VarQ = androidx.room.v0.Q(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        v0VarQ.o(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f15778a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = cf.th.K(workDatabase_Impl, v0VarQ, false);
        try {
            ArrayList arrayList = new ArrayList(cursorK.getCount());
            while (cursorK.moveToNext()) {
                arrayList.add(cursorK.getString(0));
            }
            cursorK.close();
            v0VarQ.X();
            return arrayList;
        } catch (Throwable th2) {
            cursorK.close();
            v0VarQ.X();
            throw th2;
        }
    }

    public void n(a6.d dVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f15778a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((a6.c) this.f15779b).e(dVar);
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
        }
    }

    public void o() throws IOException {
        String str = (String) this.f15778a;
        if (((FileChannel) this.f15779b) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f15779b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th2) {
            FileChannel fileChannel = (FileChannel) this.f15779b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f15779b = null;
            throw new IllegalStateException(s.f0.o("Unable to lock file: '", str, "'."), th2);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        GenericIdpActivity genericIdpActivity = (GenericIdpActivity) this.f15778a;
        String str = (String) this.f15779b;
        ab.s sVar = GenericIdpActivity.D;
        if (genericIdpActivity.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) == null) {
            Log.e("GenericIdpActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
            genericIdpActivity.k();
            return;
        }
        List<ResolveInfo> listQueryIntentServices = genericIdpActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            Intent intent = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
            intent.putExtra("com.android.browser.application_id", str);
            Log.i("GenericIdpActivity", "Opening IDP Sign In link in a browser window.");
            intent.addFlags(1073741824);
            intent.addFlags(268435456);
            genericIdpActivity.startActivity(intent);
            return;
        }
        com.google.android.gms.internal.p000firebaseauthapi.f fVarA = new com.google.android.gms.common.api.internal.z(11).a();
        Log.i("GenericIdpActivity", "Opening IDP Sign In link in a custom chrome tab.");
        Uri uri = (Uri) task.getResult();
        Intent intent2 = (Intent) fVarA.f16406b;
        intent2.setData(uri);
        genericIdpActivity.startActivity(intent2, (Bundle) fVarA.f16407c);
    }

    @Override // c8.e
    public Object onSuccess(Object obj) {
        try {
            ((ht) this.f15778a).K(new e9.b(((c8.i) obj).getView()));
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
        return new vt((ps) this.f15779b);
    }

    public void p() {
        try {
            ((FileLock) this.f15779b).release();
            ((FileChannel) this.f15778a).close();
        } catch (IOException e10) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e10);
        }
    }

    public String s() {
        if (((com.google.android.gms.internal.p000firebaseauthapi.i7) this.f15779b) == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to get Public key");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        com.google.android.gms.internal.p000firebaseauthapi.i7 i7Var = new com.google.android.gms.internal.p000firebaseauthapi.i7(byteArrayOutputStream, 9);
        try {
            synchronized (((com.google.android.gms.internal.p000firebaseauthapi.i7) this.f15779b)) {
                ((com.google.android.gms.internal.p000firebaseauthapi.i7) this.f15779b).g().l().j(i7Var);
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 8);
        } catch (IOException | GeneralSecurityException e10) {
            Log.e("FirebearCryptoHelper", "Exception encountered when attempting to get Public Key:\n" + e10.getMessage());
            return null;
        }
    }

    public String t(String str) {
        String str2;
        com.google.android.gms.internal.p000firebaseauthapi.i7 i7Var = (com.google.android.gms.internal.p000firebaseauthapi.i7) this.f15779b;
        if (i7Var == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to decrypt payload");
            return null;
        }
        try {
            synchronized (i7Var) {
                rb1 rb1VarG = ((com.google.android.gms.internal.p000firebaseauthapi.i7) this.f15779b).g();
                try {
                    if (com.google.android.gms.internal.p000firebaseauthapi.q5.a()) {
                        throw new GeneralSecurityException("Cannot use non-FIPS-compliant HybridConfigurationV1 in FIPS mode");
                    }
                    str2 = new String(((com.google.android.gms.internal.p000firebaseauthapi.d3) rb1VarG.f(com.google.android.gms.internal.p000firebaseauthapi.b8.f16254u, com.google.android.gms.internal.p000firebaseauthapi.d3.class)).a(Base64.decode(str, 8), null), StandardCharsets.UTF_8);
                } catch (GeneralSecurityException e10) {
                    throw new IllegalStateException(e10);
                }
            }
            return str2;
        } catch (GeneralSecurityException e11) {
            Log.e("FirebearCryptoHelper", "Exception encountered while decrypting bytes:\n" + e11.getMessage());
            return null;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            w8.z.h(exception);
            String message = exception.getMessage();
            w8.z.h(message);
            return Tasks.forException(new ab.p(message));
        }
        com.google.android.gms.internal.p000firebaseauthapi.q0 q0Var = (com.google.android.gms.internal.p000firebaseauthapi.q0) task.getResult();
        String str = q0Var.f16738a;
        if (str == null || str.isEmpty()) {
            return Tasks.forException(new ab.p(l.c.h("No Recaptcha Enterprise siteKey configured for tenant/project ", (String) this.f15778a)));
        }
        com.google.android.gms.internal.p000firebaseauthapi.c5 c5Var = new com.google.android.gms.internal.p000firebaseauthapi.c5('/');
        com.google.android.gms.internal.p000firebaseauthapi.i7 i7Var = new com.google.android.gms.internal.p000firebaseauthapi.i7(16, false);
        i7Var.f16515b = c5Var;
        List listT = new com.google.android.gms.common.api.internal.j0(i7Var).t(str);
        String str2 = listT.size() != 4 ? null : (String) listT.get(3);
        if (TextUtils.isEmpty(str2)) {
            return Tasks.forException(new Exception("Invalid siteKey format ".concat(str)));
        }
        if (Log.isLoggable("RecaptchaHandler", 4)) {
            Log.i("RecaptchaHandler", "Successfully obtained site key for tenant " + ((String) this.f15778a));
        }
        v7.n nVar = (v7.n) this.f15779b;
        ab.w wVar = (ab.w) nVar.f34148f;
        ra.e eVar = (ra.e) nVar.f34146d;
        eVar.a();
        Application application = (Application) eVar.f31526a;
        wVar.getClass();
        Task<RecaptchaTasksClient> taskFetchTaskClient = Recaptcha.fetchTaskClient(application, str2);
        v7.n nVar2 = (v7.n) this.f15779b;
        String str3 = (String) this.f15778a;
        synchronized (nVar2.f34143a) {
            nVar2.f34145c = q0Var;
            ((HashMap) nVar2.f34144b).put(str3, taskFetchTaskClient);
        }
        return taskFetchTaskClient;
    }

    public void u(k8.a aVar) {
        tx txVar;
        e9.b bVar;
        v7.b3 b3VarA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = (Context) this.f15778a;
        tx txVarR = r(context);
        if (txVarR == null) {
            aVar.a("Internal Error, query info generator is null.");
            return;
        }
        e9.b bVar2 = new e9.b(context);
        v7.e2 e2Var = (v7.e2) this.f15779b;
        if (e2Var == null) {
            bVar = bVar2;
            txVar = txVarR;
            b3VarA = new v7.b3(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, 0, jCurrentTimeMillis, 0L, -1);
        } else {
            txVar = txVarR;
            bVar = bVar2;
            e2Var.f34064n = jCurrentTimeMillis;
            b3VarA = v7.d3.a(context, e2Var);
        }
        try {
            txVar.X3(bVar, new xx(null, "BANNER", null, b3VarA), new yu(this, aVar));
        } catch (RemoteException unused) {
            aVar.a("Internal Error.");
        }
    }

    public void v(ArrayList arrayList) {
        k71 k71Var;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (((t61) arrayList.get(i4)).f13144a == 1) {
                try {
                    k71Var = new k71((t61) arrayList.get(i4));
                } catch (f61 unused) {
                    k71Var = null;
                }
                this.f15779b = k71Var;
            }
        }
    }

    public void w(sr srVar) {
        Handler handler = (Handler) this.f15778a;
        if (handler != null) {
            handler.post(new ka1(5, this, srVar));
        }
    }

    public void x(String str) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("message", str).put(HandleInvocationsFromAdViewer.KEY_ACTION, (String) this.f15779b);
            u00 u00Var = (u00) this.f15778a;
            if (u00Var != null) {
                u00Var.e("onError", jSONObjectPut);
            }
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Error occurred while dispatching error event.", e10);
        }
    }

    public void y(int i4, int i10, int i11, int i12) {
        try {
            ((u00) this.f15778a).e("onSizeChanged", new JSONObject().put("x", i4).put("y", i10).put("width", i11).put("height", i12));
        } catch (JSONException e10) {
            int i13 = z7.z.f37050b;
            a8.m.d("Error occurred while dispatching size change.", e10);
        }
    }

    public void z(String str) {
        try {
            ((u00) this.f15778a).e("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Error occurred while dispatching state change.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zi1
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ yj1 mo47zza() {
        k00 k00Var = (k00) this.f15778a;
        yj1 yj1VarMo47zza = ((zi1) this.f15779b).mo47zza();
        ry0 ry0Var = new ry0(k00Var, 12);
        return new g00(k00Var.f9586a, yj1VarMo47zza, k00Var.J, k00Var.K, k00Var, ry0Var);
    }

    @Override // com.google.android.gms.internal.ads.h2
    public void zzb() {
        byte[] bArr = zr0.f15761b;
        int length = bArr.length;
        ((bn0) this.f15779b).z(0, bArr);
    }

    public /* synthetic */ zu(Object obj, Object obj2, Object obj3) {
        this.f15778a = obj2;
        this.f15779b = obj3;
    }

    @Override // com.google.android.gms.internal.ads.ny
    public void zza() {
        z7.z.k("callJs > getEngine: Promise rejected");
        ((my) this.f15778a).c(new ur("Unable to obtain a JavascriptEngine.", 0));
        ((or) this.f15779b).s();
    }

    public /* synthetic */ zu(Object obj, Object obj2, boolean z2) {
        this.f15779b = obj;
        this.f15778a = obj2;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public /* synthetic */ void mo41zzb(Object obj) {
        String str = (String) this.f15778a;
        String str2 = (String) obj;
        e40 e40Var = (e40) this.f15779b;
        e40Var.D.a(e40Var.C.a(e40Var.f7555e, e40Var.f7556f, false, str, str2, e40Var.b(), e40Var.K, e40Var.O), e40Var.J);
    }

    public zu(q20 q20Var, Context context, String str) {
        ot1 ot1VarA = ot1.a(context);
        mt1 mt1Var = q20Var.L0;
        sp0 sp0Var = new sp0(ot1VarA, mt1Var, q20Var.M0, 1);
        mt1 mt1VarA = mt1.a(new mn0(mt1Var, 11));
        mt1 mt1VarA2 = mt1.a(s80.E);
        mt1 mt1VarA3 = mt1.a(new x30(ot1VarA, q20Var.f11839c, q20Var.J, sp0Var, mt1VarA, mt1VarA2));
        this.f15778a = mt1.a(new fx(mt1VarA3, mt1VarA, mt1VarA2, 29));
        this.f15779b = mt1.a(new sb0(ot1.b(str), mt1VarA3, ot1VarA, mt1VarA, mt1VarA2, q20Var.f11848h, q20Var.K, q20Var.f11856m));
    }

    public zu(bc1 bc1Var) {
        ob obVar = new ob(0, false);
        this.f15778a = bc1Var;
        this.f15779b = obVar;
    }

    public zu(String str, cf.t5 t5Var, com.google.android.gms.common.api.d dVar) {
        this.f15779b = str;
        this.f15778a = t5Var;
    }

    public zu(WorkDatabase_Impl workDatabase_Impl, int i4) {
        switch (i4) {
            case 3:
                this.f15778a = workDatabase_Impl;
                this.f15779b = new a6.c(workDatabase_Impl, 6);
                new a6.i(workDatabase_Impl, 20);
                break;
            default:
                this.f15778a = workDatabase_Impl;
                this.f15779b = new a6.c(workDatabase_Impl, 1);
                break;
        }
    }

    public zu(androidx.room.b0 b0Var, g5.b actual) {
        kotlin.jvm.internal.m.f(actual, "actual");
        this.f15779b = b0Var;
        this.f15778a = actual;
    }
}
