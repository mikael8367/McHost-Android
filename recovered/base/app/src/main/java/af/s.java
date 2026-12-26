package af;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.util.AtomicFile;
import cf.ad;
import cf.dc;
import cf.f6;
import cf.fe;
import cf.n5;
import cf.od;
import cf.of;
import cf.p4;
import cf.pd;
import cf.rf;
import cf.th;
import cf.uf;
import cf.wa;
import cf.yc;
import cf.z3;
import cf.zc;
import cf.zk;
import com.mcdroid.MainActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import lf.h6;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;
import qf.p5;
import qf.q5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f808a = i4;
        this.f810c = obj;
        this.f811d = obj2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f808a) {
            case 0:
                s sVar = new s((x) this.f810c, (r3) this.f811d, cVar, 0);
                sVar.f809b = obj;
                return sVar;
            case 1:
                return new s((l0.t0) this.f809b, (bf.p3) this.f810c, (l0.t0) this.f811d, cVar, 1);
            case 2:
                return new s((File) this.f809b, (List) this.f810c, (cf.i0) this.f811d, cVar, 2);
            case 3:
                s sVar2 = new s((wa) this.f810c, (xe.g) this.f811d, cVar, 3);
                sVar2.f809b = obj;
                return sVar2;
            case 4:
                s sVar3 = new s((od) this.f810c, (File) this.f811d, cVar, 4);
                sVar3.f809b = obj;
                return sVar3;
            case 5:
                s sVar4 = new s((n1.a0) this.f810c, (d0.h1) this.f811d, cVar, 5);
                sVar4.f809b = obj;
                return sVar4;
            case 6:
                return new s((df.v) this.f809b, (Context) this.f810c, (List) this.f811d, cVar, 6);
            case 7:
                return new s((gf.i) this.f809b, (File) this.f810c, (String) this.f811d, cVar, 7);
            case 8:
                return new s((gf.l) this.f809b, (dc) this.f810c, (lf.g1) this.f811d, cVar, 8);
            case 9:
                s sVar5 = new s((gf.l) this.f810c, (Uri) this.f811d, cVar, 9);
                sVar5.f809b = obj;
                return sVar5;
            case 10:
                s sVar6 = new s((File) this.f810c, (f6) this.f811d, cVar, 10);
                sVar6.f809b = obj;
                return sVar6;
            case 11:
                return new s((e.h) this.f809b, (l0.t0) this.f810c, (l0.x0) this.f811d, cVar, 11);
            case 12:
                return new s((l0.t0) this.f809b, (l0.w0) this.f810c, (l0.w0) this.f811d, cVar, 12);
            case 13:
                return new s((zk) this.f809b, (pd) this.f810c, (l0.t0) this.f811d, cVar, 13);
            case 14:
                s sVar7 = new s((String) this.f810c, (xe.g) this.f811d, cVar, 14);
                sVar7.f809b = obj;
                return sVar7;
            case 15:
                return new s((gf.z) this.f809b, (l0.t0) this.f810c, (l0.t0) this.f811d, cVar, 15);
            case 16:
                return new s((kg.a) this.f809b, (gf.z) this.f810c, (l0.t0) this.f811d, cVar, 16);
            case 17:
                s sVar8 = new s((Context) this.f810c, (xe.g) this.f811d, cVar, 17);
                sVar8.f809b = obj;
                return sVar8;
            case 18:
                s sVar9 = new s((List) this.f810c, (Context) this.f811d, cVar, 18);
                sVar9.f809b = obj;
                return sVar9;
            case 19:
                return new s((Context) this.f809b, (Uri) this.f810c, (File) this.f811d, cVar, 19);
            case 20:
                s sVar10 = new s((a4.f) this.f810c, (Long) this.f811d, cVar, 20);
                sVar10.f809b = obj;
                return sVar10;
            case 21:
                return new s((l0.t0) this.f809b, (s4.l) this.f810c, (v0.r) this.f811d, cVar, 21);
            case 22:
                return new s((Context) this.f809b, (MainActivity) this.f810c, (l0.t0) this.f811d, cVar, 22);
            default:
                s sVar11 = new s((ve.f) this.f810c, (kotlin.jvm.internal.x) this.f811d, cVar, 23);
                sVar11.f809b = obj;
                return sVar11;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Exception {
        switch (this.f808a) {
            case 0:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                s sVar = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                sVar.invokeSuspend(rVar);
                return rVar;
            case 2:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                s sVar2 = (s) create((Response) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                sVar2.invokeSuspend(rVar2);
                return rVar2;
            case 5:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                s sVar3 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar3 = vf.r.f34459a;
                sVar3.invokeSuspend(rVar3);
                return rVar3;
            case 9:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                s sVar4 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar4 = vf.r.f34459a;
                sVar4.invokeSuspend(rVar4);
                return rVar4;
            case 12:
                s sVar5 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar5 = vf.r.f34459a;
                sVar5.invokeSuspend(rVar5);
                return rVar5;
            case 13:
                s sVar6 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar6 = vf.r.f34459a;
                sVar6.invokeSuspend(rVar6);
                return rVar6;
            case 14:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 15:
                s sVar7 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar7 = vf.r.f34459a;
                sVar7.invokeSuspend(rVar7);
                return rVar7;
            case 16:
                s sVar8 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar8 = vf.r.f34459a;
                sVar8.invokeSuspend(rVar8);
                return rVar8;
            case 17:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 18:
                return ((s) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 19:
                s sVar9 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar9 = vf.r.f34459a;
                sVar9.invokeSuspend(rVar9);
                return rVar9;
            case 20:
                s sVar10 = (s) create((a4.c) obj, (ag.c) obj2);
                vf.r rVar10 = vf.r.f34459a;
                sVar10.invokeSuspend(rVar10);
                return rVar10;
            case 21:
                s sVar11 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar11 = vf.r.f34459a;
                sVar11.invokeSuspend(rVar11);
                return rVar11;
            case 22:
                s sVar12 = (s) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar12 = vf.r.f34459a;
                sVar12.invokeSuspend(rVar12);
                return rVar12;
            default:
                s sVar13 = (s) create((a4.c) obj, (ag.c) obj2);
                vf.r rVar13 = vf.r.f34459a;
                sVar13.invokeSuspend(rVar13);
                return rVar13;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v7 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objI;
        Object objI2;
        ArrayList arrayListF;
        boolean zIsHeld;
        boolean zIsHeld2;
        WifiManager.MulticastLock multicastLockCreateMulticastLock;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        int i4;
        int i10 = this.f808a;
        long j = 0;
        boolean z2 = false;
        int i11 = 1;
        WifiManager.MulticastLock multicastLock = 0;
        multicastLock = 0;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f811d;
        Object obj3 = this.f810c;
        switch (i10) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                r3 r3Var = (r3) obj2;
                try {
                    FileInputStream fileInputStreamOpenRead = new AtomicFile(((x) obj3).e(r3Var)).openRead();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i12 = fileInputStreamOpenRead.read(bArr);
                            if (i12 < 0) {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                kotlin.jvm.internal.m.c(byteArray);
                                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
                                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                byte[] bArr2 = byteArray;
                                if (!kotlin.jvm.internal.m.a(wf.l.N(bArrDigest, "", new l(9), 30), r3Var.f806e)) {
                                    bArr2 = null;
                                }
                                fileInputStreamOpenRead.close();
                                objI = bArr2;
                            } else {
                                if (byteArrayOutputStream.size() + i12 > 6144) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                byteArrayOutputStream.write(bArr, 0, i12);
                            }
                        }
                        if (objI instanceof vf.h) {
                            return null;
                        }
                        return objI;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(fileInputStreamOpenRead, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    objI = n5.i(th4);
                }
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                String str = (String) ((l0.t0) this.f809b).getValue();
                if (str != null) {
                    ((l0.t0) obj2).setValue(str);
                    xg.h1 h1Var = ((bf.p3) obj3).f2660n;
                    h1Var.getClass();
                    h1Var.k(null, "");
                    bf.e2.f2423b.j(null);
                }
                return rVar;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                cf.x2 x2Var = cf.x2.f5233a;
                File file = (File) this.f809b;
                cf.i0 i0Var = (cf.i0) obj2;
                cf.x2.e(file, wf.m.z0((List) obj3, i0Var));
                return Boolean.valueOf(new File(file, i0Var.f3950e).delete());
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                try {
                    objI2 = Boolean.valueOf(new File(((wa) obj3).F((xe.g) obj2), ".mchost-bedrock-off").exists());
                    break;
                } catch (Throwable th5) {
                    objI2 = n5.i(th5);
                }
                return objI2 instanceof vf.h ? Boolean.TRUE : objI2;
            case 4:
                Response response = (Response) this.f809b;
                bg.a aVar5 = bg.a.f2840a;
                n5.y(obj);
                ResponseBody responseBody = response.C;
                if (responseBody == null) {
                    throw new ad(zc.CORRUPT_JAR, null);
                }
                InputStream inputStreamK = responseBody.k();
                OkHttpClient okHttpClient = ((od) obj3).f4515b;
                HttpUrl httpUrl = response.f29032a.f29015a;
                yc ycVar = yc.f5358a;
                uf ufVar = new uf(inputStreamK, rf.b(okHttpClient, httpUrl, (8 & 4) != 0 ? null : "McHost/1.2.110 (contact: mchostappsupport@gmail.com)", new of(0)), null, null, 28);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream((File) obj2);
                    try {
                        byte[] bArr3 = new byte[65536];
                        while (true) {
                            ug.e0.o(getContext());
                            int i13 = ufVar.read(bArr3);
                            if (i13 < 0) {
                                fileOutputStream.close();
                                ufVar.close();
                                return rVar;
                            }
                            j += (long) i13;
                            if (j > 536870912) {
                                throw new ad(zc.CORRUPT_JAR, null);
                            }
                            fileOutputStream.write(bArr3, 0, i13);
                            try {
                                throw th;
                            } catch (Throwable th6) {
                                v6.a.e(ufVar, th);
                                throw th6;
                            }
                        }
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            v6.a.e(fileOutputStream, th7);
                            throw th8;
                        }
                    }
                } catch (Throwable th9) {
                    throw th9;
                }
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                n5.y(obj);
                ug.c0 c0Var = (ug.c0) this.f809b;
                ug.d0 d0Var = ug.d0.f33525d;
                n1.a0 a0Var = (n1.a0) obj3;
                d0.h1 h1Var2 = (d0.h1) obj2;
                ug.e0.D(c0Var, null, d0Var, new d0.o0(a0Var, h1Var2, multicastLock, i11), 1);
                return ug.e0.D(c0Var, null, d0Var, new d0.o0(a0Var, h1Var2, multicastLock, 2), 1);
            case 6:
                List<df.n> list = (List) obj2;
                bg.a aVar7 = bg.a.f2840a;
                n5.y(obj);
                df.v vVar = (df.v) this.f809b;
                Context context = (Context) obj3;
                df.f fVar = df.v.f20223d;
                Object systemService = context.getApplicationContext().getSystemService("wifi");
                WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                if (wifiManager != null && (multicastLockCreateMulticastLock = wifiManager.createMulticastLock("MChostUPnP")) != null) {
                    multicastLockCreateMulticastLock.setReferenceCounted(false);
                    multicastLockCreateMulticastLock.acquire();
                    multicastLock = multicastLockCreateMulticastLock;
                }
                try {
                    String strA = df.v.a(vVar, context);
                    if (strA == null) {
                        arrayListF = new ArrayList(wf.n.T(list, 10));
                        for (df.n nVar : list) {
                            arrayListF.add(new df.j("Connect this device to Wi-Fi before using router port forwarding."));
                        }
                        if (multicastLock == 0) {
                            return arrayListF;
                        }
                        if (!zIsHeld2) {
                            return arrayListF;
                        }
                    } else {
                        arrayListF = vVar.f(strA, list);
                        if (multicastLock == 0) {
                            return arrayListF;
                        }
                        if (!zIsHeld) {
                            return arrayListF;
                        }
                    }
                    return arrayListF;
                } catch (Exception e10) {
                    ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
                    for (df.n nVar2 : list) {
                        String message = e10.getMessage();
                        if (message == null) {
                            message = e10.getClass().getSimpleName();
                        }
                        arrayList.add(new df.j(message));
                    }
                    return arrayList;
                } finally {
                    if (multicastLock != 0 && multicastLock.isHeld()) {
                        multicastLock.release();
                    }
                }
            case 7:
                File file2 = (File) obj3;
                gf.i iVar = (gf.i) this.f809b;
                bg.a aVar8 = bg.a.f2840a;
                n5.y(obj);
                try {
                    if (!iVar.b(file2)) {
                        return Boolean.FALSE;
                    }
                    String content = (String) obj2;
                    iVar.f22459b.getClass();
                    kotlin.jvm.internal.m.f(content, "content");
                    hg.l.H(file2, content);
                    iVar.d(true);
                    z2 = true;
                    return Boolean.valueOf(z2);
                } catch (Exception unused) {
                }
                break;
            case 8:
                bg.a aVar9 = bg.a.f2840a;
                n5.y(obj);
                gf.j jVar = (gf.j) ((gf.l) this.f809b).f22540g.getValue();
                dc dcVar = jVar.j;
                if (kotlin.jvm.internal.m.a(dcVar != null ? dcVar.f3521b : null, ((dc) obj3).f3521b) && jVar.d() && jVar.f22493e == null) {
                    ((lf.g1) obj2).invoke();
                }
                return rVar;
            case 9:
                ug.c0 c0Var2 = (ug.c0) this.f809b;
                bg.a aVar10 = bg.a.f2840a;
                n5.y(obj);
                gf.l lVar = (gf.l) obj3;
                File file3 = new File(lVar.f22536c.getCacheDir(), "modpack-manual");
                file3.mkdirs();
                File file4 = new File(file3, UUID.randomUUID().toString() + ".zip");
                InputStream inputStreamOpenInputStream = lVar.f22536c.getContentResolver().openInputStream((Uri) obj2);
                if (inputStreamOpenInputStream == null) {
                    throw new IllegalStateException("Cannot read the chosen file");
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                    try {
                        byte[] bArr4 = new byte[65536];
                        while (true) {
                            ug.e0.p(c0Var2);
                            int i14 = inputStreamOpenInputStream.read(bArr4);
                            if (i14 < 0) {
                                fileOutputStream2.close();
                                inputStreamOpenInputStream.close();
                                return file4;
                            }
                            j += (long) i14;
                            if (j > 2147483648L) {
                                file4.delete();
                                throw new IllegalStateException("File too large");
                            }
                            fileOutputStream2.write(bArr4, 0, i14);
                            try {
                                throw th;
                            } catch (Throwable th10) {
                                v6.a.e(inputStreamOpenInputStream, th);
                                throw th10;
                            }
                        }
                    } catch (Throwable th11) {
                        try {
                            throw th11;
                        } catch (Throwable th12) {
                            v6.a.e(fileOutputStream2, th11);
                            throw th12;
                        }
                    }
                } catch (Throwable th13) {
                    throw th13;
                }
            case 10:
                bg.a aVar11 = bg.a.f2840a;
                n5.y(obj);
                try {
                    objI3 = Boolean.valueOf(new fe((File) obj3).g(((f6) obj2).f3669a));
                    break;
                } catch (Throwable th14) {
                    objI3 = n5.i(th14);
                }
                return new vf.i(objI3);
            case 11:
                l0.x0 x0Var = (l0.x0) obj2;
                bg.a aVar12 = bg.a.f2840a;
                n5.y(obj);
                u0.m mVar = lf.u2.f27580a;
                if (kotlin.jvm.internal.m.a((String) ((l0.t0) obj3).getValue(), "CUSTOM") && x0Var.h() == 0) {
                    x0Var.i(1);
                    ((e.h) this.f809b).a(rVar);
                }
                return rVar;
            case 12:
                bg.a aVar13 = bg.a.f2840a;
                n5.y(obj);
                l0.t0 t0Var = (l0.t0) this.f809b;
                u0.m mVar2 = lf.u2.f27580a;
                int i15 = ((Boolean) t0Var.getValue()).booleanValue() ? 8 : 4;
                l0.w0 w0Var = (l0.w0) obj3;
                float fH = w0Var.h();
                float fMin = Math.min(((l0.w0) obj2).h(), i15);
                if (fH > fMin) {
                    fH = fMin;
                }
                w0Var.i(fH);
                return rVar;
            case 13:
                l0.t0 t0Var2 = (l0.t0) obj2;
                pd pdVar = (pd) obj3;
                List list2 = pdVar.f4602b;
                bg.a aVar14 = bg.a.f2840a;
                n5.y(obj);
                if (!((zk) this.f809b).a() && !list2.isEmpty()) {
                    u0.m mVar3 = lf.u2.f27580a;
                    if (!list2.contains((String) t0Var2.getValue())) {
                        String str2 = pdVar.f4605e;
                        t0Var2.setValue(str2 != null ? str2 : "");
                    }
                }
                return rVar;
            case 14:
                bg.a aVar15 = bg.a.f2840a;
                n5.y(obj);
                String str3 = (String) obj3;
                xe.g gVar = (xe.g) obj2;
                try {
                    cf.t3 t3Var = cf.t3.f4887a;
                    objI4 = cf.t3.d(str3, gVar.f35954a);
                    break;
                } catch (Throwable th15) {
                    objI4 = n5.i(th15);
                }
                if (objI4 instanceof vf.h) {
                    return null;
                }
                return objI4;
            case 15:
                l0.t0 t0Var3 = (l0.t0) obj2;
                bg.a aVar16 = bg.a.f2840a;
                n5.y(obj);
                if (((Boolean) ((l0.t0) obj3).getValue()).booleanValue()) {
                    t0Var3.setValue(Boolean.TRUE);
                } else if (((Boolean) t0Var3.getValue()).booleanValue()) {
                    t0Var3.setValue(Boolean.FALSE);
                    ((gf.z) this.f809b).k();
                }
                return rVar;
            case 16:
                bg.a aVar17 = bg.a.f2840a;
                n5.y(obj);
                if (((Boolean) ((l0.t0) obj2).getValue()).booleanValue()) {
                    ((kg.a) this.f809b).invoke();
                    xg.h1 h1Var3 = ((gf.z) obj3).f22879p;
                    Boolean bool = Boolean.FALSE;
                    h1Var3.getClass();
                    h1Var3.k(null, bool);
                }
                return rVar;
            case 17:
                bg.a aVar18 = bg.a.f2840a;
                n5.y(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                qf.n3 n3Var = qf.n3.f30844a;
                Context context2 = (Context) obj3;
                xe.g gVar2 = (xe.g) obj2;
                q5 q5VarE = qf.n3.e(context2, gVar2.f35954a, jCurrentTimeMillis);
                try {
                    new p4();
                    File fileW = p4.w(context2, gVar2);
                    List list3 = q5VarE.f30976f;
                    ArrayList arrayList2 = new ArrayList(wf.n.T(list3, 10));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((p5) it.next()).f30937a);
                    }
                    objI5 = qf.t.x(fileW, arrayList2);
                    break;
                } catch (Throwable th16) {
                    objI5 = n5.i(th16);
                }
                boolean z8 = objI5 instanceof vf.h;
                Object obj4 = objI5;
                if (z8) {
                    obj4 = wf.u.f35061a;
                }
                return new h6(q5VarE, (Map) obj4, jCurrentTimeMillis);
            case 18:
                bg.a aVar19 = bg.a.f2840a;
                n5.y(obj);
                try {
                    File externalFilesDir = ((Context) obj2).getExternalFilesDir(null);
                    if (externalFilesDir == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String[] list4 = new File(externalFilesDir, "backups").list();
                    if (list4 == null) {
                        list4 = new String[0];
                    }
                    objI6 = wf.l.U(list4);
                    boolean z10 = objI6 instanceof vf.h;
                    Object obj5 = objI6;
                    if (z10) {
                        obj5 = wf.t.f35060a;
                    }
                    List<String> list5 = (List) obj5;
                    List list6 = (List) obj3;
                    ArrayList arrayList3 = new ArrayList(wf.n.T(list6, 10));
                    Iterator it2 = list6.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((xe.g) it2.next()).f35954a);
                    }
                    int iJ0 = wf.a0.j0(wf.n.T(arrayList3, 10));
                    if (iJ0 < 16) {
                        iJ0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                    int size = arrayList3.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj6 = arrayList3.get(i16);
                        i16++;
                        String str4 = (String) obj6;
                        if (list5.isEmpty()) {
                            i4 = 0;
                        } else {
                            i4 = 0;
                            for (String str5 : list5) {
                                if (sg.r.Y(str5, str4 + '_', false) && !sg.r.P(str5, ".part", false) && (i4 = i4 + 1) < 0) {
                                    th.M();
                                    throw null;
                                }
                            }
                        }
                        linkedHashMap.put(obj6, Integer.valueOf(i4));
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if (((Number) entry.getValue()).intValue() > 0) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    return linkedHashMap2;
                } catch (Throwable th17) {
                    objI6 = n5.i(th17);
                }
                break;
            case 19:
                bg.a aVar20 = bg.a.f2840a;
                n5.y(obj);
                ag.h context3 = getContext();
                OutputStream outputStreamOpenOutputStream = ((Context) this.f809b).getContentResolver().openOutputStream((Uri) obj3, "wt");
                if (outputStreamOpenOutputStream == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                try {
                    cf.d.q((File) obj2, outputStreamOpenOutputStream, new z3(21, context3));
                    outputStreamOpenOutputStream.close();
                    return rVar;
                } catch (Throwable th18) {
                    try {
                        throw th18;
                    } catch (Throwable th19) {
                        v6.a.e(outputStreamOpenOutputStream, th18);
                        throw th19;
                    }
                }
            case 20:
                bg.a aVar21 = bg.a.f2840a;
                n5.y(obj);
                ((a4.c) this.f809b).e((a4.f) obj3, (Long) obj2);
                return rVar;
            case 21:
                bg.a aVar22 = bg.a.f2840a;
                n5.y(obj);
                s4.l lVar2 = (s4.l) obj3;
                v0.r rVar2 = (v0.r) obj2;
                for (r4.k kVar : (Set) ((l0.t0) this.f809b).getValue()) {
                    if (!((List) lVar2.b().f31354e.f36175a.getValue()).contains(kVar) && !rVar2.contains(kVar)) {
                        lVar2.b().b(kVar);
                    }
                }
                return rVar;
            case 22:
                bg.a aVar23 = bg.a.f2840a;
                n5.y(obj);
                SharedPreferences sharedPreferences = ((Context) this.f809b).getSharedPreferences("retention_signals", 0);
                int i17 = MainActivity.F;
                if (((xe.i) ((l0.t0) obj2).getValue()) == xe.i.f35981b && !sharedPreferences.getBoolean("notifications_asked", false) && Build.VERSION.SDK_INT >= 33) {
                    sharedPreferences.edit().putBoolean("notifications_asked", true).apply();
                    ((MainActivity) obj3).E.a("android.permission.POST_NOTIFICATIONS");
                }
                return rVar;
            default:
                a4.c cVar = (a4.c) this.f809b;
                bg.a aVar24 = bg.a.f2840a;
                n5.y(obj);
                ve.f fVar2 = (ve.f) obj3;
                Object objC = cVar.c(fVar2.f34355l);
                Boolean bool2 = Boolean.TRUE;
                if (!kotlin.jvm.internal.m.a(objC, bool2)) {
                    cVar.e(fVar2.f34355l, bool2);
                    ((kotlin.jvm.internal.x) obj2).f26132a = true;
                }
                return rVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f808a = i4;
        this.f809b = obj;
        this.f810c = obj2;
        this.f811d = obj3;
    }
}
