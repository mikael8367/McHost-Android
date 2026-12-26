package b7;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spanned;
import com.google.android.gms.internal.ads.bn0;
import com.google.android.gms.internal.ads.f50;
import com.google.android.gms.internal.ads.fw1;
import com.google.android.gms.internal.ads.g80;
import com.google.android.gms.internal.ads.gw1;
import com.google.android.gms.internal.ads.h60;
import com.google.android.gms.internal.ads.iz;
import com.google.android.gms.internal.ads.l3;
import com.google.android.gms.internal.ads.l7;
import com.google.android.gms.internal.ads.n60;
import com.google.android.gms.internal.ads.nc0;
import com.google.android.gms.internal.ads.r7;
import com.google.android.gms.internal.ads.s61;
import com.google.android.gms.internal.ads.v61;
import com.google.android.gms.internal.ads.v70;
import com.google.android.gms.internal.ads.ve0;
import com.google.android.gms.internal.ads.w60;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements nc0, ve0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2181a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2184d;

    public /* synthetic */ c() {
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0141  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.nc0, com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public void mo33zza(Object obj) {
        long j;
        long j10;
        int i4;
        int i10;
        switch (this.f2181a) {
            case 1:
                r7 r7Var = (r7) this.f2184d;
                long j11 = this.f2182b;
                int i11 = this.f2183c;
                l7 l7Var = (l7) obj;
                r7Var.f12344h.getClass();
                v61 v61Var = l7Var.f10049a;
                long j12 = l7Var.f10051c;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(v61Var.size());
                int i12 = 0;
                s61 s61VarListIterator = v61Var.listIterator(0);
                while (s61VarListIterator.hasNext()) {
                    f50 f50Var = (f50) s61VarListIterator.next();
                    f50Var.getClass();
                    Bundle bundle = new Bundle();
                    CharSequence charSequence = f50Var.f7884a;
                    if (charSequence != null) {
                        bundle.putCharSequence(f50.f7874q, charSequence);
                        if (charSequence instanceof Spanned) {
                            Spanned spanned = (Spanned) charSequence;
                            String str = h60.f8574a;
                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                            w60[] w60VarArr = (w60[]) spanned.getSpans(i12, spanned.length(), w60.class);
                            int length = w60VarArr.length;
                            while (i12 < length) {
                                w60[] w60VarArr2 = w60VarArr;
                                w60 w60Var = w60VarArr2[i12];
                                w60Var.getClass();
                                long j13 = j11;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString(w60.f14113c, w60Var.f14115a);
                                bundle2.putInt(w60.f14114d, w60Var.f14116b);
                                arrayList2.add(h60.a(spanned, w60Var, 1, bundle2));
                                i12++;
                                w60VarArr = w60VarArr2;
                                j11 = j13;
                                i11 = i11;
                            }
                            j10 = j11;
                            i4 = i11;
                            v70[] v70VarArr = (v70[]) spanned.getSpans(0, spanned.length(), v70.class);
                            int length2 = v70VarArr.length;
                            int i13 = 0;
                            while (i13 < length2) {
                                v70 v70Var = v70VarArr[i13];
                                v70Var.getClass();
                                Bundle bundle3 = new Bundle();
                                bundle3.putInt(v70.f13814d, v70Var.f13817a);
                                bundle3.putInt(v70.f13815e, v70Var.f13818b);
                                bundle3.putInt(v70.f13816f, v70Var.f13819c);
                                arrayList2.add(h60.a(spanned, v70Var, 2, bundle3));
                                i13++;
                                v70VarArr = v70VarArr;
                            }
                            for (n60 n60Var : (n60[]) spanned.getSpans(0, spanned.length(), n60.class)) {
                                arrayList2.add(h60.a(spanned, n60Var, 3, null));
                            }
                            g80[] g80VarArr = (g80[]) spanned.getSpans(0, spanned.length(), g80.class);
                            int length3 = g80VarArr.length;
                            int i14 = 0;
                            while (i14 < length3) {
                                g80 g80Var = g80VarArr[i14];
                                g80Var.getClass();
                                Bundle bundle4 = new Bundle();
                                bundle4.putString(g80.f8211b, g80Var.f8212a);
                                arrayList2.add(h60.a(spanned, g80Var, 4, bundle4));
                                i14++;
                                g80VarArr = g80VarArr;
                            }
                            if (!arrayList2.isEmpty()) {
                                bundle.putParcelableArrayList(f50.f7875r, arrayList2);
                            }
                        } else {
                            j10 = j11;
                            i4 = i11;
                        }
                    } else {
                        j10 = j11;
                        i4 = i11;
                    }
                    bundle.putSerializable(f50.f7876s, f50Var.f7885b);
                    bundle.putSerializable(f50.f7877t, f50Var.f7886c);
                    bundle.putFloat(f50.f7879v, f50Var.f7888e);
                    bundle.putInt(f50.f7880w, f50Var.f7889f);
                    bundle.putInt(f50.f7881x, f50Var.f7890g);
                    bundle.putFloat(f50.f7882y, f50Var.f7891h);
                    bundle.putInt(f50.f7883z, f50Var.f7892i);
                    bundle.putInt(f50.A, f50Var.f7894l);
                    bundle.putFloat(f50.B, f50Var.f7895m);
                    bundle.putFloat(f50.C, f50Var.j);
                    bundle.putFloat(f50.D, f50Var.f7893k);
                    bundle.putBoolean(f50.F, false);
                    bundle.putInt(f50.E, -16777216);
                    bundle.putInt(f50.G, f50Var.f7896n);
                    bundle.putFloat(f50.H, f50Var.f7897o);
                    bundle.putInt(f50.I, f50Var.f7898p);
                    Bitmap bitmap = f50Var.f7887d;
                    if (bitmap != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        i10 = 0;
                        iz.N(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                        bundle.putByteArray(f50.f7878u, byteArrayOutputStream.toByteArray());
                    } else {
                        i10 = 0;
                    }
                    arrayList.add(bundle);
                    i12 = i10;
                    j11 = j10;
                    i11 = i4;
                }
                long j14 = j11;
                int i15 = i11;
                boolean z2 = i12;
                Bundle bundle5 = new Bundle();
                bundle5.putParcelableArrayList("c", arrayList);
                bundle5.putLong("d", j12);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeBundle(bundle5);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                bn0 bn0Var = r7Var.f12339c;
                int length4 = bArrMarshall.length;
                bn0Var.z(length4, bArrMarshall);
                l3 l3Var = r7Var.f12337a;
                l3Var.a(length4, bn0Var);
                long j15 = l7Var.f10050b;
                if (j15 == -9223372036854775807L) {
                    if (r7Var.f12344h.f9565t == Long.MAX_VALUE) {
                        z2 = 1;
                    }
                    iz.N(z2);
                    j = j14;
                } else {
                    long j16 = r7Var.f12344h.f9565t;
                    j = j16 == Long.MAX_VALUE ? j14 + j15 : j15 + j16;
                }
                l3Var.e(j, i15 | 1, length4, 0, null);
                break;
            default:
                ((gw1) obj).e((fw1) this.f2184d, this.f2183c, this.f2182b);
                break;
        }
    }

    public /* synthetic */ c(r7 r7Var, long j, int i4) {
        this.f2184d = r7Var;
        this.f2182b = j;
        this.f2183c = i4;
    }

    public /* synthetic */ c(fw1 fw1Var, int i4, long j, long j10) {
        this.f2184d = fw1Var;
        this.f2183c = i4;
        this.f2182b = j;
    }

    public c(int i4, URL url, long j) {
        this.f2183c = i4;
        this.f2184d = url;
        this.f2182b = j;
    }
}
