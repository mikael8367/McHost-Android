package x2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import androidx.room.n0;
import b3.l;
import cf.j5;
import cf.v;
import com.google.android.gms.internal.ads.i0;
import com.google.android.gms.internal.ads.oa0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import pa.k0;
import q.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f35319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f35320b;

    static {
        Trace.beginSection(j5.D("TypefaceCompat static init"));
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            f35319a = new h();
        } else if (i4 >= 28) {
            f35319a = new g();
        } else {
            f35319a = new f();
        }
        f35320b = new i0(16);
        Trace.endSection();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, w2.d dVar, Resources resources, int i4, String str, int i10, int i11, bi.b bVar, boolean z2) {
        Typeface typefaceP;
        Typeface typefaceCreate;
        List listUnmodifiableList;
        int i12 = 10;
        int i13 = -3;
        if (dVar instanceof w2.g) {
            w2.g gVar = (w2.g) dVar;
            String str2 = gVar.f34511e;
            Typeface typeface = null;
            boolean z8 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new pc.b(i12, bVar, typefaceCreate));
                }
                return typefaceCreate;
            }
            int i14 = 1;
            Object[] objArr3 = !z2 ? bVar != null : gVar.f34510d != 0;
            int i15 = z2 ? gVar.f34509c : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            n6.a aVar = new n6.a(15, z8);
            aVar.f28395b = bVar;
            b3.d dVar2 = gVar.f34508b;
            if (dVar2 != null) {
                Object[] objArr4 = {gVar.f34507a, dVar2};
                ArrayList arrayList = new ArrayList(2);
                for (int i16 = 0; i16 < 2; i16++) {
                    Object obj = objArr4[i16];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                Object[] objArr5 = {gVar.f34507a};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr5[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            }
            l lVar = new l(handler, 0);
            oa0 oa0Var = new oa0(8, aVar, lVar);
            if (objArr3 != true) {
                String strA = b3.h.a(i11, listUnmodifiableList);
                Typeface typeface2 = (Typeface) b3.h.f1933a.c(strA);
                if (typeface2 != null) {
                    lVar.execute(new k0(i14, aVar, typeface2));
                    typeface = typeface2;
                } else {
                    b3.f fVar = new b3.f(oa0Var, objArr == true ? 1 : 0);
                    synchronized (b3.h.f1935c) {
                        try {
                            u uVar = b3.h.f1936d;
                            ArrayList arrayList3 = (ArrayList) uVar.get(strA);
                            if (arrayList3 != null) {
                                arrayList3.add(fVar);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(fVar);
                                uVar.put(strA, arrayList4);
                                b3.e eVar = new b3.e(strA, context, listUnmodifiableList, i11, 1);
                                ThreadPoolExecutor threadPoolExecutor = b3.h.f1934b;
                                b3.f fVar2 = new b3.f(strA, i14);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                n0 n0Var = new n0();
                                n0Var.f1703b = eVar;
                                n0Var.f1704c = fVar2;
                                n0Var.f1705d = handler2;
                                threadPoolExecutor.execute(n0Var);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } else {
                if (listUnmodifiableList.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                b3.d dVar3 = (b3.d) listUnmodifiableList.get(0);
                i0 i0Var = b3.h.f1933a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{dVar3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String strA2 = b3.h.a(i11, Collections.unmodifiableList(arrayList5));
                Typeface typeface3 = (Typeface) b3.h.f1933a.c(strA2);
                if (typeface3 != null) {
                    lVar.execute(new k0(i14, aVar, typeface3));
                    typeface = typeface3;
                } else if (i15 == -1) {
                    Object[] objArr6 = {dVar3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr6[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    b3.g gVarB = b3.h.b(strA2, context, Collections.unmodifiableList(arrayList6), i11);
                    oa0Var.u(gVarB);
                    typeface = gVarB.f1931a;
                } else {
                    try {
                        try {
                            try {
                                b3.g gVar2 = (b3.g) b3.h.f1934b.submit(new b3.e(strA2, context, dVar3, i11, 0)).get(i15, TimeUnit.MILLISECONDS);
                                oa0Var.u(gVar2);
                                typeface = gVar2.f1931a;
                            } catch (InterruptedException e10) {
                                throw e10;
                            }
                        } catch (ExecutionException e11) {
                            throw new RuntimeException(e11);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((l) oa0Var.f11259c).execute(new b3.a(oa0Var.f11258b, i13, (int) (objArr2 == true ? 1 : 0)));
                    }
                }
            }
            typefaceP = typeface;
        } else {
            typefaceP = f35319a.p(context, (w2.e) dVar, resources, i11);
            if (bVar != null) {
                if (typefaceP != null) {
                    new Handler(Looper.getMainLooper()).post(new pc.b(i12, bVar, typefaceP));
                } else {
                    bVar.a(-3);
                }
            }
        }
        if (typefaceP != null) {
            f35320b.d(b(resources, i4, str, i10, i11), typefaceP);
        }
        return typefaceP;
    }

    public static String b(Resources resources, int i4, String str, int i10, int i11) {
        return resources.getResourcePackageName(i4) + '-' + str + '-' + i10 + '-' + i4 + '-' + i11;
    }
}
