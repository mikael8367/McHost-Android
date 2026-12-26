package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.protobuf.CodedOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13386e;

    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    public u(Context context) {
        String packageName;
        this.f13382a = 0;
        this.f13383b = context.getApplicationContext();
        int i4 = a3.b.f165a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            packageName = (SdkExtensions.getExtensionVersion(34) >= 8 || !Process.isSdkSandbox()) ? context.getPackageName() : pa.c(context.getSystemService(pa.o())).getClientPackageName();
        } else {
            if (i10 >= 33) {
                String CODENAME = Build.VERSION.CODENAME;
                kotlin.jvm.internal.m.e(CODENAME, "CODENAME");
                if (a3.b.a("UpsideDownCake")) {
                    if (SdkExtensions.getExtensionVersion(34) >= 8) {
                    }
                }
            }
            packageName = context.getPackageName();
        }
        this.f13384c = packageName;
    }

    public boolean a() {
        return (this.f13382a != 2 || ((yh) this.f13385d) == null || ((oa) this.f13386e) == null) ? false : true;
    }

    public boolean c(int i4) {
        return ((zv1[]) this.f13383b)[i4] != null;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x021e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0222  */
    /* JADX WARN: Code duplicated, block: B:124:0x0329  */
    /* JADX WARN: Code duplicated, block: B:125:0x033c  */
    /* JADX WARN: Code duplicated, block: B:128:0x035a  */
    /* JADX WARN: Code duplicated, block: B:19:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:22:0x00da  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x014f A[PHI: r20 r21
      0x014f: PHI (r20v4 java.lang.String) = (r20v2 java.lang.String), (r20v1 java.lang.String), (r20v1 java.lang.String) binds: [B:52:0x0140, B:45:0x0127, B:27:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r21v4 int) = (r21v2 int), (r21v1 int), (r21v1 int) binds: [B:52:0x0140, B:45:0x0127, B:27:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x01be  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:76:0x01db  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e2  */
    @Override // com.google.android.gms.internal.ads.aa
    public void d(bn0 bn0Var) {
        SparseArray sparseArray;
        ob obVar;
        List listUnmodifiableList;
        int i4;
        Object w9Var;
        Object w9Var2;
        int i10;
        if (bn0Var.K() == 2) {
            da daVar = (da) this.f13386e;
            List list = daVar.f7210a;
            SparseArray sparseArray2 = daVar.f7215f;
            SparseBooleanArray sparseBooleanArray = daVar.f7216g;
            int i11 = 0;
            xq0 xq0Var = (xq0) list.get(0);
            if ((bn0Var.K() & 128) != 0) {
                bn0Var.G(1);
                int iL = bn0Var.L();
                int i12 = 3;
                bn0Var.G(3);
                gl0 gl0Var = (gl0) this.f13383b;
                bn0Var.H(gl0Var.f8314a, 0, 2);
                gl0Var.d(0);
                gl0Var.f(3);
                int i13 = 13;
                daVar.f7223o = gl0Var.h(13);
                bn0Var.H(gl0Var.f8314a, 0, 2);
                gl0Var.d(0);
                int i14 = 4;
                gl0Var.f(4);
                bn0Var.G(gl0Var.h(12));
                SparseArray sparseArray3 = (SparseArray) this.f13384c;
                sparseArray3.clear();
                SparseIntArray sparseIntArray = (SparseIntArray) this.f13385d;
                sparseIntArray.clear();
                int iB = bn0Var.B();
                while (iB > 0) {
                    bn0Var.H(gl0Var.f8314a, i11, 5);
                    gl0Var.d(i11);
                    int iH = gl0Var.h(8);
                    gl0Var.f(i12);
                    int iH2 = gl0Var.h(i13);
                    gl0Var.f(i14);
                    int iH3 = gl0Var.h(12);
                    int i15 = bn0Var.f6618b;
                    int i16 = i15 + iH3;
                    int i17 = -1;
                    String strTrim = null;
                    ArrayList arrayList = null;
                    int iK = 0;
                    while (bn0Var.f6618b < i16) {
                        int iK2 = bn0Var.K();
                        int iK3 = bn0Var.f6618b + bn0Var.K();
                        if (iK3 > i16) {
                            SparseArray sparseArray4 = sparseArray2;
                            gl0 gl0Var2 = gl0Var;
                            bn0Var.E(i16);
                            byte[] bArrCopyOfRange = Arrays.copyOfRange(bn0Var.f6617a, i15, i16);
                            obVar = new ob();
                            obVar.f11262a = iK;
                            if (arrayList == null) {
                                listUnmodifiableList = Collections.EMPTY_LIST;
                            } else {
                                listUnmodifiableList = Collections.unmodifiableList(arrayList);
                            }
                            obVar.f11263b = listUnmodifiableList;
                            obVar.f11264c = bArrCopyOfRange;
                            if (iH != 6 || iH == 5) {
                                iH = i17;
                            }
                            iB -= iH3 + 5;
                            if (sparseBooleanArray.get(iH2)) {
                                i4 = 3;
                            } else {
                                e9 e9Var = daVar.f7213d;
                                if (iH != 2) {
                                    i4 = 3;
                                    if (iH != 3 || iH == 4) {
                                        w9Var = new w9(new t9(strTrim, obVar.b(), "video/mp2t"));
                                    } else {
                                        if (iH == 21) {
                                            w9Var2 = new w9(new g9());
                                        } else if (iH == 27) {
                                            w9Var = new w9(new o9(new ca(0, e9Var.a(obVar))));
                                        } else if (iH == 36) {
                                            w9Var = new w9(new q9(new ca(0, e9Var.a(obVar))));
                                        } else if (iH == 45) {
                                            w9Var2 = new w9(new u9());
                                        } else if (iH == 89) {
                                            w9Var = new w9(new g9((List) obVar.f11263b));
                                        } else if (iH == 172) {
                                            w9Var = new w9(new a9(strTrim, obVar.b(), 1, "video/mp2t"));
                                        } else if (iH == 257) {
                                            w9Var2 = new ba(new zq0("application/vnd.dvb.ait"));
                                        } else if (iH != 128) {
                                            if (iH == 129) {
                                                w9Var = new w9(new a9(strTrim, obVar.b(), 0, "video/mp2t"));
                                            } else if (iH == 138) {
                                                w9Var = new w9(new f9(strTrim, obVar.b(), CodedOutputStream.DEFAULT_BUFFER_SIZE));
                                            } else if (iH != 139) {
                                                switch (iH) {
                                                    case 15:
                                                        w9Var = new w9(new d9(strTrim, obVar.b(), "video/mp2t", false));
                                                        break;
                                                    case 16:
                                                        w9Var = new w9(new m9(new ca(1, e9Var.a(obVar))));
                                                        break;
                                                    case 17:
                                                        w9Var = new w9(new s9(strTrim, obVar.b()));
                                                        break;
                                                    default:
                                                        switch (iH) {
                                                            case 134:
                                                                w9Var2 = new ba(new zq0("application/x-scte35"));
                                                                break;
                                                            case 135:
                                                                w9Var = new w9(new a9(strTrim, obVar.b(), 0, "video/mp2t"));
                                                                break;
                                                            case 136:
                                                                w9Var = new w9(new f9(strTrim, obVar.b(), CodedOutputStream.DEFAULT_BUFFER_SIZE));
                                                                break;
                                                            default:
                                                                w9Var = null;
                                                                break;
                                                        }
                                                        break;
                                                }
                                            } else {
                                                w9Var = new w9(new f9(strTrim, obVar.b(), 5408));
                                            }
                                        }
                                        w9Var = w9Var2;
                                    }
                                    sparseIntArray.put(iH2, iH2);
                                    sparseArray3.put(iH2, w9Var);
                                } else {
                                    i4 = 3;
                                }
                                w9Var = new w9(new j9(new ca(1, e9Var.a(obVar)), "video/mp2t"));
                                sparseIntArray.put(iH2, iH2);
                                sparseArray3.put(iH2, w9Var);
                            }
                            i12 = i4;
                            sparseArray2 = sparseArray4;
                            gl0Var = gl0Var2;
                            i11 = 0;
                            i13 = 13;
                            i14 = 4;
                        } else {
                            gl0 gl0Var3 = gl0Var;
                            if (iK2 == 5) {
                                long jP = bn0Var.P();
                                if (jP == 1094921523) {
                                    sparseArray2 = sparseArray2;
                                    i10 = iK3;
                                    i17 = 129;
                                } else if (jP == 1161904947) {
                                    i10 = iK3;
                                    i17 = 135;
                                    sparseArray2 = sparseArray2;
                                } else if (jP == 1094921524) {
                                    sparseArray2 = sparseArray2;
                                    i10 = iK3;
                                    i17 = 172;
                                } else if (jP == 1212503619) {
                                    sparseArray2 = sparseArray2;
                                    i10 = iK3;
                                    i17 = 36;
                                } else {
                                    i10 = iK3;
                                }
                            } else if (iK2 == 106) {
                                sparseArray2 = sparseArray2;
                                i10 = iK3;
                                i17 = 129;
                            } else if (iK2 == 122) {
                                i10 = iK3;
                                i17 = 135;
                                sparseArray2 = sparseArray2;
                            } else if (iK2 == 127) {
                                int iK4 = bn0Var.K();
                                if (iK4 == 21) {
                                    sparseArray2 = sparseArray2;
                                    i10 = iK3;
                                    i17 = 172;
                                } else if (iK4 == 14) {
                                    i17 = 136;
                                    i10 = iK3;
                                } else if (iK4 == 33) {
                                    sparseArray2 = sparseArray2;
                                    i10 = iK3;
                                    i17 = 139;
                                } else {
                                    i10 = iK3;
                                }
                            } else if (iK2 == 123) {
                                sparseArray2 = sparseArray2;
                                i10 = iK3;
                                i17 = 138;
                            } else if (iK2 == 10) {
                                strTrim = bn0Var.k(3, StandardCharsets.UTF_8).trim();
                                iK = bn0Var.K();
                                i10 = iK3;
                            } else if (iK2 == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (bn0Var.f6618b < iK3) {
                                    String strTrim2 = bn0Var.k(3, StandardCharsets.UTF_8).trim();
                                    bn0Var.K();
                                    byte[] bArr = new byte[4];
                                    bn0Var.H(bArr, 0, 4);
                                    arrayList2.add(new fa(strTrim2, bArr));
                                    iK3 = iK3;
                                    sparseArray2 = sparseArray2;
                                }
                                sparseArray2 = sparseArray2;
                                i10 = iK3;
                                arrayList = arrayList2;
                                i17 = 89;
                            } else {
                                sparseArray2 = sparseArray2;
                                i10 = iK3;
                                if (iK2 == 111) {
                                    i17 = 257;
                                }
                            }
                            bn0Var.G(i10 - bn0Var.f6618b);
                            sparseArray2 = sparseArray2;
                            gl0Var = gl0Var3;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray2;
                    gl0 gl0Var4 = gl0Var;
                    bn0Var.E(i16);
                    byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bn0Var.f6617a, i15, i16);
                    obVar = new ob();
                    obVar.f11262a = iK;
                    if (arrayList == null) {
                        listUnmodifiableList = Collections.EMPTY_LIST;
                    } else {
                        listUnmodifiableList = Collections.unmodifiableList(arrayList);
                    }
                    obVar.f11263b = listUnmodifiableList;
                    obVar.f11264c = bArrCopyOfRange2;
                    if (iH != 6) {
                        iH = i17;
                    } else {
                        iH = i17;
                    }
                    iB -= iH3 + 5;
                    if (sparseBooleanArray.get(iH2)) {
                        e9 e9Var2 = daVar.f7213d;
                        if (iH != 2) {
                            i4 = 3;
                            if (iH != 3) {
                                w9Var = new w9(new t9(strTrim, obVar.b(), "video/mp2t"));
                            } else {
                                w9Var = new w9(new t9(strTrim, obVar.b(), "video/mp2t"));
                            }
                            sparseIntArray.put(iH2, iH2);
                            sparseArray3.put(iH2, w9Var);
                        } else {
                            i4 = 3;
                        }
                        w9Var = new w9(new j9(new ca(1, e9Var2.a(obVar)), "video/mp2t"));
                        sparseIntArray.put(iH2, iH2);
                        sparseArray3.put(iH2, w9Var);
                    } else {
                        i4 = 3;
                    }
                    i12 = i4;
                    sparseArray2 = sparseArray5;
                    gl0Var = gl0Var4;
                    i11 = 0;
                    i13 = 13;
                    i14 = 4;
                }
                SparseArray sparseArray6 = sparseArray2;
                int size = sparseIntArray.size();
                int i18 = 0;
                while (i18 < size) {
                    int iKeyAt = sparseIntArray.keyAt(i18);
                    int iValueAt = sparseIntArray.valueAt(i18);
                    sparseBooleanArray.put(iKeyAt, true);
                    daVar.f7217h.put(iValueAt, true);
                    ha haVar = (ha) sparseArray3.valueAt(i18);
                    if (haVar != null) {
                        haVar.b(xq0Var, daVar.f7219k, new ga(iL, iKeyAt, 8192));
                        sparseArray = sparseArray6;
                        sparseArray.put(iValueAt, haVar);
                    } else {
                        sparseArray = sparseArray6;
                    }
                    i18++;
                    sparseArray6 = sparseArray;
                }
                sparseArray6.remove(this.f13382a);
                daVar.f7219k.z();
                daVar.f7220l = true;
            }
        }
    }

    public boolean e(u uVar, int i4) {
        return uVar != null && Objects.equals(((zv1[]) this.f13383b)[i4], ((zv1[]) uVar.f13383b)[i4]) && Objects.equals(((s[]) this.f13384c)[i4], ((s[]) uVar.f13384c)[i4]);
    }

    public dl0 f() throws RemoteException {
        if (!a()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", (String) this.f13384c);
        try {
            wh whVar = (wh) ((yh) this.f13385d);
            Parcel parcelG1 = whVar.g1();
            vh.c(parcelG1, bundle);
            Parcel parcelZ1 = whVar.z1(parcelG1, 1);
            Bundle bundle2 = (Bundle) vh.b(parcelZ1, Bundle.CREATOR);
            parcelZ1.recycle();
            return new dl0(bundle2, 6);
        } catch (RemoteException e10) {
            yv0.x("RemoteException getting install referrer information");
            this.f13382a = 0;
            throw e10;
        }
    }

    public synchronized void g() {
        ip0 ip0Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15280x7)).booleanValue() && !u7.k.C.f33314h.g().n().j) {
            ((ArrayDeque) this.f13385d).clear();
            return;
        }
        synchronized (this) {
            try {
                if (((iv0) this.f13386e) == null) {
                    while (true) {
                        ArrayDeque arrayDeque = (ArrayDeque) this.f13385d;
                        if (!arrayDeque.isEmpty()) {
                            ip0Var = (ip0) arrayDeque.pollFirst();
                            if (ip0Var == null) {
                                break;
                            }
                            lr0 lr0Var = ip0Var.f9126g;
                            if (lr0Var != null) {
                                zq0 zq0Var = (zq0) this.f13383b;
                                synchronized (zq0Var) {
                                    fr0 fr0Var = (fr0) ((ConcurrentHashMap) zq0Var.f15752b).get(lr0Var);
                                    if (fr0Var != null) {
                                        jr0 jr0Var = (jr0) zq0Var.f15753c;
                                        fr0Var.a();
                                        if (fr0Var.f8077a.size() < jr0Var.f9491e) {
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                    iv0 iv0Var = new iv0((zq0) this.f13383b, (tk0) this.f13384c, ip0Var);
                    this.f13386e = iv0Var;
                    u50 u50Var = new u50(10, this, ip0Var);
                    synchronized (iv0Var) {
                        q91 q91VarT = r41.T((w81) iv0Var.f9186d, o30.f11164m, ip0Var.f9124e);
                        q91VarT.a(new ka1(0, q91VarT, u50Var), ip0Var.f9124e);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public u(da daVar, int i4) {
        Objects.requireNonNull(daVar);
        this.f13386e = daVar;
        this.f13383b = new gl0(new byte[5], 5);
        this.f13384c = new SparseArray();
        this.f13385d = new SparseIntArray();
        this.f13382a = i4;
    }

    public u(zq0 zq0Var, er0 er0Var, tk0 tk0Var) {
        this.f13382a = 1;
        this.f13383b = zq0Var;
        this.f13384c = tk0Var;
        this.f13385d = new ArrayDeque();
        er0Var.f7706a = new tk0(this, 5);
    }

    public u(zv1[] zv1VarArr, s[] sVarArr, bo boVar, t tVar) {
        int length = zv1VarArr.length;
        iz.l(length == sVarArr.length);
        this.f13383b = zv1VarArr;
        this.f13384c = (s[]) sVarArr.clone();
        this.f13385d = boVar;
        this.f13386e = tVar;
        this.f13382a = length;
    }

    @Override // com.google.android.gms.internal.ads.aa
    public void b(xq0 xq0Var, r2 r2Var, ga gaVar) {
    }
}
