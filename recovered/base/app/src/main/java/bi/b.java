package bi;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.widget.TextView;
import androidx.datastore.preferences.protobuf.k;
import androidx.datastore.preferences.protobuf.l1;
import cf.qf;
import com.google.android.gms.internal.ads.bn0;
import com.google.android.gms.internal.ads.iz;
import com.google.android.gms.internal.ads.lx0;
import com.google.android.gms.internal.ads.nx0;
import com.google.android.gms.internal.ads.r71;
import com.google.android.gms.internal.ads.ra;
import com.google.android.gms.internal.ads.v61;
import com.google.android.gms.internal.ads.y6;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.m;
import m.u;
import m.x;
import m.y;
import s1.v;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2895e;

    public b(int i4, byte b10) {
        this.f2891a = i4;
        switch (i4) {
            case 7:
                break;
            default:
                this.f2894d = new long[10];
                this.f2895e = new Object[10];
                break;
        }
    }

    public static b k(bn0 bn0Var) throws ra {
        int iK;
        int iK2;
        int i4;
        int i10;
        int i11;
        try {
            if (bn0Var.b() != 0) {
                throw ra.a(null, "Unsupported VVC version");
            }
            int iK3 = bn0Var.K();
            int i12 = iK3 >> 1;
            int i13 = 1;
            String str = "L";
            if ((iK3 & 1) != 0) {
                bn0Var.G(1);
                int iK4 = bn0Var.K() >> 4;
                iK = bn0Var.K() >> 5;
                int iK5 = bn0Var.K() & 63;
                int iK6 = bn0Var.K();
                i4 = iK6 >> 1;
                str = (iK6 & 1) != 0 ? "H" : "L";
                iK2 = bn0Var.K();
                bn0Var.G(iK5);
                int i14 = iK4 & 7;
                if (i14 > 1) {
                    int iK7 = bn0Var.K();
                    for (int i15 = 0; i15 < i14 - 1; i15++) {
                        if (((iK7 >> (7 - i15)) & 1) != 0) {
                            bn0Var.G(1);
                        }
                    }
                }
                bn0Var.G(bn0Var.K() * 4);
                bn0Var.G(6);
            } else {
                iK = 0;
                iK2 = 0;
                i4 = 0;
            }
            int iK8 = bn0Var.K();
            int i16 = bn0Var.f6618b;
            int i17 = 0;
            int i18 = 0;
            while (true) {
                i10 = 12;
                i11 = 13;
                if (i17 >= iK8) {
                    break;
                }
                int iK9 = bn0Var.K() & 31;
                int iL = (iK9 == 13 || iK9 == 12) ? 1 : bn0Var.L();
                for (int i19 = 0; i19 < iL; i19++) {
                    int iL2 = bn0Var.L();
                    i18 = iL2 + 4 + i18;
                    bn0Var.G(iL2);
                }
                i17++;
            }
            bn0Var.E(i16);
            byte[] bArr = new byte[i18];
            int i20 = 0;
            int i21 = 0;
            while (i20 < iK8) {
                int iK10 = bn0Var.K() & 31;
                int iL3 = (iK10 == i11 || iK10 == i10) ? i13 : bn0Var.L();
                int i22 = i13;
                for (int i23 = 0; i23 < iL3; i23++) {
                    int iL4 = bn0Var.L();
                    System.arraycopy(iz.f9220q, 0, bArr, i21, 4);
                    int i24 = i21 + 4;
                    bn0Var.H(bArr, i24, iL4);
                    i21 = i24 + iL4;
                }
                i20++;
                i13 = i22;
                i10 = 12;
                i11 = 13;
            }
            Locale locale = Locale.US;
            return new b(v61.j(bArr), (i12 & 3) + 1, "vvc1." + i4 + "." + str + iK2, iK + 8);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ra.a(e10, "Error parsing VVC configuration");
        }
    }

    public void a(final int i4) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: w2.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f34517a.h(i4);
            }
        });
    }

    public void b(int i4) {
        int i10 = this.f2892b;
        int i11 = this.f2893c;
        if (i4 > i11 || i10 > i4) {
            StringBuilder sb2 = new StringBuilder("Invalid offset: ");
            sb2.append(i4);
            sb2.append(". Valid range is [");
            sb2.append(i10);
            sb2.append(" , ");
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.n(sb2, i11, ']').toString());
        }
    }

    public int c() {
        k kVar = (k) this.f2895e;
        if (kVar == null) {
            return ((String) this.f2894d).length();
        }
        return (kVar.f1323b - kVar.c()) + (((String) this.f2894d).length() - (this.f2893c - this.f2892b));
    }

    public boolean d(int i4) {
        return i4 <= this.f2893c && this.f2892b + 1 <= i4 && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.f2894d, i4));
    }

    public boolean e(int i4) {
        int i10 = this.f2892b + 1;
        if (i4 > this.f2893c || i10 > i4) {
            return false;
        }
        return l1.o(Character.codePointBefore((CharSequence) this.f2894d, i4));
    }

    public boolean f(int i4) {
        return i4 < this.f2893c && this.f2892b <= i4 && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.f2894d, i4));
    }

    public boolean g(int i4) {
        int i10 = this.f2892b;
        if (i4 >= this.f2893c || i10 > i4) {
            return false;
        }
        return l1.o(Character.codePointAt((CharSequence) this.f2894d, i4));
    }

    public void i(Typeface typeface) {
        int i4;
        if (Build.VERSION.SDK_INT >= 28 && (i4 = this.f2892b) != -1) {
            typeface = x.a(typeface, i4, (this.f2893c & 2) != 0);
        }
        y yVar = (y) this.f2895e;
        WeakReference weakReference = (WeakReference) this.f2894d;
        if (yVar.f28003m) {
            yVar.f28002l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new u(textView, yVar.j, 0, typeface));
                } else {
                    textView.setTypeface(typeface, yVar.j);
                }
            }
        }
    }

    public void j(int i4, int i10, String str) {
        if (i4 > i10) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("start index must be less than or equal to end index: ", i4, i10, " > ").toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "start must be non-negative, but was ").toString());
        }
        k kVar = (k) this.f2895e;
        if (kVar == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i4, 64);
            int iMin2 = Math.min(((String) this.f2894d).length() - i10, 64);
            String str2 = (String) this.f2894d;
            int i11 = i4 - iMin;
            m.d(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i11, i4, cArr, 0);
            String str3 = (String) this.f2894d;
            int i12 = iMax - iMin2;
            int i13 = iMin2 + i10;
            m.d(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i10, i13, cArr, i12);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            k kVar2 = new k(6, false);
            kVar2.f1323b = iMax;
            kVar2.f1326e = cArr;
            kVar2.f1324c = length;
            kVar2.f1325d = i12;
            this.f2895e = kVar2;
            this.f2892b = i11;
            this.f2893c = i13;
            return;
        }
        int i14 = this.f2892b;
        int i15 = i4 - i14;
        int i16 = i10 - i14;
        if (i15 < 0 || i16 > kVar.f1323b - kVar.c()) {
            this.f2894d = toString();
            this.f2895e = null;
            this.f2892b = -1;
            this.f2893c = -1;
            j(i4, i10, str);
            return;
        }
        int length2 = str.length() - (i16 - i15);
        if (length2 > kVar.c()) {
            int iC = length2 - kVar.c();
            int i17 = kVar.f1323b;
            do {
                i17 *= 2;
            } while (i17 - kVar.f1323b < iC);
            char[] cArr2 = new char[i17];
            l.z((char[]) kVar.f1326e, cArr2, 0, 0, kVar.f1324c);
            int i18 = kVar.f1323b;
            int i19 = kVar.f1325d;
            int i20 = i18 - i19;
            int i21 = i17 - i20;
            l.z((char[]) kVar.f1326e, cArr2, i21, i19, i20 + i19);
            kVar.f1326e = cArr2;
            kVar.f1323b = i17;
            kVar.f1325d = i21;
        }
        int i22 = kVar.f1324c;
        if (i15 < i22 && i16 <= i22) {
            int i23 = i22 - i16;
            char[] cArr3 = (char[]) kVar.f1326e;
            l.z(cArr3, cArr3, kVar.f1325d - i23, i16, i22);
            kVar.f1324c = i15;
            kVar.f1325d -= i23;
        } else if (i15 >= i22 || i16 < i22) {
            int iC2 = kVar.c() + i15;
            int iC3 = kVar.c() + i16;
            int i24 = kVar.f1325d;
            char[] cArr4 = (char[]) kVar.f1326e;
            l.z(cArr4, cArr4, kVar.f1324c, i24, iC2);
            kVar.f1324c += iC2 - i24;
            kVar.f1325d = iC3;
        } else {
            kVar.f1325d = kVar.c() + i16;
            kVar.f1324c = i15;
        }
        str.getChars(0, str.length(), (char[]) kVar.f1326e, kVar.f1324c);
        kVar.f1324c = str.length() + kVar.f1324c;
    }

    public synchronized void l() {
        try {
            lx0 lx0Var = (lx0) this.f2895e;
            if (lx0Var.f10377b) {
                nx0 nx0Var = lx0Var.f10376a;
                nx0Var.e2((byte[]) this.f2894d);
                nx0Var.zzh(this.f2892b);
                nx0Var.G(this.f2893c);
                nx0Var.L3();
                nx0Var.zze();
            }
        } catch (RemoteException e10) {
            Log.d("GASS", "Clearcut log failed", e10);
        }
    }

    public synchronized void m(long j, Object obj) {
        try {
            int i4 = this.f2893c;
            if (i4 > 0) {
                if (j <= ((long[]) this.f2894d)[((this.f2892b + i4) - 1) % ((Object[]) this.f2895e).length]) {
                    synchronized (this) {
                        this.f2892b = 0;
                        this.f2893c = 0;
                        Arrays.fill((Object[]) this.f2895e, (Object) null);
                    }
                }
            }
            int length = ((Object[]) this.f2895e).length;
            if (this.f2893c >= length) {
                int i10 = length + length;
                long[] jArr = new long[i10];
                Object[] objArr = new Object[i10];
                int i11 = this.f2892b;
                int i12 = length - i11;
                System.arraycopy((long[]) this.f2894d, i11, jArr, 0, i12);
                System.arraycopy((Object[]) this.f2895e, this.f2892b, objArr, 0, i12);
                int i13 = this.f2892b;
                if (i13 > 0) {
                    System.arraycopy((long[]) this.f2894d, 0, jArr, i12, i13);
                    System.arraycopy((Object[]) this.f2895e, 0, objArr, i12, this.f2892b);
                }
                this.f2894d = jArr;
                this.f2895e = objArr;
                this.f2892b = 0;
            }
            int i14 = this.f2892b;
            int i15 = this.f2893c;
            Object[] objArr2 = (Object[]) this.f2895e;
            int length2 = (i14 + i15) % objArr2.length;
            ((long[]) this.f2894d)[length2] = j;
            objArr2[length2] = obj;
            this.f2893c = i15 + 1;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized int n() {
        return this.f2893c;
    }

    public synchronized Object o() {
        if (this.f2893c == 0) {
            return null;
        }
        return q();
    }

    public synchronized Object p(long j) {
        Object objQ;
        objQ = null;
        while (this.f2893c > 0 && j - ((long[]) this.f2894d)[this.f2892b] >= 0) {
            objQ = q();
        }
        return objQ;
    }

    public Object q() {
        iz.N(this.f2893c > 0);
        Object[] objArr = (Object[]) this.f2895e;
        int i4 = this.f2892b;
        Object obj = objArr[i4];
        objArr[i4] = null;
        this.f2892b = (i4 + 1) % objArr.length;
        this.f2893c--;
        return obj;
    }

    public String toString() {
        switch (this.f2891a) {
            case 7:
                k kVar = (k) this.f2895e;
                if (kVar == null) {
                    return (String) this.f2894d;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append((CharSequence) this.f2894d, 0, this.f2892b);
                sb2.append((char[]) kVar.f1326e, 0, kVar.f1324c);
                char[] cArr = (char[]) kVar.f1326e;
                int i4 = kVar.f1325d;
                sb2.append(cArr, i4, kVar.f1323b - i4);
                String str = (String) this.f2894d;
                sb2.append((CharSequence) str, this.f2893c, str.length());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public b(int i4, ArrayList arrayList, int i10, qf qfVar) {
        this.f2891a = 4;
        this.f2892b = i4;
        this.f2894d = arrayList;
        this.f2893c = i10;
        this.f2895e = qfVar;
    }

    public b(r71 r71Var, int i4, String str, int i10) {
        this.f2891a = 2;
        this.f2894d = r71Var;
        this.f2892b = i4;
        this.f2895e = str;
        this.f2893c = i10;
    }

    public b(ui.a aVar, int i4, int i10) {
        this.f2891a = 9;
        this.f2895e = aVar;
        this.f2892b = i4;
        this.f2893c = (1 << i10) - 1;
        this.f2894d = new v[1 << (i4 + i10)];
        int i11 = 0;
        while (true) {
            v[] vVarArr = (v[]) this.f2894d;
            if (i11 >= vVarArr.length) {
                return;
            }
            vVarArr[i11] = new v(this);
            i11++;
        }
    }

    public /* synthetic */ b(lx0 lx0Var, byte[] bArr) {
        this.f2891a = 6;
        this.f2895e = lx0Var;
        this.f2894d = bArr;
    }

    public b(CharSequence charSequence, int i4, Locale locale) {
        this.f2891a = 1;
        this.f2894d = charSequence;
        if (charSequence.length() >= 0) {
            if (i4 >= 0 && i4 <= charSequence.length()) {
                BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
                this.f2895e = wordInstance;
                this.f2892b = Math.max(0, -50);
                this.f2893c = Math.min(charSequence.length(), i4 + 50);
                wordInstance.setText(new b2.d(charSequence, i4));
                return;
            }
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        throw new IllegalArgumentException("input start index is outside the CharSequence");
    }

    public b(int i4, int i10) {
        this.f2891a = i10;
        switch (i10) {
            case 3:
                this.f2894d = new y6[i4];
                this.f2893c = 0;
                break;
            default:
                this.f2893c = -1;
                this.f2892b = i4;
                break;
        }
    }

    public b(y yVar, int i4, int i10, WeakReference weakReference) {
        this.f2891a = 8;
        this.f2895e = yVar;
        this.f2892b = i4;
        this.f2893c = i10;
        this.f2894d = weakReference;
    }

    public void h(int i4) {
    }
}
