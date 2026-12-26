package a6;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Binder;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebSettings;
import androidx.room.v0;
import cf.th;
import com.google.android.gms.internal.ads.a41;
import com.google.android.gms.internal.ads.bs0;
import com.google.android.gms.internal.ads.c11;
import com.google.android.gms.internal.ads.cf;
import com.google.android.gms.internal.ads.ch0;
import com.google.android.gms.internal.ads.d11;
import com.google.android.gms.internal.ads.db1;
import com.google.android.gms.internal.ads.dh0;
import com.google.android.gms.internal.ads.dl0;
import com.google.android.gms.internal.ads.e11;
import com.google.android.gms.internal.ads.f11;
import com.google.android.gms.internal.ads.g40;
import com.google.android.gms.internal.ads.g81;
import com.google.android.gms.internal.ads.hg;
import com.google.android.gms.internal.ads.hh0;
import com.google.android.gms.internal.ads.hx;
import com.google.android.gms.internal.ads.hx0;
import com.google.android.gms.internal.ads.iz;
import com.google.android.gms.internal.ads.j81;
import com.google.android.gms.internal.ads.jo1;
import com.google.android.gms.internal.ads.kx;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.mk0;
import com.google.android.gms.internal.ads.ms0;
import com.google.android.gms.internal.ads.my;
import com.google.android.gms.internal.ads.n8;
import com.google.android.gms.internal.ads.na1;
import com.google.android.gms.internal.ads.ne;
import com.google.android.gms.internal.ads.p21;
import com.google.android.gms.internal.ads.ph0;
import com.google.android.gms.internal.ads.qp1;
import com.google.android.gms.internal.ads.qv;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.ry0;
import com.google.android.gms.internal.ads.s1;
import com.google.android.gms.internal.ads.sf0;
import com.google.android.gms.internal.ads.sv;
import com.google.android.gms.internal.ads.t21;
import com.google.android.gms.internal.ads.th0;
import com.google.android.gms.internal.ads.tt;
import com.google.android.gms.internal.ads.tv;
import com.google.android.gms.internal.ads.uh0;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.um;
import com.google.android.gms.internal.ads.uv;
import com.google.android.gms.internal.ads.vd;
import com.google.android.gms.internal.ads.vz0;
import com.google.android.gms.internal.ads.wt0;
import com.google.android.gms.internal.ads.xh0;
import com.google.android.gms.internal.ads.yh0;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.yo1;
import com.google.android.gms.internal.ads.ys1;
import com.google.android.gms.internal.ads.za1;
import com.google.android.gms.internal.ads.zd;
import com.google.android.gms.internal.ads.zq0;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.core.fid.Constants;
import dalvik.system.DexClassLoader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import w8.z;
import x9.g4;
import x9.p1;
import x9.u1;
import x9.v1;
import x9.z3;
import z7.a0;
import z7.d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f249c;

    public /* synthetic */ u(int i4, Object obj, Object obj2) {
        this.f247a = i4;
        this.f249c = obj;
        this.f248b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0419  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b0  */
    @Override // java.util.concurrent.Callable
    public final Object call() throws ExecutionException, mk0, InterruptedException {
        String strA0;
        int i4;
        Future futureF;
        tv tvVarA;
        my myVar;
        SharedPreferences sharedPreferences;
        boolean z2 = false;
        int i10 = 0;
        String strEncodeToString = null;
        switch (this.f247a) {
            case 0:
                Cursor cursorK = th.K(((v) this.f249c).f250a, (v0) this.f248b, false);
                try {
                    return cursorK.moveToFirst() ? Boolean.valueOf(cursorK.getInt(0) != 0) : Boolean.FALSE;
                } finally {
                    cursorK.close();
                }
            case 1:
                zq0 zq0Var = (zq0) this.f248b;
                Context context = (Context) this.f249c;
                vd vdVar = (vd) zq0Var.f15754d;
                db1 db1Var = (db1) ((dl0) zq0Var.f15753c).f7314b;
                if (vdVar.B() || db1Var == null || (Build.VERSION.SDK_INT >= 31 && !db1Var.isDone())) {
                    strA0 = "E";
                } else {
                    try {
                        ne neVar = (ne) db1Var.get(vdVar.A(), TimeUnit.MILLISECONDS);
                        if (neVar != null && neVar.z0()) {
                            strA0 = neVar.A0();
                        } else {
                            strA0 = "E";
                        }
                        break;
                    } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                    }
                }
                if (strA0.equals("E") && (i4 = Build.VERSION.SDK_INT) >= 31) {
                    try {
                        if (i4 < 31) {
                            futureF = r41.f("");
                        } else {
                            try {
                                String packageName = context.getPackageName();
                                CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
                                g81 g81Var = j81.f9322f;
                                byte[] bArrH = g81Var.f().h("308204433082032ba003020102020900c2e08746644a308d300d06092a864886f70d01010405003074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964301e170d3038303832313233313333345a170d3336303130373233313333345a3074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f696430820120300d06092a864886f70d01010105000382010d00308201080282010100ab562e00d83ba208ae0a966f124e29da11f2ab56d08f58e2cca91303e9b754d372f640a71b1dcb130967624e4656a7776a92193db2e5bfb724a91e77188b0e6a47a43b33d9609b77183145ccdf7b2e586674c9e1565b1f4c6a5955bff251a63dabf9c55c27222252e875e4f8154a645f897168c0b1bfc612eabf785769bb34aa7984dc7e2ea2764cae8307d8c17154d7ee5f64a51a44a602c249054157dc02cd5f5c0e55fbef8519fbe327f0b1511692c5a06f19d18385f5c4dbc2d6b93f68cc2979c70e18ab93866b3bd5db8999552a0e3b4c99df58fb918bedc182ba35e003c1b4b10dd244a8ee24fffd333872ab5221985edab0fc0d0b145b6aa192858e79020103a381d93081d6301d0603551d0e04160414c77d8cc2211756259a7fd382df6be398e4d786a53081a60603551d2304819e30819b8014c77d8cc2211756259a7fd382df6be398e4d786a5a178a4763074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964820900c2e08746644a308d300c0603551d13040530030101ff300d06092a864886f70d010104050003820101006dd252ceef85302c360aaace939bcff2cca904bb5d7a1661f8ae46b2994204d0ff4a68c7ed1a531ec4595a623ce60763b167297a7ae35712c407f208f0cb109429124d7b106219c084ca3eb3f9ad5fb871ef92269a8be28bf16d44c8d9a08e6cb2f005bb3fe2cb96447e868e731076ad45b33f6009ea19c161e62641aa99271dfd5228c5c587875ddb7f452758d661f6cc0cccb7352e424cc4365c523532f7325137593c4ae341f4db41edda0d0b1071a7c440f0fe9ea01cb627ca674369d084bd2fd911ff06cdbf2cfa10dc0f893ae35762919048c7efc64c7144178342f70581c9de573af55b390dd7fdb9418631895d5f759f30112687ff621410c069308a");
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrH)));
                                if (!Build.TYPE.equals("user")) {
                                    arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(g81Var.f().h("308204a830820390a003020102020900d585b86c7dd34ef5300d06092a864886f70d0101040500308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d301e170d3038303431353233333635365a170d3335303930313233333635365a308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d30820120300d06092a864886f70d01010105000382010d00308201080282010100d6ce2e080abfe2314dd18db3cfd3185cb43d33fa0c74e1bdb6d1db8913f62c5c39df56f846813d65bec0f3ca426b07c5a8ed5a3990c167e76bc999b927894b8f0b22001994a92915e572c56d2a301ba36fc5fc113ad6cb9e7435a16d23ab7dfaeee165e4df1f0a8dbda70a869d516c4e9d051196ca7c0c557f175bc375f948c56aae86089ba44f8aa6a4dd9a7dbf2c0a352282ad06b8cc185eb15579eef86d080b1d6189c0f9af98b1c2ebd107ea45abdb68a3c7838a5e5488c76c53d40b121de7bbd30e620c188ae1aa61dbbc87dd3c645f2f55f3d4c375ec4070a93f7151d83670c16a971abe5ef2d11890e1b8aef3298cf066bf9e6ce144ac9ae86d1c1b0f020103a381fc3081f9301d0603551d0e041604148d1cc5be954c433c61863a15b04cbc03f24fe0b23081c90603551d230481c13081be80148d1cc5be954c433c61863a15b04cbc03f24fe0b2a1819aa48197308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d820900d585b86c7dd34ef5300c0603551d13040530030101ff300d06092a864886f70d0101040500038201010019d30cf105fb78923f4c0d7dd223233d40967acfce00081d5bd7c6e9d6ed206b0e11209506416ca244939913d26b4aa0e0f524cad2bb5c6e4ca1016a15916ea1ec5dc95a5e3a010036f49248d5109bbf2e1e618186673a3be56daf0b77b1c229e3c255e3e84c905d2387efba09cbf13b202b4e5a22c93263484a23d2fc29fa9f1939759733afd8aa160f4296c2d0163e8182859c6643e9c1962fa0c18333335bc090ff9a6b22ded1ad444229a539a94eefadabd065ced24b3e51e5dd7b66787bef12fe97fba484c423fb4ff8cc494c02f0f5051612ff6529393e8e46eac5bb21f277c151aa5f2aa627d1e89da70ab6033569de3b9897bfff7ca9da3e1243f60b"))));
                                }
                                cf cfVar = new cf();
                                context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, cfVar);
                                futureF = (za1) cfVar.f6863b;
                            } catch (Throwable unused2) {
                                futureF = r41.f("");
                            }
                        }
                        String str = (String) futureF.get();
                        if (true != tt.n(str)) {
                            strA0 = str;
                        }
                    } catch (InterruptedException | ExecutionException unused3) {
                    }
                }
                if (!strA0.equals("E") || vdVar.z()) {
                    return strA0;
                }
                try {
                    return zq0.v(context);
                } catch (ClassCastException unused4) {
                    return strA0;
                }
            case 2:
                hg hgVar = (hg) this.f248b;
                dl0 dl0Var = hgVar.j;
                if ((dl0Var != null ? (db1) dl0Var.f7314b : hgVar.f8644i) != null) {
                    (dl0Var != null ? (db1) dl0Var.f7314b : hgVar.f8644i).get();
                }
                ne neVarB = hgVar.b();
                if (neVarB != null) {
                    try {
                        zd zdVar = (zd) this.f249c;
                        synchronized (zdVar) {
                            try {
                                byte[] bArrB = neVarB.b();
                                yo1 yo1Var = yo1.f15347a;
                                int i11 = jo1.f9456a;
                                zdVar.b(bArrB, yo1.f15348b);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                            break;
                        }
                    } catch (qp1 | NullPointerException unused5) {
                    }
                }
                return null;
            case 3:
                ry0 ry0Var = (ry0) this.f249c;
                WeakHashMap weakHashMap = (WeakHashMap) ry0Var.f12567b;
                Context context2 = (Context) this.f248b;
                uv uvVar = (uv) weakHashMap.get(context2);
                if (uvVar != null) {
                    long jLongValue = uvVar.f13696a + ((Long) um.f13628d.o()).longValue();
                    u7.k.C.f33316k.getClass();
                    if (jLongValue < System.currentTimeMillis()) {
                        tvVarA = new sv(context2).a();
                    } else {
                        tvVarA = new sv(context2, uvVar.f13697b).a();
                    }
                } else {
                    tvVarA = new sv(context2).a();
                }
                ((WeakHashMap) ry0Var.f12567b).put(context2, new uv(ry0Var, tvVarA));
                return tvVarA;
            case 4:
                return (String) ((kx) this.f248b).k((Context) this.f249c, Constants.GET_APP_INSTANCE_ID);
            case 5:
                sf0 sf0Var = (sf0) this.f248b;
                ms0 ms0Var = (ms0) this.f249c;
                sf0Var.f12821e.b(Boolean.TRUE);
                ms0Var.a(true);
                sf0Var.f12831p.b(ms0Var.zzm());
                return null;
            case 6:
                hx hxVar = (hx) this.f248b;
                qv qvVar = (qv) this.f249c;
                dh0 dh0Var = (dh0) hxVar.f8823d;
                synchronized (dh0Var.f8657b) {
                    try {
                        if (dh0Var.f8658c) {
                            myVar = dh0Var.f8656a;
                        } else {
                            dh0Var.f8658c = true;
                            dh0Var.f8660e = qvVar;
                            dh0Var.f8661f.c();
                            my myVar2 = dh0Var.f8656a;
                            myVar2.f10714a.a(new g40(dh0Var, 14), ky.f9970h);
                            hh0.b(dh0Var.D, myVar2, dh0Var.E);
                            myVar = myVar2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return (ph0) myVar.f10714a.get(((Integer) v7.r.f34166e.f34169c.a(yl.Q6)).intValue(), TimeUnit.SECONDS);
            case 7:
                return (ph0) ((my) ((dh0) ((n8) this.f248b).f10804e).c((qv) this.f249c)).f10714a.get(((Integer) v7.r.f34166e.f34169c.a(yl.Q6)).intValue(), TimeUnit.SECONDS);
            case 8:
                ch0 ch0Var = (ch0) this.f248b;
                xh0 xh0Var = (xh0) this.f249c;
                ch0Var.b(35);
                int i12 = -1;
                while (true) {
                    try {
                        ul ulVar = yl.f15218t8;
                        v7.r rVar = v7.r.f34166e;
                        if (i10 >= ((Integer) rVar.f34169c.a(ulVar)).intValue()) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 40);
                            sb2.append("Received HTTP error code from ad server:");
                            sb2.append(i12);
                            throw new mk0(1, sb2.toString());
                        }
                        Context context3 = ch0Var.f6873b;
                        String str2 = ch0Var.f6874c.f274a;
                        Binder.getCallingUid();
                        yh0 yh0VarQ = new zq0(20, context3, str2, strEncodeToString).q(xh0Var);
                        int i13 = yh0VarQ.f14872a;
                        if (((Boolean) rVar.f34169c.a(yl.f15232u8)).booleanValue()) {
                            ch0Var.f6880i.b("fr", String.valueOf(i10));
                        }
                        if (i13 == 200) {
                            ch0Var.b(36);
                            return yh0VarQ.f14874c;
                        }
                        i10++;
                        i12 = i13;
                    } catch (Exception e10) {
                        throw new mk0(e10.getMessage() == null ? "Fetch failed." : e10.getMessage(), e10);
                    }
                }
                break;
            case 9:
                yh0 yh0Var = (yh0) ((bs0) this.f248b).f6668c.get();
                Object obj = ((na1) this.f249c).f10832a;
                return new uh0(yh0Var, ((th0) obj).f13258b, ((th0) obj).f13257a);
            case 10:
                wt0 wt0Var = (wt0) this.f248b;
                String str3 = (String) this.f249c;
                a8.p pVar = wt0Var.f14298d;
                ul ulVar2 = yl.f15250va;
                v7.r rVar2 = v7.r.f34166e;
                if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                    u7.k kVar = u7.k.C;
                    if (kVar.f33309c.F(str3) || kVar.f33309c.G(str3)) {
                        ys1 ys1Var = wt0Var.f14301g.f14702c;
                        strEncodeToString = ys1Var != null ? Base64.encodeToString(ys1Var.b(), 10) : null;
                        HashMap map = new HashMap();
                        if (strEncodeToString != null) {
                            map.put((String) rVar2.f34169c.a(yl.f15267wa), strEncodeToString);
                        }
                        return pVar.a(str3, map);
                    }
                }
                return pVar.a(str3, null);
            case 11:
                vz0 vz0Var = (vz0) this.f248b;
                Object obj2 = this.f249c;
                synchronized (vz0Var) {
                    File file = vz0Var.f14014a;
                    iz.t(file);
                    String parent = file.getParent();
                    String name = file.getName();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(name).length() + 5);
                    sb3.append(name);
                    sb3.append(".temp");
                    File file2 = new File(parent, sb3.toString());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            vz0Var.f14016c.c(obj2, fileOutputStream);
                            fileOutputStream.close();
                            if (!file2.renameTo(vz0Var.f14014a)) {
                                throw new IOException("Failed to rename file.");
                            }
                        } catch (Throwable th4) {
                            try {
                                fileOutputStream.close();
                                break;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (IOException e11) {
                        file2.delete();
                        throw e11;
                    }
                }
                return null;
            case 12:
                e11 e11Var = (e11) this.f248b;
                f11 f11Var = (f11) this.f249c;
                DexClassLoader dexClassLoader = e11Var.f7513l;
                d11 d11Var = e11Var.f7506d;
                byte[] bArr = e11Var.f7512k;
                String str4 = f11Var.f7829a;
                String str5 = f11Var.f7830b;
                Class<?>[] clsArr = f11Var.f7831c;
                try {
                    d11Var.getClass();
                    byte[] bArrA = d11.a(str4, bArr);
                    Charset charset = d11.f7106a;
                    return dexClassLoader.loadClass(new String(bArrA, charset)).getMethod(new String(d11.a(str5, bArr), charset), clsArr);
                } catch (c11 | ClassNotFoundException | NoSuchMethodException | NullPointerException e12) {
                    throw new IllegalStateException(e12);
                }
            case 13:
                p21 p21Var = (p21) this.f248b;
                Context context4 = (Context) this.f249c;
                a41 a41Var = p21Var.f11506d;
                hx0 hx0VarB = p21Var.f11503a.b();
                if (hx0VarB == null) {
                    a41Var.b(15004);
                    return "";
                }
                String strB = hx0VarB.b(context4);
                if (strB != null) {
                    return strB;
                }
                a41Var.b(15006);
                return "";
            case 14:
                t21 t21Var = (t21) this.f248b;
                Context context5 = (Context) this.f249c;
                HashMap map2 = new HashMap();
                t21Var.f13071g.f(20106, new s1(11, t21Var, map2, context5));
                String strH = t21Var.h(map2);
                map2.clear();
                return strH;
            case 15:
                return ((h8.a) this.f248b).getClickSignals((String) this.f249c);
            case 16:
                return ((u7.e) this.f248b).k((Context) this.f249c);
            case 17:
                p1 p1Var = (p1) this.f249c;
                p1Var.f35676a.V();
                x9.m mVar = p1Var.f35676a.f35878c;
                z3.T(mVar);
                return mVar.w0((String) this.f248b);
            case 18:
                p1 p1Var2 = (p1) this.f249c;
                p1Var2.f35676a.V();
                return new x9.i(p1Var2.f35676a.p0(((g4) this.f248b).f35544a));
            case 19:
                g4 g4Var = (g4) this.f248b;
                String str6 = g4Var.f35544a;
                z.h(str6);
                z3 z3Var = (z3) this.f249c;
                v1 v1VarA = z3Var.a(str6);
                u1 u1Var = u1.ANALYTICS_STORAGE;
                if (v1VarA.i(u1Var) && v1.c(100, g4Var.O).i(u1Var)) {
                    return z3Var.c0(g4Var).F();
                }
                z3Var.c().J.e("Analytics storage consent denied. Returning null app instance id");
                return null;
            case 20:
                Context context6 = (Context) this.f248b;
                Context context7 = (Context) this.f249c;
                if (context6 != null) {
                    z7.z.k("Attempting to read user agent from Google Play Services.");
                    sharedPreferences = context6.getSharedPreferences("admob_user_agent", 0);
                } else {
                    z7.z.k("Attempting to read user agent from local cache.");
                    sharedPreferences = context7.getSharedPreferences("admob_user_agent", 0);
                    z2 = true;
                }
                String string = sharedPreferences.getString("user_agent", "");
                if (TextUtils.isEmpty(string)) {
                    z7.z.k("Reading user agent from WebSettings");
                    string = WebSettings.getDefaultUserAgent(context7);
                    if (z2) {
                        sharedPreferences.edit().putString("user_agent", string).apply();
                        z7.z.k("Persisting user agent.");
                    }
                }
                return string;
            default:
                a0 a0Var = d0.f36977l;
                String absolutePath = ((Context) this.f249c).getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath();
                WebSettings webSettings = (WebSettings) this.f248b;
                webSettings.setDatabasePath(absolutePath);
                webSettings.setDatabaseEnabled(true);
                webSettings.setDomStorageEnabled(true);
                webSettings.setDisplayZoomControls(false);
                webSettings.setBuiltInZoomControls(true);
                webSettings.setSupportZoom(true);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.E1)).booleanValue()) {
                    webSettings.setTextZoom(100);
                }
                webSettings.setAllowContentAccess(false);
                return Boolean.TRUE;
        }
    }

    public void finalize() throws Throwable {
        switch (this.f247a) {
            case 0:
                ((v0) this.f248b).X();
                break;
            default:
                super.finalize();
                break;
        }
    }

    public /* synthetic */ u(int i4, Object obj, Object obj2, boolean z2) {
        this.f247a = i4;
        this.f248b = obj;
        this.f249c = obj2;
    }

    public u(ry0 ry0Var, Context context) {
        this.f247a = 3;
        this.f248b = context;
        Objects.requireNonNull(ry0Var);
        this.f249c = ry0Var;
    }

    public u(z3 z3Var, g4 g4Var) {
        this.f247a = 19;
        this.f248b = g4Var;
        Objects.requireNonNull(z3Var);
        this.f249c = z3Var;
    }
}
