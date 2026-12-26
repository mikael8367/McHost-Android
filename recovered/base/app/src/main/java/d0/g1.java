package d0;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import com.android.billingclient.api.DeveloperProvidedBillingListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.UserChoiceBillingListener;
import com.google.android.gms.internal.ads.ru0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f19067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f19068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f19069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f19070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f19071h;

    public g1(Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, s1.v vVar) {
        this.f19065b = context;
        this.f19066c = purchasesUpdatedListener;
        this.f19067d = userChoiceBillingListener;
        this.f19068e = developerProvidedBillingListener;
        this.f19069f = vVar;
        this.f19070g = new u6.b(this, true);
        this.f19071h = new u6.b(this, false);
    }

    public g1 a(hh.d descriptor) {
        g1 g1Var;
        g1[] g1VarArr = (g1[]) this.f19068e;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kh.b bVar = (kh.b) this.f19066c;
        lh.i iVarF = lh.f.f(descriptor, bVar);
        char c10 = iVarF.f27847a;
        ab.g gVar = (ab.g) this.f19065b;
        gVar.c(c10);
        gVar.f347b = true;
        String str = (String) this.f19070g;
        if (str != null) {
            String strA = (String) this.f19071h;
            if (strA == null) {
                strA = descriptor.a();
            }
            gVar.b();
            j(str);
            gVar.c(':');
            j(strA);
            this.f19070g = null;
            this.f19071h = null;
        }
        if (((lh.i) this.f19067d) == iVarF) {
            return this;
        }
        return (g1VarArr == null || (g1Var = g1VarArr[iVarF.ordinal()]) == null) ? new g1(gVar, bVar, iVarF, g1VarArr) : g1Var;
    }

    public void b(hh.d descriptor, int i4) {
        ab.g gVar = (ab.g) this.f19065b;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        int iOrdinal = ((lh.i) this.f19067d).ordinal();
        boolean z2 = true;
        if (iOrdinal == 1) {
            if (!gVar.f347b) {
                gVar.c(',');
            }
            gVar.b();
            return;
        }
        if (iOrdinal == 2) {
            if (gVar.f347b) {
                this.f19064a = true;
                gVar.b();
                return;
            }
            if (i4 % 2 == 0) {
                gVar.c(',');
                gVar.b();
            } else {
                gVar.c(':');
                gVar.d();
                z2 = false;
            }
            this.f19064a = z2;
            return;
        }
        if (iOrdinal != 3) {
            if (!gVar.f347b) {
                gVar.c(',');
            }
            gVar.b();
            lh.f.e(descriptor, (kh.b) this.f19066c);
            j(descriptor.f(i4));
            gVar.c(':');
            gVar.d();
            return;
        }
        if (i4 == 0) {
            this.f19064a = true;
        }
        if (i4 == 1) {
            gVar.c(',');
            gVar.d();
            this.f19064a = false;
        }
    }

    public void c(int i4) {
        if (this.f19064a) {
            j(String.valueOf(i4));
        } else {
            ((a8.g) ((ab.g) this.f19065b).f348c).j(String.valueOf(i4));
        }
    }

    public void d(long j) {
        if (this.f19064a) {
            j(String.valueOf(j));
        } else {
            ((a8.g) ((ab.g) this.f19065b).f348c).j(String.valueOf(j));
        }
    }

    public void e(hh.d descriptor, int i4, long j) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        b(descriptor, i4);
        d(j);
    }

    public void f() {
        ab.g gVar = (ab.g) this.f19065b;
        gVar.getClass();
        kotlin.jvm.internal.m.f("null", "v");
        ((a8.g) gVar.f348c).j("null");
    }

    public void g(hh.d descriptor, int i4, fh.a serializer, Object obj) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(serializer, "serializer");
        if (obj != null || ((ru0) this.f19069f).f12519b) {
            kotlin.jvm.internal.m.f(descriptor, "descriptor");
            kotlin.jvm.internal.m.f(serializer, "serializer");
            b(descriptor, i4);
            if (serializer.i().c()) {
                i(serializer, obj);
            } else if (obj == null) {
                f();
            } else {
                i(serializer, obj);
            }
        }
    }

    public void h(hh.d descriptor, int i4, fh.a serializer, Object obj) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(serializer, "serializer");
        b(descriptor, i4);
        i(serializer, obj);
    }

    public void i(fh.a serializer, Object obj) {
        String strDiscriminator;
        kotlin.jvm.internal.m.f(serializer, "serializer");
        ru0 ru0Var = ((kh.b) this.f19066c).f26080a;
        ru0Var.getClass();
        int iOrdinal = ((kh.a) ru0Var.f12523f).ordinal();
        if (iOrdinal == 0) {
            strDiscriminator = null;
        } else {
            if (iOrdinal == 1) {
                cf.f0 kind = serializer.i().getKind();
                if (kotlin.jvm.internal.m.a(kind, hh.f.f23470f) || kotlin.jvm.internal.m.a(kind, hh.f.f23473i)) {
                    hh.d dVarI = serializer.i();
                    kotlin.jvm.internal.m.f(dVarI, "<this>");
                    Iterator it = dVarI.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strDiscriminator = (String) ru0Var.f12522e;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof kh.c) {
                            strDiscriminator = ((kh.c) annotation).discriminator();
                            break;
                        }
                    }
                }
            } else if (iOrdinal != 2) {
                throw new bb.m(false);
            }
            strDiscriminator = null;
        }
        if (strDiscriminator != null) {
            String strA = serializer.i().a();
            this.f19070g = strDiscriminator;
            this.f19071h = strA;
        }
        serializer.c(this, obj);
    }

    public void j(String value) {
        byte b10;
        kotlin.jvm.internal.m.f(value, "value");
        ab.g gVar = (ab.g) this.f19065b;
        gVar.getClass();
        kotlin.jvm.internal.m.f(value, "value");
        a8.g gVar2 = (a8.g) gVar.f348c;
        gVar2.f(gVar2.f295b, value.length() + 2);
        char[] cArr = (char[]) gVar2.f296c;
        int i4 = gVar2.f295b;
        int i10 = i4 + 1;
        cArr[i4] = '\"';
        int length = value.length();
        value.getChars(0, length, cArr, i10);
        int i11 = length + i10;
        int i12 = i10;
        while (i12 < i11) {
            char c10 = cArr[i12];
            byte[] bArr = lh.h.f27842b;
            if (c10 < bArr.length && bArr[c10] != 0) {
                int length2 = value.length();
                for (int i13 = i12 - i10; i13 < length2; i13++) {
                    gVar2.f(i12, 2);
                    char cCharAt = value.charAt(i13);
                    byte[] bArr2 = lh.h.f27842b;
                    if (cCharAt >= bArr2.length || (b10 = bArr2[cCharAt]) == 0) {
                        int i14 = i12 + 1;
                        ((char[]) gVar2.f296c)[i12] = cCharAt;
                        i12 = i14;
                    } else if (b10 == 1) {
                        String str = lh.h.f27841a[cCharAt];
                        kotlin.jvm.internal.m.c(str);
                        gVar2.f(i12, str.length());
                        str.getChars(0, str.length(), (char[]) gVar2.f296c, i12);
                        int length3 = str.length() + i12;
                        gVar2.f295b = length3;
                        i12 = length3;
                    } else {
                        char[] cArr2 = (char[]) gVar2.f296c;
                        cArr2[i12] = '\\';
                        cArr2[i12 + 1] = (char) b10;
                        i12 += 2;
                        gVar2.f295b = i12;
                    }
                }
                gVar2.f(i12, 1);
                ((char[]) gVar2.f296c)[i12] = '\"';
                gVar2.f295b = i12 + 1;
                return;
            }
            i12++;
        }
        cArr[i11] = '\"';
        gVar2.f295b = i11 + 1;
    }

    public void k(hh.d descriptor, int i4, String value) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(value, "value");
        b(descriptor, i4);
        j(value);
    }

    public void l(hh.d descriptor) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        lh.i iVar = (lh.i) this.f19067d;
        ab.g gVar = (ab.g) this.f19065b;
        gVar.getClass();
        gVar.f347b = false;
        gVar.c(iVar.f27848b);
    }

    public void m(m2.l lVar) {
        we.d dVar = (we.d) this.f19070g;
        if (dVar == null || lVar != ((m2.l) this.f19071h) || dVar.a()) {
            this.f19071h = lVar;
            dVar = new we.d((a2.g) this.f19065b, cf.g1.p((a2.b0) this.f19066c, lVar), (List) this.f19069f, (m2.b) this.f19067d, (f2.h) this.f19068e);
        }
        this.f19070g = dVar;
    }

    public FileInputStream n(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((z4.b) this.f19066c).b();
            return null;
        }
    }

    public void o(int i4, Serializable serializable) {
        ((Executor) this.f19065b).execute(new com.unity3d.services.core.properties.a(this, i4, 3, serializable));
    }

    public boolean p(hh.d dVar) {
        ((ru0) this.f19069f).getClass();
        return false;
    }

    public g1(ab.g composer, kh.b bVar, lh.i iVar, g1[] g1VarArr) {
        kotlin.jvm.internal.m.f(composer, "composer");
        this.f19065b = composer;
        this.f19066c = bVar;
        this.f19067d = iVar;
        this.f19068e = g1VarArr;
        this.f19069f = bVar.f26080a;
        int iOrdinal = iVar.ordinal();
        if (g1VarArr != null) {
            g1 g1Var = g1VarArr[iOrdinal];
            if (g1Var == null && g1Var == this) {
                return;
            }
            g1VarArr[iOrdinal] = this;
        }
    }

    public g1(a2.g gVar, a2.b0 b0Var, boolean z2, m2.b bVar, f2.h hVar, List list) {
        this.f19065b = gVar;
        this.f19066c = b0Var;
        this.f19064a = z2;
        this.f19067d = bVar;
        this.f19068e = hVar;
        this.f19069f = list;
    }

    public g1(AssetManager assetManager, Executor executor, z4.b bVar, String str, File file) {
        this.f19064a = false;
        this.f19065b = executor;
        this.f19066c = bVar;
        this.f19069f = str;
        this.f19068e = file;
        int i4 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i4 <= 34) {
            switch (i4) {
                case 26:
                    bArr = z4.c.f36912g;
                    break;
                case 27:
                    bArr = z4.c.f36911f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = z4.c.f36910e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = z4.c.f36909d;
                    break;
            }
        }
        this.f19067d = bArr;
    }
}
